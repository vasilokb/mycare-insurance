MYCR-1903 Отправка заявления на оформление полиса по страхованию авто

### 1. Назначение 
API предназначено для оформления заявления на страхование автомобиля. 
# 2. Схема назначения
![Схема](//www.plantuml.com/plantuml/png/bLPDR-DK5DtxLpnb1Uf4TJxOT84cmmGO2SrKJc1LQUGabeW8Jd6SGdSaOJwa3bJCXjK0ymjmmdWmQPDA_8Bt_X7dt1ZNIKe9LQJQzzrxxiSvzoLt1w4RXCClUrRO3NlUWT8_c-_qqdohB_M5ZlL29pfM-aelyPgOaOxaHPcH6SCfCazmCjCH7SqF2WypCzPBoss7_K1zEl02vGwKRRNwGx_Z1gVgmw3lXxILh3QUWdvFrGuVVEI6tjVkAUrbwnWLTTlTOnUEjM7ORtZ1IRVjyR1YTTpGRRa3JquUtxz7QzLYlku9G93ALiNtLMbl3xsyD6TwgXCMgcCpLgZroZoLIWlwzNO7EiuwA5WbLGIGpP7GeAS2ypQ5-cTAPdBawpVwmfmhGHkPP-P7-4SS4SCIJ78fpydQ7DCw0V-JZjA3XJdV04SLgTSlCB3G6F_dW6VDn4BoY3tfPCCNfZ_Wj8H30inyTKV-VnLtU_DwJaVAmumvW3ps3NrVj_fAG7YK0Ir8YfuJff0J7qesBnGwY32J6S_pZB3168r90b960hPuCIC57pAxC6V4pAY2puRAQSoIISdRSqzJv33ZEoghW4DkV-wrlsZrls4lls6YY4s8peOXEZF1S2y4ZWcpkKvHovXf4IA9HZXQa5_pWddCaomfNmftqCZYbb6gWj36z58PPrcubiVBJ3a9SaqaN5B-3ZE89BLPAwkmClVfy56ZgVRTu-x-IMdVnVuL1wlLNBrq_S4mS7riwb-_ycEL9N8txRgzC5yOpJAYXLm_4lydx37xjXJ-0Bvgv-Dcyx2XghQjxhaTvNXV3Rr1gFPKgzyv5SzhsRn2_9oyYtpcPioHeHgMbe8BgsiKMvxVIJC2flB_1u6Fn5SONsNyWuUDkjCKmQrwCwCLeqmCKP2rtFMRvnv-CoMAcygoFWNRJFeuIogvgf8hlGBJooN3sqvYpfcV76s9JU0iuGUYUWw0AJbCnNrJmSbsV5eIvtUm3lCE2T5li0kPCJbGxzdskrbWHGBBATCymm2RTUTXxPCZ7uFyhEwekkCySlAaRqjazy2SObwBPaMvgHQvgNn_jjexhkAbELDOexSupgqpZlKbWoAqPxw71SjACMrEf5YKBu5C2X3aEccRaq10sbBPBgaFd7gjMR__Bytlu9lrIz-Rl-mcwOOiypyBq3aSvLAJQ-ivp73OGHBMNOo1Fph-1W00)

<details>
<summary><b>Sequence Diagram</b></summary>

```plantUML
@startuml
title: Оформление полиса по страхованию авто
actor User as 0
boundary Front as 1
control APIGateway as 2
participant AutoService as 3
database Auto_DB as 4

activate 0
0 -> 1++: Выбирает опцию "Страхование авто"
1 --> 0: Отображает форму\nдля расчёта стоимости полиса
0 -> 1: Заполняет форму
1 -> 1: Проверка валидации
1 -> 1: Производит расчёт\nстоимости полиса
1 --> 0: Отображает клиенту\nрасчёт стоимости
0 -> 1: Нажимает кнопку\n"Оформить заявку"
1 --> 0: Предоставляет форму\nс данными\nдля оформления заявки
0 -> 1: Проверяет данные, ставит checkbox\n"Я принимаю условия обработки персональных данных",\nнажимает кнопку "Отправить"
1 -> 1: Валидирует согласие checkbox
1 -> 2++: POST /api/v1/auto-service/auto-insurance     
2 -> 2: Проверка валидации
alt Валидация не пройдена
    2 --> 1: HTTPS 400 Bad Request + body
    1 --> 0: Некорректно введенные данные
end
    2 -> 3++: POST /api/v1/auto-service/auto-insurance      
    3 -> 4++: INSERT запрос\nна добавление данных\nв таблицу auto_insurance
    4 -> 4: Выполнение добавления\nновых данных
    

alt Ошибка при добавлении данных
        4 --> 3: Ошибка (код ошибки: 500)
        3 --> 2: HTTPS 500 INTERNAL\nSERVER ERROR + body
        2 --> 1: HTTPS 500 INTERNAL\nSERVER ERROR + body
        1 --> 0: Сервер не отвечает,\nмы уже работаем над этим
end
        4 --> 3--: Запрос выполнен
        3 --> 2--: HTTPS 201 CREATED + body
        2 --> 1--: HTTPS 201 CREATED + body
        1 --> 0--: Отображает уведомление\nоб успешном добавлении данных

@enduml
```
</details>

| Method | POST                                                       |
|--------|------------------------------------------------------------|
| URL to API Gateway              | /api/v1/auto-service/auto-insurance          |
| URL to Service                 | /api/v1/auto-service/auto-insurance           |
| URL Params                    | Параметры конфигурации                          |
| Сервис                        | Auto Service                                    |
| Схема БД                      | ERD Auto Service                                |

### 3. Алгоритм работы
Выбор опции:
1.1. Пользователь выбирает опцию "Страхование авто".  
1.2. Фронтенд отображает форму для расчёта стоимости полиса.  
Заполнение формы:  
2.1. Пользователь заполняет форму.  
2.2. Фронтенд проверяет валидность введённых данных.  
2.3. Фронтенд производит расчёт стоимости полиса и отображает его пользователю.  
Оформление заявки:  
3.1. Пользователь нажимает кнопку "Оформить заявку".  
3.2. Фронтенд предоставляет форму с данными для оформления заявки.  
Проверка данных и согласие:  
4.1. Пользователь проверяет данные, ставит checkbox "Я принимаю условия обработки персональных данных", и нажимает кнопку "Отправить".  
4.2. Фронтенд валидирует согласие с условиями обработки персональных данных.  
Отправка данных:  
5.1. Фронтенд отправляет POST-запрос на API Gateway /api/v1/auto-service/auto-insurance.  
5.2. API Gateway выполняет проверку валидации данных.  
Валидация на уровне API Gateway:  
6.1. Если валидация пройдена успешно:  
   6.1.1. API Gateway пересылает запрос в Auto Service.  
   6.1.2. Auto Service отправляет INSERT-запрос на добавление данных в таблицу auto_insurance в базе данных Auto_DB.  
   6.1.3. Если данные успешно добавлены в базу данных:  
      6.1.3.1. База данных возвращает подтверждение успешного добавления.  
      6.1.3.2. Auto Service возвращает ответ 201 CREATED с телом ответа.  
      6.1.3.3. API Gateway возвращает ответ 201 CREATED с телом ответа на фронтенд.  
      6.1.3.4. Фронтенд отображает пользователю уведомление: "Заявление успешно отправлено. Запись успешно создана в базе данных"  
   6.1.4. Если произошла ошибка при добавлении данных:  
      6.1.4.1. База данных возвращает ошибку с кодом 500.  
      6.1.4.2. Auto Service возвращает ответ 500 INTERNAL SERVER ERROR с телом ошибки.  
      6.1.4.3. API Gateway возвращает ответ 500 INTERNAL SERVER ERROR с телом ошибки на фронтенд.  
      6.1.4.4. Фронтенд отображает пользователю сообщение "Сервер не отвечает, мы уже работаем над этим".  
6.2. Если валидация не пройдена:  
   6.2.1. API Gateway возвращает ответ 400 Bad Request с телом ошибки на фронтенд.  
   6.2.2. Фронтенд отображает пользователю сообщение "Некорректно введенные данные".  
<b>Если валидация пройдена успешно Auto Service </b> отправляет <b>INSERT</b>-запрос на добавление данныx в <b>DB Auto-Service</b>  в таблицу auto_insurance, auto, auto_program:
<b>INSERT</b>

```sql
BEGIN TRANSACTION T;

INSERT INTO auto_insurance (individual_id, auto_program_id, creation_date, insurance_status, is_deleted, sum_insured, cost, insurance_type, auto_id, start_date, end_date, payment_frequency, payment_sum)
VALUES ({individualId}, {autoProgramId}, 'NOW ()', 'PENDING', 'false', {sumInshured}, {cost}, {insuranceType}, {autoId}, 'TO_DATE({startDate}, 'YYYY-MM-DD')', 'TO_DATE({endDate}, 'YYYY-MM-DD')', {paymentFrequency}, {paymentSum}, {autoProgramId}) 

RETURING auto_insurance_id INTO riid;            

INSERT INTO auto (auto_reg_number, registered_city, pts, vin, category, brand, model, year, modification, power)
VALUES ('autoRegNumber', 'registeredCity', 'pts', 'vin', 'category', 'brand', 'model', 'year', 'modification', 'power');

INSERT INTO auto_program (responsibility, traffic_accident, auto_theft, vandalism, fire, disaster, falling_objects, animal_collision)
VALUES ('true', 'true', 'true', 'false', 'false', 'false', 'false', 'false')

COMMIT TRANSACTION T;
```

# OPEN API SWAGGER

```json
openapi: "3.0.2"
info: 
  title: "Auto Insurance API"
  version: "2.0"
  description: 'API для оформления полиса по страхованию автомобиля.'
servers:
- url: http://172.17.1.36:7007
  description: Generated server URL
paths:
  /api/v1/auto-service/auto-insurance:
    post:
      summary: Оформить полис по страхованию автомобиля
      description: 'Данный эндпоинт позволяет пользователю сформировать и отправить заявление на автострахование'
      tags:
        - AutoInsurance
      requestBody:
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/documents'
      responses:
        '201':
          description: 'Заявление успешно отправлено. Запись успешно создана в базе данных'
          content:
            application/json:
              schema:
                type: object
                properties:
                  autoInsuranceId:
                    type: string
                    example: 2b2e8fef-06f7-4dc4-948b-b26dc6ebf732
                    description: 'Сообщение, которое отображается пользователю после успешного обновления данных'
        '400':
          description: 'Некорректный запрос'
          content:
            application/json:
              schema:
                type: object
                properties:
                  message: 
                    type: string
                    example: Некорректный запрос
                    description: Описание ошибки
        '500':
          description: 'Внутренняя ошибка сервера'
          content:
            application/json:
              schema:
                type: object
                properties: 
                  message:
                    type: string
                    example: Внутренняя ошибка сервера
                    description: Описание ошибки
        '503':
          description: 'Сервер не доступен'  
          content:
            application/json:
              schema:
                type: object
                properties:
                  message:
                    type: string
                    example: Сервис недоступен
                    description: Описание ошибки
components:
  schemas:
    documents:
      type: object
      properties:
        autoInsurance:
          $ref: '#/components/schemas/autoInsurance'
        auto:
          $ref: '#/components/schemas/auto'
        autoProgram:
          $ref: '#/components/schemas/autoProgram'
    autoInsurance:
      type: object
      required:
        - individualId
        - insuranceStatus
        - sumInsured
        - cost
        - insuranceType
        - startDate
        - endDate
        - paymentFrequency
        - paymentSum
      properties:
        individualId:
          type: string
          example: 1b2e8fef-06f7-4dc4-848b-b26dc5ebf778
          description: 'Id страхователя'
        insuranceStatus:
          type: string
          enum:
            - PENDING
            - APPROVED
            - CANCELLED
            - REJECTED
          example: PENDING
          description: 'На рассмотрении'
        sumInsured:
          type: number
          example: 500000.00
          description: 'Сумма страхового покрытия'
        cost:
          type: number
          example: 50000.00
          description: 'Стоимость полиса'
        insuranceType:
          type: string
          enum:
            - OSAGO
            - KASKO
            - GREEN
            - BLUE
          example: OSAGO
          description: 'Тип страхования'
        startDate:
          type: string
          example: 11-09-2023
          description: 'Дата начала действия полиса'
        endDate:
          type: string
          example: 11-09-2024
          description: 'Дата окончания действия полиса'
        paymentFrequency:
          type: string
          example: ONCE_IN_TWELVE_MONTHS
          description: 'Периодичность платежей по полису'
        paymentSum:
          type: number
          example: 50000.00
          description: 'Сумма платежа'
    auto:
      type: object
      required:
        - autoRegNumber
        - registered
        - registeredCity
        - pts
        - vin
        - category
        - brand
        - model
        - year
        - modification
        - power
      properties:
        autoRegNumber:
          type: string
          example: OB911H77
          description: 'Гос. номер автомобиля'
        registered:
          type: boolean
          example: true
          description: 'Cтоит на учёте'
        registeredCity:
          type: string
          example: Москва
          description: 'Город регистрации'
        pts:
          type: string
          example: 62SR011899
          description: '№ ПТС (паспорта транспортного средства)'
        vin:
          type: string
          example: 1032ER1G65WE4HG6E
          description: 'VIN номер автомобиля'
        category:
          type: string
          enum:
            - CAR
            - CARGO
            - BUS
            - TRAILER
            - MOTORBIKE
          example: Легковой автомобиль
          description: 'Тип автомобиля'
        brand:
          type: string
          example: Porsche
          description: 'Марка автомобиля'
        model:
          type: string
          example: 911
          description: 'Модель автомобиля'
        year:
          type: number
          example: 2024
          description: 'Год производства автомобиля'
        modification:
          type: string
          example: Купе
          description: 'Тип кузова автомобиля'
        power:
          type: number
          example: 480
          description: 'Мощность в л/с'
    autoProgram:
      type: object
      required:
        - responsibility
        - traficAccident
        - autoTheft
        - vandalism
        - fire
        - disaster
        - fallingObjects
        - animalCollision
      properties:
        responsibility:
          type: boolean
          example: true
          description: 'Страхование ответственности' 
        traficAccident:
          type: boolean
          example: true
          description: 'Страхование от ДТП'
        autoTheft:
          type: boolean
          example: true
          description: 'Страхование от угона'
        vandalism:
          type: boolean
          example: false
          description: 'Страхование от вандализма'
        fire:
          type: boolean
          example: false
          description: 'Страхование от возгорания'
        disaster:
          type: boolean
          example: false
          description: 'Страхование от природных катаклизмов'
        fallingObjects:
          type: boolean
          example: false
          description: 'Страхование от падения деревьев и пр.'
        animalCollision:
          type: boolean
          example: false
          description: 'Страхование от столкновения с животными'
```
# 4.1 Входные параметры
| Объект         | Параметр            | Формат (Тип данных) | Обязательность | Описание                         | Маппинг данных                | Тип данных (DB)   | Пример                      | Правила валидации |
|---------------|---------------------|--------------------|---------------|---------------------------------|------------------------------|------------------|----------------------------|------------------|
| autoInsurance | individualId        | string (uuid)      | y             | ID клиента                      | auto_insurance.individual_id | uuid             | "1b2e8fef-06f7-4dc4-848b-b26dc5ebf756" | Последовательность шестнадцатеричных цифр в нижнем регистре |
| autoInsurance | insuranceStatus     | string (enum)      | y             | Статус заявки                   | auto_insurance.insurance_status | enum             | PENDING                     | Доступен только один статус PENDING |
| autoInsurance | sumInsured          | number            | y             | Сумма страхового покрытия       | auto_insurance.sum_insured   | decimal(13,2)    | 500000.00                   | Максимум 16 символов, не отрицательное |
| autoInsurance | cost                | number            | y             | Стоимость полиса                | auto_insurance.cost         | decimal(13,2)    | 50000.00                     | Максимум 16 символов, не отрицательное |
| autoInsurance | startDate           | string (date)      | y             | Дата начала действия полиса     | auto_insurance.start_date   | date             | 11-09-2023                   | Формат dd-mm-yyyy, не ранее текущего дня |
| autoInsurance | endDate             | string (date)      | y             | Дата окончания действия полиса  | auto_insurance.end_date     | date             | 11-09-2024                   | Формат dd-mm-yyyy, не ранее завтрашнего дня |
| autoInsurance | paymentSum          | number            | y             | Сумма платежа                   | auto_insurance.payment_sum  | decimal(13,2)    | 50000.00                     | Максимум 16 символов, не отрицательное |
| auto          | autoRegNumber       | string (varchar)   | y             | Гос. номер автомобиля           | auto.auto_reg_number        | varchar(20)      | OB911H77                     | 1 буква, 3 цифры, 2 буквы (ГОСТ) |
| auto          | registered          | boolean           | y             | Поставлен на учёт               | auto.registered             | boolean          | true                         | True - на учёте, false - не на учёте |
| auto          | registeredCity      | string (varchar)   | y             | Город регистрации автомобиля    | auto.registered_city        | varchar(50)      | Москва                        | — |
| auto          | pts                 | string (varchar)   | y             | № ПТС                           | auto.pts                    | varchar(10)      | 62SR011899                   | 4 символа: 2 цифры и 2 буквы, затем 6 цифр |
| auto          | vin                 | string (varchar)   | y             | VIN номер автомобиля           | auto.vin                    | varchar(17)      | 1032ER1G65WE4HG6E            | 17 символов, запрещены I, O, Q |
| auto          | category            | string (enum)      | y             | Тип автомобиля                 | auto.category               | enum             | CAR                          | Варианты: CAR, CARGO, BUS, TRAILER, MOTORBIKE |
| auto          | brand               | string (varchar)   | y             | Марка автомобиля               | auto.brand                  | varchar(20)      | Porsche                       | 1-20 символов, латиница, тире и пробел |
| auto          | model               | string (varchar)   | y             | Модель автомобиля              | auto.model                  | varchar(50)      | 911                          | 1-50 символов, латиница, тире и пробел |
| auto          | year                | int               | y             | Год выпуска автомобиля         | auto.year                   | year             | 2024                         | Год не позже текущего |
| auto          | modification        | string (varchar)   | y             | Тип кузова автомобиля          | auto.modification           | varchar(50)      | Купе                         | 1-50 символов, латиница, кириллица, тире и пробел |
| auto          | power               | int               | y             | Мощность в л/с                  | auto.power                  | decimal(4,2)     | 480                          | — |
| autoProgram   | insuranceType       | string (enum)      | y             | Вид страхования                | auto_insurance.insurance_type | enum             | OSAGO                        | Варианты: OSAGO, CASCO, GREEN, BLUE |
| autoProgram   | insuranceProgram    | string (enum)      | y             | Программа страхования          | auto_insurance.insurance_program | enum             | basic                        | Варианты: basic, comprehensive, maximum |
| autoProgram   | paymentFrequency    | string (enum)      | y             | Периодичность платежей         | auto_insurance.payment_frequency | enum             | ONCE_IN_TWELVE_MONTHS        | Варианты: ONCE_IN_MONTH, ONCE_IN_THREE_MONTHS, ONCE_IN_SIX_MONTHS, ONCE_IN_TWELVE_MONTHS |
| autoProgram   | responsibility      | boolean           | y             | Страхование ответственности    | auto_program.responsibility | boolean          | true                         | True - при выборе пользователем BASIK |
| autoProgram   | trafficAccident     | boolean           | y             | Страхование от ДТП              | auto_program.traffic_accident | boolean          | true                         | True - при выборе пользователем BASIK |
| autoProgram   | autoTheft           | boolean           | y             | Страхование от угона           | auto_program.auto_theft      | boolean          | true                         | True - при выборе пользователем BASIK |
| autoProgram   | vandalism           | boolean           | y             | Страхование от вандализма      | auto_program.vandalism       | boolean          | false                        | True - при выборе пользователем COMPREHENSIVE/MAXIMUM |
| autoProgram   | fire                | boolean           | y             | Страхование от возгорания      | auto_program.fire            | boolean          | false                        | True - при выборе пользователем COMPREHENSIVE/MAXIMUM |
| autoProgram   | disaster            | boolean           | y             | Страхование от природных катаклизмов | auto_program.disaster  | boolean          | false                        | True - при выборе пользователем COMPREHENSIVE/MAXIMUM |

### Пример запроса 
```json
HTTP/1.1
POST /api/v1/auto-service/auto-insurance
 {
  "autoInsurance": {
    "individualId": "1b2e8fef-06f7-4dc4-848b-b26dc5ebf778",
    "insuranceStatus": "PENDING",
    "sumInsured": 500000,
    "cost": 50000,
    "insuranceType": "OSAGO",
    "startDate": "11-09-2023",
    "endDate": "11-09-2024",
    "paymentFrequency": "ONCE_IN_TWELVE_MONTHS",
    "paymentSum": 50000
  },
  "auto": {
    "autoRegNumber": "OB911H77",
    "registered": true,
    "registeredCity": "Москва",
    "pts": "62SR011899",
    "vin": "1032ER1G65WE4HG6E",
    "category": "CAR",
    "brand": "Porsche",
    "model": "911",
    "year": 2024,
    "modification": "Купе",
    "power": 480
  },
  "autoProgram": {
    "responsibility": true,
    "trficAccident": true,
    "autoTheft": true,
    "vandalism": false,
    "fire": false,
    "disaster": false,
    "fallingObjects": false,
    "animalCollision": false
  }
}
```

### 4.2 Выходные параметры
| Параметр         | Тип данных | Обязательность | Описание                                                  | Маппинг данных                                                         |
|------------------|------------|----------------|-----------------------------------------------------------|------------------------------------------------------------------------|
| autoInsuranceId  | string     | y              | уникальный идентификатор заявления на оформление полиса   | Заявление успешно отправлено. Запись успешно создана в базе данных       |

### Пример ответа
# STATUS CODE 201 CREATED+ BODY
| Параметр         | Тип данных | Обязательность | Описание                                                | Варианты значения                                                          |
|------------------|------------|----------------|---------------------------------------------------------|----------------------------------------------------------------------------|
| autoInsuranceId  | string     | y              | уникальный идентификатор заявления на оформление полиса | Заявление успешно отправлено. Запись успешно создана в базе данных         |


```json
HTTP/1.1 201 CREATED
{       
    "message" : "Заявление успешно отправлено. Запись успешно создана в базе данных" 
}
```
### STATUS CODE 400 BAD REQUEST
| Параметр | Тип данных | Обязательность | Описание                       |
|----------|------------|----------------|--------------------------------|
| message  | string     | y              | Описание для пользователей     |


```json
HTTP/1.1.   400 BAD REQUEST 
 {
  "message": "Некорректный запрос" + "тело ответа"
}
```
# Тело ответа: "неверно заполнено поле" + "поле" и/или "поле" + "не найдено/недопустимое"
### STATUS CODE 500 INTERNAL SERVER ERROR
| Параметр | Тип данных | Обязательность | Описание                         |
| -------- | ---------- | -------------- | -------------------------------- |
| message  | string     | y              | Описание для пользователей       |

```json
HTTP/1.1.   500 INTERNAL SERVER ERROR   
{
  "message": "Внутренняя ошибка сервера",
}
```

### STATUS CODE 503 INTERNAL SERVER UNAVAILABLE 
| Параметр | Тип данных | Обязательность | Описание                         |
|----------|------------|----------------|----------------------------------|
| message  | string     | y              | Описание для пользователей       |

```json
HTTP/1.1.   503 INTERNAL SERVER UNAVAILABLE 
{
  "message": "Сервер недоступен",
}
```