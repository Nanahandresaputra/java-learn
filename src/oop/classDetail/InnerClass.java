package oop.classDetail;

class Company {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    class Employee {

        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        // ====== mengakses outer class nya
        // :: untuk mengakses outer class harus di awali dengan nama class outer nya diikuti this (begitu juga dengan super keyword)

        public void getEmployeeInfo (){
            String companyInfo = Company.this.name;
            String employeeInfo = "Name " + this.name + " Employee of Company " + companyInfo;

            System.out.println(employeeInfo);
        }

    }
}
