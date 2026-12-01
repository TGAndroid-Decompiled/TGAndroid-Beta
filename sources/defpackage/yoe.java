package defpackage;

import java.io.IOException;
public final class yoe extends IOException {
    public yoe(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
