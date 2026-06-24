package com.saksham.bhfl_api.service;

import com.saksham.bhfl_api.dto.RequestDTO;
import com.saksham.bhfl_api.dto.ResponseDTO;

public interface BfhlService {

    ResponseDTO process(RequestDTO request);

}