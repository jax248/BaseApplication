Feature: Candidate Changes submit to back office.
  Description: The purpose of this feature is to Candidate Change in BO.

  Scenario Outline: Candidate Back Office Transaction submit to Back office.
    Given A 'standard' user of department '<department>' is logged into Bullhorn
    When User able to open the Candidate submitted to Back office.
    And select '<Transaction type>' in Back office page.
    Then BO status updated to Pending on Back office Tab.
    And User opens the transaction in Custom App.
    And User is able to approved the <Transaction Type>.
    Then BO Status updated to Completed in BH.

    Examples: 
      | department  | Transaction type          |
      | Modis       | Change Consultant Phone   |
      | Modis TAD   | Change Consultant Phone   |
      | Entegee TAD | Change Consultant Phone   |
      | Modis       | Change Consultant Address |
      | Modis TAD   | Change Consultant Address |
      | Entegee TAD | Change Consultant Address |
      | Modis       | W4 Change                 |
      | Modis TAD   | W4 Change                 |
      | Entegee TAD | W4 Change                 |
      | Modis       | Direct Deposit Change     |
      | Modis TAD   | Direct Deposit Change     |
      | Entegee TAD | Direct Deposit Change     |
