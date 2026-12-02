package defpackage;
public final class wi9 implements as7 {
    public final int a;
    public final t2b b;
    public final pi9 c;
    public ui9 d;
    public boolean e;

    public wi9(int i, long j) {
        this.a = i;
        t2b t2bVar = new t2b(i, 0L, false);
        this.b = t2bVar;
        t2bVar.p = j;
        pi9 pi9Var = new pi9(i, j, new lm7(this, (byte) 28));
        pi9Var.y = true;
        this.c = pi9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        es7.f(this.a).b(this, es7.H3);
        this.b.a();
        this.c.o(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        es7.f(this.a).n(this, es7.H3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ui9 ui9Var;
        if (i == es7.H3 && objArr[1] == this.b && (ui9Var = this.d) != null) {
            ui9Var.run();
        }
    }
}
