package hypercell.intern.controller;

import hypercell.intern.dto.AuthRequest;
import hypercell.intern.dto.EmployeeDTO;
import hypercell.intern.dto.LoginResponse;
import hypercell.intern.security.JwtService;
import hypercell.intern.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final EmployeeService employeeService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<EmployeeDTO.Response> register(@RequestBody EmployeeDTO.Request employee) {
        EmployeeDTO.Response response = employeeService.create(employee);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody AuthRequest authRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );
        LoginResponse loginResponse = new LoginResponse(jwtService.generateToken(authRequest.getUsername()));
        return ResponseEntity.ok(loginResponse);
    }
}
