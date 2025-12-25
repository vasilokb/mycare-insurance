package ru.astondevs.mycare.repository

import org.springframework.data.jpa.repository.JpaRepository
import ru.astondevs.mycare.model.entity.Address
import java.util.*

interface AddressRepository : JpaRepository<Address, UUID>
