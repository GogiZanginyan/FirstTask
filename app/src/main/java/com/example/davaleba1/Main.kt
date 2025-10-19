package com.example.davaleba1

open class Account(val accountNumber: String, val ownerName: String){

    private var balance: Double = 0.0
    fun getBalance() : Double {
        return balance
    }

    fun deposit(amount: Double){
        if(amount > 0){
            balance += amount
            println("$$amount deposited to account $accountNumber. New balance: $balance")
        }
    }

    open fun withdraw(amount: Double){
        if(amount > 0 && balance >= amount){
            balance -= amount
            println("$$amount withdrawn from account $accountNumber. New balance: $balance")
        }
    }

    fun printInfo(){
        println("Account Number: $accountNumber | Owner: $ownerName | Balance: $balance")
    }
}

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName)
{
    override fun withdraw(amount: Double){
        if(amount > 500){
            println("Withdrawal limit exceeded. Max allowed is 500$ per transaction.")
        }else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(accountNumber: String, ownerName: String, private val transactionFee: Double = 2.0): Account(accountNumber, ownerName){
    override fun withdraw(amount: Double){
        val totalAmount = amount + transactionFee
        if(getBalance() >= totalAmount){
            super.withdraw(totalAmount)
        }else{
            println("Withdrawal failed.")
        }
    }
}

fun main(){
    val acc1 = SavingsAccount("S199", "Cillian Murphy")
    val acc2 = VIPAccount("V222","Tom Hardy")

    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()

    println()

    val accounts: List<Account> = listOf(acc1,acc2)
    for(account in accounts){
        account.deposit(50.0)
        account.printInfo()
    }
}