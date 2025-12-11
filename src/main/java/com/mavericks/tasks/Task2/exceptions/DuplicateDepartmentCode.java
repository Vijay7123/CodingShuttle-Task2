package com.mavericks.tasks.Task2.exceptions;

public class DuplicateDepartmentCode extends RuntimeException{

    public DuplicateDepartmentCode(String msg)
    {
        super(msg);
    }

}
