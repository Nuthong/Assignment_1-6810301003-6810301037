Feature: View movie details

  Scenario: Happy path - the movie is found
    Given a movie "Alien" rated "R" released in 1979 is in the catalog
    When I look up the movie "Alien" by title
    Then the movie details should show "Alien" rated "R" released in 1979

  Scenario: Sad path - the movie is not found
    Given a movie "Alien" rated "R" released in 1979 is in the catalog
    When I look up the movie "Avatar" by title
    Then no movie details should be found

