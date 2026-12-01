package defpackage;

import java.io.IOException;
public final class xoe extends IOException {
    public xoe(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
