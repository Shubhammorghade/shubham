package com.java.controller;
import com.java.Entity.User;
import com.java.Service.UserService;
import com.java.dto.ApiResponce;
import com.java.dto.UserDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

//    @PostMapping("/save")
//    public ResponseEntity <String> CreateUser(@RequestBody User us){
//        String status = userService.createUser(us);
//        if (status.equals("done")){
//            return new ResponseEntity<>("done", HttpStatus.CREATED);
//        }
//            return new ResponseEntity<>(status,HttpStatus.INTERNAL_SERVER_ERROR);
//}
    @PostMapping("/save")
    public ResponseEntity <ApiResponce> CreateUser(@Valid @RequestBody User user, BindingResult result){
        String Status = userService.createUser(user);
        ApiResponce<String> responce = new ApiResponce<>();
        if (Status.equals("done")){

            responce.setMessage("complete transion");
            responce.setData("done");
            responce.setStatus(201);

            return new ResponseEntity<>(responce, HttpStatus.CREATED);
        }
        responce.setMessage("faild transion");
        responce.setData("duplicate data");
        responce.setStatus(500);
        return new ResponseEntity<>(responce,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponce> deleteData(@RequestParam long id){
        userService.deleteData(id);

        ApiResponce<String> responce = new ApiResponce<>();
            responce.setMessage("complete transion");
            responce.setData("delete");
            responce.setStatus(200  );

            return new ResponseEntity<>(responce, HttpStatus.OK);

    }
    @PutMapping("update/{id}")
    public ResponseEntity<ApiResponce<UserDto>> Update(@RequestBody UserDto userDto, @PathVariable long id){

        UserDto dto = userService.updateData(id, userDto);
        ApiResponce<UserDto> responce = new ApiResponce<>();
        responce.setMessage("updatetd");
        responce.setData(String.valueOf(userDto));
        responce.setStatus(200);

        return new ResponseEntity<>(responce,HttpStatus.OK);
    }
//    @DeleteMapping("/delete")
//    public ResponseEntity<String> deletUserById(@RequestParam Long id){
//         userService.deleteEmployee(id);
//         return new ResponseEntity<>("deleted",HttpStatus.CREATED);

    }
//@PutMapping("/update/{id}")
//    public ResponseEntity<UserDto> update(@RequestBody UserDto userDto, @RequestBody Long id){
//        userService.updateUser(id,userDto);
//        return null;
//    }

