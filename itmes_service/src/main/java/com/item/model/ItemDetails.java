package com.item.model;
import java.time.LocalDate;


public class ItemDetails {

    
    private Long detailsId;

    private String manufacturer;   
    private LocalDate productionDate;
    private LocalDate expirationDate;

    private String description;

    private Long itemId;
    
    

    public ItemDetails() {
		super();
	}
	public ItemDetails(String manufacturer, LocalDate productionDate, LocalDate expirationDate, String description) {

		this.manufacturer = manufacturer;
		this.productionDate = productionDate;
		this.expirationDate = expirationDate;
		this.description = description;
	}
	
	
	public ItemDetails(Long detailsId, String manufacturer, LocalDate productionDate, LocalDate expirationDate,
			String description) {

		this.detailsId = detailsId;
		this.manufacturer = manufacturer;
		this.productionDate = productionDate;
		this.expirationDate = expirationDate;
		this.description = description;
	}
	// --- Getters and Setters ---
    public Long getDetailsId() {
        return detailsId;
    }
    public void setDetailsId(Long detailsId) {
        this.detailsId = detailsId;
    }

    public String getManufacturer() {
        return manufacturer;
    }
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public LocalDate getProductionDate() {
        return productionDate;
    }
    public void setProductionDate(LocalDate productionDate) {
        this.productionDate = productionDate;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }
    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
	public Long getItemId() {
		return itemId;
	}
	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}

    
}
