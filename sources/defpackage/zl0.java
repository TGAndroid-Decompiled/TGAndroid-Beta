package defpackage;
public class zl0 implements ml0 {
    public final vsb a;
    public yl0 b;
    public yl0 c;
    public yl0 d;
    public yl0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public zl0(vsb vsbVar) {
        this.a = vsbVar;
        float O = gl.O(1.0f);
        float O2 = gl.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = gl.O(1.0f);
        float O4 = gl.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override
    public final int K1() {
        return a(this.e);
    }

    @Override
    public int V() {
        return a(this.c);
    }

    public final int a(yl0 yl0Var) {
        boolean z = false;
        if (yl0Var == null) {
            return 0;
        }
        vsb vsbVar = this.a;
        if ((vsbVar instanceof d73) || (vsbVar == null ? zsb.I.o() : vsbVar.b())) {
            z = true;
        }
        return yl0Var.l(vsbVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new xl0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new xl0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new xl0(i2, i, (byte) 0);
    }

    @Override
    public int g0() {
        return 0;
    }

    @Override
    public float g1() {
        return 0.0f;
    }

    @Override
    public int h1() {
        return 0;
    }

    @Override
    public int r1() {
        return a(this.b);
    }

    @Override
    public int u0() {
        return a(this.d);
    }

    @Override
    public final float w0() {
        return -1.0f;
    }

    @Override
    public final float y0() {
        return -1.0f;
    }
}
