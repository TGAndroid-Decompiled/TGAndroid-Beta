package defpackage;

import java.io.IOException;
public final class xpe extends IOException {
    public xpe(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
