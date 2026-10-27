# PipeGuard

Static security scanner for Dockerfiles and GitHub Actions workflows.
It catches risky patterns before they reach your CI/CD pipeline and explains
each finding with the real incident behind it.

## The idea

Linters like Hadolint already catch many Dockerfile issues.
PipeGuard focuses on the *why*: every rule is tied to a documented attack,
so a finding isn't just "bad practice", it's "this is how company X got breached".

Example: `RUN curl https://... | sh` downloads a script and executes it blindly.
HTTPS protects the transfer, not the content. If the source is compromised,
attacker code runs inside your image as root. This is what happened in the
Codecov breach (2021).

## Planned output

```
examples/vulnerable/Dockerfile
  L1  MEDIUM  Unpinned base image: python:latest
  L2  HIGH    Secret hardcoded in ENV: API_KEY
  L5  HIGH    Remote script piped to shell (ref: Codecov, 2021)
  --  MEDIUM  No USER instruction: container runs as root
```

## Roadmap

- [ ] **v0.1** — Dockerfile parser, 5 rules, text output, tests
- [ ] **v0.3** — 10 rules, severity levels, JSON output
- [ ] **v0.5** — PipeGuard in its own Docker image, CI pipeline, SARIF output
- [ ] **v1.0** — GitHub Actions rules, reusable GitHub Action, findings in the GitHub Security tab

## Status

Design phase. Rules and threat research: [`docs/rules.md`](docs/rules.md)
