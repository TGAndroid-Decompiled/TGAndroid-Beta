package defpackage;

import java.io.IOException;
public final class wpe extends IOException {
    public wpe(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
