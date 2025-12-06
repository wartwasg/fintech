package com.fintech.fintech.services;

import com.fintech.fintech.errors.InsufficientFund;
import com.fintech.fintech.errors.UserNotFound;
import com.fintech.fintech.models.CustomResponseBody;
import com.fintech.fintech.models.Transfer;
import com.fintech.fintech.models.User;
import com.fintech.fintech.repositories.TransferRepository;
import com.fintech.fintech.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ProcessTransfer {

    private final TransferRepository transferRepository;
    private final LoginAndRegisterServices loginAndRegisterServices;
    private final UserRepository userRepository;

    public ProcessTransfer(TransferRepository transferRepository, LoginAndRegisterServices loginAndRegisterServices, UserRepository userRepository) {
        this.transferRepository = transferRepository;
        this.loginAndRegisterServices = loginAndRegisterServices;
        this.userRepository = userRepository;
    }
    @Transactional
    public CustomResponseBody performTransfer(Transfer transfer) {
        User sender = loginAndRegisterServices.loadUser(transfer.getSenderPhone());
        User receiver = loginAndRegisterServices.loadUser(transfer.getReceiverPhone());
        if(sender == null)throw new UserNotFound("User Sending money is not found");
        if(receiver == null)throw new UserNotFound("User Receiving Money is not found");
        if(sender.getBalance() < transfer.getAmount() && transfer.getAmount() > 0)throw new InsufficientFund("Insufficient Fund");
        transfer.setSender(sender);
        transferRepository.save(transfer);
        sender.setBalance(sender.getBalance() - transfer.getAmount());
        userRepository.updateBalance(sender.getBalance(),sender.getPhone());
        receiver.setBalance(receiver.getBalance() + transfer.getAmount());
        userRepository.updateBalance(receiver.getBalance(),receiver.getPhone());
        return new CustomResponseBody(transfer.getId().toString(),"Successful transfer","success");
    }
}
