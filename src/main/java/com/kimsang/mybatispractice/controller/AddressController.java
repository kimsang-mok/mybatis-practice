package com.kimsang.mybatispractice.controller;

import com.kimsang.mybatispractice.domain.Address;
import com.kimsang.mybatispractice.mapper.AddressMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {
  private final AddressMapper addressMapper;

  @GetMapping("/{addressId}")
  public Optional<Address> getAddressById(@PathVariable("addressId") Integer addressId) {
    return addressMapper.findAddressById(addressId);
  }
}
