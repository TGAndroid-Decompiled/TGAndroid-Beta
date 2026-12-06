package defpackage;

import java.io.File;
public final class y30 implements Runnable {
    public final byte a;
    public final k40 b;
    public final i40 c;

    public y30(k40 k40Var, i40 i40Var, int i) {
        this.a = (byte) 4;
        this.b = k40Var;
        this.c = i40Var;
    }

    @Override
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                k40 k40Var = this.b;
                i40 i40Var = this.c;
                k40Var.g.G(i40Var.a, i40Var.b);
                return;
            case 1:
                k40 k40Var2 = this.b;
                i40 i40Var2 = this.c;
                fj2 fj2Var = k40Var2.g;
                long j = i40Var2.a;
                fj2Var.getClass();
                return;
            case 2:
                k40 k40Var3 = this.b;
                i40 i40Var3 = this.c;
                k40Var3.g.G(i40Var3.a, i40Var3.b);
                return;
            case 3:
                k40 k40Var4 = this.b;
                i40 i40Var4 = this.c;
                fj2 fj2Var2 = k40Var4.g;
                long j2 = i40Var4.a;
                fj2Var2.getClass();
                return;
            default:
                k40 k40Var5 = this.b;
                i40 i40Var5 = this.c;
                fj2 fj2Var3 = k40Var5.g;
                long j3 = i40Var5.a;
                synchronized (((x30) fj2Var3.c).c) {
                    file = (File) ((x30) fj2Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((x30) fj2Var3.c).a.post(new w30(fj2Var3, j3, (is6) fj2Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public y30(k40 k40Var, i40 i40Var, long j, long j2, byte b) {
        this.a = b;
        this.b = k40Var;
        this.c = i40Var;
    }

    public y30(k40 k40Var, i40 i40Var, Exception exc) {
        this.a = (byte) 3;
        this.b = k40Var;
        this.c = i40Var;
    }
}
