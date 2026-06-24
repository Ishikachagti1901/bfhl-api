package com.Ishika.bfhl.service;

import com.Ishika.bfhl.dto.RequestDTO;
import com.Ishika.bfhl.dto.ResponseDTO;

public interface BfhlService {
    ResponseDTO processData(RequestDTO request);
}
