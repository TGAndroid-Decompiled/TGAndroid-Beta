package defpackage;
public final class xz7 implements Runnable {
    public final byte a;
    public final o08 b;
    public final p08 c;

    public xz7(o08 o08Var, p08 p08Var, byte b) {
        this.a = b;
        this.b = o08Var;
        this.c = p08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p08 p08Var = this.c;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.F0(p08Var.g);
                return;
            case 1:
                o08Var.F0(p08Var.h);
                return;
            case 2:
                o08Var.F0(p08Var.d);
                return;
            default:
                o08Var.getClass();
                if (!p08Var.j) {
                    p08Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        j08 j08Var = o08Var.b[i].h;
                        if (j08Var != null) {
                            j08Var.j3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
