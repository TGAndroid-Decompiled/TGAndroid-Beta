package defpackage;
public final class w63 implements Runnable {
    public final byte a;
    public final c73 b;

    public w63(c73 c73Var, byte b) {
        this.a = b;
        this.b = c73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c73 c73Var = this.b;
        switch (b) {
            case 0:
                c73Var.a.invalidate();
                return;
            default:
                p8a p8aVar = c73Var.c;
                if (p8aVar.getParent() != null) {
                    if (c73Var.d) {
                        nm.F2(p8aVar);
                    } else {
                        try {
                            c73Var.b.removeView(p8aVar);
                        } catch (Exception unused) {
                        }
                    }
                    gz8 gz8Var = c73Var.q;
                    if (gz8Var != null) {
                        gz8Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
