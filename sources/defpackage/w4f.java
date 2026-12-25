package defpackage;

import java.io.IOException;
public abstract class w4f {
    public static void a(kc3 kc3Var) {
        if (kc3Var != null) {
            try {
                kc3Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
