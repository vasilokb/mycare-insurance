package ru.astondevs.mycare.util

import java.util.UUID

class ConstantUtil{
    companion object{
        val AGREEMENT_ID: UUID = UUID.fromString("a35893b1-08c6-451c-bdc3-6e3ba62b06a6")
        val RISKINSURANCE_ID: UUID = UUID.fromString("a35893b1-08c6-451c-bdc3-6e3ba62b06a6")
        val CLAIM_ID: UUID = UUID.fromString("64e17b09-f71c-49ed-851e-04a89b83338b")
        val DOCUMENT_ID: UUID = UUID.randomUUID()
        val DOCUMENT_ID_2: UUID = UUID.randomUUID()
        val INSURANCE_ID: UUID = UUID.fromString("700acc4a-e813-4c6e-9435-ae0ac60b8a97")
        val COMPANY_ID: UUID = UUID.fromString("e94b4759-29ec-4d8f-89b7-fcf39d53e598")
        val AGREEMENT_NUMBER = "RSK-1234567890"
        val CARGO_ID: UUID = UUID.fromString("e51a9b24-63a3-4c18-8950-dbd87b7c42a9")
        val CONSTRUCTION_ID: UUID = UUID.fromString("02a38b70-5768-4bff-8bab-2e810269cf67")
        val FAKE_ID_FOR_TESTS: UUID = UUID.fromString("4faa2f47-8039-4b54-8a7c-3448e887b1ab")
    }
}