package defpackage;

import java.io.IOException;
public abstract class ztd {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            wtb.m(e);
        }
    }
}
