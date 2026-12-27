package defpackage;

import java.io.IOException;
public abstract class vyf {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            zwd.j(e);
        }
    }
}
