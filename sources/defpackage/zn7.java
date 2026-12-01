package defpackage;

import java.io.IOException;
public final class zn7 extends Exception {
    public final int a;

    public zn7(String str) {
        super(str);
        this.a = 13;
    }

    public zn7(String str, IOException iOException) {
        super(str, iOException);
        this.a = 29;
    }
}
