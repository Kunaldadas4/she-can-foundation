package dao;

import java.awt.Taskbar.State;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import model.Contact;

public class ContactDAO {
	
	public int insert(Contact c)
	{
		int status=0;
		
	try
	{
		Class.forName("com.mysql.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/she_can","root","");
		
		String query="insert into she_can(name,email,message) values(?,?,?)";
		
		PreparedStatement  preparedStatement=connection.prepareStatement(query);
		
		preparedStatement.setString(1, c.getName());
		preparedStatement.setString(2, c.getEmail());
		preparedStatement.setString(3, c.getMessage());
		
		status=preparedStatement.executeUpdate();
		
		connection.close();
		
		
		
	}
	catch (Exception e) {
		e.printStackTrace();
	}
	return status;
	}

}
