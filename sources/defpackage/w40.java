package defpackage;

import java.io.File;
public final class w40 implements Runnable {
    public final byte a;
    public final j50 b;
    public final g50 c;
    public final File d;

    public w40(j50 j50Var, g50 g50Var, File file, byte b) {
        this.a = b;
        this.b = j50Var;
        this.c = g50Var;
        this.d = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.d;
        g50 g50Var = this.c;
        j50 j50Var = this.b;
        switch (b) {
            case 0:
                j50Var.g.C(g50Var.a, file);
                return;
            default:
                j50Var.g.C(g50Var.a, file);
                return;
        }
    }
}
