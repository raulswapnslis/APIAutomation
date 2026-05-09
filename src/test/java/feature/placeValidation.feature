Feature: Validating Place Api's

  @AddPlace @regression
  Scenario Outline: Verify if place is being successfully added using AddPlaceApi
    Given Add place payload with "<name>" "<language>" "<address>"
    When user calls "AddPlaceAPI" with "post" http request
    Then the API call is success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_Id created maps to "<name>" using "GetPlaceAPI"

    Examples:
      | name      | language | address           |
      | RoroHouse | English  | Peak build center |
#      | MonoHouse | Spanish  | micro build center |

  @DeletePlace @regression
  Scenario: Verify delete place functionality is working
    Given DeletePlace Payload
    When user calls "DeletePlaceAPI" with "post" http request
    Then the API call is success with status code 200
    And "status" in response body is "OK"