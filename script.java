//usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 25
//DEPS org.springframework.boot:spring-boot-starter-jdbc:4.2.0
import org.springframework.jdbc.core.simple.* ;
import javax.sql.DataSource ;

void main() throws Exception {
  IO.println("hi");
  var jdbc = JdbcClient.create((DataSource)null);

} 
