package defpackage;

import java.io.IOException;
public final class yrh extends IOException {
    public yrh(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
