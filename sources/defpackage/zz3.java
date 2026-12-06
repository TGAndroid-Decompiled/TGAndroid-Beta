package defpackage;

import java.io.IOException;
public abstract class zz3 {
    public static final a04 a;

    static {
        try {
            a = new a04();
        } catch (IOException e) {
            du3.e("Unable to open emoji.pack", e);
        }
    }
}
