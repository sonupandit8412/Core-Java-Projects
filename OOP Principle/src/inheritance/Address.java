package inheritance;

public class Address {
/*	private String add;
	private String name;
	
	
	public String getAdd() {
		return add;
	}
	public void setAdd(String add) {
		this.add = add;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Address [add=" + add + ", name=" + name + "]";
	}
*/
	
	private String city;
	private String village;
	
	public void setCity(String city) {
		this.city=city;
	}
	public String getCity() {
		return city;
	}
	public void getVillage(String village) {
		this.village=village;
	}
	public String getVillage() {
		return village;
	}
	@Override
	public String toString() {
		return "city:" + city + "\nvillage:" + village;
	}
		
	
}


