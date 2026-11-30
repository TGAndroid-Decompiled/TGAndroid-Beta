package defpackage;
public final class x6c implements g06, f06 {
    public final r7c a;
    public final y57 b;
    public final w11 c;
    public final ip2 d;

    public x6c(r7c r7cVar, y57 y57Var, w11 w11Var, ip2 ip2Var) {
        this.a = r7cVar;
        this.b = y57Var;
        this.c = w11Var;
        this.d = ip2Var;
    }

    @Override
    public final void a(String str) {
        gl.d3(new hza(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override
    public final void l(Exception exc) {
        gl.d3(new uua(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
