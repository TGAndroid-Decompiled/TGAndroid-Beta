package defpackage;
public final class zua extends ava {
    public final sua f;
    public final float g;
    public final float h;
    public final bva i;

    public zua(bva bvaVar, sua suaVar, boolean z, boolean z2) {
        float f;
        this.i = bvaVar;
        this.b = false;
        this.f = suaVar;
        if (z) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        this.g = f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override
    public final void a() {
        sua suaVar = this.f;
        if (suaVar != null) {
            float f = (this.g * suaVar.d) + suaVar.b;
            float f2 = suaVar.c;
            bva bvaVar = this.i;
            bvaVar.c(f, (this.h * suaVar.e) + f2, true);
            float[] fArr = bvaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        sua suaVar = this.f;
        float f3 = ((-this.g) * suaVar.d) + suaVar.b;
        float f4 = ((-this.h) * suaVar.e) + suaVar.c;
        bva bvaVar = this.i;
        bvaVar.c(f, f2, false);
        bvaVar.c(f3, f4, true);
        float[] fArr = bvaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - suaVar.h;
        suaVar.d = ((float) Math.abs(Math.cos(atan2) * hgf.a(f, f2, f5, f6))) / 2.0f;
        suaVar.e = ((float) Math.abs(Math.sin(atan2) * hgf.a(f, f2, f5, f6))) / 2.0f;
        suaVar.b = (f + f5) / 2.0f;
        suaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < bvaVar.m.size(); i++) {
            ((ava) bvaVar.m.get(i)).a();
        }
    }
}
