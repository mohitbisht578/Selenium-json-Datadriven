package pojo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor
public class ProductData {

	private String searchKey;
	private String productName;
	private int imageCount;
	private String brand;

}
