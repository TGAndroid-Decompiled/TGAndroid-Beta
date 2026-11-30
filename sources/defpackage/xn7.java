package defpackage;
public final class xn7 {
    public float a;
    public float b;
    public hsa c;
    public boolean d;
    public boolean e;
    public final zn7 f;

    public xn7(zn7 zn7Var, float f, float f2) {
        this.f = zn7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        this.b = f;
        if (this.c == null) {
            hsa hsaVar = new hsa(new tl4(this.a));
            this.c = hsaVar;
            hsaVar.m = dp1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new h10(this, (byte) 8));
            this.c.a(new iw0(this, (byte) 5));
        }
        hsa hsaVar2 = this.c;
        boolean z = true;
        if (!hsaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            hsaVar2.b = f3;
            hsaVar2.c = true;
        }
        if (f <= this.a) {
            z = false;
        }
        this.d = z;
        if (z) {
            f2 = f + 0.004f;
        } else {
            f2 = f - 0.004f;
        }
        hsaVar2.c(f2);
    }

    public final boolean b() {
        hsa hsaVar = this.c;
        if (hsaVar != null && hsaVar.f) {
            return true;
        }
        return false;
    }
}
