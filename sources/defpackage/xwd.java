package defpackage;

import java.io.IOException;
public abstract class xwd {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            nmb.h(e);
        }
    }
}
