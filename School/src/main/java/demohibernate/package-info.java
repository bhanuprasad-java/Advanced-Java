package demohibernate;

/*
 * Those red lines in your Eclipse console are not errors—they are standard INFO
 * and WARN startup messages printed by Hibernate's logging system. /*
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
