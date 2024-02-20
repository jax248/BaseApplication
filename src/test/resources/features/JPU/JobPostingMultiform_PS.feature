Feature: Job Posting Multi Form Utility
  Description: The purpose of this feature is to test Multi Job posting in BH.

  #Comment Multiple orders can be selected from Multi form page to unpublish or republish the orders
  Scenario Outline: Validate Job gets published from Multi-Form
    Given A 'standard' user is logged into Bullhorn
    When User creates and posts a job to Site '<PS Env>'
    Then Job should be posted successfully
    And User should be able to UnPublish multiple orders to Site '<PS Env>'
    And User should be able to Republish multiple orders to Site '<PS Env>'

    Examples: 
      | PS Env   |
      | Modis CA |
      | Modis US |
