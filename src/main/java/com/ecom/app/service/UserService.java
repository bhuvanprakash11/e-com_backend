package com.ecom.app.service;

import com.ecom.app.dto.AddressDto;
import com.ecom.app.dto.UserRequest;
import com.ecom.app.dto.UserResponse;
import com.ecom.app.model.Address;
import com.ecom.app.model.User;
import com.ecom.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {


    @Autowired
    private UserRepository userRepository;

    public List<UserResponse> fetchAllUser(){
        return userRepository.findAll()
                .stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    public Optional<UserResponse> fetchUserById(long id){
        return userRepository.findById(id)
                .map(this::mapToUserResponse)
                ;
    }

    public boolean updateUser(Long id ,UserRequest newUser){
        return  userRepository.findById(id)
                .map(oldUser->{
                    updateUserFromRequest(oldUser,newUser);

                    userRepository.save(oldUser);
                    return true;
                }).orElse(false);

    }

    public void addUser(UserRequest userRequest){
        User user = new User();
        updateUserFromRequest(user,userRequest);
        userRepository.save(user);

    }

    private UserResponse mapToUserResponse(User user){
        UserResponse response = new UserResponse();
        response.setId(String.valueOf(user.getId()));
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhoneNo(user.getPhoneNo());
        response.setRole(user.getRole());

        if(user.getAddress()!=null){
            AddressDto addressDto = new AddressDto();
            addressDto.setStreet(user.getAddress().getStreet());
            addressDto.setCity(user.getAddress().getCity());
            addressDto.setState(user.getAddress().getState());
            addressDto.setCountry(user.getAddress().getCountry());
            addressDto.setZipcode(user.getAddress().getZipcode());
            response.setAddress(addressDto);
        }

        return response;

    }

    private void updateUserFromRequest(User user , UserRequest request){
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhoneNo(request.getPhoneNo());
        if(request.getAddress()!= null){
            Address address = new Address();
            address.setCity(request.getAddress().getCity());
            address.setZipcode(request.getAddress().getZipcode());
            address.setStreet(request.getAddress().getStreet());
            address.setCountry(request.getAddress().getCountry());
            address.setState(request.getAddress().getState());
            user.setAddress(address);
        }
    }

}
