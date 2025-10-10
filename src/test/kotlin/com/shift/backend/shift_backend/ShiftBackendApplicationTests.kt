package com.shift.backend.shift_backend

import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.shift.backend.shift_backend.database.PaymentType
import com.shift.backend.shift_backend.database.PeriodType
import com.shift.backend.shift_backend.database.entities.Seller
import com.shift.backend.shift_backend.rest.data.SellerDTO
import com.shift.backend.shift_backend.rest.data.TransactionDTO
import org.hamcrest.Matchers.hasSize
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.annotation.DirtiesContext
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.context.jdbc.Sql
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


@SpringBootTest
@ActiveProfiles("test") // use application-test.properties config for testing
@AutoConfigureMockMvc
@Sql(
    scripts = ["/sellers-init.sql", "/transactions-init.sql"], executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
) // database init
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD) // create and drop database after each test method
class ShiftBackendApplicationTests {
    @Autowired
    lateinit var mockMvc: MockMvc

    val mapper = jacksonObjectMapper() // to serialize seller entity

    private val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")

    @Test
    fun `test basic get for sellers and transactions`() {
        // list of sellers
        mockMvc.perform(get("/api/sellers/")).andExpectAll(
            status().isOk(), jsonPath("$", hasSize<Any>(6))
        )

        // correct find by id for sellers
        mockMvc.perform(get("/api/sellers/1")).andExpectAll(
            status().isOk(),
            jsonPath("$.name").value("Ivan Ivanov"),
            jsonPath("$.contactInfo").value("ivan.ivanov@mail.ru"),
            jsonPath("$.registrationDate").value(
                LocalDateTime.of(2023, 1, 1, 10, 0).format(dateFormatter)
            )
        )

        // incorrect find by id for sellers
        mockMvc.perform(get("/api/sellers/10")).andExpect(
            status().isNotFound
        )

        // list of sellers
        mockMvc.perform(get("/api/transactions/")).andExpectAll(
            status().isOk(), jsonPath("$", hasSize<Any>(9))
        )

        // correct find by id for transactions
        mockMvc.perform(get("/api/transactions/1")).andExpectAll(
            status().isOk(),
            jsonPath("$.amount").value(1000),
            jsonPath("$.paymentType").value(PaymentType.CASH.toString()),
            jsonPath("$.transactionDate").value(
                LocalDateTime.of(2023, 2, 1, 12, 0).format(dateFormatter)
            )
        )

        // incorrect find by id for transactions
        mockMvc.perform(get("/api/transactions/10")).andExpect(
            status().isNotFound
        )
    }

    @Test
    fun `test update seller by id`() {
        mapper.registerModule(JavaTimeModule()) // dateTime serialization not supported by default
        val newSeller = SellerDTO(
            name = "Sergey Ivanov",
            contactInfo = "sergey.ivanov@mail.ru",
            registrationDate = LocalDateTime.of(2025, 5, 7, 16, 0)
        )
        val newSellerSerialized = mapper.writeValueAsString(newSeller)

        // correct seller update
        mockMvc.perform(
            put("/api/sellers/1").contentType(MediaType.APPLICATION_JSON).content(newSellerSerialized)
        ).andExpectAll(
            status().isOk(),
            jsonPath("$.name").value(newSeller.name),
            jsonPath("$.contactInfo").value(newSeller.contactInfo),
            jsonPath("$.registrationDate").value(newSeller.registrationDate!!.format(dateFormatter))
        )

        // incorrect seller update by wrong id
        mockMvc.perform(
            put("/api/sellers/10").contentType(MediaType.APPLICATION_JSON).content(newSellerSerialized)
        ).andExpect(status().isNotFound)

        mockMvc.perform(
            put("/api/sellers/1").contentType(MediaType.APPLICATION_JSON).content("{\"something\": \"something\"}")
        ).andExpect(status().isBadRequest)
    }

