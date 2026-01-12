package Entity;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class News {

	private String id;
	private String title;
	private String content;
	private String image;
	private Date postedDate;
	private String author;
	private int viewCount;
	private boolean home;
	private String categoryId;
}
