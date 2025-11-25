package pe.sintad.aletest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.sintad.aletest.dto.request.SignInRequestDto;
import pe.sintad.aletest.dto.request.SignUpRequestDto;
import pe.sintad.aletest.dto.response.SignInResponseDto;
import pe.sintad.aletest.dto.response.SignUpResponseDto;
import pe.sintad.aletest.service.AuthService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signin")
    public ResponseEntity<SignInResponseDto> signIn(@RequestBody SignInRequestDto request) {
        return ResponseEntity.ok(authService.signin(request));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignUpResponseDto> signUp(@RequestBody SignUpRequestDto request) {
        authService.signup(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

}
