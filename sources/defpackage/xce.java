package defpackage;

import java.io.IOException;
public abstract class xce {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            nhc.n(e);
        }
    }
}
