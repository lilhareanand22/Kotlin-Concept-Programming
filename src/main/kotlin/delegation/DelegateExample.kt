package delegation



interface Payment {
    fun makePayment(amount: Double)
}

class UpiPayment : Payment {
    override fun makePayment(amount: Double) {
        println("Making UPI payments: $amount")
    }
}

class CardPayment : Payment {
    override fun makePayment(amount: Double) {
        println("Making Card Payments: $amount")
    }
}


class PaymentManager(
    private val payment: Payment) : Payment by payment


fun main() {
    val upiPayment = UpiPayment()
    val manager = PaymentManager(upiPayment)
    manager.makePayment(1000.0)
}