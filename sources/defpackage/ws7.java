package defpackage;
public final class ws7 {
    public float a;
    public float b;
    public fya c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final zs7 g;

    public ws7(zs7 zs7Var, float f, float f2) {
        this.g = zs7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            fya fyaVar = new fya(new fo4(this.a));
            this.c = fyaVar;
            fyaVar.m = nq1.l(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new q20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        fya fyaVar2 = this.c;
        if (!fyaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            fyaVar2.b = f3;
            fyaVar2.c = true;
        }
        if (f > this.a) {
            z = true;
        }
        this.d = z;
        if (z) {
            f2 = f + 0.004f;
        } else {
            f2 = f - 0.004f;
        }
        fyaVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            fya fyaVar = this.c;
            if (fyaVar == null || !fyaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        fya fyaVar = this.c;
        if (fyaVar != null && fyaVar.f) {
            fyaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.x1();
    }
}