    @Test
    fun `test delete seller by id`() {
        // correct seller deletion
        mockMvc.perform(
            delete("/api/sellers/1")
        ).andExpectAll(
            status().isOk,
            jsonPath("$.name").value("Ivan Ivanov"),
            jsonPath("$.contactInfo").value("ivan.ivanov@mail.ru"),
            jsonPath("$.registrationDate").value(
                LocalDateTime.of(2023, 1, 1, 10, 0).format(dateFormatter)
            )
        )

        // check that such seller don't exist
        mockMvc.perform(
            get("/api/sellers/1")
        ).andExpect(status().isNotFound)

        // also check that transactions of this seller are also deleted
        mockMvc.perform(
            get("/api/transactions/1")
        ).andExpect(status().isNotFound)

        // incorrect deletion
        mockMvc.perform(
            delete("/api/sellers/10")
        ).andExpect(status().isNoContent)
    }

    @Test
    fun `test basic create for seller and transaction`() {
        mapper.registerModule(JavaTimeModule()) // dateTime serialization not supported by default
        val newSeller = SellerDTO(
            name = "Rostislav Novikov",
            contactInfo = "rostik.228@mail.ru",
            registrationDate = LocalDateTime.of(2024, 3, 4, 4, 0)
        )
        val newSellerSerialized = mapper.writeValueAsString(newSeller)

        // correct seller creation
        mockMvc.perform(
            post("/api/sellers/").contentType(MediaType.APPLICATION_JSON).content(newSellerSerialized)
        ).andExpect(status().isCreated)

        // incorrect seller creation
        mockMvc.perform(
            post("/api/sellers/").contentType(MediaType.APPLICATION_JSON).content("{\"something\": \"something\"}")
        ).andExpect(status().isBadRequest)


        // correct transaction creation with binding to existed seller
        mockMvc.perform(
            post("/api/transactions/").contentType(MediaType.APPLICATION_JSON).content(
                mapper.writeValueAsString(
                    TransactionDTO(
                        seller = SellerDTO(id = 7),
                        amount = 1423.2342,
                        paymentType = PaymentType.CARD,
                        transactionDate = LocalDateTime.of(2024, 7, 23, 19, 0)
                    )
                )
            )
        ).andExpect(status().isCreated)

        // correct transaction creation with creation of seller
        mockMvc.perform(
            post("/api/transactions/").contentType(MediaType.APPLICATION_JSON).content(
                mapper.writeValueAsString(
                    TransactionDTO(
                        seller = SellerDTO(
                            name = "Nikita Petrov",
                            contactInfo = "nikita.petrov@gmail.com",
                            registrationDate = LocalDateTime.of(2015, 10, 1, 5, 8)
                        ),
                        amount = 1423.2342,
                        paymentType = PaymentType.CARD,
                        transactionDate = LocalDateTime.of(2024, 7, 23, 19, 0)
                    )
                )
            )
        ).andExpect(status().isCreated)
        // and check that this person is also created
        mockMvc.perform(
            get("/api/sellers/8")
        ).andExpectAll(
            status().isOk,
            jsonPath("$.name").value("Nikita Petrov")
        )

        // incorrect transaction creation
        mockMvc.perform(
            post("/api/transactions/").contentType(MediaType.APPLICATION_JSON).content("{\"something\": \"something\"}")
        ).andExpect(status().isBadRequest)
    }

    @Test
    fun `test find all transactions of seller`() {
        // correct getting of seller transactions
        mockMvc.perform(
            get("/api/transactions/seller/1")
        ).andExpectAll(
            status().isOk,
            jsonPath("$", hasSize<Any>(2)),
            jsonPath("$[0].amount").value(1000.0),
            jsonPath("$[1].amount").value(500.0)
        )

        // incorrect getting of seller transactions
        mockMvc.perform(
            get("/api/transactions/seller/10")
        ).andExpect(status().isNotFound)

        // incorrect getting of seller transactions
        mockMvc.perform(
            get("/api/transactions/seller/11")
        ).andExpectAll(status().isNotFound)
    }

