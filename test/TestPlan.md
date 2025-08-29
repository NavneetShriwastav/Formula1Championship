# Test Plan - Formula 1 Championship Manager

## 1. Introduction

### 1.1 Purpose
This document outlines the testing strategy for the Formula 1 Championship Manager application to ensure all functional requirements are met and the application performs as expected.

### 1.2 Scope
Testing covers all aspects of the application including:
- Core functionality (driver management, race operations)
- Data persistence
- GUI operations
- Error handling
- Performance and reliability

### 1.3 Objectives
- Verify all requirements from the specification are implemented
- Ensure application stability and reliability
- Validate data integrity across operations
- Confirm user interface functionality

## 2. Test Environment

### 2.1 Hardware Requirements
- Processor: Intel i5 or equivalent
- RAM: 8GB minimum
- Storage: 100MB free space

### 2.2 Software Requirements
- Java JDK 8 or higher
- Operating System: Windows 10/11, macOS, or Linux
- Swing support (included with standard Java installations)

### 2.3 Test Data
Pre-defined test drivers:
- Lewis Hamilton (Mercedes)
- Max Verstappen (Red Bull)
- Charles Leclerc (Ferrari)
- Lando Norris (McLaren)
- Fernando Alonso (Aston Martin)

## 3. Test Strategy

### 3.1 Testing Types
- **Functional Testing**: Verify all features work as specified
- **Integration Testing**: Test interactions between components
- **System Testing**: End-to-end workflow validation
- **Regression Testing**: Ensure new changes don't break existing functionality
- **User Acceptance Testing**: Validate from user perspective

### 3.2 Test Levels
- **Unit Level**: Individual class testing
- **Integration Level**: Component interaction testing
- **System Level**: Complete application testing

## 4. Test Cases

### 4.1 Core Functionality Testing

#### TC-001: Driver Creation
**Objective**: Verify driver creation functionality
**Pre-condition**: Application started, no existing drivers
**Steps**:
1. Select menu option 1
2. Enter driver details: Name="Test Driver", Location="Test Location", Team="Test Team"
3. Confirm creation
   **Expected Result**: "Driver Test Driver created for team Test Team"
   **Status**: ✅ PASS/❌ FAIL

#### TC-002: Duplicate Team Prevention
**Objective**: Ensure duplicate teams are prevented
**Pre-condition**: Team "Test Team" exists
**Steps**:
1. Select menu option 1
2. Enter different driver with same team name
   **Expected Result**: "Team Test Team already exists!"
   **Status**: ✅ PASS/❌ FAIL

#### TC-003: Driver Deletion
**Objective**: Verify driver deletion works correctly
**Pre-condition**: Team "Test Team" exists
**Steps**:
1. Select menu option 2
2. Enter team name "Test Team"
   **Expected Result**: "Driver and team Test Team deleted successfully."
   **Status**: ✅ PASS/❌ FAIL

#### TC-004: Points Calculation Validation
**Objective**: Verify F1 points system implementation
**Pre-condition**: Multiple drivers created
**Steps**:
1. Add race with positions: 1. Mercedes, 2. Red Bull, 3. Ferrari
2. Check points: Mercedes=25, Red Bull=18, Ferrari=15
   **Expected Result**: Correct points allocation according to F1 system
   **Status**: ✅ PASS/❌ FAIL

### 4.2 Data Persistence Testing

#### TC-101: Data Saving
**Objective**: Verify data is saved correctly
**Steps**:
1. Perform multiple operations
2. Select menu option 7 (Save)
3. Check file creation in data/ directory
   **Expected Result**: "Data saved successfully" and file created
   **Status**: ✅ PASS/❌ FAIL

#### TC-102: Data Loading
**Objective**: Verify data persistence across sessions
**Steps**:
1. Save data and exit application
2. Restart application
3. Verify previous state is loaded
   **Expected Result**: "Data loaded successfully" and previous data intact
   **Status**: ✅ PASS/❌ FAIL

### 4.3 GUI Testing

#### TC-201: GUI Launch
**Objective**: Verify GUI opens correctly
**Steps**:
1. Select menu option 8
2. Verify window opens with driver table
   **Expected Result**: GUI window displayed with current data
   **Status**: ✅ PASS/❌ FAIL

#### TC-202: Sorting Functionality
**Objective**: Test all sorting options
**Steps**:
1. Click "Sort by Points (Desc)"
2. Click "Sort by Points (Asc)"
3. Click "Sort by 1st Positions"
   **Expected Result**: Table sorts correctly for each criteria
   **Status**: ✅ PASS/❌ FAIL

#### TC-203: Random Race Generation
**Objective**: Test random race functionality
**Steps**:
1. Click "Generate Random Race"
2. Verify table updates
3. Check text area for confirmation
   **Expected Result**: New race generated, statistics updated
   **Status**: ✅ PASS/❌ FAIL

### 4.4 Edge Case Testing

#### TC-301: Empty Championship Handling
**Objective**: Test behavior with no drivers
**Steps**:
1. Delete all drivers
2. Attempt to generate race
   **Expected Result**: Appropriate error message displayed
   **Status**: ✅ PASS/❌ FAIL

#### TC-302: Invalid Input Handling
**Objective**: Test error handling for invalid inputs
**Steps**:
1. Enter invalid dates
2. Enter non-existent teams in races
3. Test boundary conditions
   **Expected Result**: Graceful error handling, no crashes
   **Status**: ✅ PASS/❌ FAIL

## 5. Test Schedule

### 5.1 Testing Phases
- **Phase 1**: Core functionality testing (Day 1-2)
- **Phase 2**: Data persistence testing (Day 3)
- **Phase 3**: GUI testing (Day 4)
- **Phase 4**: Edge case and regression testing (Day 5)
- **Phase 5**: Final validation and documentation (Day 6)

### 5.2 Resource Allocation
- Primary Tester: [Your Name]
- Test Environment: Local development machine
- Tools: Manual testing, Java console, GUI inspection

## 6. Risk Assessment

### 6.1 Identified Risks
- **Data corruption** during save/load operations
- **Concurrency issues** with GUI and console operations
- **Memory leaks** with multiple operations
- **Cross-platform compatibility** issues

### 6.2 Mitigation Strategies
- Regular backup of test data
- Comprehensive exception handling
- Memory usage monitoring
- Multi-platform testing validation

## 7. Exit Criteria

Testing will be considered complete when:
- All test cases have been executed
- 95% of test cases pass
- Critical bugs are resolved
- Performance meets acceptable standards
- Documentation is complete

## 8. Defect Management

### 8.1 Defect Severity Levels
- **Critical**: Application crash, data loss
- **High**: Major functionality broken
- **Medium**: Minor functionality issues
- **Low**: Cosmetic issues, typos

### 8.2 Defect Reporting
All defects will be documented with:
- Defect ID
- Description
- Steps to reproduce
- Expected vs Actual results
- Severity level
- Status (Open, In Progress, Resolved, Closed)

## 9. Test Tools

- **Java Compiler**: For code validation
- **Manual Testing**: Functional validation
- **File System**: Data persistence verification
- **GUI Inspection**: Visual validation

## 10. Sign-off

This test plan has been reviewed and approved by:

**Tester**: Navneet Shriwastav
**Date**: 29th March 2025
**Status**: Approved ✅