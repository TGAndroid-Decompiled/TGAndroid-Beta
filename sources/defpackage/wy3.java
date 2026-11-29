package defpackage;

import java.io.IOException;
public abstract class wy3 {
    public static final xy3 a;

    static {
        try {
            a = new xy3();
        } catch (IOException e) {
            et3.f("Unable to open emoji.pack", e);
        }
    }
}
