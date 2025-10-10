---
title: OpenAPI definition v0
language_tabs:
  - shell: Shell
  - http: HTTP
  - javascript: JavaScript
  - ruby: Ruby
  - python: Python
  - php: PHP
  - java: Java
  - go: Go
toc_footers: []
includes: []
search: true
highlight_theme: darkula
headingLevel: 2

---

<!-- Generator: Widdershins v4.0.1 -->

<h1 id="openapi-definition">OpenAPI definition v0</h1>

> Scroll down for code samples, example requests and responses. Select a language for code samples from the tabs above or the mobile navigation menu.

Base URLs:

* <a href="http://localhost:8080">http://localhost:8080</a>

<h1 id="openapi-definition-seller">seller</h1>

## getById

<a id="opIdgetById"></a>

`GET /api/sellers/{id}`

*Seller by id*

Get seller by specified id

<h3 id="getbyid-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|none|

> Example responses

> 200 Response

<h3 id="getbyid-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|[SellerDTO](#schemasellerdto)|

<aside class="success">
This operation does not require authentication
</aside>

## update

<a id="opIdupdate"></a>

`PUT /api/sellers/{id}`

*Update seller*

> Body parameter

```json
{
  "id": 0,
  "name": "string",
  "contactInfo": "user@example.com",
  "registrationDate": "2019-08-24T14:15:22Z"
}
```

