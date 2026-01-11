package com.springbootacademy.pos.service;

import com.springbootacademy.pos.dto.ItemSaveRequestDTO;

public interface ItemService {
    String saveItem(ItemSaveRequestDTO itemSaveRequestDTO);
}
