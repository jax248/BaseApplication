Feature: Employee Ownership
  Description: The purpose of this feature is to validate that employee records are owned by users(recruiters) in BH.

  Scenario Outline: 1. Verify that Owner and Owning office fields are displayed on Add employee page in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the Add 'Employees' page
    Then Following fields should be available on Add Employee Page
      | Recruiter Owner: | Employee Owning Office: |

    Examples: 
      | role  | user_type   |
      | Sales | amy.clemens |

  Scenario Outline: 2. Verify the Owner field dropdown for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the Add 'Employees' page
    Then User is able to select Owner as '<user_name>'

    Examples: 
      | role  | user_type   | user_name   |
      | Sales | amy.clemens | Amy Clemens |

  Scenario Outline: Verify the kind of users that are populated in Owner field dropdown for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the Add 'Employees' page
    Then User is not able to select Owner as 'Raquel Tyler'

    Examples: 
      | role  | user_type   |
      | Sales | amy.clemens |

  Scenario Outline: 6. Verify the Owning office field dropdown for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the Add 'Employees' page
    Then User is able to select Owning Office as '<owning_office>'

    Examples: 
      | role  | user_type   | owning_office |
      | Sales | amy.clemens |        026501 |

  Scenario Outline: 7. Verify that the Owner and Owning office are correctly displayed after saving the employee record for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User creates a canadian employee having owning office as '<owning_office_name_select>'
    Then In employee overview page, Recruiter is diplayed as '<user_name>'
    And Searches created employee in Listview
    Then In employee list page, following values are displayed
      | Recruiter Owner        | <user_name>                |
      | Employee Owning Office | <owning_office_name_check> |

    Examples: 
      | role  | user_type   | user_name   | owning_office_name_select | owning_office_name_check   |
      | Sales | amy.clemens | Amy Clemens |                    026501 | 026501 Toronto Downtown ON |

  Scenario Outline: 8. Verify that Employee Owning office field will be disabled once the user has selected and saved the value for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User creates a canadian employee
    And Click on 'Edit' tab
    Then Owning Office field should be disabled in in Employee Edit Page

    Examples: 
      | role  | user_type   |
      | Sales | amy.clemens |

  Scenario Outline: 9. Verify that Employee Owning office value will be omitted when recruiter is removed for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the Add 'Employees' page
    And User is able to select Owner as '<user_name>'
    And User is able to select Owning Office as '<owning_office>'
    And User is able to select Owner as '<other_user_name>'
    Then Owning Office value should be 'BLANK'

    Examples: 
      | role  | user_type   | user_name   | owning_office | other_user_name |
      | Sales | amy.clemens | Amy Clemens |        026501 | Heather Malcolm |
