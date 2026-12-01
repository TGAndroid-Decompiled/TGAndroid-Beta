package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class vu9 implements Runnable {
    public final byte a;
    public final av9 b;

    public vu9(av9 av9Var, byte b) {
        this.a = b;
        this.b = av9Var;
    }

    @Override
    public final void run() {
        zu9 zu9Var;
        byte b = this.a;
        av9 av9Var = this.b;
        switch (b) {
            case 0:
                av9Var.Q = null;
                av9Var.J();
                return;
            default:
                boolean z = av9Var.w;
                if (!z) {
                    iw9 iw9Var = av9Var.O;
                    if (iw9Var != null) {
                        if (av9Var.P) {
                            av9Var.P = false;
                            j01 j01Var = iw9Var.e;
                            Objects.requireNonNull(j01Var);
                            iw9Var.b.post(new sz0(j01Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    av9Var.P = false;
                    if (!z && iw9Var == null) {
                        if (!av9Var.G) {
                            av9Var.G = true;
                            gl.d3(new ad6(av9Var, (byte) 3));
                        }
                        iw9 iw9Var2 = new iw9(av9Var.e, av9Var.f, av9Var.k(), new yu9(av9Var));
                        av9Var.O = iw9Var2;
                        hw9 hw9Var = av9Var.U;
                        if (hw9Var != null) {
                            zu9Var = new zu9(av9Var, hw9Var);
                        } else {
                            zu9Var = null;
                        }
                        av9Var.V = zu9Var;
                        iw9Var2.l(zu9Var, null);
                        iw9 iw9Var3 = av9Var.O;
                        float f = av9Var.H;
                        iw9Var3.getClass();
                        iw9Var3.b.post(new gt(iw9Var3, f, (byte) 5));
                        av9Var.O.k(a.o());
                        iw9 iw9Var4 = av9Var.O;
                        iw9Var4.getClass();
                        iw9Var4.b.post(new xu9(iw9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
