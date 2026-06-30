---
name: discuss
description: "Triggers the automated sequential Critic-Actor convergence loop to critique, refine, and verify implementation plans."
---

# Discuss Skill / Command

This skill registers the `/discuss` workflow trigger in the workspace. It runs an automated Critic-Actor loop to evaluate and verify implementation plans before final user approval.

## 🚀 How to Trigger

Type the command in the chat:
```text
/discuss [Your Task/Phase description]
```

## ⚙️ How it works
1. **Architect, Reviewer, and QA subagents** are instantiated sequentially.
2. They score the draft implementation blueprint from 0 to 100.
3. The blueprint must reach a **$\ge 99\%$ perfect score** (undergoing up to 5 loop iterations of automated critique and revision).
4. Runs `./gradlew runData` to verify compilation and assets before presenting the final verified plan.
