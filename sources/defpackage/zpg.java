package defpackage;

import java.io.IOException;
public abstract class zpg {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            wte.l(e);
        }
    }
}
