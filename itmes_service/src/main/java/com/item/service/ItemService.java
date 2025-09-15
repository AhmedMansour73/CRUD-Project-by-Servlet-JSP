package com.item.service;

import java.util.List;

import com.item.model.ItemModel;

public interface ItemService {
	
	// get item for update 
	ItemModel getItemById(Long id);
	
	// get all items from DB
	List<ItemModel> getItems();
	
	// add item to DB 
	Long addItem(ItemModel item);

	// update item to DB 
	boolean updateItem(ItemModel item);

	// delete item from DB 
	boolean deleteItem(Long id);
}
