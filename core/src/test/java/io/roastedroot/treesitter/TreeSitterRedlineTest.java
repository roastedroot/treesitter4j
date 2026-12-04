package io.roastedroot.treesitter;

import org.junit.jupiter.api.Test;
import run.endive.redline.experimental.api.internal.RedlineTarget;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class TreeSitterRedlineTest {

    @Test
    void usesNativeCode() {
        // the bytecode fallback gives the same results, so a broken native path would go unnoticed
        assumeTrue(RedlineTarget.detectHost().isPresent(), "Host is not a Redline target platform");
        assertTrue(TreeSitterModule.nativeProvider().isPresent(), "TreeSitter should run on Redline native code");
    }
}
