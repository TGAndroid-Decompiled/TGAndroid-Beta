package defpackage;
public final class x2b implements Runnable {
    public final byte a;
    public final z2b b;

    public x2b(z2b z2bVar, byte b) {
        this.a = b;
        this.b = z2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z2b z2bVar = this.b;
        switch (b) {
            case 0:
                z2bVar.b();
                return;
            case 1:
                z2bVar.a();
                return;
            default:
                t31 t31Var = z2bVar.d;
                b3b b3bVar = z2bVar.q;
                x2b x2bVar = z2bVar.p;
                s87 s87Var = z2bVar.b;
                if (!z2bVar.l) {
                    z2bVar.l = true;
                    s87Var.f((int) z2bVar.k, z2bVar.c(), true);
                    long j = b3bVar.g;
                    int i = b3bVar.a;
                    b3bVar.g = j + z2bVar.k;
                    ds7.f(i).k(223, new Object[0]);
                    z2bVar.k = 0L;
                    ds7.f(i).k(104, Long.valueOf(s87.B0(s87Var.k)), Integer.valueOf(s87Var.e1()), s87Var.k.reactions);
                }
                if (!z2bVar.m) {
                    z2bVar.m = true;
                    z2bVar.f.b = 5000L;
                    ol.r(x2bVar);
                    ol.e3(x2bVar, 5000L);
                    t31Var.k(true);
                    t31Var.w = x2bVar;
                }
                z2bVar.e.b.setText(z2bVar.d());
                return;
        }
    }
}
