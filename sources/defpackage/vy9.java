package defpackage;

import java.util.ArrayList;
public final class vy9 implements Runnable {
    public final byte a;
    public final xy9 b;

    public vy9(xy9 xy9Var, byte b) {
        this.a = b;
        this.b = xy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xy9 xy9Var = this.b;
        switch (b) {
            case 0:
                xy9Var.o = false;
                xy9Var.l = false;
                return;
            case 1:
                xy9Var.o = false;
                return;
            case 2:
                xy9Var.k();
                return;
            case 3:
                xy9Var.g(false);
                return;
            default:
                if (!xy9Var.o) {
                    xy9Var.o = true;
                    ArrayList arrayList = new ArrayList(xy9Var.j);
                    pj7 a0 = pj7.a0(xy9Var.a);
                    a0.a.b(new is9(xy9Var, a0, arrayList, (byte) 7));
                    return;
                }
                return;
        }
    }
}
