package com.email.service.Services;

import com.email.service.Dto.*;
import com.email.service.Entitys.*;

public interface AdminService {
    AdminDto saveAdmin(AdminDto adminDto);
    AdminDto findByEmail(String email);
    Admin getAdminById(Long adminId);
    boolean authenticate(String email,String rawPassword);
}
