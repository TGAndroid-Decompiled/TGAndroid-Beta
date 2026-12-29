package defpackage;

import java.io.File;
public final class y40 implements Runnable {
    public final byte a;
    public final j50 b;
    public final g50 c;

    public y40(j50 j50Var, g50 g50Var, int i) {
        this.a = (byte) 4;
        this.b = j50Var;
        this.c = g50Var;
    }

    @Override
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                j50 j50Var = this.b;
                g50 g50Var = this.c;
                c57 c57Var = j50Var.g;
                long j = g50Var.a;
                c57Var.getClass();
                return;
            case 1:
                j50 j50Var2 = this.b;
                g50 g50Var2 = this.c;
                j50Var2.g.B(g50Var2.a, g50Var2.b);
                return;
            case 2:
                j50 j50Var3 = this.b;
                g50 g50Var3 = this.c;
                j50Var3.g.B(g50Var3.a, g50Var3.b);
                return;
            case 3:
                j50 j50Var4 = this.b;
                g50 g50Var4 = this.c;
                c57 c57Var2 = j50Var4.g;
                long j2 = g50Var4.a;
                c57Var2.getClass();
                return;
            default:
                j50 j50Var5 = this.b;
                g50 g50Var5 = this.c;
                c57 c57Var3 = j50Var5.g;
                long j3 = g50Var5.a;
                synchronized (((v40) c57Var3.c).c) {
                    file = (File) ((v40) c57Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((v40) c57Var3.c).a.post(new u40(c57Var3, j3, (mv6) c57Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public y40(j50 j50Var, g50 g50Var, long j, long j2, byte b) {
        this.a = b;
        this.b = j50Var;
        this.c = g50Var;
    }

    public y40(j50 j50Var, g50 g50Var, Exception exc) {
        this.a = (byte) 3;
        this.b = j50Var;
        this.c = g50Var;
    }
}
