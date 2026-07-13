@echo off
echo Limpando caches locais do projeto...
if exist .gradle rmdir /s /q .gradle
if exist build rmdir /s /q build
if exist app\build rmdir /s /q app\build
echo Concluido. Abra novamente no Android Studio e execute Sync.
pause
