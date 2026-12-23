package com.bhanu.hibernate.p1_onetoone_uni;

/*
 * =============================================================================
 * ========================= 1. WHAT IS HIBERNATE & JPA?
 * =============================================================================
 * ========================= - Hibernate : An ORM (Object-Relational Mapping)
 * framework that maps Java classes to DB tables. - JPA : Java Persistence API —
 * the standard set of interfaces/annotations Hibernate implements. - ORM :
 * Converting Java objects into database rows (and vice versa) without writing
 * raw SQL.
 *
 * =============================================================================
 * ========================= 2. CORE INTERFACES, CLASSES & METHODS IN YOUR CODE
 * =============================================================================
 * ========================= Name | Type | Simple, Clear Definition
 * -----------------------------|-----------|-----------------------------------
 * ------------------------- Persistence | Class | Helper class that reads
 * META-INF/persistence.xml to boot JPA. createEntityManagerFactory() | Method |
 * Builds the EntityManagerFactory for your persistence unit ("app").
 * EntityManagerFactory | Interface | Heavyweight DB factory created once per
 * app to spawn workers. createEntityManager() | Method | Creates a lightweight
 * EntityManager session for DB operations. EntityManager | Interface | Main
 * worker interface used to save, find, update, and delete objects.
 * EntityTransaction | Interface | Controls database transactions (begin,
 * commit, rollback). getTransaction() | Method | Fetches the EntityTransaction
 * object from an EntityManager. begin() | Method | Starts a database
 * transaction before modifying data. commit() | Method | Permanently saves all
 * pending changes to the database. rollback() | Method | Undoes changes if an
 * error occurs mid-transaction. persist(obj) | Method | Inserts a new Java
 * entity object as a row in the database table. find(Class, id) | Method |
 * Fetches a row by Primary Key (@Id) and returns it as a Java object.
 * merge(obj) | Method | Updates a detached entity object's changes back into
 * the database. remove(obj) | Method | Deletes a managed entity object's row
 * from the database table. close() | Method | Closes EntityManager or
 * EntityManagerFactory to release memory.
 *
 * =============================================================================
 * ========================= 3. ESSENTIAL JPA ANNOTATIONS (USED IN ENTITY
 * CLASSES LIKE Teaher.java)
 * =============================================================================
 * ========================= Annotation | Simple, Clear Definition
 * -----------------------------|-----------------------------------------------
 * -------------------------
 * 
 * @Entity | Marks a Java class so Hibernate maps it to a database table.
 * 
 * @Table(name = "...") | Customizes the database table name if different from
 * the class name.
 * 
 * @Id | Marks the field that serves as the table's Primary Key.
 * 
 * @GeneratedValue | Automatically generates Primary Key values (e.g.,
 * auto-increment).
 * 
 * @Column(name = "...") | Customizes column name, length, nullable, or unique
 * constraints.
 *
 * =============================================================================
 * ========================= 4. KEY HIBERNATE CONFIGURATION PROPERTIES
 * (persistence.xml)
 * =============================================================================
 * ========================= Property | Simple, Clear Definition
 * -----------------------------|-----------------------------------------------
 * ------------------------- hibernate.dialect | Tells Hibernate which SQL
 * dialect to generate (e.g., PostgreSQLDialect). hibernate.hbm2ddl.auto |
 * Controls table schema: 'update' alters/creates tables; 'create' drops &
 * rebuilds. hibernate.show_sql | Prints the generated SQL queries in the
 * Eclipse console when set to true. hibernate.format_sql | Formats the printed
 * console SQL cleanly across multiple lines.
 * =============================================================================
 * =========================
 */

