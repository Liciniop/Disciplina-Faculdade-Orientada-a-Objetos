@echo off
set DOWNLOADS_DIR=%USERPROFILE%\Downloads

SET PATH=^
%DOWNLOADS_DIR%;^
%DOWNLOADS_DIR%\PortableGit\bin;

start "" "%~dp0TortoiseGitProc.exe" /command:commit /path:%1
pause