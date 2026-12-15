package defpackage;
public class xm0 implements um0 {
    public final yxb a;
    public wm0 b;
    public wm0 c;
    public wm0 d;
    public wm0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public xm0(yxb yxbVar) {
        this.a = yxbVar;
        float O = bm.O(1.0f);
        float O2 = bm.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = bm.O(1.0f);
        float O4 = bm.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override
    public int A0() {
        return a(this.d);
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        return a(this.e);
    }

    @Override
    public int M() {
        return a(this.c);
    }

    @Override
    public final float O() {
        return this.h;
    }

    @Override
    public final float T() {
        return 0.0f;
    }

    @Override
    public float W0() {
        return this.n;
    }

    public final int a(wm0 wm0Var) {
        boolean z = false;
        if (wm0Var == null) {
            return 0;
        }
        yxb yxbVar = this.a;
        if ((yxbVar instanceof s83) || (yxbVar == null ? cyb.I.o() : yxbVar.a())) {
            z = true;
        }
        return wm0Var.m(yxbVar, z);
    }

    public final void b(int i, int i2) {
        this.b = new vm0(i2, i, (byte) 0);
    }

    public final void c(int i, int i2) {
        this.d = new vm0(i2, i, (byte) 0);
    }

    @Override
    public float c1() {
        return 0.0f;
    }

    public final void d(int i, int i2) {
        this.c = new vm0(i2, i, (byte) 0);
    }

    @Override
    public int g1() {
        return 0;
    }

    @Override
    public int h1() {
        return a(this.b);
    }

    @Override
    public final float i0() {
        return this.f;
    }

    @Override
    public int j0() {
        return 0;
    }

    @Override
    public float r0() {
        return this.r;
    }
}
