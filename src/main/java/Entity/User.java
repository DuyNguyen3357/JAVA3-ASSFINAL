package Entity;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

	private String id;
	private String fullname;
	private String password;
	private Date birthday;
	private boolean gender;
	private String mobile;
	private String email;
	private boolean role;
}
