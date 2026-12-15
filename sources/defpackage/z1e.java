package defpackage;

import java.io.IOException;
public abstract class z1e {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            irb.c(e);
        }
    }
}
