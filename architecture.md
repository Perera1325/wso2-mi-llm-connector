# Architecture

The connector acts as an integration layer between WSO2 Micro Integrator and external AI/LLM providers.

## Components

* WSO2 Micro Integrator Runtime
* Custom LLM Connector
* External AI Provider API
* Backend Systems

## Flow

1. Client sends request to MI
2. MI invokes LLM connector
3. Connector calls AI API
4. Response returned to MI
5. MI performs routing/orchestration

## Future Enhancements

* Streaming responses
* Function calling support
* Multi-provider abstraction
