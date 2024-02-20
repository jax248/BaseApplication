Feature: Employee Ownership Calendar
  Description: he purpose of this feature is to validate the Calendar Automation feature in BH

  Scenario Outline: 1. Verify the Calendar view page in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    Then Calendar view page should open

    Examples: 
      | role     | user_type    |
      | Standard | Raquel.Tyler |

  Scenario Outline: 2. Verify the Add appointment pop up box in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    Then Add Appointment pop up box should open

    Examples: 
      | role     | user_type    |
      | Standard | Raquel.Tyler |

  Scenario Outline: 3. Verify the different fields on Add Appointment pop up box in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    Then Following fields should be present in Add Appointment form
      | First Name | Last Name | Email | Phone Number | Source | Appointment Type | Start Time | End Time | Recruiter | Owning Branch |

    Examples: 
      | role     | user_type    |
      | Standard | Raquel.Tyler |

  Scenario Outline: 4. Verify the required fields on Add Appointment pop up box in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    Then Following required fields should be present in Add Appointment form
      | First Name | Last Name | Appointment Type | Start Time | End Time | Recruiter | Owning Branch |

    Examples: 
      | role     | user_type    |
      | Standard | Raquel.Tyler |

  Scenario Outline: 5. Verify the optional fields on Add Appointment pop up box in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    Then Following optional fields should be present in Add Appointment form
      | Email | Source |

    Examples: 
      | role     | user_type    |
      | Standard | Raquel.Tyler |

  Scenario Outline: 6. Verify the phone number format on Add Appointment pop up box in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    And Enters appointment phone number as '9876543210'
    Then Appointment phone number should appear as '(987) 654-3210'

    Examples: 
      | role     | user_type    |
      | Standard | Raquel.Tyler |

  Scenario Outline: 7. Verify that Source is a dropdown field on Add Appointment pop up box in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    Then Source should be a dropdown field with list of valid source values

    Examples: 
      | role     | user_type    |
      | Standard | Raquel.Tyler |

  Scenario Outline: 8. Verify that Appointment type is a dropdown field on Add Appointment pop up box in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    Then Appointment type should be a dropdown field with list of valid source values

    Examples: 
      | role     | user_type    |
      | Standard | Raquel.Tyler |

  Scenario Outline: 9. Verify the Appointment Start time value on Add Appointment pop up box in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    Then Appointment Start time value defaults to current time rounded to the next 30 minutes

    Examples: 
      | role     | user_type    |
      | Standard | Raquel.Tyler |

  Scenario Outline: 10. Verify the Appointment End time value on Add Appointment pop up box in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    Then Appointment type should be a dropdown field with list of valid source values

    Examples: 
      | role     | user_type    |
      | Standard | Raquel.Tyler |

  Scenario Outline: 11. Verify the Recruiter field dropdown on Add Appointment pop up box in BH for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    Then User is able to select Recruiter as '<user_name>'
    And User is able to select Owning Branch as '020001'

    Examples: 
      | role     | user_type    | user_name    |
      | Standard | Raquel.Tyler | Raquel Tyler |

  #Not applicable now
  @NA
  Scenario Outline: Verify the kind of users that are populated in Recruiter field dropdown for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    Then User is able to select Recruiter as '<user_name>'
    But Not able to select Recruiter as 'Sohail Dossani'

    Examples: 
      | role     | user_type    | user_name    |
      | Standard | Raquel.Tyler | Raquel Tyler |

  Scenario Outline: 15. Verify the Owning branch field dropdown for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Click on Add Appointment button
    And User is able to select Recruiter as '<user_name>'
    Then User is able to select Owning Branch as '020001'
    But Not able to select Owning Branch as '<user_name>'

    Examples: 
      | role     | user_type    | user_name    |
      | Standard | Raquel.Tyler | Raquel Tyler |

  Scenario Outline: 16. Verify that new employee gets created after filling the appointment details using unique employee and saving the details for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Creates new Appointment using unique employee with recuiter as '<user_name>' and owning branch as '020001'
    Then User is able to searche created employee by name in Listview

    Examples: 
      | role     | user_type    | user_name    |
      | Standard | Raquel.Tyler | Raquel Tyler |

  Scenario Outline: 17. Verify that new appointment created gets displayed on Calendar view page after filling the appointment details using unique employee and saving the details for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Creates new Appointment using unique employee with recuiter as '<user_name>' and owning branch as '020001'
    Then Newly created appointment displayed on Calendar view page

    Examples: 
      | role     | user_type    | user_name    |
      | Standard | Raquel.Tyler | Raquel Tyler |

  Scenario Outline: 18. Verify that appointment details are correctly displayed on Calendar view page after filling and saving the appointment for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Creates new Appointment using unique employee with recuiter as '<user_name>' and owning branch as '020001'
    Then Appointment details are displayed correctly on Calendar view page

    Examples: 
      | role     | user_type    | user_name    |
      | Standard | Raquel.Tyler | Raquel Tyler |

  Scenario Outline: 19. Verify that new appointment created gets displayed on employee profile after filling the appointment details using unique employee and saving the details for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Creates new Appointment using unique employee with recuiter as '<user_name>' and owning branch as '020001'
    And User searches created employee by name and open employee
    And Click on 'Activity' tab
    Then Appointment details are correctly diplayed in activity tab

    Examples: 
      | role     | user_type    | user_name    |
      | Standard | Raquel.Tyler | Raquel Tyler |

  Scenario Outline: 20. Verify that the Recruiter and Owning office are correctly displayed on employee profile for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Creates new Appointment using unique employee with recuiter as '<user_name>' and owning branch as '020001'
    And User searches created employee by name in Listview
    Then In employee list page, following values are displayed
      | Recruiter Owner        | <user_name>                              |
      | Employee Owning Office | 020001 General Staffing New York City NY |
    And User selects first employee from the Employee List Page
    Then In employee overview page, Recruiter is diplayed as '<user_name>'
    And In employee overview page, Owning Office is diplayed as '020001 General Staffing New York City NY'
    And Click on 'Edit' tab
    Then In employee edit page, Recruiter is diplayed as '<user_name>'
    And In employee edit page, Owning Office is diplayed as '020001 General Staffing New York City NY'

    Examples: 
      | role     | user_type    | user_name    |
      | Standard | Raquel.Tyler | Raquel Tyler |

  Scenario Outline: 21. Verify that the phone number and email are correctly displayed on employee profile for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Creates new Appointment using unique employee with recuiter as '<user_name>' and owning branch as '020001'
    And User searches created employee by name and open employee
    Then In employee overview page, Email and Phone number are displayed as entered while creating employee

    Examples: 
      | role     | user_type    | user_name    |
      | Standard | Raquel.Tyler | Raquel Tyler |

  Scenario Outline: 22. Verify that the Recruiter is correctly displayed on appointment on employee profile for Role <role>
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User opens the 'Calendar' page
    And Creates new Appointment using unique employee with recuiter as '<user_name>' and owning branch as '020001'
    And User searches created employee by name and open employee
    And Click on 'Activity' tab
    Then In employee activity page, Recruiter is diplayed as '<user_name>'

    Examples: 
      | role     | user_type    | user_name    |
      | Standard | Raquel.Tyler | Raquel Tyler |
