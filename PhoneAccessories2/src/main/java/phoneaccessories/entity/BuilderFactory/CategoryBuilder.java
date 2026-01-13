package phoneaccessories.entity.BuilderFactory;

import java.util.List;

import phoneaccessories.entity.CardDetail;
import phoneaccessories.entity.Product;
import phoneaccessories.entity.User;

public abstract class CategoryBuilder {
	abstract public void buildId(String id);
	abstract public void buildName(String name);
	abstract public void buildStatus(Boolean b);
	abstract public void buildListProduct(List<Product> products);

}
