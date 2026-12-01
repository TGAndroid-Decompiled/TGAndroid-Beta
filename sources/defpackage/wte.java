package defpackage;

import java.io.IOException;
public final class wte extends IOException {
    public wte(java.lang.String r3, java.lang.IndexOutOfBoundsException r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wte.<init>(java.lang.String, java.lang.IndexOutOfBoundsException):void");
    }

    public wte(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }
}
