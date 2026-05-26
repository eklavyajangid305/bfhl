package com.bajaj.main.service;

import com.bajaj.main.dto.BfhlRequest;
import com.bajaj.main.dto.BfhlResponse;


public interface BfhlService {
    BfhlResponse processData(BfhlRequest request);
}