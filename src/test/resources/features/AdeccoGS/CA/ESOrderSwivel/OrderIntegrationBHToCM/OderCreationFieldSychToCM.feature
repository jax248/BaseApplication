Feature: Order integration from BH to CM
  Description: The purpose of this feature is to test the Order Creation restrictions and the fields’ integration of a new Order once created from BH to CM

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1) Verify fields of newly created order gets synced from BH to CM
    When User create 'CA' job/order so that it Synch to CM