package com.item.service;

import java.util.List;

import com.item.model.ItemDetails;


public interface DetailsItemService {
	 // to shoe details for item
	ItemDetails getDetailsByItemId(Long id);
	
	// get item for update
	ItemDetails getDetailsById(Long id);
	
	// get all items from DB
	List<ItemDetails> getItemsDetails();
	
	// add item to DB 
	boolean addItemDetails(ItemDetails item);

	// update item to DB 
	boolean updateItemDatelis(ItemDetails item);

	// delete item from DB 
	boolean deleteItemDetails(Long id);
	
	// get if item in table details
	boolean existsByItemId(Long itemId);
	
	

}
