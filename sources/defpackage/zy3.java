package defpackage;

import java.io.IOException;
public abstract class zy3 {
    public static final az3 a;

    static {
        try {
            a = new az3();
        } catch (IOException e) {
            dt3.f("Unable to open emoji.pack", e);
        }
    }
}
