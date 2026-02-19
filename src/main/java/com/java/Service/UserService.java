package com.java.Service;

import com.java.Entity.User;
import com.java.Repository.UserRepo;
import com.java.dto.UserDto;
import com.java.exception.ResourceNotFoundEception;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;
    public String createUser(User user){

        userRepo.save(user);
        return "done";
    }

    public void deleteData(long id) {
        userRepo.deleteById(id);
    }

    public UserDto updateData(long id, UserDto userDto) {
        User user = userRepo.findById(id).orElseThrow(()-> new ResourceNotFoundEception("Record not found"));

        user.setName(userDto.getName());
        user.setMobile(userDto.getMobile());
        user.setEmailid(userDto.getEmailid());
        User save = userRepo.save(user);
        BeanUtils.copyProperties(save,userDto);
        return userDto;

    }

//    public void deleteEmployee(Long id) {
//            userRepo.deleteById(id);
//
//    }


//    public UserDto updateUser(Long id, UserDto userDto) {
//        User data = userRepo.findById(id).get();
//        data.setName(userDto.getName());
//        data.setEmailid(userDto.getEmailid());
//        data.setMobile(userDto.getMobile());
//        userRepo.save(data)
//    }
}
