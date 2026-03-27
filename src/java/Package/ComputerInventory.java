package Package;

import java.sql.Date;

public class ComputerInventory {
    private int id;
    private String LabName;
    private String Department;
    private String HOD;
    private String PC_Number;
    private int Lab_Capacity;
    private String Serial_Number;
    private String PC_Brand;
    private String Processor_Type;
    private String Memory_Installed;
    private Date Procurement_Date;
    private String Hard_drive_typeANDsize;
    private String Purchase_Order_Number;
    private String Operating_System;
    private String Office_Installed;

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLabName() { return LabName; }
    public void setLabName(String labName) { this.LabName = labName; }

    public String getDepartment() { return Department; }
    public void setDepartment(String department) { this.Department = department; }

    public String getHOD() { return HOD; }
    public void setHOD(String HOD) { this.HOD = HOD; }

    public String getPC_Number() { return PC_Number; }
    public void setPC_Number(String PC_Number) { this.PC_Number = PC_Number; }

    public int getLab_Capacity() { return Lab_Capacity; }
    public void setLab_Capacity(int Lab_Capacity) { this.Lab_Capacity = Lab_Capacity; }

    public String getSerial_Number() { return Serial_Number; }
    public void setSerial_Number(String Serial_Number) { this.Serial_Number = Serial_Number; }

    public String getPC_Brand() { return PC_Brand; }
    public void setPC_Brand(String PC_Brand) { this.PC_Brand = PC_Brand; }

    public String getProcessor_Type() { return Processor_Type; }
    public void setProcessor_Type(String Processor_Type) { this.Processor_Type = Processor_Type; }

    public String getMemory_Installed() { return Memory_Installed; }
    public void setMemory_Installed(String Memory_Installed) { this.Memory_Installed = Memory_Installed; }

    public Date getProcurement_Date() { return Procurement_Date; }
    public void setProcurement_Date(Date Procurement_Date) { this.Procurement_Date = Procurement_Date; }

    public String getHard_drive_typeANDsize() { return Hard_drive_typeANDsize; }
    public void setHard_drive_typeANDsize(String Hard_drive_typeANDsize) { this.Hard_drive_typeANDsize = Hard_drive_typeANDsize; }

    public String getPurchase_Order_Number() { return Purchase_Order_Number; }
    public void setPurchase_Order_Number(String Purchase_Order_Number) { this.Purchase_Order_Number = Purchase_Order_Number; }

    public String getOperating_System() { return Operating_System; }
    public void setOperating_System(String Operating_System) { this.Operating_System = Operating_System; }

    public String getOffice_Installed() { return Office_Installed; }
    public void setOffice_Installed(String Office_Installed) { this.Office_Installed = Office_Installed; }
}
