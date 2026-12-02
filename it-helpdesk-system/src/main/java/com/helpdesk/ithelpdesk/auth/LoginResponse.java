
package com.helpdesk.ithelpdesk.auth;

public record LoginResponse(
        String token,
        Long id,
        String name,
        String email) {
}
