# PowerShell script to create a Word document for Product Service

$wordApp = New-Object -ComObject Word.Application
$wordApp.Visible = $false

# Create a new document
$doc = $wordApp.Documents.Add()
$selection = $wordApp.Selection

# Set document margins
$doc.PageSetup.TopMargin = 72
$doc.PageSetup.BottomMargin = 72
$doc.PageSetup.LeftMargin = 72
$doc.PageSetup.RightMargin = 72

# Title
$selection.Font.Size = 28
$selection.Font.Bold = $true
$selection.Font.Color = 0x0066cc
$selection.TypeText("Product Service - Comprehensive Description")
$selection.TypeParagraph()
$selection.TypeParagraph()

# Function to add heading
function Add-Heading {
    param([string]$heading, [int]$size = 16)
    $selection.Font.Size = $size
    $selection.Font.Bold = $true
    $selection.Font.Color = 0x003366
    $selection.TypeText($heading)
    $selection.TypeParagraph()
    $selection.TypeParagraph()
}

# Function to add body text
function Add-BodyText {
    param([string]$text)
    $selection.Font.Size = 11
    $selection.Font.Bold = $false
    $selection.Font.Color = 0x000000
    $selection.TypeText($text)
    $selection.TypeParagraph()
}

# Function to add bullet point
function Add-BulletPoint {
    param([string]$text)
    $selection.Font.Size = 11
    $selection.Font.Bold = $false
    $selection.Font.Color = 0x000000
    $selection.TypeText("• " + $text)
    $selection.TypeParagraph()
}

# Overview Section
Add-Heading "Overview" 16
Add-BodyText "The Product Service is a RESTful ASP.NET Core API (.NET 10) that manages product inventory with a clean layered architecture. It provides CRUD operations (Create, Read, Update, Delete) for products stored in a SQL Server database."
$selection.TypeParagraph()

# Architecture Layers Section
Add-Heading "Architecture Layers" 16

Add-Heading "1. Controller Layer (ProductsController)" 14
Add-BulletPoint "Handles HTTP requests and responses"
Add-BulletPoint "Routes: /api/products"
Add-BulletPoint "Depends on IProductService interface"
Add-BulletPoint "Uses DTOs for API contracts"
Add-BulletPoint "Returns appropriate HTTP status codes (200, 201, 204, 400, 404)"
$selection.TypeParagraph()

Add-Heading "2. Service Layer (IProductService & ProductService)" 14
Add-BulletPoint "Contains business logic"
Add-BulletPoint "Handles data transformation between DTOs and Models"
Add-BulletPoint "Manages error handling with KeyNotFoundException"
Add-BulletPoint "Depends on IProductRepository interface"
$selection.TypeParagraph()

Add-Heading "3. Repository Layer (IProductRepository & ProductRepository)" 14
Add-BulletPoint "Data access abstraction"
Add-BulletPoint "Encapsulates database operations"
Add-BulletPoint "Depends on AppDbContext (Entity Framework Core)"
$selection.TypeParagraph()

Add-Heading "4. Data Layer (AppDbContext)" 14
Add-BulletPoint "Entity Framework Core DbContext"
Add-BulletPoint "Maps to SQL Server database"
Add-BulletPoint "Connection string: LocalDB ProductDb"
$selection.TypeParagraph()

# Data Model Section
Add-Heading "Data Model" 16
Add-Heading "Product Entity" 14
Add-BulletPoint "ProductId (int) - Primary Key"
Add-BulletPoint "ProductName (string) - Required, 2-100 characters"
Add-BulletPoint "ProductPrice (decimal) - Price with decimal precision"
Add-BulletPoint "QuantityInHand (int) - Inventory quantity"
$selection.TypeParagraph()

# API Endpoints Section
Add-Heading "API Endpoints" 16
Add-BodyText "The Product Service exposes the following RESTful endpoints:"
$selection.TypeParagraph()

Add-BodyText "GET /api/products"
Add-BodyText "   Description: Retrieve all products"
Add-BodyText "   Status Code: 200 OK"
$selection.TypeParagraph()

Add-BodyText "GET /api/products/{id}"
Add-BodyText "   Description: Retrieve product by ID"
Add-BodyText "   Status Codes: 200 OK / 404 Not Found"
$selection.TypeParagraph()

