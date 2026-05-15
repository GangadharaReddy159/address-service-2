package com.university.address.controller;

import com.university.address.AddressApplication;
import com.university.address.entity.Address;
import com.university.address.repository.AddressRepository;
import com.university.address.service.AddressService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/address")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService theAddressService){
        this.addressService = theAddressService;
    }

    @GetMapping("/greet")
    public String greet(){
        return "Hello World - welcome to address service";
    }

    @GetMapping("/all")
    public List<Address> findAllAddress(){
        return addressService.findAllAddress();
    }

    @GetMapping("{id}")
    public Address findAddressById(@PathVariable Integer id){
        return addressService.findAddressById(id);
    }

    @PostMapping("/add")
    public Address addAddress(@RequestBody Address address){
        return addressService.addAddress(address);
    }

    @DeleteMapping("{id}")
    public String removeAddress(@PathVariable Integer id){
        addressService.deleteAddressById(id);
        return "Address with id "+id+" has been deleted";
    }
}
