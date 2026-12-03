<!-- Adapted from the AIUP PetClinic reference (github.com/AI-Unified-Process/petclinic, Apache-2.0), see NOTICE. Generated-shape file of the Anvil Coder showcase: the sensors in the `sensors` module read it. -->

# Use Case: Update Owner

> The flows below describe the reference's screens. When this use case is built, the steps are re-specified for the HTTP API of this repository and the Angular client ([ADR-002](../architecture/adr/ADR-002-http-api-and-angular-client.md)); the status line moves only with tests.

## Overview

**Use Case ID:** UC-006   
**Use Case Name:** Update Owner   
**Primary Actor:** Clinic User   
**Goal:** Modify an existing owner's contact information.   
**Status:** Specified
**Requirements:** [FR-013, FR-005, FR-006, FR-022, FR-023](../requirements.md)

## Preconditions

- The owner to be updated exists.
- The Clinic User has navigated to the Owner Details view for that owner (UC-005).

## Main Success Scenario

1. Clinic User clicks "Edit Owner" on the Owner Details view.
2. System loads the existing owner and displays the owner edit form, pre-filled with the current first name, last name,
   address, city, and telephone.
3. Clinic User amends one or more fields and submits the form.
4. System validates that all required fields are present and that telephone matches the 10-digit pattern.
5. System persists the updated owner to the database.
6. System returns to the Owner Details view and displays the notification "Owner Values Updated".

## Alternative Flows

### A1: Validation Errors

**Trigger:** One or more fields fail validation (step 4).
**Flow:**

1. System re-renders the owner edit form with field error messages.
2. System displays the notification "There was an error in updating the owner."
3. Clinic User corrects the input.
4. Use case continues at step 3.

## Postconditions

### Success Postconditions

- The owner record reflects the submitted values.
- The user sees the updated Owner Details view.

### Failure Postconditions

- The owner record is unchanged.
- The edit form is redisplayed with validation feedback.

## Business Rules

### BR-001: Mandatory Fields

Realizes [GR-004](../business_rules.md#gr-004-complete-owner-contact-details).

They remain required on update.

### BR-002: Telephone Format

Realizes [GR-005](../business_rules.md#gr-005-telephone-format).
