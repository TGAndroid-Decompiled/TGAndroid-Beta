package defpackage;
public final class wca implements g21 {
    public final h31 a;
    public final yca b;

    public wca(yca ycaVar, h31 h31Var) {
        this.b = ycaVar;
        this.a = h31Var;
    }

    @Override
    public final void a() {
        this.b.G.add(this.a);
    }

    @Override
    public final void b() {
        this.b.G.remove(this.a);
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d(h31 h31Var) {
    }
}
