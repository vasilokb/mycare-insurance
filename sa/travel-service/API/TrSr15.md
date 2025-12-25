 # **TrSr 15 - Получение списка заявок на получение выплаты в travel-service по id пользователя**

|**Версия**|**Автор**|**Дата**|**Описание**|**Статус**|
| :-: | :-: | :-: | :-: | :-: |
|1\.0 |[Семак Дмитрий](file:///C:/display/~d.siamak)   |18\.04.2025 |Создание документа|DONE|

- [Схема назначения](#trsr15получениесписказаявокнаполучениевыплатывtravelserviceпоidпользователя-схеманазначения)
- [Алгоритм работы](#trsr15получениесписказаявокнаполучениевыплатывtravelserviceпоidпользователя-алгоритмработы)
- [Описание входных/выходных параметров](#trsr15получениесписказаявокнаполучениевыплатывtravelserviceпоidпользователя-описаниевходных/выходныхпараметров) 
  - [Входные параметры](#trsr15получениесписказаявокнаполучениевыплатывtravelserviceпоidпользователя-входныепараметры)
  - [Выходные параметры](#trsr15получениесписказаявокнаполучениевыплатывtravelserviceпоidпользователя-выходныепараметры)

**Назначения** 

Предназначен для получения списка заявок пользователя в travel-service по его ID.
## <a name="trsr15получениесписказаявокнаполучениевыплатывtravelserviceпоidпользователя-схеманазначения"></a>**Схема назначения**
![](Aspose.Words.5398b2cd-f898-47e5-b436-30271d362f0a.001.png)

|**Method**|**GET**|
| :- | :- |
|**URL to APIGateway**|**/api/v1/travel-service/claims/{individualId}**|
|**URL to Service**|http://172.17.1.36:7006|
|**URL Params**|**-**|
|**Ссылки**|-|
|**Сервис**|Travel Service|
|**Схема БД**|[ERD Travel Service](https://wiki.astondevs.ru/display/MYCR/ERD+Travel+Service)|
## <a name="trsr15получениесписказаявокнаполучениевыплатывtravelserviceпоidпользователя-алгоритмработы"></a>**Алгоритм работы**
**Основной сценарий:**

1. **User**  переходит на вкладку "Мои заявки" на **Frontend** и передает **individualId**.
1. **Frontend** отправляет GET-запрос на **API\_Gateway** . **individualId** передается в PATH параметре.
1. **API\_Gateway** производит проверку токена авторизации.  Если запрос прошел проверку, **API\_Gateway** перенаправляет его на **Travel\_Service.** 
1. **Travel\_Service** производит проверку структуры запроса и выполняет запрос к **Travel\_Database** для получения массива данных с заявками на выплаты.
1. **База данных** ищет заявки на выплаты с этим **individualId** и возвращает эту информацию в **Travel\_Service**.
1. **Travel\_Service** перенаправляет ответ с кодом **200 OK** через **API\_Gateway** на **Frontend.**
1. **Frontend** отображает соответствующую информацию для **User.**

**Исключительные сценарии:**

1. **Ошибка авторизации (401)**
- **API Gateway** → **Фронтенд**: HTTPS 401 UNAUTHORIZED
- **Фронтенд** → **Пользователь**: *"Требуется авторизация"*
**\
`       `2. **Некорректные данные запроса (400)**

- **Travel Service** → **API Gateway**: HTTPS 400 BAD REQUEST
- **API Gateway** → **Фронтенд**: HTTPS 400 BAD REQUEST
- **Фронтенд** → **Пользователь**: *"Некорректные данные"*
**\
`       `3. **Сервис недоступен (503)**

- **Travel Service** → **API Gateway**: HTTPS 503 SERVICE UNAVAILABLE
- **API Gateway** → **Фронтенд**: HTTPS 503 SERVICE UNAVAILABLE
- **Фронтенд** → **Пользователь**: *"Сервис временно недоступен"*
**\
`       `4. **Заявки не найдены (204)**

- **TravelService** → **API Gateway**: HTTPS 204 NO CONTENT
- **API Gateway** → **Фронтенд**: HTTPS 204 NO CONTENT
- **Фронтенд** → **Пользователь**: *"Нет содержимого для отображения"*
**\
`       `5. **Пользователь не найден (404)**

- **База данных** → **Travel Service**: Ответ об отсутствии пользователя
- **Travel Service** → **API Gateway**: HTTPS 404 NOT FOUND
- **API Gateway** → **Фронтенд**: HTTPS 404 NOT FOUND
- **Фронтенд** → **Пользователь**: *"Пользователь не найден"*
## <a name="trsr15получениесписказаявокнаполучениевыплатывtravelserviceпоidпользователя-описаниевходных/выходныхпараметров"></a>**Описание входных/выходных параметров** 
### <a name="trsr15получениесписказаявокнаполучениевыплатывtravelserviceпоidпользователя-входныепараметры"></a>**Входные параметры**

<table><tr><th colspan="3" valign="top"><p><b>Параметр</b></p><p></p><p></p><p></p></th><th valign="top"><p><b>Тип данных</b></p><p><b>(Формат)</b></p></th><th valign="top"><b>Обязательность</b></th><th valign="top"><b>Описание</b></th><th valign="top"><b>Маппинг данных</b></th><th valign="top"><b>Тип данных DB</b></th><th valign="top"><b>Пример</b></th><th valign="top"><p><b>Правила валидации</b></p><p></p></th></tr>
<tr><td colspan="3">individualId</td><td valign="top">string (UUID)</td><td valign="top">Да</td><td>ID пользователя (компании)</td><td><p>travel_service.travel_</p><p>insurance.individual_id</p></td><td>uuid</td><td>'10111681-d18f-4830-ac25-c1f3460d6311'</td><td>Должен быть корректным UUID</td></tr>
</table>

**Пример запроса** 



GET /api/v1/travel-service/claims/{individualId}

{    

`  `"individualId": "10111681-d18f-4830-ac25-c1f3460d6311"  

}
### <a name="trsr15получениесписказаявокнаполучениевыплатывtravelserviceпоidпользователя-выходныепараметры"></a>**Выходные параметры**
**STATUS CODE** **200 OK + BODY**

<table><tr><th colspan="4" valign="top"><b>Параметр</b></th><th valign="top"><p><b>Тип данных</b></p><p><b>(формат)</b></p></th><th valign="top"><b>Обязательность</b></th><th valign="top"><b>Описание</b></th><th valign="top"><b>Маппинг данных</b></th><th valign="top"><p><b>Тип данных</b></p><p><b>DB</b></p></th><th valign="top"><b>Пример</b></th></tr>
<tr><td colspan="4" valign="top">claimID</td><td valign="top">String</td><td valign="top">да</td><td valign="top">Уникальный идентификатор полиса</td><td valign="top">travel_service.travel_claim<i>.claim_id</i></td><td valign="top">uuid</td><td valign="top">'2b2e8fef-06f7-4dc4-948b-b26dc6ebf732'</td></tr>
<tr><td colspan="4" valign="top">claimAmount</td><td valign="top">String</td><td valign="top">да</td><td valign="top">сумма выплаты</td><td valign="top">travel_service.travel_claim<i>.</i>claim_amount</td><td valign="top">decimal(13,2)</td><td valign="top">12000</td></tr>
<tr><td colspan="4" valign="top">descriptionOfDamage</td><td valign="top">String</td><td valign="top">да</td><td valign="top">описание повреждений</td><td valign="top">travel_service.travel_claim<i>.</i>description_of_damage</td><td valign="top">text</td><td valign="top">Ушиб плеча</td></tr>
<tr><td colspan="4" valign="top">dateOfIncedent</td><td valign="top">String</td><td valign="top">да</td><td valign="top">дата инцидента</td><td valign="top">travel_service.travel_claim<i>.</i>date_of_incedent</td><td valign="top">date</td><td valign="top">12-02-2025</td></tr>
<tr><td colspan="4" valign="top">dateOfClaim</td><td valign="top">String</td><td valign="top">да</td><td valign="top">дата и время подачи заявки на страховую выплату</td><td valign="top">travel_service.travel_claim<i>.</i>date_of_claim</td><td valign="top">datetime</td><td valign="top">12-02-2025 15:38:00</td></tr>
<tr><td colspan="4" valign="top">claimStatus</td><td valign="top">String</td><td valign="top">да</td><td valign="top">статус заявки</td><td valign="top">travel_service.travel_claim<i>.claim_status</i></td><td valign="top"><p>enum</p><p>1) PENDING,</p><p>2) APPROVED,</p><p>3) CANCELLED,</p><p>4) REJECTED</p></td><td valign="top">PENDING</td></tr>
<tr><td colspan="4" valign="top">reasonForRejection</td><td valign="top">String</td><td valign="top">нет</td><td valign="top">Причина отклонения (если статус заявки = REJECTED)</td><td valign="top">travel_service.travel_claim<i>.reason_for_rejection</i></td><td valign="top">text</td><td valign="top">Не страховой случай</td></tr>
<tr><td colspan="4" valign="top">travelAgreement</td><td valign="top">Object</td><td valign="top">да</td><td valign="top"><p>Объект с данными таблицы </p><p>travel_agreement</p></td><td valign="top">travel_service.travel_agreement</td><td valign="top"></td><td valign="top"></td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">travelAgreementId</td><td valign="top">String</td><td valign="top">да</td><td valign="top">id договора страхования</td><td valign="top">travel_service.travel_agreement.travel_agreement_id</td><td valign="top">uuid</td><td valign="top">'6b2e8fef-06f7-4dc4-948b-b26dc6ebf5342'</td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">travelInsuranceId</td><td valign="top">String</td><td valign="top">да</td><td valign="top">id заявления</td><td valign="top">travel_service.travel_agreement.travel_insurance_id</td><td valign="top">uuid</td><td valign="top">6b2e8fef-06f7-4dc4-948b-b26dc6ebf5342'</td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">date</td><td valign="top">String</td><td valign="top">да</td><td valign="top">дата договора</td><td valign="top">travel_service.travel_agreement.date</td><td valign="top">date</td><td valign="top">4215456\.54</td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">isActive</td><td valign="top">boolean</td><td valign="top">да</td><td valign="top"><p>Является ли договор действующим</p><p><b>&true</b> - когда payment_status = 'PAID' и current date > start date, во всех остальных случаях <b>false</b></p></td><td valign="top">travel_service.travel_agreement.is_active</td><td valign="top">boolean</td><td valign="top">true</td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">paymentStatus</td><td valign="top">String</td><td valign="top">да</td><td valign="top">статус оплаты</td><td valign="top">travel_service.travel_agreement.payment_status</td><td valign="top"><p>enum</p><p>1) "PAID" </p><p>2) "PENDING" </p><p>3) "FAILED" </p></td><td valign="top">1) ОПЛАЧЕНО<br>2) ОЖИДАЕТ ОПЛАТЫ<br>3) НЕУДАЧНАЯ ОПЛАТА</td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">agreementNumber</td><td valign="top">String</td><td valign="top">да</td><td valign="top"><p>Номер договора страхования (присваивается системой, когда </p><p>travel_insurance.insurance_status = "APPROVED"). *См. ниже  правила генерации номера договора.</p></td><td valign="top">travel_service.travel_agreement.agreement_number</td><td valign="top">varchar(13)</td><td valign="top">YYY-5777388</td></tr>
<tr><td colspan="4" valign="top">claimDocument</td><td valign="top">Object</td><td valign="top">да</td><td valign="top">Объект с данными таблицы claim_document</td><td valign="top">travel_service.claim_document</td><td valign="top"></td><td valign="top"></td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">documentId</td><td valign="top">String </td><td valign="top">да</td><td valign="top">id документа</td><td valign="top">travel_service.claim_document.document_id</td><td valign="top">uuid</td><td valign="top">15080029-c28a-4dc6-b5fa-e65366dd2c26</td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">documentType</td><td valign="top">String</td><td valign="top">да</td><td valign="top">тип документа</td><td valign="top">travel_service.claim_document.document_type</td><td valign="top"><p>enum</p><p>1. "PHOTOGRAPH"</p><p>2. "INSPECTION_REPORT" "</p><p>3. "OTHER "</p></td><td valign="top"><p>1. Фотография</p><p>2. Акт осмотра </p><p>3. Другое</p></td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">documentName</td><td valign="top">String</td><td valign="top">да</td><td valign="top">название документа</td><td valign="top">travel_service.claim_document.document_name</td><td valign="top">varchar(255)</td><td valign="top">Выплата....</td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">documentUrl</td><td valign="top">String</td><td valign="top">да</td><td valign="top">URL документа</td><td valign="top">travel_service.claim_document.document_url</td><td valign="top">varchar(255)</td><td valign="top">/claim/{individualId}</td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">uploadDate</td><td valign="top">String</td><td valign="top">да</td><td valign="top">дата и время загрузки</td><td valign="top">travel_service.claim_document.upload_date</td><td valign="top">datetime</td><td valign="top">12\.02.2025 20:31:00</td></tr>
<tr><td colspan="4" valign="top">travelProgram</td><td valign="top">Object</td><td valign="top">да</td><td valign="top">Объект с данными таблицы travel_program</td><td valign="top">travel_service.travel_program</td><td valign="top"> </td><td valign="top"></td></tr>
<tr><td valign="top"></td><td colspan="3" valign="top">travelProgramType</td><td valign="top">String</td><td valign="top">да</td><td valign="top">Тип  программы страхования</td><td valign="top">travel_service.travel_program.travel_program_type</td><td valign="top"><p>enum</p><p>1. BASIC</p><p>2. CLASSIC</p><p>3. MAXIMUM</p></td><td valign="top"><p>1. Базовая</p><p>2. Полная</p><p>3. Максимальная </p></td></tr>
</table>

**JSON example** 



` `{

`    `"claimId": "bb006ff2-afef-4ea1-acfe-1d7a61fc3d31",

`    `"claimAmount": "13000",

`    `"descriptionOfDamage": "Ушиб плеча....",

`    `"dateOfIncedent": "12-02-2025",

`    `"dateOfClaim": "12-02-2025 15:38:00",

`    `"claimStatus": "PENDING",

`    `"reasonForRejection": "Не страховой случай",

`    `"travelAgreement": {

`      `"travelAgreementId": "2b2e8fef-06f7-4dc4-948b-b26dc6ebf732",

`      `"travelInsuranceId": "2b2e8fef-06f7-4dc4-948b-b26dc6ebf732",

`      `"date": "11-09-2024",

`      `"isActive": false,

`      `"paymentStatus": "PAID",

`      `"agreementNumber": "YYY-5787773"

`    `},

`    `"travelProgram": {

`      `"travelProgramType": "BASIC"

`    `},

`    `"claimDocument": {

`      `"documentId": "c304cc1d-17db-4bfe-a89e-707f8f4e8111",

`      `"documentType": "PHOTOGRAPH",

`      `"documentName": "Документ о заболевании",

`      `"documentUrl": "/claims/{individuald}",

`      `"uploadDate": "12-02-2025 15:38:00"

`    `}

`  `}

**STATUS CODE 401 UNAUTHORIZED**

|**Параметр** |**Тип данных** |**Обязательность** |**Описание**|
| :- | :- | :- | :- |
|message|string|Да|Сообщение об ошибке|

\
**JSON example** 



{

"message": "Требуется авторизация"

}

**STATUS CODE 400 BAD REQUEST + BODY**

|**Параметр** |**Тип данных** |**Обязательность** |**Описание**|
| :- | :- | :- | :- |
|message|string|Да|Сообщение об ошибке|

\
**JSON example** 



{

"message": "Некорректные данные"

}

**STATUS CODE 503 SERVICE UNAVAILABLE + BODY**

|**Параметр** |**Тип данных** |**Обязательность** |**Описание**|
| :- | :- | :- | :- |
|message|string|Да|Сообщение об ошибке|

**JSON example** 



{

"message": "Сервис временно недоступен."

}

**STATUS CODE 204 NO CONTENT + BODY**

|**Параметр** |**Тип данных** |**Обязательность** |**Описание**|
| :- | :- | :- | :- |
|message|string|Да|Сообщение об ошибке|

**JSON example** 



{

"message": "Нет содержимого для отображения"

}

**STATUS CODE 404 NOT FOUND + BODY**

|**Параметр** |**Тип данных** |**Обязательность** |**Описание**|
| :- | :- | :- | :- |
|message|string|Да|Сообщение об ошибке|

**JSON example** 



{

"message": "Пользователь не найден."

}


