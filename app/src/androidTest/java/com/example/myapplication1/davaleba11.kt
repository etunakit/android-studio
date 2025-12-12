// ნაწილი I: საბაზისო ანგარიში
open class Account(val accountNumber: String, var ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("$amount ლარი დაემატა თქვენს ანგარიშს. ახალი ბალანსი: $balance")
        } else {
            println("თანხა უნდა იყოს დადებითი.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("$amount ლარი გაიტანეთ. დარჩა: $balance")
        } else {
            println("ოპერაცია ვერ განხორციელდა. გადამოწმეთ თანხა ან ბალანსი.")
        }
    }

    fun printInfo() {
        println("ანგარიშის ნომერი: $accountNumber")
        println("მფლობელი: $ownerName")
        println("ბალანსი: $balance")
    }
}

// ნაწილი II: სპეციალური ანგარიშები

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("შემნახველი ანგარიშიდან ერთ ტრანზაქციაში არ შეიძლება 500 ლარზე მეტი თანხის გამოტანა.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(accountNumber: String, ownerName: String, private val transactionFee: Double = 2.0) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
            println("გამოტანის საკომისიო: $transactionFee")
        } else {
            println("ოპერაცია ვერ განხორციელდა. ბალანსი საკმარისი არაა.")
        }
    }
}

// ნაწილი III: ტესტირება

fun main() {
    val acc1 = SavingsAccount("S101", "გიორგი გ.")
    val acc2 = VIPAccount("V202", "მარიამი ა.")

    // SavingsAccount ტესტირება
    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    println("------")

    // VIPAccount ტესტირება
    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()

    println("------")

    // პოლიმორფიზმი
    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
        println("------")
    }
}
