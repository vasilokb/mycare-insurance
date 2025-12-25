package ru.astondevs.mycare.util.model

import ru.astondevs.mycare.model.entity.Cargo
import ru.astondevs.mycare.model.enums.CargoPeriod
import ru.astondevs.mycare.model.enums.CargoType
import ru.astondevs.mycare.model.enums.DeliveryRegion
import ru.astondevs.mycare.model.enums.TransportType
import ru.astondevs.mycare.util.ConstantUtil
import java.math.BigDecimal

class CargoUtil {
    companion object {

        fun getCargo(): Cargo = Cargo(
            ConstantUtil.CARGO_ID,
            RiskInsuranceUtil.getInsurance(),
            CargoType.STANDART,
            DeliveryRegion.RF,
            BigDecimal(1234214),
            TransportType.RAILWAY,
            CargoPeriod.ONE_TIME
        )

        fun getCargoWithoutId(): Cargo {
            val cargo = getCargo()
            cargo.cargoId = null
            return cargo
        }
    }
}