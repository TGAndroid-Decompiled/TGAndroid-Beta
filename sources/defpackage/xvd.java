package defpackage;

import java.io.IOException;
public abstract class xvd {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            llb.h(e);
        }
    }
}
