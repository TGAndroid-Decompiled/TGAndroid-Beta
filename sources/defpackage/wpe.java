package defpackage;

import java.io.IOException;
public abstract class wpe {
    public static void a(l93 l93Var) {
        if (l93Var != null) {
            try {
                l93Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
