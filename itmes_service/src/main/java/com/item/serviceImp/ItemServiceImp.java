package com.item.serviceImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.item.model.ItemModel;
import com.item.service.ItemService;

public class ItemServiceImp implements ItemService {

	private DataSource dataSource;
	
	public ItemServiceImp(DataSource dataSource) {
		super();
		this.dataSource = dataSource;
	}
 
	@Override
	public ItemModel getItemById(Long id) {
		
		Connection connect =null;
		Statement stat =null;
		try {
			
			connect = dataSource.getConnection();
			stat = connect.createStatement();
			
			String sql = "SELECT * FROM ITEMS where id = " + id ;
			
			ResultSet rs = stat.executeQuery(sql);
			
			ItemModel item = new ItemModel();
			while(rs.next())
			{
				
				item.setId(rs.getLong("id"));
				item.setName(rs.getString("name"));
				item.setPrice(rs.getDouble("price"));
				item.setTotalNumber(rs.getInt("total_number"));
				
			}
			
			return item;
			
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
		return null;
	}

	@Override
	public List<ItemModel> getItems() {
		
		Connection connect =null;
		Statement stat =null;
		try {
			
			connect = dataSource.getConnection();
			stat = connect.createStatement();
			
			String sql = "SELECT * FROM ITEMS";
			
			ResultSet rs = stat.executeQuery(sql);
			
			List<ItemModel> items = new ArrayList<ItemModel>();
			
			while(rs.next())
			{
				ItemModel item = new ItemModel();
				item.setId(rs.getLong("id"));
				item.setName(rs.getString("name"));
				item.setPrice(rs.getDouble("price"));
				item.setTotalNumber(rs.getInt("total_number"));
				
				items.add(item);
			}
			
			return items;
			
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
	
	/*
	 * public List<ItemModel> getItems() {
	    List<ItemModel> items = new ArrayList<>();
	    try (Connection connect = dataSource.getConnection();
	         Statement stat = connect.createStatement();
	         ResultSet rs = stat.executeQuery("SELECT * FROM ITEMS")) {
	        
	        while (rs.next()) {
	            ItemModel item = new ItemModel();
	            item.setId(rs.getLong("id"));
	            item.setName(rs.getString("name"));
	            item.setPrice(rs.getDouble("price"));
	            item.setTotalNumber(rs.getInt("total_number"));
	            items.add(item);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return items; 
	}
	
		 */
	
	
	@Override
	public Long addItem(ItemModel item) {
	    Connection connect = null;
	    PreparedStatement prepStat = null;
	    ResultSet rs = null;
	    Long generatedId = null;

	    try {
	        connect = dataSource.getConnection();

	        
	        String sql = "INSERT INTO ITEMS (name, price, total_number) VALUES (?, ?, ?)";
	        prepStat = connect.prepareStatement(sql, new String[]{"id"}); // مهم
	        prepStat.setString(1, item.getName());
	        prepStat.setDouble(2, item.getPrice());
	        prepStat.setInt(3, item.getTotalNumber());

	        prepStat.executeUpdate();

	        // رجع الـ id الجديد
	        rs = prepStat.getGeneratedKeys();
	        if (rs.next()) {
	        	generatedId = rs.getLong(1);
	        }

	        return generatedId;
	        
	    } catch (SQLException e) {
	        System.out.println("Error in addItem: " + e.getMessage());
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (prepStat != null) prepStat.close();
	            if (connect != null) connect.close();
	        } catch (SQLException e) {
	            System.out.println("Error closing resources: " + e.getMessage());
	        }
	    }

	    return generatedId;
	}



	@Override
	public boolean updateItem(ItemModel item) {
		Connection connect =null;
		Statement stat =null;
		boolean update = false;
		try {
			
			connect = dataSource.getConnection();
			stat = connect.createStatement();
			
			String sql = "UPDATE ITEMS SET"
					+ "	name ='"+item.getName()+"' , price = "+item.getPrice()+" , total_number = "+item.getTotalNumber()+" "
					+ "	WHERE id = "+item.getId()+" ";
			
			int rowsAffected = stat.executeUpdate(sql);
			update = rowsAffected > 0;			
			
			return update;
			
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
		return update;
	}

	@Override
	public boolean deleteItem(Long id) {
		
		Connection connect =null;
		Statement stat =null;
		boolean delete = false;
		try {
			
			 
			    
			connect = dataSource.getConnection();
			connect.setAutoCommit(false);
			
			String sqlDetails = "DELETE FROM ITEM_DETAILS WHERE item_id = ?";
		    String sqlItem = "DELETE FROM ITEMS WHERE id = ?";
		   
		    PreparedStatement psDetails = connect.prepareStatement(sqlDetails);
	        PreparedStatement psItem = connect.prepareStatement(sqlItem);
			
	        psDetails.setLong(1, id);
	        psDetails.executeUpdate();
	        
	        psItem.setLong(1, id);
	        int rowsAffected =  psItem.executeUpdate();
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
	
	
	
	
	
}
