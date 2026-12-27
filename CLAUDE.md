## Coding standards

The project's standards are in `docs/coding-standards.md`, which links to the kit pages. Read it before you write code.

Run `npm run check` before you finish, and fix every failure it reports. Do not cut its output with `tail`, `grep` or a redirect to a file; it is already short. Read the check log it names when you need more.

Never loosen the standard to make a check pass: do not edit `.numenor/`, grow a baseline, add an ignore or relax a rule. Do not run `numenor approve-loosening`; only a human decides to loosen.

## Fast checks while you work

`npm run check` takes about a minute. Before that, run the steps you need on their own:

- Format only the files you add: `./mvnw -B -q -Pnumenor spotless:apply -DspotlessFiles='<regex of the paths>'`. Without `-DspotlessFiles` it also reformats the legacy files in the format baseline.
- Lint: `./mvnw -B -Pnumenor checkstyle:check` ignores the baseline, so it always exits with an error for the old violations in `.numenor-baseline/lint.json`. Look only for the files you changed in its output.
- Test: `./mvnw -B -Pnumenor test -Dtest='<classes>'`. Add `NumenorArchitectureTest` to check the layers.

New classes go in `core`, `adapters` or `entrypoints`, never in the legacy packages.
