package org.boostmedia;

import java.nio.file.Path;

record Command(Option option, Path file, boolean useStdin) {}
