#!/bin/bash

# Simple script to fetch stock data from TwelveData API
# Usage: ./fetch_stock.sh TICKER
# Requires TWELVEDATA_API_KEY environment variable to be set

if [ $# -ne 1 ]; then
    echo "Usage: $0 TICKER"
    echo "Example: $0 AAPL"
    exit 1
fi

TICKER=$1
API_KEY=${TWELVE_DATA_API_KEY}

if [ -z "$API_KEY" ]; then
    echo "Error: Please set the TWELVEDATA_API_KEY environment variable"
    echo "You can get an API key from https://twelvedata.com/"
    exit 1
fi

# Fetch quote data
URL="https://api.twelvedata.com/quote?symbol=${TICKER}&apikey=${API_KEY}"

echo "Fetching stock data for ${TICKER}..."
curl -s "$URL" | jq . 2>/dev/null || curl -s "$URL"
