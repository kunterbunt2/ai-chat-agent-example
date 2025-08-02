@echo off
echo Starting GPU monitoring... Press Ctrl+C to stop
echo.
:loop
cls
nvidia-smi
timeout /t 1 /nobreak > nul
goto loop

