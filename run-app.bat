@echo off
setlocal

pushd "%~dp0"

call mvn javafx:run

if errorlevel 1 (
  echo.
  echo Build failed. Check the output above.
) else (
  echo.
  echo App exited.
)

popd
pause
