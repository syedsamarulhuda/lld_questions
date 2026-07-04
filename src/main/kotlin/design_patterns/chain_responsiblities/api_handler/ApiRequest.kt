package design_patterns.chain_responsiblities.api_handler

data class ApiRequest(val url: String, val token: String, val isCacheEnable: Boolean)
