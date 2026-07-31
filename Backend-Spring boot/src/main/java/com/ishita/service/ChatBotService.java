package com.ishita.service;

import com.ishita.model.CoinDTO;
import com.ishita.response.ApiResponse;

public interface ChatBotService {
    ApiResponse getCoinDetails(String coinName);

    CoinDTO getCoinByName(String coinName);

    String simpleChat(String prompt);
}