    @Test
    fun `test top seller for period`() {
        // top seller by year
        mockMvc.perform(
            get("/api/sellers/top").param("period", PeriodType.YEAR.toString())
        ).andExpectAll(
            status().isOk,
            jsonPath("$.name").value("Sergey Sergeev"),
            jsonPath("$.contactInfo").value("sergey.sergeev@mail.ru"),
            jsonPath("$.registrationDate").value(
                LocalDateTime.of(2023, 1, 3, 9, 30).format(dateFormatter)
            )
        )

        // top seller by month
        mockMvc.perform(
            get("/api/sellers/top").param("period", PeriodType.MONTH.toString())
        ).andExpectAll(
            status().isOk,
            jsonPath("$.name").value("Elena Volkova"),
            jsonPath("$.contactInfo").value("elena.volkova@mail.ru"),
            jsonPath("$.registrationDate").value(
                LocalDateTime.of(2023, 1, 5, 12, 45).format(dateFormatter)
            )
        )

        // top seller by quarter
        mockMvc.perform(
            get("/api/sellers/top").param("period", PeriodType.QUARTER.toString())
        ).andExpectAll(
            status().isOk,
            jsonPath("$.name").value("Anna Smirnova"),
            jsonPath("$.contactInfo").value("anna.smirnova@mail.ru"),
            jsonPath("$.registrationDate").value(
                LocalDateTime.of(2023, 1, 4, 14, 15).format(dateFormatter)
            )
        )

        // correct top seller for custom period
        val from = LocalDateTime.of(2025, 1, 1, 12, 45).format(dateFormatter)
        val to = LocalDateTime.of(2026, 1, 1, 12, 45).format(dateFormatter)
        mockMvc.perform(
            get("/api/sellers/top/custom").param("from", from).param("to", to)
        ).andExpectAll(
            status().isOk,
            jsonPath("$.name").value("Sergey Sergeev"),
            jsonPath("$.contactInfo").value("sergey.sergeev@mail.ru"),
            jsonPath("$.registrationDate").value(
                LocalDateTime.of(2023, 1, 3, 9, 30).format(dateFormatter)
            )
        )

        // incorrect top seller for custom period
        mockMvc.perform(
            get("/api/sellers/top/custom").param("from", to).param("to", from)
        ).andExpect(status().isBadRequest)

        // top seller by day (period value by default so no need to set param)
        mockMvc.perform(
            get("/api/sellers/top")
        ).andExpect(status().isNoContent)

        // incorrect period value
        mockMvc.perform(
            get("/api/sellers/top").param("period", "some wrong words")
        ).andExpect(status().isBadRequest)
    }

    @Test
    fun `test sellers with transactions sum less than for period`() {
        // correct transactions summary by month
        mockMvc.perform(
            get("/api/sellers/transactions-summary").param("maxSum", 2000.toString())
                .param("period", PeriodType.MONTH.toString())
        ).andExpectAll(
            status().isOk,
            jsonPath("$", hasSize<Any>(2)),
            jsonPath("$[0].name").value("Sergey Sergeev"),
            jsonPath("$[1].name").value("Elena Volkova")
        )

        // correct transactions summary by month for custom period
        val from = LocalDateTime.of(2025, 9, 7, 12, 45).format(dateFormatter)
        val to = LocalDateTime.of(2026, 1, 1, 12, 45).format(dateFormatter)
        mockMvc.perform(
            get("/api/sellers/transactions-summary/custom").param("maxSum", 501.toString()).param("from", from)
                .param("to", to)
        ).andExpectAll(
            status().isOk,
            jsonPath("$", hasSize<Any>(2)),
            jsonPath("$[0].name").value("Sergey Sergeev"),
            jsonPath("$[1].name").value("Dmitry Sokolov")
        )

        // incorrect transactions summary by month for custom period
        mockMvc.perform(
            get("/api/sellers/transactions-summary/custom").param("maxSum", 501.toString()).param("from", to)
                .param("to", from)
        ).andExpectAll(
            status().isBadRequest
        )

    }
}
