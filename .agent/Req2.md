When a user asks about a stock, I want to fetch the data about the stock, including its current price, 
historical performance, and any recent news, and provide that to the LLM in performing the analysis. 
This will allow the LLM to give a more informed and accurate response to the user's query about the stock.


# Stock Data

Stock data will be fetched from Twelve Data API, which provides real-time and historical stock data, as well as news related to the stock.

The following API endpoints will be used to fetch the necessary data, these should be built out using Spring HTTP Interfaces

## API Calls

## Quote

`GET /quote?symbol=${TICKER}&apikey=${API_KEY}`

**Response**

```json
{
  "symbol": "AAPL",
  "name": "Apple Inc.",
  "exchange": "NASDAQ",
  "mic_code": "XNGS",
  "currency": "USD",
  "datetime": "2026-05-01",
  "timestamp": 1777642200,
  "last_quote_at": 1777665540,
  "open": "278.85999",
  "high": "287.22000",
  "low": "278.37000",
  "close": "280.14001",
  "volume": "79844600",
  "previous_close": "271.35001",
  "change": "8.79001",
  "percent_change": "3.23936",
  "average_volume": "48483230",
  "is_market_open": false,
  "fifty_two_week": {
    "low": "193.25",
    "high": "288.62000",
    "low_change": "86.89001",
    "high_change": "-8.47998",
    "low_change_percent": "44.96249",
    "high_change_percent": "-2.93811",
    "range": "193.250000 - 288.619995"
  }
}
```

## Average daily price

Sample API Call, inputs to the method should be the ticker, start date and end date, and the API key. The method should return the average daily price for the given ticker between the specified dates.

`GET /avgprice?apikey=${API_KEY}&symbol=${TICKER}&interval=1day&format=JSON&start_date=2026-04-29 14:45:00&end_date=2026-04-30 14:45:00"`

**Response**

```json
{
	"meta": {
		"symbol": "AAPL",
		"interval": "1day",
		"currency": "USD",
		"exchange_timezone": "America/New_York",
		"exchange": "NASDAQ",
		"mic_code": "XNGS",
		"type": "Common Stock",
		"indicator": {
			"name": "AVGPRICE - Average Price"
		}
	},
	"values": [
		{
			"datetime": "2026-04-30",
			"avgprice": "271.49751"
		},
		{
			"datetime": "2026-04-29",
			"avgprice": "268.95000"
		}
	],
	"status": "ok"
}
```

## News

Search the web using an implementation of a DocumentRetriever interface as a RAG tool, and return 
the most relevant news articles related to the stock. The search query should include the stock ticker 
and any relevant keywords to ensure that the results are accurate and up-to-date. The retrieved news 
articles can then be provided to the LLM for analysis and response generation.