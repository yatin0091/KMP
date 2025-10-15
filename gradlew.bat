@ECHO OFF
@IF EXIST "%USERPROFILE%\scoop\apps\gradle\current\bin\gradle.bat" (
  CALL "%USERPROFILE%\scoop\apps\gradle\current\bin\gradle.bat" %*
) ELSE IF EXIST "%GRADLE_HOME%\bin\gradle.bat" (
  CALL "%GRADLE_HOME%\bin\gradle.bat" %*
) ELSE (
  ECHO Gradle is not installed on this system.
  EXIT /B 1
)
