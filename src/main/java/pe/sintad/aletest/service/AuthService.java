package pe.sintad.aletest.service;

import pe.sintad.aletest.dto.request.SignInRequestDto;
import pe.sintad.aletest.dto.request.SignUpRequestDto;
import pe.sintad.aletest.dto.response.SignInResponseDto;

public interface AuthService {

    SignInResponseDto signin(SignInRequestDto request);
    void signup(SignUpRequestDto request);
}
