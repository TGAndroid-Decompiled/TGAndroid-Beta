package defpackage;
public final class z6b implements Runnable {
    public final byte a;
    public final b7b b;

    public z6b(b7b b7bVar, byte b) {
        this.a = b;
        this.b = b7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b7b b7bVar = this.b;
        switch (b) {
            case 0:
                b7bVar.b();
                return;
            case 1:
                b7bVar.a();
                return;
            default:
                e41 e41Var = b7bVar.d;
                d7b d7bVar = b7bVar.q;
                z6b z6bVar = b7bVar.p;
                ab7 ab7Var = b7bVar.b;
                if (!b7bVar.l) {
                    b7bVar.l = true;
                    ab7Var.f((int) b7bVar.k, b7bVar.c(), true);
                    long j = d7bVar.g;
                    int i = d7bVar.a;
                    d7bVar.g = j + b7bVar.k;
                    rv7.f(i).k(225, new Object[0]);
                    b7bVar.k = 0L;
                    rv7.f(i).k(106, Long.valueOf(ab7.B0(ab7Var.k)), Integer.valueOf(ab7Var.f1()), ab7Var.k.reactions);
                }
                if (!b7bVar.m) {
                    b7bVar.m = true;
                    b7bVar.f.b = 5000L;
                    bm.r(z6bVar);
                    bm.g3(z6bVar, 5000L);
                    e41Var.k(true);
                    e41Var.w = z6bVar;
                }
                b7bVar.e.b.setText(b7bVar.d());
                return;
        }
    }
}
