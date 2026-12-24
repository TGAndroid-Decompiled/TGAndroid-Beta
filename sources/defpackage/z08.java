package defpackage;
public final class z08 {
    public float a;
    public float b;
    public g9b c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final c18 g;

    public z08(c18 c18Var, float f, float f2) {
        this.g = c18Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            g9b g9bVar = new g9b(new tt4(this.a));
            this.c = g9bVar;
            g9bVar.m = ds1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new a40(this, (byte) 7));
            this.c.a(new dz0(this, (byte) 6));
        }
        g9b g9bVar2 = this.c;
        if (!g9bVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            g9bVar2.b = f3;
            g9bVar2.c = true;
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
        g9bVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            g9b g9bVar = this.c;
            if (g9bVar == null || !g9bVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        g9b g9bVar = this.c;
        if (g9bVar != null && g9bVar.f) {
            g9bVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
