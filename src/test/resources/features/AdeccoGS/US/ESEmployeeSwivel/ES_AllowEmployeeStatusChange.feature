Feature: Eliminate Swivel – Validation of Allow Status Change Workflows
  Description: The purpose of this feature is to test the different status changes allowed for an employee in BH

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1. Validation of status dropdown options when employee selected in BH is of status – New Lead
    When User creates an employee
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | New Lead | In Process | Inactive | Available | Inactive - Pending Authorization | Not Needed at this time | Not Accepted | DNU |

  Scenario: 2. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    Then Employee record gets saved successfully

  Scenario: 3. Validation of status dropdown options when employee selected in BH is of status – In Process
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'In Process' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | In Process | Available | Inactive | Inactive - Til Date | Inactive - For Cause | Inactive - Pending Authorization | Inactive - Permanent Job | Inactive - Asked to be | Military Leave of Absence | Not Needed at this time | Not Accepted | DNU |

  Scenario: 4. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – In Process
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    Then Employee record gets saved successfully

  Scenario: 5. Validation of status dropdown options when employee selected in BH is of status – Available
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Available' and save
    Then Employee record gets saved successfully
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | Available | DNU | Inactive | Inactive - Til Date | Inactive - For Cause | Inactive - Pending Authorization | Inactive - Permanent Job | Inactive - Asked to be | Military Leave of Absence |

  Scenario: 6. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – Available
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Available' and save
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    Then Employee record gets saved successfully

  Scenario: 7. Validation of status dropdown options when employee selected in BH is of status – DNU
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | DNU | Inactive - For Cause | Available |

  Scenario: 8. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – DNU
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    And Click on 'Edit' tab
    And Update status to 'Available' and save
    Then Employee record gets saved successfully

  Scenario: 9. Validation of status dropdown options when employee selected in BH is of status – Inactive
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | Inactive | DNU | Available | Inactive - Til Date | Inactive - For Cause | Inactive - Pending Authorization | In Process | Inactive - Permanent Job | Inactive - Asked to be | Military Leave of Absence |

  Scenario: 10. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – Inactive
   When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive' and save
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    Then Employee record gets saved successfully

  Scenario: 11. Validation of status dropdown options when employee selected in BH is of status – Inactive - For Cause
   When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive - For Cause' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | Inactive - For Cause | DNU | Available | Inactive - Til Date | Inactive | Inactive - Pending Authorization |

  Scenario: 12. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – Inactive - For Cause
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive - For Cause' and save
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    Then Employee record gets saved successfully

  Scenario: 13. Validation of status dropdown options when employee selected in BH is of status – Inactive - Permanent Job
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive - Permanent Job' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | In Process | Available | DNU | Inactive - Pending Authorization | Inactive - Permanent Job | Inactive | Inactive - Til Date | Inactive - For Cause | Inactive - Asked to be | Military Leave of Absence |

  Scenario: 14. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – Inactive - Permanent Job
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive - Permanent Job' and save
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    Then Employee record gets saved successfully

  Scenario: 15. Validation of status dropdown options when employee selected in BH is of status – Inactive - Til Date
     When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive - Til Date' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | In Process | Inactive - Til Date | DNU | Inactive - Permanent Job | Inactive | Inactive - Pending Authorization | Inactive - For Cause | Inactive - Asked to be | Military Leave of Absence |

  Scenario: 16. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – Inactive - Til Date
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive - Til Date' and save
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    Then Employee record gets saved successfully

  Scenario: 17. Validation of status dropdown options when employee selected in BH is of status – Inactive - Pending Authorization
   When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive - Pending Authorization' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | Available | DNU | Inactive - Pending Authorization | Inactive - Permanent Job | Inactive | Inactive - Til Date | Inactive - For Cause | Inactive - Asked to be | Military Leave of Absence |

  Scenario: 18. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – Inactive - Pending Authorization
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive - Pending Authorization' and save
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    Then Employee record gets saved successfully

  Scenario: 19. Validation of status dropdown options when employee selected in BH is of status – Not Needed at this time
   When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Not Needed at this time' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | Not Needed at this time | In Process | Not Accepted |

  Scenario: 20. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – Not Needed at this time
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Not Needed at this time' and save
    And Click on 'Edit' tab
    And Update status to 'Not Accepted' and save
    Then Employee record gets saved successfully

  Scenario: 21. Validation of status dropdown options when employee selected in BH is of status – Not Accepted
     When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Not Accepted' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | In Process | Not Accepted |

  Scenario: 22. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – Not Accepted
   When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Not Accepted' and save
    And Click on 'Edit' tab
    And Update status to 'In Process' and save
    Then Employee record gets saved successfully

  Scenario: 23. Validation of status dropdown options when employee selected in BH is of status – Military Leave of Absence
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Military Leave of Absence' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | Available | DNU | Inactive - Pending Authorization | Inactive - Permanent Job | In Process | Inactive - Til Date | Inactive - For Cause | Inactive - Asked to be | Military Leave of Absence |

  Scenario: 24. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – Military Leave of Absence
   When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Military Leave of Absence' and save
    And Click on 'Edit' tab
    And Update status to 'In Process' and save
    Then Employee record gets saved successfully

  Scenario: 25. Validation of status dropdown options when employee selected in BH is of status – Inactive - Asked to be
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive - Asked to be' and save
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | Available | DNU | Inactive | Inactive - Pending Authorization | Inactive - Permanent Job | In Process | Inactive - Til Date | Inactive - For Cause | Inactive - Asked to be | Military Leave of Absence |

  Scenario: 26. Validate employee record gets saved successfully on updating different allowed statuses for an employee selected of status – Inactive - Asked to be
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'Inactive - Asked to be' and save
    And Click on 'Edit' tab
    And Update status to 'In Process' and save
    Then Employee record gets saved successfully

  Scenario: 27. Validation of status dropdown options when employee selected in BH is of status – Placed
    When User openes employee of status 'Placed'
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | Placed |

  Scenario: 28. Validation of status dropdown options when employee selected in BH is of status – Placed Pending Start
    When User openes employee of status 'Placed Pending Start'
    And Click on 'Edit' tab
    Then Following options should be present in Status field dropdown
      | Not Needed at this time | Not Accepted | New Lead | DNU | Placed Pending Start | Placed | Available | DNU | Inactive | Inactive - Pending Authorization | Inactive - Permanent Job | In Process | Inactive - Til Date | Inactive - For Cause | Inactive - Asked to be | Military Leave of Absence |

  Scenario: 29. Validate error message is seen when updating status from Placed Pending start to any of its status in the dropdown
    When User openes employee of status 'Placed Pending Start'
    And Click on 'Edit' tab
    And Update status to 'DNU' and save
    Then Error message should appear as 'Cannot change statuses from a Placed status.' in Employee Edit Page
