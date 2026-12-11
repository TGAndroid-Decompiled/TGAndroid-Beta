package defpackage;
public final class zk9 implements nu7 {
    public final int a;
    public final f5b b;
    public final sk9 c;
    public xk9 d;
    public boolean e;

    public zk9(int i, long j) {
        this.a = i;
        f5b f5bVar = new f5b(i, 0L, false);
        this.b = f5bVar;
        f5bVar.p = j;
        sk9 sk9Var = new sk9(i, j, new vn7(this, (byte) 27));
        sk9Var.x = true;
        this.c = sk9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        ru7.f(this.a).b(this, ru7.J3);
        this.b.a();
        this.c.p(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        ru7.f(this.a).n(this, ru7.J3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xk9 xk9Var;
        if (i == ru7.J3 && objArr[1] == this.b && (xk9Var = this.d) != null) {
            xk9Var.run();
        }
    }
}
