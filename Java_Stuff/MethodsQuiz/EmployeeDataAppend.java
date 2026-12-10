package GithubCodeRepo.Java_Stuff.MethodsQuiz;

public class EmployeeDataAppend {
    public EmployeeStruct InsertData = new EmployeeStruct();
    public void InsertEmployeeRecord(int IndexNumber, String name, String dept, float rate, float hrsWorked){
        InsertData.employeeID[IndexNumber] = (IndexNumber + 1);
        InsertData.employeeName[IndexNumber] = name;
        InsertData.employeeDept[IndexNumber] = dept;
        InsertData.employeeRate[IndexNumber] = rate;
        InsertData.employeeRndrdHours[IndexNumber] = hrsWorked;
        InsertData.employeeTotalPay[IndexNumber] = EmployeeTotalPay(rate, hrsWorked);
    }
        public float EmployeeTotalPay(float rate, float hrsWorked){
        return rate * hrsWorked;
    }
}
