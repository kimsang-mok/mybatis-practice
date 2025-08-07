package com.kimsang.mybatispractice.mapper;

import com.kimsang.mybatispractice.domain.Address;

import java.util.Optional;


public interface AddressMapper {
  Optional<Address> findAddressById(Integer id);
}
