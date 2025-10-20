package contactservice;

public class Contact {
	// Unique identifier for the contact, cannot be changed after creation
	private final String contactId;

	// Updatable fields
	private String firstName; 
	private String lastName;  
	private String phone;     
	private String address;   

	// Constructor to create a new Contact object
	public Contact(String contactId, String firstName, String lastName, String phone, String address) {
		// Validate contactId: not null, max length 10
		if (contactId == null || contactId.length() > 10) {
			throw new IllegalArgumentException("Invalid contact ID");
		}

		// Validate firstName: not null, max length 10
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid first name");
		}

		// Validate lastName: not null, max length 10
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid last name");
		}

		// Validate phone: not null, exactly 10 digits
		if (phone == null || !phone.matches("\\d{10}")) {
			throw new IllegalArgumentException("Phone must be exactly 10 digits");
		}

		// Validate address: not null, max length 30
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid address");
		}

		// Assign values to the object's fields
		this.contactId = contactId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
	}

	// ---------------- Getters ----------------
	// Allow read access to private fields

	public String getContactId() { 
		return contactId; 
	}

	public String getFirstName() { 
		return firstName; 
	}

	public String getLastName() { 
		return lastName; 
	}

	public String getPhone() { 
		return phone; 
	}

	public String getAddress() { 
		return address; 
	}

	// ---------------- Setters ----------------
	// Allow updates to certain fields with validation

	public void setFirstName(String firstName) {
		// Validate before updating
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid first name");
		}
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		// Validate before updating
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid last name");
		}
		this.lastName = lastName;
	}

	public void setPhone(String phone) {
		// Validate phone format before updating
		if (phone == null || !phone.matches("\\d{10}")) {
			throw new IllegalArgumentException("Phone must be exactly 10 digits");
		}
		this.phone = phone;
	}

	public void setAddress(String address) {
		// Validate address length before updating
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid address");
		}
		this.address = address;
	}
}
