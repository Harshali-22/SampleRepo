package com.PracticeProject.generic.databaseUtility;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.PracticeProject.generic.fileUtility.FileUtility;
import com.mysql.cj.jdbc.Driver;

public class DatabaseUtility {

	Connection con;
	public void getDbConnection() throws SQLException, IOException {
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		
		FileUtility fLib=new FileUtility();
		String dbUrl=fLib.getDataFromProperties("DbUrl");
		String dbUN=fLib.getDataFromProperties("DbUN");
		String dbPwd=fLib.getDataFromProperties("DbPwd");
		con=DriverManager.getConnection(dbUrl, dbUN, dbPwd);
	}
	
	public void closeDbConnection() {
	
		try{
			con.close();
		}
		catch (Exception e) {
			e.getStackTrace();
		}
	}
}
