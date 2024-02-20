Feature: Employee Ownership
  Description: The purpose of this feature is to validate that employee records are owned by users(recruiters) in BH

  Scenario Outline: 1. Verify that Owner and Owning office fields are displayed on Add employee page in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the Add 'Employees' page
    Then Following fields should be available on Add Employee Page
      | Recruiter | Employee Owning Office |

    Examples: 
      | role     | user_type      |
      | Standard | Lauren.Rotondo |

  Scenario Outline: 2. Verify the Owner field dropdown for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the Add 'Employees' page
    Then User is able to select Owner as '<user_name>'

    Examples: 
      | role     | user_type      | user_name      |
      | Standard | Lauren.Rotondo | Lauren Rotondo |

  Scenario Outline: Verify the kind of users that are populated in Owner field dropdown for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the Add 'Employees' page
    Then User is not able to select Owner as 'Sohail Dossani'

    Examples: 
      | role     | user_type      |
      | Standard | Lauren.Rotondo |

  Scenario Outline: 6. Verify the Owning office field dropdown for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the Add 'Employees' page
    Then User is able to select Owning Office as '<owning_office>'

    Examples: 
      | role     | user_type      | owning_office |
      | Standard | Lauren.Rotondo |        020319 |

  Scenario Outline: 7. Verify that the Owner and Owning office are correctly displayed after saving the employee record for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User creates an employee having owning office as '020319'
    Then In employee overview page, Recruiter is diplayed as '<user_name>'
    And Searches created employee in Listview
    Then In employee list page, following values are displayed
      | Recruiter Owner        | <user_name>          |
      | Employee Owning Office | <owning_office_name> |

    Examples: 
      | role     | user_type      | user_name      | owning_office_name       |
      | Standard | Lauren.Rotondo | Lauren Rotondo | 020319 TAD GS Midtown NY |

  Scenario Outline: 8. Verify that Employee Owning office field will be disabled once the user has selected and saved the value for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User creates an employee
    And Click on 'Edit' tab
    Then Owning Office field should be disabled in in Employee Edit Page

    Examples: 
      | role     | user_type      |
      | Standard | Lauren.Rotondo |

  Scenario Outline: 9. Verify that Employee Owning office value will be omitted when recruiter is removed for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the Add 'Employees' page
    And User is able to select Owner as '<user_name>'
    And User is able to select Owning Office as '<owning_office>'
    And User is able to select Owner as '<other_user_name>'
    Then Owning Office value should be 'BLANK'

    Examples: 
      | role     | user_type      | user_name      | owning_office | other_user_name |
      | Standard | Lauren.Rotondo | Lauren Rotondo |        020319 | Jane Byrd       |
