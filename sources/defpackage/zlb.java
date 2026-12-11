package defpackage;

import java.io.IOException;
public abstract class zlb extends Exception {
    public final String a;

    public zlb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override
    public final String toString() {
        String str;
        String str2 = this.a;
        if (str2 != null) {
            str = j10.i("; request-id: ", str2);
        } else {
            str = "";
        }
        return j10.k(new StringBuilder(), super.toString(), str);
    }

    public zlb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
