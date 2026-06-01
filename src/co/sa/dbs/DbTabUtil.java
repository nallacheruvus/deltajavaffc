package co.sa.dbs;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.sa.recs.Dishes;
import com.sa.recs.Register;

public class DbTabUtil implements DbConsts {
	
	static Connection conn = null;
	static {
		try {
			//class loader
			Class.forName("com.mysql.cj.jdbc.Driver");//JNDI
			conn = DriverManager.getConnection(connStr, user, pass);
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	public static Double addIds(ArrayList<? extends Register> li) {
		double sum=0;
		for(Register r:li) {
			sum+=r.id();
		}
		return sum;
	}
	
	public List<Register> retRegs(){
		List<Register> li=new ArrayList<Register>();
		
		try {
			CallableStatement cs=conn.prepareCall("call procreg()");
			ResultSet rs=cs.executeQuery();
			while(rs.next()) {
				li.add(new Register(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		System.err.println(DbTabUtil.addIds((ArrayList<? extends Register>) li));
		return li;
	}
	//i want the sum of all the ids in the table
	
	public List<Dishes> retDish(){
		List<Dishes> li=new ArrayList<Dishes>();
		try {
			var st=conn.createStatement();
			var rs=st.executeQuery(querya);
			while(rs.next()) {
				li.add(new Dishes(rs.getString(1), rs.getInt(2), rs.getInt(3), rs.getInt(4)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}
	
	
}