<!-- Adapted from the AIUP PetClinic reference (github.com/AI-Unified-Process/petclinic, Apache-2.0), see NOTICE. Generated-shape file of the Anvil Coder showcase: the sensors in the `sensors` module read it. -->

# Test Case: Owner Not Found for Contact Update

## Overview

**Test Case ID:** TC-008  
**Goal:** A clinic user searches for a caller who reports changed contact details, finds no owner with that last name and stops — verifying the search reports the miss and nothing is recorded.  
**Priority:** Low  
**Status:** Specified
**Process:** BP-003 Update Owner (the BPMN model is not part of this repository) — Owner reports changed contact details → UC-004 Find Owners by Last Name → Owner on record? no → Owner not on record

## Roles

- Clinic User (searches for the owner)

## Preconditions

- No owner whose last name starts with "Lindqvist" exists — the seeded owners use other last names (the seed data the test case names) — this forces "Owner on record? no".

## Flow

| Step | Name                   | Description                                                                                   | Test Data | Use Case                                                  |
|------|------------------------|-----------------------------------------------------------------------------------------------|-----------|-----------------------------------------------------------|
| 1    | Find owner             | The Clinic User opens Find Owners and searches for the caller's last name                     | Lindqvist | [UC-004](../use_cases/UC-004-find-owners-by-last-name.md) |
| 2    | Verify owner not found | Find Owners stays open and the last-name field shows "not found"; no Owner Details view opens | -         | -                                                         |

## Validation

1. **Search reports the miss**: After the search, the Find Owners form is still shown with "not found" on the last-name field, and no Owner Details view was opened.
2. **Nothing changed**: Searching Find Owners with an empty last name lists the same owners, with the same name, address, city, telephone and pets, as before the journey. No owner or pet was added or changed.

## Postconditions

- The journey creates and changes nothing, so there is nothing to clean up.