<h3 id="update-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|none|
|body|body|[SellerDTO](#schemasellerdto)|true|none|

> Example responses

> 200 Response

<h3 id="update-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|[SellerDTO](#schemasellerdto)|

<aside class="success">
This operation does not require authentication
</aside>

## delete

<a id="opIddelete"></a>

`DELETE /api/sellers/{id}`

*Delete seller*

Delete seller. By deletion of the seller all transactions related to him will also be deleted

<h3 id="delete-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|none|

> Example responses

> 200 Response

<h3 id="delete-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|[SellerDTO](#schemasellerdto)|

<aside class="success">
This operation does not require authentication
</aside>

## getAll

<a id="opIdgetAll"></a>

`GET /api/sellers/`

*List of sellers*

Get list of all sellers

> Example responses

> 200 Response

<h3 id="getall-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="getall-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[SellerDTO](#schemasellerdto)]|false|none|none|
|» id|integer(int64)|false|none|none|
|» name|string|true|none|none|
|» contactInfo|string(email)|true|none|none|
|» registrationDate|string(date-time)|true|none|none|

<aside class="success">
This operation does not require authentication
</aside>

## create_1

<a id="opIdcreate_1"></a>

`POST /api/sellers/`

*Create seller*

> Body parameter

```json
{
  "id": 0,
  "name": "string",
  "contactInfo": "user@example.com",
  "registrationDate": "2019-08-24T14:15:22Z"
}
```

<h3 id="create_1-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|body|body|[SellerDTO](#schemasellerdto)|true|none|

> Example responses

> 200 Response

<h3 id="create_1-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="create_1-responseschema">Response Schema</h3>

<aside class="success">
This operation does not require authentication
</aside>

## findBestTransactionPeriodsForSellerById

<a id="opIdfindBestTransactionPeriodsForSellerById"></a>

`GET /api/sellers/{id}/best-transaction-period`

*Get the best transaction Periods for Seller*

Get the best periods for Seller specified by id where his number of transactions reaches the highest amount. Works with only PeriodType enum values

<h3 id="findbesttransactionperiodsforsellerbyid-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|none|
|period|query|string|false|none|

#### Enumerated Values

|Parameter|Value|
|---|---|
|period|DAY|
|period|MONTH|
|period|QUARTER|
|period|YEAR|

> Example responses

> 200 Response

<h3 id="findbesttransactionperiodsforsellerbyid-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="findbesttransactionperiodsforsellerbyid-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[PairLocalDateTimeLocalDateTime](#schemapairlocaldatetimelocaldatetime)]|false|none|none|
|» first|string(date-time)|true|none|none|
|» second|string(date-time)|true|none|none|

<aside class="success">
This operation does not require authentication
</aside>

## findSellersByTransactionSumLessThanForPeriod

<a id="opIdfindSellersByTransactionSumLessThanForPeriod"></a>

`GET /api/sellers/transactions-summary`

*Transaction summary of sellers for specified period*

Get the list of sellers with overall transaction amount within specified period not much than maxSize

<h3 id="findsellersbytransactionsumlessthanforperiod-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|period|query|string|false|none|
|maxSum|query|integer(int64)|true|none|

#### Enumerated Values

|Parameter|Value|
|---|---|
|period|DAY|
|period|MONTH|
|period|QUARTER|
|period|YEAR|

> Example responses

> 200 Response

<h3 id="findsellersbytransactionsumlessthanforperiod-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="findsellersbytransactionsumlessthanforperiod-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[SellerDTO](#schemasellerdto)]|false|none|none|
|» id|integer(int64)|false|none|none|
|» name|string|true|none|none|
|» contactInfo|string(email)|true|none|none|
|» registrationDate|string(date-time)|true|none|none|

<aside class="success">
This operation does not require authentication
</aside>

## findSellersByTransactionSumLessThanForCustomPeriod

<a id="opIdfindSellersByTransactionSumLessThanForCustomPeriod"></a>

`GET /api/sellers/transactions-summary/custom`

*Transaction summary of sellers for custom period*

Get the list of sellers with overall transaction amount within custom period not much than maxSize

<h3 id="findsellersbytransactionsumlessthanforcustomperiod-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|from|query|string(date-time)|true|none|
|to|query|string(date-time)|true|none|
|maxSum|query|integer(int64)|true|none|

> Example responses

> 200 Response

<h3 id="findsellersbytransactionsumlessthanforcustomperiod-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="findsellersbytransactionsumlessthanforcustomperiod-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[SellerDTO](#schemasellerdto)]|false|none|none|
|» id|integer(int64)|false|none|none|
|» name|string|true|none|none|
|» contactInfo|string(email)|true|none|none|
|» registrationDate|string(date-time)|true|none|none|

<aside class="success">
This operation does not require authentication
</aside>

## findTopSellerForPeriod

<a id="opIdfindTopSellerForPeriod"></a>

`GET /api/sellers/top`

*Top seller for specified period*

Get the seller with the highest amount of transactions within specified time period

<h3 id="findtopsellerforperiod-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|period|query|string|false|none|

#### Enumerated Values

|Parameter|Value|
|---|---|
|period|DAY|
|period|MONTH|
|period|QUARTER|
|period|YEAR|

> Example responses

> 200 Response

<h3 id="findtopsellerforperiod-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|[SellerDTO](#schemasellerdto)|

<aside class="success">
This operation does not require authentication
</aside>

## findTopSellerForCustomPeriod

<a id="opIdfindTopSellerForCustomPeriod"></a>

`GET /api/sellers/top/custom`

*Top seller for custom period*

Get the seller with the highest amount of transactions within custom time period

<h3 id="findtopsellerforcustomperiod-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|from|query|string(date-time)|true|none|
|to|query|string(date-time)|true|none|

> Example responses

> 200 Response

<h3 id="findtopsellerforcustomperiod-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|[SellerDTO](#schemasellerdto)|

<aside class="success">
This operation does not require authentication
</aside>

<h1 id="openapi-definition-transaction">transaction</h1>

## findAll

<a id="opIdfindAll"></a>

`GET /api/transactions/`

*List of transactions*

Get list of all transactions

> Example responses

> 200 Response

<h3 id="findall-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="findall-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[TransactionDTO](#schematransactiondto)]|false|none|none|
|» id|integer(int64)|false|none|none|
|» seller|[SellerDTO](#schemasellerdto)|false|none|none|
|»» id|integer(int64)|false|none|none|
|»» name|string|true|none|none|
|»» contactInfo|string(email)|true|none|none|
|»» registrationDate|string(date-time)|true|none|none|
|» amount|number(double)|true|none|none|
|» paymentType|string|true|none|none|
|» transactionDate|string(date-time)|true|none|none|

#### Enumerated Values

|Property|Value|
|---|---|
|paymentType|CASH|
|paymentType|CARD|
|paymentType|TRANSFER|

<aside class="success">
This operation does not require authentication
</aside>

## create

<a id="opIdcreate"></a>

`POST /api/transactions/`

*Create transaction *

Creates transaction. To refer to existed seller, seller.id must be specified and other SellerDTO fields will be ignored, otherwise specify all SellerDTO fields without seller.id to create new seller

> Body parameter

```json
{
  "id": 0,
  "seller": {
    "id": 0,
    "name": "string",
    "contactInfo": "user@example.com",
    "registrationDate": "2019-08-24T14:15:22Z"
  },
  "amount": 0.1,
  "paymentType": "CASH",
  "transactionDate": "2019-08-24T14:15:22Z"
}
```

<h3 id="create-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|body|body|[TransactionDTO](#schematransactiondto)|true|none|

> Example responses

> 200 Response

<h3 id="create-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="create-responseschema">Response Schema</h3>

<aside class="success">
This operation does not require authentication
</aside>

## findById

<a id="opIdfindById"></a>

`GET /api/transactions/{id}`

*Transaction by id*

Get transaction by specified id

<h3 id="findbyid-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|none|

> Example responses

> 200 Response

<h3 id="findbyid-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|[TransactionDTO](#schematransactiondto)|

<aside class="success">
This operation does not require authentication
</aside>

## findBySellerId

<a id="opIdfindBySellerId"></a>

`GET /api/transactions/seller/{id}`

*Seller transactions*

Get transactions of seller by specified seller id

<h3 id="findbysellerid-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|none|

> Example responses

> 200 Response

<h3 id="findbysellerid-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="findbysellerid-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[TransactionDTO](#schematransactiondto)]|false|none|none|
|» id|integer(int64)|false|none|none|
|» seller|[SellerDTO](#schemasellerdto)|false|none|none|
|»» id|integer(int64)|false|none|none|
|»» name|string|true|none|none|
|»» contactInfo|string(email)|true|none|none|
|»» registrationDate|string(date-time)|true|none|none|
|» amount|number(double)|true|none|none|
|» paymentType|string|true|none|none|
|» transactionDate|string(date-time)|true|none|none|

#### Enumerated Values

|Property|Value|
|---|---|
|paymentType|CASH|
|paymentType|CARD|
|paymentType|TRANSFER|

<aside class="success">
This operation does not require authentication
</aside>

<h1 id="openapi-definition-revision-transaction">revision-transaction</h1>

## getTransactionRevisions

<a id="opIdgetTransactionRevisions"></a>

`GET /api/revision/transactions`

*Get revision data for all transactions*

Get Transaction data, Revision information and Revision Type for all transactions

> Example responses

> 200 Response

<h3 id="gettransactionrevisions-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="gettransactionrevisions-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[TripleTransactionMyRevisionEntityRevisionType](#schematripletransactionmyrevisionentityrevisiontype)]|false|none|none|
|» first|[Transaction](#schematransaction)|true|none|none|
|»» id|integer(int64)|false|none|none|
|»» seller|[Seller](#schemaseller)|false|none|none|
|»»» id|integer(int64)|false|none|none|
|»»» name|string|true|none|none|
|»»» contactInfo|string|true|none|none|
|»»» registrationDate|string(date-time)|false|none|none|
|»»» transactions|[[Transaction](#schematransaction)]|false|none|none|
|»» amount|number(double)|true|none|none|
|»» paymentType|string|false|none|none|
|»» transactionDate|string(date-time)|false|none|none|
|» second|[MyRevisionEntity](#schemamyrevisionentity)|true|none|none|
|»» id|integer(int64)|true|none|none|
|»» timestamp|integer(int64)|true|none|none|
|»» username|string|false|none|none|
|» third|string|true|none|none|

#### Enumerated Values

|Property|Value|
|---|---|
|paymentType|CASH|
|paymentType|CARD|
|paymentType|TRANSFER|
|third|ADD|
|third|MOD|
|third|DEL|

<aside class="success">
This operation does not require authentication
</aside>

## getTransactionRevisionsById

<a id="opIdgetTransactionRevisionsById"></a>

`GET /api/revision/transactions/{id}`

*Get revision data for Transaction by id*

Get Transaction data, Revision information and Revision Type for the transaction specified by id

<h3 id="gettransactionrevisionsbyid-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|none|

> Example responses

> 200 Response

<h3 id="gettransactionrevisionsbyid-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="gettransactionrevisionsbyid-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[TripleTransactionMyRevisionEntityRevisionType](#schematripletransactionmyrevisionentityrevisiontype)]|false|none|none|
|» first|[Transaction](#schematransaction)|true|none|none|
|»» id|integer(int64)|false|none|none|
|»» seller|[Seller](#schemaseller)|false|none|none|
|»»» id|integer(int64)|false|none|none|
|»»» name|string|true|none|none|
|»»» contactInfo|string|true|none|none|
|»»» registrationDate|string(date-time)|false|none|none|
|»»» transactions|[[Transaction](#schematransaction)]|false|none|none|
|»» amount|number(double)|true|none|none|
|»» paymentType|string|false|none|none|
|»» transactionDate|string(date-time)|false|none|none|
|» second|[MyRevisionEntity](#schemamyrevisionentity)|true|none|none|
|»» id|integer(int64)|true|none|none|
|»» timestamp|integer(int64)|true|none|none|
|»» username|string|false|none|none|
|» third|string|true|none|none|

#### Enumerated Values

|Property|Value|
|---|---|
|paymentType|CASH|
|paymentType|CARD|
|paymentType|TRANSFER|
|third|ADD|
|third|MOD|
|third|DEL|

<aside class="success">
This operation does not require authentication
</aside>

<h1 id="openapi-definition-revision-seller">revision-seller</h1>

## getTransactionByIdAndRevision

<a id="opIdgetTransactionByIdAndRevision"></a>

`GET /api/revision/transactions/{transactionId}/{revisionId}`

*Get Seller data by seller id and revision id*

Get Seller data specified by sellerId by at the moment of revision specified by revisionId

<h3 id="gettransactionbyidandrevision-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|transactionId|path|integer(int64)|true|none|
|revisionId|path|integer(int64)|true|none|

> Example responses

> 200 Response

<h3 id="gettransactionbyidandrevision-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|[Transaction](#schematransaction)|

<aside class="success">
This operation does not require authentication
</aside>

## getSellerRevisions

<a id="opIdgetSellerRevisions"></a>

`GET /api/revision/sellers`

*Get revision data for all sellers*

Get Seller data, Revision information and Revision Type for all sellers

> Example responses

> 200 Response

<h3 id="getsellerrevisions-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="getsellerrevisions-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[TripleSellerMyRevisionEntityRevisionType](#schematriplesellermyrevisionentityrevisiontype)]|false|none|none|
|» first|[Seller](#schemaseller)|true|none|none|
|»» id|integer(int64)|false|none|none|
|»» name|string|true|none|none|
|»» contactInfo|string|true|none|none|
|»» registrationDate|string(date-time)|false|none|none|
|»» transactions|[[Transaction](#schematransaction)]|false|none|none|
|»»» id|integer(int64)|false|none|none|
|»»» seller|[Seller](#schemaseller)|false|none|none|
|»»» amount|number(double)|true|none|none|
|»»» paymentType|string|false|none|none|
|»»» transactionDate|string(date-time)|false|none|none|
|» second|[MyRevisionEntity](#schemamyrevisionentity)|true|none|none|
|»» id|integer(int64)|true|none|none|
|»» timestamp|integer(int64)|true|none|none|
|»» username|string|false|none|none|
|» third|string|true|none|none|

#### Enumerated Values

|Property|Value|
|---|---|
|paymentType|CASH|
|paymentType|CARD|
|paymentType|TRANSFER|
|third|ADD|
|third|MOD|
|third|DEL|

<aside class="success">
This operation does not require authentication
</aside>

## getSellerByIdAndRevision

<a id="opIdgetSellerByIdAndRevision"></a>

`GET /api/revision/sellers/{sellerId}/{revisionId}`

*Get Seller data by seller id and revision id*

Get Seller data specified by sellerId by at the moment of revision specified by revisionId

<h3 id="getsellerbyidandrevision-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|sellerId|path|integer(int64)|true|none|
|revisionId|path|integer(int64)|true|none|

> Example responses

> 200 Response

<h3 id="getsellerbyidandrevision-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|[Seller](#schemaseller)|

<aside class="success">
This operation does not require authentication
</aside>

## getSellerRevisionsById

<a id="opIdgetSellerRevisionsById"></a>

`GET /api/revision/sellers/{id}`

*Get revision data for Seller by id*

Get Seller data, Revision information and Revision Type for the seller specified by id

<h3 id="getsellerrevisionsbyid-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|none|

> Example responses

> 200 Response

<h3 id="getsellerrevisionsbyid-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|OK|Inline|

<h3 id="getsellerrevisionsbyid-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[TripleSellerMyRevisionEntityRevisionType](#schematriplesellermyrevisionentityrevisiontype)]|false|none|none|
|» first|[Seller](#schemaseller)|true|none|none|
|»» id|integer(int64)|false|none|none|
|»» name|string|true|none|none|
|»» contactInfo|string|true|none|none|
|»» registrationDate|string(date-time)|false|none|none|
|»» transactions|[[Transaction](#schematransaction)]|false|none|none|
|»»» id|integer(int64)|false|none|none|
|»»» seller|[Seller](#schemaseller)|false|none|none|
|»»» amount|number(double)|true|none|none|
|»»» paymentType|string|false|none|none|
|»»» transactionDate|string(date-time)|false|none|none|
|» second|[MyRevisionEntity](#schemamyrevisionentity)|true|none|none|
|»» id|integer(int64)|true|none|none|
|»» timestamp|integer(int64)|true|none|none|
|»» username|string|false|none|none|
|» third|string|true|none|none|

#### Enumerated Values

|Property|Value|
|---|---|
|paymentType|CASH|
|paymentType|CARD|
|paymentType|TRANSFER|
|third|ADD|
|third|MOD|
|third|DEL|

<aside class="success">
This operation does not require authentication
</aside>

# Schemas

<h2 id="tocS_SellerDTO">SellerDTO</h2>
<!-- backwards compatibility -->
<a id="schemasellerdto"></a>
<a id="schema_SellerDTO"></a>
<a id="tocSsellerdto"></a>
<a id="tocssellerdto"></a>

```json
{
  "id": 0,
  "name": "string",
  "contactInfo": "user@example.com",
  "registrationDate": "2019-08-24T14:15:22Z"
}

```

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|id|integer(int64)|false|none|none|
|name|string|true|none|none|
|contactInfo|string(email)|true|none|none|
|registrationDate|string(date-time)|true|none|none|

<h2 id="tocS_TransactionDTO">TransactionDTO</h2>
<!-- backwards compatibility -->
<a id="schematransactiondto"></a>
<a id="schema_TransactionDTO"></a>
<a id="tocStransactiondto"></a>
<a id="tocstransactiondto"></a>

```json
{
  "id": 0,
  "seller": {
    "id": 0,
    "name": "string",
    "contactInfo": "user@example.com",
    "registrationDate": "2019-08-24T14:15:22Z"
  },
  "amount": 0.1,
  "paymentType": "CASH",
  "transactionDate": "2019-08-24T14:15:22Z"
}

```

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|id|integer(int64)|false|none|none|
|seller|[SellerDTO](#schemasellerdto)|false|none|none|
|amount|number(double)|true|none|none|
|paymentType|string|true|none|none|
|transactionDate|string(date-time)|true|none|none|

#### Enumerated Values

|Property|Value|
|---|---|
|paymentType|CASH|
|paymentType|CARD|
|paymentType|TRANSFER|

<h2 id="tocS_PairLocalDateTimeLocalDateTime">PairLocalDateTimeLocalDateTime</h2>
<!-- backwards compatibility -->
<a id="schemapairlocaldatetimelocaldatetime"></a>
<a id="schema_PairLocalDateTimeLocalDateTime"></a>
<a id="tocSpairlocaldatetimelocaldatetime"></a>
<a id="tocspairlocaldatetimelocaldatetime"></a>

```json
{
  "first": "2019-08-24T14:15:22Z",
  "second": "2019-08-24T14:15:22Z"
}

```

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|first|string(date-time)|true|none|none|
|second|string(date-time)|true|none|none|

<h2 id="tocS_MyRevisionEntity">MyRevisionEntity</h2>
<!-- backwards compatibility -->
<a id="schemamyrevisionentity"></a>
<a id="schema_MyRevisionEntity"></a>
<a id="tocSmyrevisionentity"></a>
<a id="tocsmyrevisionentity"></a>

```json
{
  "id": 0,
  "timestamp": 0,
  "username": "string"
}

```

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|id|integer(int64)|true|none|none|
|timestamp|integer(int64)|true|none|none|
|username|string|false|none|none|

<h2 id="tocS_Seller">Seller</h2>
<!-- backwards compatibility -->
<a id="schemaseller"></a>
<a id="schema_Seller"></a>
<a id="tocSseller"></a>
<a id="tocsseller"></a>

```json
{
  "id": 0,
  "name": "string",
  "contactInfo": "string",
  "registrationDate": "2019-08-24T14:15:22Z",
  "transactions": [
    {
      "id": 0,
      "seller": {
        "id": 0,
        "name": "string",
        "contactInfo": "string",
        "registrationDate": "2019-08-24T14:15:22Z",
        "transactions": []
      },
      "amount": 0.1,
      "paymentType": "CASH",
      "transactionDate": "2019-08-24T14:15:22Z"
    }
  ]
}

```

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|id|integer(int64)|false|none|none|
|name|string|true|none|none|
|contactInfo|string|true|none|none|
|registrationDate|string(date-time)|false|none|none|
|transactions|[[Transaction](#schematransaction)]|false|none|none|

<h2 id="tocS_Transaction">Transaction</h2>
<!-- backwards compatibility -->
<a id="schematransaction"></a>
<a id="schema_Transaction"></a>
<a id="tocStransaction"></a>
<a id="tocstransaction"></a>

```json
{
  "id": 0,
  "seller": {
    "id": 0,
    "name": "string",
    "contactInfo": "string",
    "registrationDate": "2019-08-24T14:15:22Z",
    "transactions": [
      {
        "id": 0,
        "seller": {},
        "amount": 0.1,
        "paymentType": "CASH",
        "transactionDate": "2019-08-24T14:15:22Z"
      }
    ]
  },
  "amount": 0.1,
  "paymentType": "CASH",
  "transactionDate": "2019-08-24T14:15:22Z"
}

```

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|id|integer(int64)|false|none|none|
|seller|[Seller](#schemaseller)|false|none|none|
|amount|number(double)|true|none|none|
|paymentType|string|false|none|none|
|transactionDate|string(date-time)|false|none|none|

#### Enumerated Values

|Property|Value|
|---|---|
|paymentType|CASH|
|paymentType|CARD|
|paymentType|TRANSFER|

<h2 id="tocS_TripleTransactionMyRevisionEntityRevisionType">TripleTransactionMyRevisionEntityRevisionType</h2>
<!-- backwards compatibility -->
<a id="schematripletransactionmyrevisionentityrevisiontype"></a>
<a id="schema_TripleTransactionMyRevisionEntityRevisionType"></a>
<a id="tocStripletransactionmyrevisionentityrevisiontype"></a>
<a id="tocstripletransactionmyrevisionentityrevisiontype"></a>

```json
{
  "first": {
    "id": 0,
    "seller": {
      "id": 0,
      "name": "string",
      "contactInfo": "string",
      "registrationDate": "2019-08-24T14:15:22Z",
      "transactions": [
        {}
      ]
    },
    "amount": 0.1,
    "paymentType": "CASH",
    "transactionDate": "2019-08-24T14:15:22Z"
  },
  "second": {
    "id": 0,
    "timestamp": 0,
    "username": "string"
  },
  "third": "ADD"
}

```

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|first|[Transaction](#schematransaction)|true|none|none|
|second|[MyRevisionEntity](#schemamyrevisionentity)|true|none|none|
|third|string|true|none|none|

#### Enumerated Values

|Property|Value|
|---|---|
|third|ADD|
|third|MOD|
|third|DEL|

<h2 id="tocS_TripleSellerMyRevisionEntityRevisionType">TripleSellerMyRevisionEntityRevisionType</h2>
<!-- backwards compatibility -->
<a id="schematriplesellermyrevisionentityrevisiontype"></a>
<a id="schema_TripleSellerMyRevisionEntityRevisionType"></a>
<a id="tocStriplesellermyrevisionentityrevisiontype"></a>
<a id="tocstriplesellermyrevisionentityrevisiontype"></a>

```json
{
  "first": {
    "id": 0,
    "name": "string",
    "contactInfo": "string",
    "registrationDate": "2019-08-24T14:15:22Z",
    "transactions": [
      {
        "id": 0,
        "seller": {},
        "amount": 0.1,
        "paymentType": "CASH",
        "transactionDate": "2019-08-24T14:15:22Z"
      }
    ]
  },
  "second": {
    "id": 0,
    "timestamp": 0,
    "username": "string"
  },
  "third": "ADD"
}

```

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|first|[Seller](#schemaseller)|true|none|none|
|second|[MyRevisionEntity](#schemamyrevisionentity)|true|none|none|
|third|string|true|none|none|

#### Enumerated Values

|Property|Value|
|---|---|
|third|ADD|
|third|MOD|
|third|DEL|

