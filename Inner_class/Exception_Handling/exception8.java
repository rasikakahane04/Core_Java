interface Bank
{
	void deposit (double amount)throws InvalidAmountException;
	double withdraw(double amount)throws InvalidAmountException , InsufficientFundException;

	void checkbalance();
}


class SBIBank implements Bank
{
	private double balance;

	SBIBank(double balance)
	{
		this.balance=balance;
	}

	public void deposit(double amount)throws InvalidAmountException
	{
		if(amount<0)
		{
			throw new InvalidAmountException("Amount should be positive value");	
		}
	
		this.balance=this.balance+amount;
	}


	public double withdraw (double amount) throws InvalidAmountException , InsufficientFundException
	{
		if(amount<0)
		{
			throw new InvalidAmountException("Amount should be positive value");
		}

		if(this.balance<amount)
		{
			throw new InsufficientFundException("Balance should greater than amount");
		}

		this.balance=this.balance - amount;

		return balance;
	}

	public void checkbalance()
	{
		System.out.println("Account balance is :"+ this.balance);
	}

}


class InvalidAmountException extends Exception
{
	InvalidAmountException(String s)
	{
		super(s);
	}
	
	InvalidAmountException()
	{
	
	}
}

class InsufficientFundException extends Exception
{
	InsufficientFundException(String s)
	{
		super(s);
	}
	
	InsufficientFundException()
	{
	
	}
}

class Customer
{
	public static void main(String args[])
	{
		SBIBank sbnk=new SBIBank(5000);

		try
		{
			sbnk.deposit(-3000);
		}

		catch(InvalidAmountException iae)
		{
			iae.printStackTrace();
		}

		sbnk.checkbalance();
	}
}