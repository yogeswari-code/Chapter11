package com.example.demo.Repository;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.example.demo.Model.Productdetails;

@Repository
public class ProductRepository {

	private final JdbcTemplate jdbc;

	public ProductRepository(JdbcTemplate jdbc) {
		
		this.jdbc = jdbc;
	}
	
	public void storeProduct(Productdetails pd) {
		
		String sql ="INSERT INTO product (price,product) VALUES(NULL,?,?)";
		
		jdbc.update(sql,pd.getPrice(),pd.getProduct());
	}
	
	//rowermapper (dbrow convert to java object)
	
	public List<Productdetails> findAllPurchase(){
		
		String sql = "SELECT * FROM product";
		
		RowMapper<Productdetails> productrowMapper = (r,i)->{
			
			Productdetails rowobject = new Productdetails();
			
			rowobject.setId(r.getInt("id"));
			rowobject.setProduct(r.getString("product"));
			rowobject.setPrice(r.getBigDecimal("price"));
			return rowobject;
		};
		
		return jdbc.query(sql, productrowMapper);
		
	}
	
}
