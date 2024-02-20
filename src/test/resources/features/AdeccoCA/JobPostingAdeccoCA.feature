Feature: Job posting from Bullhorn
  Description: The purpose of this feature is to test the job posting  to Adecco Canada functionality in BH

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1. Verify that job is posted from BH to Adecco Canada / Adecco CA French
    When User creates and posts a job to Site 'Adecco Canada'
    Then Job should be posted successfully