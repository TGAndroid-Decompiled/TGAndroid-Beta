package defpackage;

import java.io.IOException;
public class y68 extends IOException {
    public final boolean a;
    public final byte b;

    public y68(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static y68 a(String str, Exception exc) {
        return new y68(str, exc, true, 1);
    }

    public static y68 b(String str, Exception exc) {
        return new y68(str, exc, true, 4);
    }

    public static y68 c(String str) {
        return new y68(str, null, true, 8);
    }

    public static y68 d(String str) {
        return new y68(str, null, false, 1);
    }

    @Override
    public String getMessage() {
        String str;
        String message = super.getMessage();
        if (message != null) {
            str = message.concat(" ");
        } else {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return ss9.k(sb, this.b, "}");
    }
}
