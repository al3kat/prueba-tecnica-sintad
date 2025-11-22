package pe.sintad.aletest.service;

import pe.sintad.aletest.dto.request.SignInRequest;
import pe.sintad.aletest.dto.request.SignUpRequest;
import pe.sintad.aletest.dto.response.SignInResponse;

public interface AuthService {

    SignInResponse signin(SignInRequest request);
    void signup(SignUpRequest request);
}
