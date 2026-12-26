# Adopt Númenor, with the hexagonal pattern as the target layout

This project adopts the Númenor coding-standards kit for Java. The kit's pages and tool presets
are committed under `.numenor/`, with the kit's Maven profile between the `numenor:start` and
`numenor:end` markers in `pom.xml`. `npm run check` runs Spotless, Error Prone with NullAway,
Checkstyle, ArchUnit and the project's tests.

The target layout is the hexagonal pattern under `com.demo.fusion`: `com.demo.fusion.core`,
`com.demo.fusion.adapters` and `com.demo.fusion.entrypoints`, with dependencies pointing inwards.
Adoption moved no existing code. Files outside the layers are legacy modules, listed in
`numenor.json`.

Existing violations are held by a ratchet: they are recorded as baselines that can only shrink.
The check fails on a stale entry, on a new module outside the layers, and on any loosening
compared with the base branch.

## Starting baseline

- Lint: 31 violations in `.numenor-baseline/lint.json`
- Format: 26 unformatted files in `.numenor-baseline/format.json`
- Architecture: 27 legacy modules
