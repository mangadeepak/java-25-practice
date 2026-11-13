public String multilineStringV1() {
    IO.println("====== Executing multilineStringV1() ============");
    var multilineText = "This is a\nmultiline string\nwith new lines inside";
    return multilineText;    
}

public String multilineStringV2() {
    IO.println("====== Executing multilineStringV2() ============");
    var multilineText = """
        This is a
        multiline string
        with new lines inside
        """;
    return multilineText;    
}

public String multilineStringWithFormat(String message1, String message2) {
    IO.println("====== Executing multilineStringWithFormat() ============");
    var multilineText = """
        %s %s!
        This is a
        multiline string
        with new lines inside
        """.formatted(message1, message2);
    return multilineText;    
}

public String sql(int empId, String empName) {
    IO.println("====== Executing sql() ============");
    var multilineText = """
        SELECT * FROM ABC.EMPLOYEE
            WHERE emp_id = %d
                AND emp_name = '%s' WITH UR;
        """.formatted(empId, empName);
    return multilineText;    
}

public String json(int empId, String empName) {
    IO.println("====== Executing json() ============");
    var multilineText = """
        {
            "empId" : %d,
            "empName" : "%s"
        }
        """.formatted(empId, empName);
    return multilineText;    
}

void main() {
    IO.println(multilineStringV1());
    IO.println(multilineStringV2());
    IO.println(multilineStringWithFormat("Hello", "World"));
    IO.println(sql(123, "World"));
    IO.println(json(123, "Dilip"));
}