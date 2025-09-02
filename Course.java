package iuh.fit.se;

/**
 * @description:  Class description list of courses
 * @author:  Nguyen Van Sieng
 * @version: 1.0
 * @created: 29-Aug-2025 4:35:50 PM
 */


public class Course {
	    private String id;
	    private String title;
	    private int credit;
	    private String department;

	    public Course() {}

	    public Course(String id, String title, int credit, String department) {
	        setId(id);
	        setTitle(title);
	        setCredit(credit);
	        this.department = department;
	    }

	    public String getId() {
	        return id;
	    }

	    public void setId(String id) {
	        if (id == null || id.length() < 3 || !id.matches("[A-Za-z0-9]+")) {
	            throw new IllegalArgumentException("ID must have at least 3 characters and contain only letters or digits.");
	        }
	        this.id = id;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public void setTitle(String title) {
	        if (title == null || title.trim().isEmpty()) {
	            throw new IllegalArgumentException("Title must not be empty.");
	        }
	        this.title = title.trim();
	    }

	    public int getCredit() {
	        return credit;
	    }

	    public void setCredit(int credit) {
	        if (credit <= 0) {
	            throw new IllegalArgumentException("Credit must be greater than 0.");
	        }
	        this.credit = credit;
	    }

	    public String getDepartment() {
	        return department;
	    }

	    public void setDepartment(String department) {
	        this.department = department;
	    }

	    @Override
	    public String toString() {
	        return String.format("%-10s %-20s %-6d %-15s", id, title, credit, department);
	    }
}