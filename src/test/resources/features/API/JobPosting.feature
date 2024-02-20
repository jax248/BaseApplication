Feature: Job posting from Bullhorn
  Description: The purpose of this feature is to test the job posting  to API functionality in BH

  Background: User is logged in
    Given A 'standard' user of department 'sheena.wright.sp' is logged into Bullhorn

  Scenario: 1. Verify that job is posted from BH
    When User creates and posts a job to Site 'API'
    Then Job should be posted successfully