/*
 * =============================================================================
 * ========================= 1. CORE CONCEPTS: HIBERNATE, JPA & ORM
 * =============================================================================
 * ========================= - ORM (Object-Relational Mapping): A programming
 * technique that links Java classes directly to database tables, Java fields to
 * table columns, and Java objects to table rows. You work with Java objects
 * instead of raw SQL tables.
 *
 * - JPA (Java Persistence API): A standard Java specification (rules,
 * interfaces, and annotations like @Entity, EntityManager, Persistence). JPA
 * only defines WHAT should happen; it does not contain implementation code.
 *
 * - Hibernate: The actual ORM framework/engine that implements JPA rules under
 * the hood. It generates the SQL queries, opens database connections, and
 * converts ResultSet rows into Java objects automatically.
 *
 * - Why Hibernate over JDBC? 1. No boilerplate code (no manual Connection,
 * PreparedStatement, or ResultSet loops). 2. Database independent (switching
 * from PostgreSQL to MySQL only requires changing persistence.xml). 3.
 * Automatic table creation/updating via hibernate.hbm2ddl.auto. 4. Built-in
 * caching and automatic dirty checking (tracks object changes automatically).
 *
 * =============================================================================
 * ========================= 2. CONFIGURATION FILES EXPLAINED
 * =============================================================================
 * ========================= - pom.xml (Project Object Model): Maven's
 * dependency file. Lists hibernate-core and postgresql driver versions so Maven
 * downloads the required JAR files automatically into "Maven Dependencies".
 *
 * - persistence.xml (Located strictly at:
 * src/main/resources/META-INF/persistence.xml): JPA's configuration file. Holds
 * the <persistence-unit name="app"> containing database URL, username,
 * password, SQL dialect, and schema generation rules.
 *
 * =============================================================================
 * ========================= 3. CORE JPA INTERFACES, CLASSES & METHODS
 * (STEP-BY-STEP FLOW)
 * =============================================================================
 * ========================= Name | Type | Detailed Explanation
 * -----------------------------|-----------|-----------------------------------
 * ------------------------- Persistence | Class | Entry-point helper class that
 * locates META-INF/persistence.xml | | and reads your database configuration.
 * createEntityManagerFactory() | Method | Reads the named persistence-unit
 * ("app"), loads the DB driver, | | creates a connection pool, and
 * validates @Entity classes. EntityManagerFactory | Interface | Heavyweight
 * factory object created ONCE per application. | | Thread-safe; its job is to
 * produce EntityManager workers. createEntityManager() | Method | Spawns a
 * lightweight, single-use EntityManager session to | | perform CRUD operations
 * on the database. EntityManager | Interface | The primary worker interface.
 * Provides persist(), find(), | | merge(), remove(), and createQuery() to talk
 * to the DB. EntityTransaction | Interface | Manages database transactions so
 * changes happen safely as an | | all-or-nothing unit of work. getTransaction()
 * | Method | Retrieves the EntityTransaction controller from EntityManager.
 * begin() | Method | Opens a transaction. Required before persist, update, or
 * remove. commit() | Method | Flushes all pending SQL queries to the DB and
 * saves permanently. rollback() | Method | Cancels all changes in the current
 * transaction if an error occurs. persist(entity) | Method | Schedules a NEW
 * Java object to be inserted as a new table row. find(Class, primaryKey) |
 * Method | Searches the table by @Id. Returns the matching Java object, | | or
 * returns null if the ID does not exist in the database. merge(entity) | Method
 * | Copies changes from a detached (untracked) Java object back | | into a
 * managed entity so Hibernate updates the database row. remove(entity) | Method
 * | Schedules a managed entity object to be deleted from the table. | | (Note:
 * Object must be fetched via find() first before removing.) close() | Method |
 * Releases the EntityManager session or shuts down the factory | | to free
 * database connections and memory.
 *
 * =============================================================================
 * ========================= 4. HIBERNATE ENTITY LIFECYCLE STATES (VERY
 * IMPORTANT FOR INTERVIEWS)
 * =============================================================================
 * ========================= 1. Transient State: - A brand-new Java object
 * created using 'new Teaher(...)' that is NOT yet associated with an
 * EntityManager and has no row in the database.
 *
 * 2. Persistent (Managed) State: - An object passed to em.persist() or fetched
 * via em.find(). Hibernate actively tracks this object. Any setter call (e.g.,
 * t.setAge(32)) inside an open transaction automatically triggers an SQL UPDATE
 * on commit() — this feature is called "Dirty Checking".
 *
 * 3. Detached State: - An object that was once Persistent, but its
 * EntityManager was closed (em.close()). Changes made to it are no longer
 * tracked unless re-attached using em.merge(t).
 *
 * 4. Removed State: - A managed object passed to em.remove(t). Hibernate
 * executes an SQL DELETE upon et.commit().
 *
 * =============================================================================
 * ========================= 5. ESSENTIAL JPA ANNOTATIONS (USED IN ENTITY
 * CLASSES)
 * =============================================================================
 * ========================= Annotation | Detailed Explanation
 * -----------------------------|-----------------------------------------------
 * -------------------------
 * 
 * @Entity | Placed above a Java class to tell Hibernate this class maps to a DB
 * table. | Note: Every @Entity class MUST have a no-argument constructor.
 * 
 * @Table(name = "...") | Optional; sets the exact table name if different from
 * the class name.
 * 
 * @Id | Placed above a field to mark it as the table's Primary Key.
 * 
 * @GeneratedValue | Tells the DB/Hibernate to auto-generate primary key values
 * (e.g., | GenerationType.IDENTITY for auto-increment).
 * 
 * @Column(...) | Optional; customizes column name, length, nullable=false, or
 * unique=true.
 *
 * =============================================================================
 * ========================= 6. KEY HIBERNATE PROPERTIES IN persistence.xml
 * =============================================================================
 * ========================= Property | Detailed Explanation
 * -----------------------------|-----------------------------------------------
 * ------------------------- hibernate.dialect | Tells Hibernate which database
 * SQL syntax to generate (e.g., | org.hibernate.dialect.PostgreSQLDialect).
 * hibernate.hbm2ddl.auto | Controls automatic table schema management: | -
 * update : Creates table if missing; adds new columns if entity changes. | -
 * create : Drops existing table and recreates it fresh on every run. | -
 * validate : Checks if table matches entity; throws error if mismatched. | -
 * none : Does not touch table structure (safest for production).
 * hibernate.show_sql | When true, prints generated SQL statements in the
 * Eclipse console. hibernate.format_sql | When true, formats printed SQL
 * cleanly across multiple readable lines.
 * =============================================================================
 * =========================
 */
