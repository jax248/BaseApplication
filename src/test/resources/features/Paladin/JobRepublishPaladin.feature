Feature: Job posting from Bullhorn
  
  Description: The purpose of this feature is to test the job Republishing functionality in BH

  Background: User is logged in
    Given A 'standard' user of department 'tracy.roberts.sp' is logged into Bullhorn

  Scenario: 1. Verify that job is republished from BH to Paladin
    When User re-publish an already posted job for Sitecote Site 'Paladin'
    Then Job should be re-published successfully
