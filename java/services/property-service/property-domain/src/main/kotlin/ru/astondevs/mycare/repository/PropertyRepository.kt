package ru.astondevs.mycare.repository

import org.springframework.data.jpa.repository.JpaRepository
import ru.astondevs.mycare.model.entity.Property
import java.util.*

interface PropertyRepository : JpaRepository<Property, UUID>
