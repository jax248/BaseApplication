Feature: Job posting page field validation in Bullhorn
  Description: The purpose of this feature is to validate the job posting page fields validation in BH

  Background: User is logged in
    Given A 'standard' user of department 'tracy.roberts.sp' is logged into Bullhorn

  Scenario: 1.Job posting page validation in BH
    When User clicks on Job Posting tab of a job    
    Then Validate the fields on the job posting page