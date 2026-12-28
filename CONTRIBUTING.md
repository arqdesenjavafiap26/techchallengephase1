# Contributing Guide

This guide defines how the team collaborates on this repository. The commit history **is part of the Tech Challenge evaluation**, including commit frequency, atomic commits, clear commit messages, and individual contributions. Following these guidelines is therefore also part of the grading criteria.

## 1. Initial Setup (Once Per Machine)

Each team member must configure Git with their **own name and email address**. The email address must match the one associated with their GitHub account so that commits are properly attributed to their profile.

```bash
git config --global user.name  "Your Full Name"
git config --global user.email "your-github-email@example.com"
git config --global pull.rebase true # avoids unnecessary merge commits when pulling
```

Verify your configuration by running `git config user.name` and `git config user.email` from within the repository.

> Do not commit using the group's shared account. Commits made under that account cannot be attributed to any individual team member.

## 2. Branches

| Branch | Purpose |
|---|---|
| `main` | Stable branch. Must always compile and pass all tests. |
| `feature/<short-description>` | New functionality. Example: `feature/user-registration`. |
| `fix/<short-description>` | Bug fixes. Example: `fix/address-mapping`. |
| `docs/<short-description>` | Documentation changes only. Example: `docs/docker-readme`. |
| `chore/<short-description>` | Build, dependencies, and configuration changes. Example: `chore/docker-compose`. |
| `test/<short-description>` | Test-related changes only. Example: `test/user-service`. |

Keep branches **short-lived**, ideally lasting from a few hours to a few days. Long-lived branches increase the likelihood of merge conflicts.

## 3. Commits

### Commit Message Convention (Conventional Commits)

```text
<type> <optional-scope> <imperative subject, up to 72 characters>

<optional body: what and why, not how>
```

| Type | When to Use |
|---|---|
| `feat` | New functionality |
| `fix` | Bug fixes |
| `docs` | Documentation changes only |
| `test` | Adding or modifying tests |
| `refactor` | Code changes that do not alter behavior |
| `chore` | Build, dependencies, configuration, and auxiliary files |
| `style` | Formatting changes with no impact on logic |

**Rules:**

- Write the subject in the **imperative mood** and use lowercase: `add`, `fix`, `remove` (not `added`, `fixing`).
- Do not add a period at the end of the subject.
- **One commit = one logical change.** The project must compile after every commit.
- Avoid vague messages such as `adjustments`, `test`, `wip`, `final2`, or `here we go again`.

**Good examples:**

```text
feat: add user registration endpoint
feat: validate email uniqueness during registration
fix: correct street column mapping
test: cover password change with an incorrect current password
docs: document docker compose setup in readme
chore: add multi-stage build dockerfile
refactor: extract dto mapping into a mapper class
```

### Ideal Commit Size

If your commit message requires the word "and" to describe the changes (e.g., "add entity **and** controller **and** tests"), the changes probably belong in two or three separate commits.

## 4. Pull Requests

1. Open a PR from your branch into `main` and complete the PR template.
2. Request a review from **at least one** other team member.
3. The reviewer must verify that the project compiles, all tests pass, the package structure follows the project's conventions, no unnecessary files are being committed, and documentation has been updated when necessary.
4. Use **Squash and merge** only when the branch contains poorly structured commits. Otherwise, prefer **Rebase and merge** or **Create a merge commit** to preserve individual authorship and commit history.
5. Delete the branch after merging.

## 5. Files That Must Never Be Committed

- `target/`, `.idea/`, `*.iml`, `.DS_Store`
- `.env` (only `.env.example` should be committed, without real credentials)
- Passwords, tokens, or secret keys

If an unintended file has already been committed, **do not** rewrite the history using `push --force` on `main`. Remove it from version control using `git rm --cached <file>`, update `.gitignore`, and create a new commit.
