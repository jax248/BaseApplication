Feature: Job posting from Bullhorn
  
  Description: The purpose of this feature is to test the job Unpublish functionality in BH

  Background: User is logged in
    Given A 'standard' user of department 'tracy.roberts.sp' is logged into Bullhorn

  Scenario: 1. Verify that job is unpublished from BH to Paladin
    When User un-publish an already posted job for Sitecote Site 'Paladin'
    Then Job should be un-published successfully
