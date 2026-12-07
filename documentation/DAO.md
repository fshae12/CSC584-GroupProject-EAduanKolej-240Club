# E-Aduan Kolej — DAO Documentation

## 1. Overview
The Data Access Object (DAO) classes manage database operations between the JavaBeans and the Apache Derby database.

All DAO classes in: `com.eaduan.dao`
Related packages:
- `com.eaduan.model` — JavaBean classes
- `com.eaduan.util` — Database connection
- `com.eaduan.test` — Database and DAO testing

## 2. AdminDAO
Manages administrator authentication.
| Method | Return Type | Description |
|---|---|---|
| authenticateAdmin(AdminBean adminBean) | String | Validates admin email and password |

## 3. StudentDAO
Manages student registration, authentication and profile information.
| Method | Return Type | Description |
|---|---|---|
| registerStudent(StudentBean studentBean) | String | Registers a new student |
| authenticateStudent(StudentBean studentBean) | String | Validates student login |
| getStudentById(int studentId) | StudentBean | Retrieves student profile |
| updateStudent(StudentBean studentBean) | String | Updates student profile |

## 4. TechnicianDAO
Manages technician authentication.
| Method | Return Type | Description |
|---|---|---|
| authenticateTechnician(TechnicianBean technicianBean) | String | Validates technician login |

## 5. TicketDAO
Manages complaint records and CRUD operations.
| Method | Return Type | Description |
|---|---|---|
| createTicket(TicketBean ticketBean) | String | Creates a new complaint |
| getTicketsByStudentId(int studentId) | List of TicketBean | Retrieves complaints submitted by a student |
| getAllTickets() | List of TicketBean | Retrieves all complaints |
| getTicketsByDepartmentId(int departmentId) | List of TicketBean | Retrieves complaints by department |
| getTicketById(int ticketId) | TicketBean | Retrieves a specific complaint |
| updateTicketStatus(int ticketId, int technicianId, int statusId) | String | Updates complaint status and technician information |
| deleteTicket(int ticketId) | String | Deletes a complaint |

### Ticket Status
| Status ID | Status Name |
|---|---|
| 1 | Pending |
| 2 | In Progress |
| 3 | Resolved |

Important notes:
- New complaints are automatically assigned Pending status.
- The creation date is auto because using timestamp.
- The technician ID can be null before a technician handles the complaint.
- The resolved date is recorded when the status changes to Resolved.
- The resolved date is cleared when the status changes to In Progress.
- Technicians can update the status to In Progress or Resolved.

## 6. CategoryDAO
Retrieves available complaint categories.
| Method | Return Type | Description |
|---|---|---|
| getAllCategories() | List of CategoryBean | Retrieves all complaint categories |

## 7. DepartmentDAO
Retrieves available departments.
| Method | Return Type | Description |
|---|---|---|
| getAllDepartments() | List of DepartmentBean | Retrieves all departments |

## 8. RoomDAO
Retrieves student's rooms. (dropdown)
| Method | Return Type | Description |
|---|---|---|
| getAllRooms() | List of RoomBean | Retrieves all hostel rooms |

## 9. StatusDAO
Retrieves available complaint statuses.
| Method | Return Type | Description |
|---|---|---|
| getAllStatus() | List of StatusBean | Retrieves all complaint statuses |

## 10. User Roles and Access Permissions
| Function | Student | Technician | Admin |
|---|---|---|---|
| Login | Yes | Yes | Yes |
| Student registration | Yes | No | No |
| Update own profile | Yes | No | No |
| Create complaint | Yes | No | No |
| View own complaints | Yes | No | No |
| View department complaints | No | Yes | No |
| View all complaints | No | No | Yes |
| Update complaint status | No | Yes | No |
| Delete complaint | No | No | Yes |
Access permissions must be validated in the Servlet before calling the DAO methods.

## 11. DAO Return Values
| Return Value | Meaning |
|---|---|
| SUCCESS | Operation completed successfully |
| DATABASE_ERROR | A database error occurred |
| Invalid email or password | Authentication failed |
| Invalid status | Unsupported complaint status |
| Other failure messages | Requested operation failed |
| null | Record not found or database error |
| Empty list | No records found or database error |

## 12. Important Notes for Team Members

- Use the existing JavaBean and DAO classes.
- Do not create duplicate database connection classes.
- Do not change database column names or DAO method names without informing the team.
- Technicians must only update complaints within their own department.
- Validate form inputs before calling DAO methods.
- Refer to database/README.md for database setup instructions.
