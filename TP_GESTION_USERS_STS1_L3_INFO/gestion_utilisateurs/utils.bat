@echo off
cls
echo ----------------------------------------
echo      Gestion des utilisateurs Windows
echo ----------------------------------------

:: Définir le chemin de Python utilisé (à adapter si besoin)
set PYTHON="C:\Program Files\Python310\python.exe"

:: Vérifier si ttkbootstrap est installé
%PYTHON% -c "import ttkbootstrap" 2>nul
if %errorlevel% neq 0 (
    echo Module 'ttkbootstrap' non détecté. Installation...
    %PYTHON% -m pip install ttkbootstrap
)

:: Lancer le script
%PYTHON% gestion_utilisateurs.py

pause
