package com.itxinfei.insurance.framework.outinterface.service;

import com.itxinfei.insurance.framework.outinterface.dto.TokenDTO;
import okhttp3.*;

import java.io.*;

public interface TokenService {

    TokenDTO getToken() throws IOException;
}
