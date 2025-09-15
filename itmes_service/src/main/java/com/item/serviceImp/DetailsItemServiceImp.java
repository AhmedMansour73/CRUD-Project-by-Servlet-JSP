package com.item.serviceImp;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.item.model.ItemDetails;
import com.item.model.ItemModel;
import com.item.service.DetailsItemService;

public class DetailsItemServiceImp implements DetailsItemService{
	
	private DataSource dataSource;
	
	public DetailsItemServiceImp(DataSource dataSource) {
		super();
		this.dataSource = dataSource;
	}

	@Override
	public ItemDetails getDetailsByItemId(Long id) {
		Connection connect =null;
		Statement stat =null;
		try {
			
			connect = dataSource.getConnection();
			stat = connect.createStatement();
			
			String sql = "SELECT * FROM ITEM_DETAILS where ITEM_ID = " + id ;
			
			ResultSet rs = stat.executeQuery(sql);
			
			ItemDetails details = new ItemDetails();
			while(rs.next())
			{
				
				details.setDetailsId(rs.getLong("DETAILS_ID"));
				details.setManufacturer(rs.getString("MANUFACTURER"));
				
				Date prodDate = rs.getDate("production_date");
			    if (prodDate != null) {
			    	details.setProductionDate(prodDate.toLocalDate());
			    }

			    Date expDate = rs.getDate("expiration_date");
			    if (expDate != null) {
			    	details.setExpirationDate(expDate.toLocalDate());
			    }

			    details.setDescription(rs.getString("description"));
			    details.setItemId(rs.getLong("item_id"));
				
			}
			
			return details;
			
		} catch (SQLException e) {
			System.out.print(e.getMessage());
		}finally {
			try {
				if(connect != null )
					connect.close();
				if(stat != null )
					stat.close();
			} catch (SQLException e) {
				System.out.print("Error_2 ! ,"+e.getMessage());
			}
		}
		return null;
	}
	
	
	@Override
	public ItemDetails getDetailsById(Long id) {
		Connection connect =null;
		Statement stat =null;
		try {
			
			connect = dataSource.getConnection();
			stat = connect.createStatement();
			
			String sql = "SELECT * FROM ITEM_DETAILS where DETAILS_ID = " + id ;
			
			ResultSet rs = stat.executeQuery(sql);
			
			ItemDetails details = new ItemDetails();
			while(rs.next())
			{
				
				details.setDetailsId(rs.getLong("DETAILS_ID"));
				details.setManufacturer(rs.getString("MANUFACTURER"));
				
				Date prodDate = rs.getDate("production_date");
			    if (prodDate != null) {
			    	details.setProductionDate(prodDate.toLocalDate());
			    }

			    Date expDate = rs.getDate("expiration_date");
			    if (expDate != null) {
			    	details.setExpirationDate(expDate.toLocalDate());
			    }

			    details.setDescription(rs.getString("description"));
			    details.setItemId(rs.getLong("item_id"));
				
			}
			
			return details;
			
		} catch (SQLException e) {
			System.out.print(e.getMessage());
		}finally {
			try {
				if(connect != null )
					connect.close();
				if(stat != null )
					stat.close();
			} catch (SQLException e) {
				System.out.print("Error_2 ! ,"+e.getMessage());
			}
		}
		return null;
	}

	@Override
	public List<ItemDetails> getItemsDetails() {
		Connection connect =null;
		Statement stat =null;
		try {
			
			connect = dataSource.getConnection();
			stat = connect.createStatement();
			
			String sql = "SELECT * FROM ITEM_DETAILS";
			
			ResultSet rs = stat.executeQuery(sql);
			
			List<ItemDetails> itemDetalis = new ArrayList<ItemDetails>();
			
			while(rs.next())
			{
				ItemDetails details = new ItemDetails();
				details.setDetailsId(rs.getLong("DETAILS_ID"));
				details.setManufacturer(rs.getString("MANUFACTURER"));
				
				Date prodDate = rs.getDate("production_date");
			    if (prodDate != null) {
			    	details.setProductionDate(prodDate.toLocalDate());
			    }

			    Date expDate = rs.getDate("expiration_date");
			    if (expDate != null) {
			    	details.setExpirationDate(expDate.toLocalDate());
			    }

			    details.setDescription(rs.getString("description"));
			    details.setItemId(rs.getLong("item_id"));
				
				itemDetalis.add(details);
			}
			
			return itemDetalis;
			
		} catch (SQLException e) {
			System.out.print("Error in getItems(): " + e.getMessage());
		}finally {
			try {
				if(connect != null )
					connect.close();
				if(stat != null )
					stat.close();
			} catch (SQLException e) {
				System.out.print("Error!  when close Connection,"+e.getMessage());
			}
		}
		return new ArrayList<>();
	}

