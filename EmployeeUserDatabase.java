/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventory.management.system;


public class EmployeeUserDatabase extends Database{

    public EmployeeUserDatabase(String filename) {
        super(filename);
    }

    
    @Override
    public Record createRecordFrom(String line) {
        String[] parts=line.split(",");
        if(parts.length == 5){
        String employeeId =parts[0];
        String name =parts[1];
        String email=parts[2];
        String address=parts[3];
        String phoneNumber=parts[4];
        return new EmployeeUser(employeeId,name,email,address,phoneNumber);

                }

        return null;
    }
    
}
