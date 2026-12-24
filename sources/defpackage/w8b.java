package defpackage;
public final class w8b implements Runnable {
    public final byte a;
    public final y8b b;

    public w8b(y8b y8bVar, byte b) {
        this.a = b;
        this.b = y8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y8b y8bVar = this.b;
        switch (b) {
            case 0:
                y8bVar.b();
                return;
            case 1:
                y8bVar.a();
                return;
            default:
                b41 b41Var = y8bVar.d;
                a9b a9bVar = y8bVar.q;
                w8b w8bVar = y8bVar.p;
                fc7 fc7Var = y8bVar.b;
                if (!y8bVar.l) {
                    y8bVar.l = true;
                    fc7Var.f((int) y8bVar.k, y8bVar.c(), true);
                    long j = a9bVar.g;
                    int i = a9bVar.a;
                    a9bVar.g = j + y8bVar.k;
                    xw7.f(i).k(228, new Object[0]);
                    y8bVar.k = 0L;
                    xw7.f(i).k(106, Long.valueOf(fc7.E0(fc7Var.k)), Integer.valueOf(fc7Var.i1()), fc7Var.k.reactions);
                }
                if (!y8bVar.m) {
                    y8bVar.m = true;
                    y8bVar.f.b = 5000L;
                    bm.r(w8bVar);
                    bm.h3(w8bVar, 5000L);
                    b41Var.k(true);
                    b41Var.w = w8bVar;
                }
                y8bVar.e.b.setText(y8bVar.d());
                return;
        }
    }
}
