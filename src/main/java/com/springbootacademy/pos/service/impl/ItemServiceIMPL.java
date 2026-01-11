package com.springbootacademy.pos.service.impl;

import com.springbootacademy.pos.dto.CustomerDTO;
import com.springbootacademy.pos.dto.ItemSaveRequestDTO;
import com.springbootacademy.pos.entity.Item;
import com.springbootacademy.pos.repo.ItemRepo;
import com.springbootacademy.pos.service.ItemService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

@Service
public class ItemServiceIMPL implements ItemService {

    @Autowired
    private ItemRepo itemrepo;

    @Autowired
    private ModelMapper modelMapper ;
    @Autowired
    private ItemRepo itemRepo;


    @Override
    public String saveItem(ItemSaveRequestDTO itemSaveRequestDTO) {
//        Item item = new Item(
//                1,
//                itemSaveRequestDTO.getItemName(),
//                itemSaveRequestDTO.getMeasuringUnitType(),
//                itemSaveRequestDTO.getBalanceQty(),
//                itemSaveRequestDTO.getSupplierPrice(),
//                itemSaveRequestDTO.getSellingPrice(),
//                true
//
//        );
//        itemRepo.save(item);
//        return item.getItemName();

        Item item  = modelMapper.map(itemSaveRequestDTO,Item.class);
        if(!itemRepo.existsById(item.getItemId())){
            itemRepo.save(item);
            return item.getItemId()+"saved Successfully";

        }else{
            throw  new DuplicateKeyException("Already Added");
        }

    }
}
