Feature: CASL requirements for Employee, Lead and Contact
  Description: The purpose of this feature is to validate CASL requirements for Employee, Contact and Lead in BH for French PL

  Background: 
    Given A 'standard' user is logged into Bullhorn

  Scenario: Employee CASL validation - Job Posting
    When User creates and posts a job to Site 'CA FPL'