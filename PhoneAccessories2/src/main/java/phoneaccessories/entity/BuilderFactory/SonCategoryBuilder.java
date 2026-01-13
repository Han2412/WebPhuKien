package phoneaccessories.entity.BuilderFactory;

import java.util.List;

import phoneaccessories.entity.CardDetail;
import phoneaccessories.entity.Cart;
import phoneaccessories.entity.Category;
import phoneaccessories.entity.Product;
import phoneaccessories.entity.User;

public class SonCategoryBuilder extends CategoryBuilder{
	Category category = new Category();

	@Override
	public void buildId(String id) {
		// TODO Auto-generated method stub
		category.setId(id);
	}

	@Override
	public void buildName(String name) {
		// TODO Auto-generated method stub
		category.setName(name);
	}
	@Override
	public void buildStatus(Boolean b) {
		// TODO Auto-generated method stub
		category.setStatus(b);
	}
	@Override
	public void buildListProduct(List<Product> products) {
		// TODO Auto-generated method stub
		category.setListProduct(products);
		
	}
	public Category setCategory() {
		return category;
	}

}
