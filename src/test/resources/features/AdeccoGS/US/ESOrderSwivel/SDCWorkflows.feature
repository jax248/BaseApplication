Feature: SDC Order Ownership Automation Update
  Description: The purpose of this feature is to test the SDC scenarios on BH

  Scenario: 1. Order Ownership Update and Branch Stamping with standard user
    Given A 'SDC Standard User' user is logged into Bullhorn
    When User open any Job Order and click on Edit tab
    Then Following options should not appear in field Distributed To
      | Lauren Rotondo | Angie Castillo |

  Scenario: 2. Order Ownership Update and Branch Stamping with admin user
    Given A 'SDC Admin User' user is logged into Bullhorn
    When User open any Job Order and click on Edit tab
    Then Following options should not appear in field Distributed To
      | Lauren Rotondo | Angie Castillo |

  @NA
  Scenario: 3. Branch stamping for user-Corinne Perkins
    Given A 'Corinne Perkins' user is logged into Bullhorn
    When User create any Job Order
    Then Owning office should be displayed as 'Corinne Perkins'
