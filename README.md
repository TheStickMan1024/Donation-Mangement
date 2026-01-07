# Donation Management (Console Application) ✅

A small Java console application for managing donation distributions to donees. It supports creating distributions (items and/or cash), listing distributions, updating status/donee/items, deleting distributions, and producing a summary report of distributed items and cash.

---

## 🔧 Prerequisites

- Java JDK 8 or newer
- Apache Ant (optional, or use NetBeans to build/run)
- Optional: NetBeans IDE (project was created with NetBeans)

---

## 🚀 Build & Run

From the project root (where `build.xml` is located):

1. Compile with Ant:

   ```bash
   ant
   ```

   This compiles sources into `build/classes`.

2. Run the app from the compiled classes:

   ```bash
   java -cp build/classes control.Main
   ```

   Alternatively, open the project in NetBeans and press Run.

---

## 🧭 Main Flow / Usage

After launching the app you will see a console menu with these options:

- 1. Create new distribution — assign items or cash to a donee
- 2. List all distributions — shows each distribution with details
- 3. Update distribution status — modify items, donee, or status
- 4. Delete distribution — remove a distribution
- 5. Summary Reports — total cash & items distributed + most/least distributed
- 0. Quit

Follow on-screen prompts to enter IDs, quantities, or amounts.

---

## 📂 Project Structure

- `src/adt/`
  - `ListInterface.java` — generic list interface
  - `SortedArrayList.java` — sorted list implementation

- `src/boundary/`
  - `DistributionMaintenanceUI.java` — console UI & input handling

- `src/control/`
  - `Main.java` — application entry point, initializes data
  - `DistributionControl.java` — core business logic and menu loop

- `src/dao/` — initializers for sample data
  - `DonationItemInitializer.java`, `DistributionInitializer.java`, `DoneeInitialize.java`, `DonorInitializer.java`, `DonationInitializer.java`, `RequestListInitialize.java`

- `src/entity/` — domain entities
  - `Donation.java`, `DonationItem.java`, `Distribution.java`, `Donee.java`, `Donor.java`

- `src/utility/`
  - `MessageUI.java` — simple shared messages

- `build.xml` — Ant build script (NetBeans auto-generated)

---

## 🧪 Notes & Assumptions

- The application is console-based and uses in-memory data initialized by DAO initializer classes.
- No external libraries are required.
- The project was scaffolded by NetBeans (see `nbproject/`).

---

