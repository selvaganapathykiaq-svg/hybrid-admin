@Dashboard @KPI
Feature: Admin Dashboard KPIs

  

  @Smoke
  Scenario: Verify Admin Command Center dashboard heading
    Then Admin Command Center heading should be displayed
    And dashboard description should be displayed

  @Functional
  Scenario: Verify Gross Platform Tuition KPI
    Then Gross Platform Tuition card should be displayed
    And Gross Platform Tuition amount should be displayed
    And Gross Platform Tuition currency should be displayed

  @Functional
  Scenario: Verify Registered Learners KPI
    Then Registered Learners card should be displayed
    And Registered Learners count should be displayed
    And Registered Learners description should be displayed

  @Functional
  Scenario: Verify Accredited Institutes KPI
    Then Accredited Institutes card should be displayed
    And Accredited Institutes count should be displayed
    And Accredited Institutes description should be displayed

  @Functional
  Scenario: Verify Published Courses KPI
    Then Published Courses card should be displayed
    And Published Courses count should be displayed

  @Functional
  Scenario: Verify Moderation and Compliance Action Queues section
    Then Moderation and Compliance Action Queues heading should be displayed

  @Functional
  Scenario: Verify Pending Courses count
    Then Pending Courses count should be displayed

  @Functional
  Scenario: Verify Pending Coupons count
    Then Pending Coupons count should be displayed

  @Functional
  Scenario: Verify Pending Refunds count
    Then Pending Refunds count should be displayed

  @Functional
  Scenario: Verify Institute Approvals count
    Then Institute Approvals count should be displayed

  @notification
  Scenario: verify notification icon functionality
  When user click the notification icon 
  Then notification panel should be displayed 
  
  @profile 
  Scenario: verify profile icon functionality 
  When user click the profile icon 
  Then profile menu should be displayed 
  
  @sidebar 
  Scenario: verify sidebar expand
When  user click the sidebar arrow icon 
Then sidebar should be expanded or collapsed
