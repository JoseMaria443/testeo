@echo off
REM Archivo de ejecución rápida para Windows (PowerShell)

echo ====================================
echo Tests de Carrito - DemoBlaze
echo ====================================
echo.

echo Selecciona una opción:
echo.
echo 1. Ejecutar TODOS los tests
echo 2. Ejecutar TC-CART-01 (Agregar producto)
echo 3. Ejecutar TC-CART-02 (Múltiples productos)
echo 4. Ejecutar TC-CART-03 (Eliminar producto)
echo 5. Ejecutar TC-CART-04 (Persistencia)
echo 6. Solo compilar (sin ejecutar)
echo 7. Limpiar y compilar
echo.

set /p option="Ingresa tu opción (1-7): "

cd c:\Users\chema\Desktop\testeo

if "%option%"=="1" (
    echo Ejecutando todos los tests...
    mvn clean test
) else if "%option%"=="2" (
    echo Ejecutando TC-CART-01...
    mvn clean test -Dtest=CartTests#testTC_CART_01_AddProduct
) else if "%option%"=="3" (
    echo Ejecutando TC-CART-02...
    mvn clean test -Dtest=CartTests#testTC_CART_02_AddMultipleProducts
) else if "%option%"=="4" (
    echo Ejecutando TC-CART-03...
    mvn clean test -Dtest=CartTests#testTC_CART_03_DeleteProduct
) else if "%option%"=="5" (
    echo Ejecutando TC-CART-04...
    mvn clean test -Dtest=CartTests#testTC_CART_04_CartPersistence
) else if "%option%"=="6" (
    echo Compilando...
    mvn clean compile
) else if "%option%"=="7" (
    echo Limpiando y compilando...
    mvn clean compile -U
) else (
    echo Opción no válida
)

pause
