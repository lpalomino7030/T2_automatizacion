Feature: Consulta de publicaciones mediante API
  
  Scenario: Consultar todas las publicaciones
        Given que tengo acceso a la API de publicaciones
        When realizo una solicitud GET a "/posts"
        Then el código de respuesta debe ser 200
        And la respuesta debe contener publicaciones

  Scenario: Consultar una publicación específica
        Given que tengo acceso a la API de publicaciones
        When realizo una solicitud GET a "/posts/1"
        Then el código de respuesta debe ser 200
        And la publicación debe tener el identificador 1

  Scenario: Consultar publicaciones de un usuario
        Given que tengo acceso a la API de publicaciones
        When realizo una solicitud GET a "/posts?userId=1"
        Then el código de respuesta debe ser 200
        And la respuesta debe contener publicaciones
        And todas las publicaciones deben pertenecer al usuario 1