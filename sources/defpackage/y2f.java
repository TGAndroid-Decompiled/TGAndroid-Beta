package defpackage;
public final class y2f implements d66, c66 {
    public final x3f a;
    public final dc7 b;
    public final p31 c;
    public final wq2 d;

    public y2f(x3f x3fVar, dc7 dc7Var, p31 p31Var, wq2 wq2Var) {
        this.a = x3fVar;
        this.b = dc7Var;
        this.c = p31Var;
        this.d = wq2Var;
    }

    @Override
    public final void a(String str) {
        nm.h3(new g6b(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override
    public final void l(Exception exc) {
        nm.h3(new p1b(this.a, this.b, this.c, this.d, (byte) 19));
    }
}
