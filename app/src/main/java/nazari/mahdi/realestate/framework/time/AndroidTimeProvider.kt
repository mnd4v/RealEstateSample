package nazari.mahdi.realestate.framework.time

import nazari.mahdi.realestate.domain.contract.TimeProvider
import javax.inject.Inject

class AndroidTimeProvider @Inject constructor() : TimeProvider {
    override fun nowMillis(): Long  = System.currentTimeMillis()
}