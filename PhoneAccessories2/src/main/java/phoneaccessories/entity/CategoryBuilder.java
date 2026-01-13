package phoneaccessories.entity;

public class CategoryBuilder {
	
		String id;
	    String name;
	    boolean status;

	    public CategoryBuilder setId(String id) {
	        this.id = id;
	        return this;
	    }

	    public CategoryBuilder setName(String name) {
	        this.name = name;
	        return this;
	    }

	    public CategoryBuilder setStatus(boolean status) {
	        this.status = status;
	        return this;
	    }

	    public Category build() {
	        Category category = new Category();
	        category.setId(id);
	        category.setName(name);
	        category.setStatus(status);
	        return category;
	    }

}