Add-BodyText "POST /api/products"
Add-BodyText "   Description: Create new product"
Add-BodyText "   Status Codes: 201 Created / 400 Bad Request"
$selection.TypeParagraph()

Add-BodyText "PUT /api/products/{id}"
Add-BodyText "   Description: Update product"
Add-BodyText "   Status Codes: 204 No Content / 404 Not Found"
$selection.TypeParagraph()

Add-BodyText "DELETE /api/products/{id}"
Add-BodyText "   Description: Delete product"
Add-BodyText "   Status Codes: 204 No Content / 404 Not Found"
$selection.TypeParagraph()

# Key Features Section
Add-Heading "Key Features" 16
Add-BulletPoint "Clean Architecture - Separation of concerns with distinct layers"
Add-BulletPoint "Async/Await - All database operations are asynchronous"
Add-BulletPoint "DTOs - Request/Response objects for API contracts"
Add-BulletPoint "Dependency Injection - Loosely coupled components using DI"
Add-BulletPoint "Entity Framework Core - ORM for database operations"
Add-BulletPoint "Exception Handling - Middleware for global error handling"
Add-BulletPoint "Data Validation - Model state validation on requests"
Add-BulletPoint "Extension Methods - Clean mapping logic via extension methods"
$selection.TypeParagraph()

# Technologies Section
Add-Heading "Technologies & Dependencies" 16
Add-BulletPoint "Framework: ASP.NET Core (C# 14.0, .NET 10)"
Add-BulletPoint "Database: SQL Server (LocalDB)"
Add-BulletPoint "ORM: Entity Framework Core"
Add-BulletPoint "Architecture Pattern: Repository Pattern + Dependency Injection"
Add-BulletPoint "Configuration: appsettings.json (Development & Production)"
$selection.TypeParagraph()

# Database Connection Section
Add-Heading "Database Connection" 16
Add-BodyText "Server: (localdb)\MSSQLLocalDB"
Add-BodyText "Database: ProductDb"
Add-BodyText "Authentication: Integrated Security"
$selection.TypeParagraph()

# Running the Service Section
Add-Heading "Running the Service" 16
Add-BodyText "To start the application:"
$selection.TypeParagraph()
Add-BodyText "PowerShell Command:"
$selection.Font.Italic = $true
$selection.TypeText("dotnet run")
$selection.Font.Italic = $false
$selection.TypeParagraph()
$selection.TypeParagraph()

Add-BodyText "Default URLs:"
Add-BodyText "   HTTP:  http://localhost:5209"
Add-BodyText "   HTTPS: https://localhost:7248"
$selection.TypeParagraph()

# Project Structure Section
Add-Heading "Project Structure" 16
Add-BodyText "ProductService/"
Add-BodyText "├── Controllers/          # HTTP request handlers"
Add-BodyText "├── Services/             # Business logic"
Add-BodyText "├── Repositories/         # Data access layer"
Add-BodyText "├── Models/               # Domain entities"
Add-BodyText "├── DTO/                  # Data transfer objects"
Add-BodyText "├── Data/                 # Entity Framework context"
Add-BodyText "├── Mappings/             # DTO ↔ Model conversions"
Add-BodyText "├── Middleware/           # Exception handling"
Add-BodyText "├── Validators/           # Input validation"
Add-BodyText "├── Configurations/       # Settings"
Add-BodyText "└── Program.cs            # Dependency injection setup"
$selection.TypeParagraph()

# Conclusion
Add-Heading "Conclusion" 16
Add-BodyText "The Product Service is a well-structured, production-ready microservice following SOLID principles and clean architecture patterns. It demonstrates best practices in .NET development with proper separation of concerns, dependency injection, and asynchronous operations."
$selection.TypeParagraph()

# Save the document
$docPath = "C:\Users\msrinivasa\source\repos\ProductService\Product-Service-Documentation.docx"
$doc.SaveAs2([ref]$docPath)

Write-Host "Word document created successfully at: $docPath"

# Close the document and Word application
$doc.Close()
$wordApp.Quit()

[System.Runtime.InteropServices.Marshal]::ReleaseComObject($wordApp) | Out-Null
