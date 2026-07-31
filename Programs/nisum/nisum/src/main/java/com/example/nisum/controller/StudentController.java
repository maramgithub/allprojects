package com.example.nisum.controller;

                    import com.example.nisum.dto.StudentResponse;
                    import io.swagger.v3.oas.annotations.Operation;
                    import io.swagger.v3.oas.annotations.Parameter;
                    import io.swagger.v3.oas.annotations.responses.ApiResponse;
                    import io.swagger.v3.oas.annotations.responses.ApiResponses;
                    import org.springframework.http.ResponseEntity;
                    import org.springframework.web.bind.annotation.*;

                    @RestController
                    @RequestMapping("/students")
                    public class StudentController {

                        @Operation(
                                description = "Retrieve a student's details using their ID"
                        )
                        @ApiResponses(value = {
                                @ApiResponse(
                                        responseCode = "200",
                                        description = "Student details retrieved successfully"
                                ),
                                @ApiResponse(
                                        responseCode = "400",
                                        description = "Invalid student ID supplied"
                                ),
                                @ApiResponse(
                                        responseCode = "500",
                                        description = "Internal server error"
                                )
                        })
                        @GetMapping("/{id}")
                        public ResponseEntity<StudentResponse> getStudent(
                                @Parameter(
                                        description = "Student ID",
                                        example = "101",
                                        required = true
                                )
                                @PathVariable Long id) {

                                if (id <= 0) {
                                    throw new IllegalArgumentException("Invalid student ID");
                                }

                                StudentResponse response =
                                        new StudentResponse(id, "John", "Java");

                                return ResponseEntity.ok(response);
                        }
                    }