@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    https://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM

@if "%DEBUG%"=="" @echo off
@setlocal

set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.
@setlocal enableextensions
@for /F "usebackq delims=" %%A in ("%DIRNAME%mvnw.cmd") do set "APP_HOME=%%~dpA"

@REM Resolve any "." and ".." in APP_HOME to make it shorter.
for %%A in ("%APP_HOME%") do set APP_HOME=%%~dpnA
if "%DIRNAME%"=="" set DIRNAME=%APP_HOME%

@if not "%JAVA_HOME%"=="" goto findJavaFromJavaHome

set JAVA_EXE=java.exe
%JAVA_EXE% -version >nul 2>&1
if %ERRORLEVEL% equ 0 goto execute

echo.
echo ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH.
echo.
echo Please set the JAVA_HOME variable in your environment to match the
echo location of your Java installation.

goto fail

:findJavaFromJavaHome
set JAVA_HOME=%JAVA_HOME:"=%
set JAVA_EXE=%JAVA_HOME%/bin/java.exe

if exist "%JAVA_EXE%" goto execute

echo.
echo ERROR: JAVA_HOME is set to an invalid directory: %JAVA_HOME%
echo.
echo Please set the JAVA_HOME variable in your environment to match the
echo location of your Java installation.

goto fail

:execute
@setlocal

set MAVEN_JAVA_OPTS=%MAVEN_JAVA_OPTS%
if "%MAVEN_JAVA_OPTS%"=="" set MAVEN_JAVA_OPTS=-Xmx1024M

"%JAVA_EXE%" ^
  %MAVEN_JAVA_OPTS% ^
  -classpath "%MAVEN_HOME%\boot\plexus-classworlds-*" ^
  "-Dclassworlds.conf=%MAVEN_HOME%\bin\m2.conf" ^
  "-Dmaven.home=%MAVEN_HOME%" ^
  "-Dmaven.multiModuleProjectDirectory=%DIRNAME%" ^
  org.codehaus.plexus.classworlds.launcher.Launcher %*

if %ERRORLEVEL% equ 0 goto mainEnd

:fail
rem Set variable MAVEN_HOME for your script and then the shell will execute the batch file
setlocal enableextensions
for /F "usebackq delims=" %%A in ("%DIRNAME%mvnw.cmd") do set "APP_HOME=%%~dpA"
set MAVEN_HOME=%APP_HOME%

exit /b 1

:mainEnd
if "%OS%"=="Windows_NT" endlocal & endlocal & exit /b %ERRORLEVEL%
exit /b %ERRORLEVEL%
