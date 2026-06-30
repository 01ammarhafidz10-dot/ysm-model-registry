---
name: git-safe-compiler
description: "Orchestrates local compilation verification checks utilizing the portable project JDK path, monitors terminal return codes, and executes automatic Git rollback loops if the compilation fails."
---
# Execution Protocols
* **Binary Delegation:** Instead of typing long terminal commands, invoke the local script file path directly: `.agents/skills/git-safe-compiler/compiler.sh`.
* **State Rollback:** If the return code from the script execution is non-zero, immediately abort further chain modifications and present the compiler exception report to the user.
