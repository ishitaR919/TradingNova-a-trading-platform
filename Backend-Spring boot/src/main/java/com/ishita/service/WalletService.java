package com.ishita.service;


import com.ishita.exception.WalletException;
import com.ishita.model.Order;
import com.ishita.model.User;
import com.ishita.model.Wallet;

public interface WalletService {


    Wallet getUserWallet(User user) throws WalletException;

    public Wallet addBalanceToWallet(Wallet wallet, Long money) throws WalletException;

    public Wallet findWalletById(Long id) throws WalletException;

    public Wallet walletToWalletTransfer(User sender,Wallet receiverWallet, Long amount) throws WalletException;

    public Wallet payOrderPayment(Order order, User user) throws WalletException;


    Wallet genrateWallete(User user);
}
