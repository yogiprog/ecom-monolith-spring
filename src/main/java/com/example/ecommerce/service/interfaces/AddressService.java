package com.example.ecommerce.service.interfaces;

import com.example.ecommerce.model.Address;

import java.util.List;
import java.util.Optional;

public interface AddressService {
    Address createAddress(Address address);
    Address updateAddress(Long id, Address address);
    void deleteAddress(Long id);
    Optional<Address> getAddressById(Long id);
    List<Address> getAddressesByUserId(Long userId);
}
