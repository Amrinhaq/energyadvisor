AI-Powered Energy Advisor
-----------------------------------------------------------------------------------------------------------------------------------
  Overview

  AI-based backend system that analyzes energy consumption patterns and provides predictive insights and optimization recommendations. 
  Built using Spring Boot and integrated with machine learning logic for forecasting energy usage.
-----------------------------------------------------------------------------------------------------------------------------------
  Tech Stack

      Java
      Spring Boot
      Maven
      SMILE ML Engine
      OpenBLAS
      REST APIs
      OOPS Principles
--------------------------------------------------------------------------------------------------------------------------------------
  Architecture

      The project follows a layered backend architecture:
      Controller Layer – Handles REST endpoints
      Service Layer – Business logic
      ML Layer – Energy forecasting logic
      Utility Layer – Recommendation engine
      Model Layer – Data transfer objects
---------------------------------------------------------------------------------------------------------------------------------------
  API Endpoint
      POST /advice

  Request Body:
      
      {
        "hour": 18,
        "temperature": 32.5,
        "previousUsage": 55.0
      }

  Response:

    {
      "predictedUsage": 62.3,
      "recommendation": "Reduce heavy appliance usage during peak hours."
    }

-----------------------------------------------------------------------------------------------------------------------------------------
