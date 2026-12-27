package com.smarttax.smarttax.dto;

public record LoginResponse(
    String message,
    String token,
    String tokenType
) {}