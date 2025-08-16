import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
/*
 * @author Hema vardhan
 * @institution Kalasalingam
 * @see https://github.com/Hema11vardhan
 */
public class CliInsusingJdbc {
    public static void main(String[] args)throws SQLException{
        Connection connection=null;
        Statement statement=null;
        ResultSet resultset=null;
        try{
            connection=jdbcUtil.java.SqlConnect.getJDBConnection();
            if (connection!=null){
                statement=connection.createStatement();
            }
            if (statement!=null){
                resultset=statement.executeQuery("select * from Studentsinfo");
            }
            if(resultset!=null){
                System.out.println("id\tname\tage\tcourse\tgender");
                System.out.println("=========================================");
                while (resultset.next()) {
                    System.out.println(resultset.getInt(1)+"\t"+resultset.getString(2)+"\t"+resultset.getInt(3)+"\t"+resultset.getInt(4)+"\t"+resultset.getString(5));
                }
            }
        }catch(SQLException se){
            se.printStackTrace();
        }catch(IOException ie){
            ie.printStackTrace();
        }catch(Exception e){
            e.printStackTrace();
        }
        finally{
            try {
                jdbcUtil.java.SqlConnect.CleanUp(connection, statement, resultset);
                System.out.println("closing the resources....");
            } catch (SQLException se) {
                se.printStackTrace();
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}

