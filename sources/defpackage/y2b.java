package defpackage;
public final class y2b implements Runnable {
    public final byte a;
    public final a3b b;

    public y2b(a3b a3bVar, byte b) {
        this.a = b;
        this.b = a3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a3b a3bVar = this.b;
        switch (b) {
            case 0:
                a3bVar.b();
                return;
            case 1:
                a3bVar.a();
                return;
            default:
                t31 t31Var = a3bVar.d;
                c3b c3bVar = a3bVar.q;
                y2b y2bVar = a3bVar.p;
                t87 t87Var = a3bVar.b;
                if (!a3bVar.l) {
                    a3bVar.l = true;
                    t87Var.f((int) a3bVar.k, a3bVar.c(), true);
                    long j = c3bVar.g;
                    int i = c3bVar.a;
                    c3bVar.g = j + a3bVar.k;
                    es7.f(i).k(223, new Object[0]);
                    a3bVar.k = 0L;
                    es7.f(i).k(104, Long.valueOf(t87.B0(t87Var.k)), Integer.valueOf(t87Var.e1()), t87Var.k.reactions);
                }
                if (!a3bVar.m) {
                    a3bVar.m = true;
                    a3bVar.f.b = 5000L;
                    ol.r(y2bVar);
                    ol.e3(y2bVar, 5000L);
                    t31Var.k(true);
                    t31Var.w = y2bVar;
                }
                a3bVar.e.b.setText(a3bVar.d());
                return;
        }
    }
}
