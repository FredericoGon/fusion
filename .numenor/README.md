# Númenor

This folder is managed by Númenor 0.5.0. Do not edit it: `numenor check` fails when it differs
from what the pinned kit version generates, and `numenor upgrade` rewrites it.

The kit's Maven profile lives between the `numenor:start` and `numenor:end` markers in `pom.xml`
and is kit-owned too. Put project-specific Maven settings outside that marked region.
