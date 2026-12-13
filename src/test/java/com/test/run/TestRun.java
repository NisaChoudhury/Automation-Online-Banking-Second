package com.test.run;

import java.io.IOException;

import com.application.modules.Account;
import com.application.modules.Login;

public class TestRun {
	public static void main (String[] args) throws IOException {
		Account ac = new Account();
		ac.getAccount(); //login + go inside account
		//ac.accountTable();
		//ac.getAccountDetailsStatements();
		ac.getAccountMonthlyStatements();
	}
}