	@Override
	public boolean addItemDetails(ItemDetails item) {
	    Connection connect = null;
	    PreparedStatement prepStat = null;

	    String sql = "INSERT INTO item_details (manufacturer, production_date, expiration_date, description, item_id) " +
	                 "VALUES (?, ?, ?, ?, ?)";

	    try {
	        connect = dataSource.getConnection();
	        prepStat = connect.prepareStatement(sql);

	        prepStat.setString(1, item.getManufacturer());
	        prepStat.setDate(2, java.sql.Date.valueOf(item.getProductionDate())); 
	        prepStat.setDate(3, java.sql.Date.valueOf(item.getExpirationDate()));
	        prepStat.setString(4, item.getDescription());
	        prepStat.setLong(5, item.getItemId());

	        int rows = prepStat.executeUpdate();
	        return rows > 0; 

	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    } finally {
	        try {
	            if (prepStat != null) prepStat.close();
	            if (connect != null) connect.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}


	@Override
	public boolean updateItemDatelis(ItemDetails item) {
		 String sql = "UPDATE ITEM_DETAILS SET manufacturer = ?, production_date = ?, expiration_date = ?, description = ? WHERE DETAILS_ID = ?";
		    try (Connection conn = dataSource.getConnection();
		         PreparedStatement ps = conn.prepareStatement(sql)) {

		        // manufacturer
		        ps.setString(1, item.getManufacturer());

		        // production_date (SQL DATE) - handle nulls
		        if (item.getProductionDate() != null) {
		            ps.setDate(2, java.sql.Date.valueOf(item.getProductionDate()));
		        } else {
		            ps.setNull(2, java.sql.Types.DATE);
		        }

		        // expiration_date (SQL DATE)
		        if (item.getExpirationDate() != null) {
		            ps.setDate(3, java.sql.Date.valueOf(item.getExpirationDate()));
		        } else {
		            ps.setNull(3, java.sql.Types.DATE);
		        }

		        // description
		        ps.setString(4, item.getDescription());

		        // where id
		        ps.setLong(5, item.getDetailsId());

		        int rows = ps.executeUpdate();
		        return rows > 0;

		    } catch (SQLException e) {
		        System.out.println("updateItemDetails error: " + e.getMessage());
		        return false;
		    }
	}

	@Override
	public boolean deleteItemDetails(Long id) {

		Connection connect =null;
		Statement stat =null;
		boolean delete = false;
		try {
			
			 
			    
			connect = dataSource.getConnection();
			connect.setAutoCommit(false);
			
			String sqlDetails = "DELETE FROM ITEM_DETAILS WHERE details_id = ?";
		  
		    PreparedStatement psDetails = connect.prepareStatement(sqlDetails);
	  
			
	        psDetails.setLong(1, id);
	        int rowsAffected = psDetails.executeUpdate();
	        
	        delete = rowsAffected > 0;
	        connect.commit();
	        
			return delete;
			
		} catch (SQLException e) {
			System.out.print("Error_1 ! ,"+e.getMessage());
		}finally {
			try {
				if(connect != null )
					connect.close();
				if(stat != null )
					stat.close();
			} catch (SQLException e) {
				System.out.print("Error_2 ! ,"+e.getMessage());
			}
		}
		return delete;
	}
	
	@Override
	public boolean existsByItemId(Long itemId) {
	    String sql = "SELECT COUNT(*) FROM item_details WHERE item_id = ?";
	    try (Connection conn = dataSource.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setLong(1, itemId);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1) > 0;
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}

	

}
