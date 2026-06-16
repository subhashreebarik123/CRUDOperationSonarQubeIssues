package restsonarqubeexample.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
    public class Employee {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;  ////  ISSUE 6 : Missing validation (@NotBlank)

        private String department;

        public Employee() {
        }

        public Employee(Long id, String name, String department) {
            this.id = id;
            this.name = name;
            this.department = department;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {  ////  ISSUE 7 : ID setter should not exist
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

    @Override
    public String toString() {
        return "Employee{" + name + "}";
    } //// ISSUE 8 : Incomplete toString (missing fields)
    }
