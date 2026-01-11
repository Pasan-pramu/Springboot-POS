package com.springbootacademy.pos.controller;


import com.springbootacademy.pos.dto.CustomerDTO;
import com.springbootacademy.pos.dto.ItemSaveRequestDTO;
import com.springbootacademy.pos.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/item")
@CrossOrigin
public class ItemController {


    @Autowired
    private ItemService itemService;

    @PostMapping(
            path={"/save"}
    )

    public String saveItem (@RequestBody ItemSaveRequestDTO itemSaveRequestDTO) {
        //String message= customerDTO.getCustomerName();
        //return message;

         String message =itemService.saveItem(itemSaveRequestDTO);
        return "Customer Saved";

    }
}
