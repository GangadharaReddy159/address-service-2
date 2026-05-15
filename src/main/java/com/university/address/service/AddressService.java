package com.university.address.service;

import com.university.address.entity.Address;
import com.university.address.repository.AddressRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {

    private static final Logger logger = LoggerFactory.getLogger(AddressService.class);

    private final AddressRepository addressRepository;

    public AddressService(AddressRepository theAddressRepository){
        this.addressRepository = theAddressRepository;
    }

    public List<Address> findAllAddress(){
        List<Address> address =  addressRepository.findAll();
        return  address;
    }

    public Address findAddressById(int id){

        logger.info("fetching address with id "+id);
        Address address = addressRepository.findById(id).orElseThrow(()-> new RuntimeException("" +
                "Address with Id cannot be found "+id));

        return address;
    }

    @Transactional
    public Address addAddress(Address address){
        addressRepository.save(address);
        return address;
    }

    @Transactional
    public void deleteAddressById(int id){
        Address address = addressRepository.findById(id).orElseThrow(()-> new RuntimeException("" +
                "Address with Id cannot be found "+id));
        addressRepository.deleteById(id);

    }
}
