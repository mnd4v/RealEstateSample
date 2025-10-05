package nazari.mahdi.realestate.domain.contract

interface TimeProvider {
    fun nowMillis():Long
}