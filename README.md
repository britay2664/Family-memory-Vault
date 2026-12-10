# Family Memory Vault

**Preserve the moments. Protect the memories.**

## Overview

Family Memory Vault is an original Android mobile
application designed to help individuals preserve,
organize, and revisit meaningful family memories.

The application was developed as a five-week mobile
application development course project at ECPI University.

## Features

- Create and save family memories
- View individual memory details
- Edit existing memories
- Delete memories with confirmation
- Live memory search
- Interactive date selection
- Input validation
- Persistent local database storage
- Offline functionality
- Custom application icon and interface

## Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Application programming |
| XML | User interface layouts |
| SQLite | Persistent local storage |
| Android Studio | Development environment |
| Gradle | Build automation |
| Git and GitHub | Version control |

## Application Architecture

The application contains three primary activities:

- MainActivity - Browse and search memories.
- MemoryEditorActivity - Create and edit memories.
- MemoryDetailActivity - View and delete memories.

Additional components:

- Memory.kt - Application data model.
- MemoryDatabaseHelper.kt - SQLite database operations.

The application uses Android Intents for navigation
and data transfer between activities.

## Development Process

| Week | Milestone |
|---|---|
| 1 | Application proposal and planning |
| 2 | UI design and wireframes |
| 3 | Android UI implementation |
| 4 | Functional implementation and testing |
| 5 | Presentation and release preparation |

## Testing Results

- Functional tests passed: 12 of 12
- Reported functional pass rate: 100%
- Debug build: Passed
- Unit test task: Passed
- Android lint task: Passed

## Getting Started

1. Clone this repository.
2. Open the project in Android Studio.
3. Allow Gradle synchronization to complete.
4. Configure an Android emulator or physical device.
5. Build and run the application.

Minimum supported Android API level: 24.

## Future Enhancements

- Photo attachments
- Memory export and backup
- Cloud synchronization
- Enhanced accessibility
- Family collaboration

## Project Status

Version 1.0.0 - Academic project release.

The application has been developed and tested
but has not been published to Google Play.

## Developer

Brian Taylor

ECPI University
Software Development
Mobile Application Development

