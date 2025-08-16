package com.example.onetoone.Service.Service;


import com.example.onetoone.Api.ApiException;
import com.example.onetoone.DTO.AddressDTO;
import com.example.onetoone.Model.Teacher;
import com.example.onetoone.Model.Address;
import com.example.onetoone.Repository.Repository.TeacherRepository;
import com.example.onetoone.Repository.Repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private  final TeacherRepository teacherRepository;

    public List<Address> getAll(){
        return addressRepository.findAll();
    }

    public void addAddress(AddressDTO addressDTO){

        Teacher teacher = teacherRepository.FindTeacherById(addressDTO.getTeacher_id());

        if (teacher == null){
            throw new ApiException("Address not found !");
        }

        Address profile = new Address(null, addressDTO.getArea(),addressDTO.getStreet(), addressDTO.getBuildingNumber(), teacher);

        addressRepository.save(profile);
    }


    public void updateAddress(AddressDTO addressDTO){
        Address oldAddress = addressRepository.findAddressById(addressDTO.getTeacher_id());

        if (oldAddress == null){
            throw new ApiException("Address not found !");
        }

        addressRepository.save(oldAddress);

    }

    public void deleteAddress(Integer id){
        Address address = addressRepository.getById(id);

        if(address == null){
            throw new ApiException("Address not found !");
        }

        addressRepository.delete(address);

    }


}
