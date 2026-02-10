/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.resources;

import com.bascode.dto.AccountResponse;
import com.bascode.dto.ApiResponse;
import com.bascode.dto.LoginRequest;
import com.bascode.dto.RegisterRequest;
import com.bascode.service.AccountService;


import jakarta.ejb.EJB;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


/**
 *
 * @author bascode-dev
 */
@Path("/accounts")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AccountResource {
       
    @EJB
    private AccountService accountService;
    

    @POST
    @Path("/register")
    public Response register(@Valid RegisterRequest req) {
      AccountResponse response = accountService.register(req);
        return Response
                .status(Response.Status.CREATED)
                .entity(ApiResponse.ok(response))
                .build();
    }

    @POST
    @Path("/login")
    public Response login(LoginRequest req) {
        AccountResponse response = accountService.login(req);
        return Response.ok(
                ApiResponse.ok(response))
                .build();
    }
}

