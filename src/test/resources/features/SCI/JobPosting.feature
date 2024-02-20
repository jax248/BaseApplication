Feature: Job posting from Bullhorn
  Description: The purpose of this feature is to test the job posting functionality in BH

  Background: User is logged in
    Given A 'standard' user of department 'tracy.roberts.sp' is logged into Bullhorn

  Scenario: 1. Verify that job is posted from BH to SCI
    When User creates and posts a job to Site 'Special Counsel'
    Then Job should be posted successfully
