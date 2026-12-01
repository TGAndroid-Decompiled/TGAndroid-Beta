package defpackage;
public final class yha extends zha {
    public final rha f;
    public final float g;
    public final float h;
    public final aia i;

    public yha(aia aiaVar, rha rhaVar, boolean z, boolean z2) {
        float f;
        this.i = aiaVar;
        this.b = false;
        this.f = rhaVar;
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
        rha rhaVar = this.f;
        if (rhaVar != null) {
            float f = (this.g * rhaVar.d) + rhaVar.b;
            float f2 = rhaVar.c;
            aia aiaVar = this.i;
            aiaVar.c(f, (this.h * rhaVar.e) + f2, true);
            float[] fArr = aiaVar.p;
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
        rha rhaVar = this.f;
        float f3 = ((-this.g) * rhaVar.d) + rhaVar.b;
        float f4 = ((-this.h) * rhaVar.e) + rhaVar.c;
        aia aiaVar = this.i;
        aiaVar.c(f, f2, false);
        aiaVar.c(f3, f4, true);
        float[] fArr = aiaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - rhaVar.h;
        rhaVar.d = ((float) Math.abs(Math.cos(atan2) * aze.a(f, f2, f5, f6))) / 2.0f;
        rhaVar.e = ((float) Math.abs(Math.sin(atan2) * aze.a(f, f2, f5, f6))) / 2.0f;
        rhaVar.b = (f + f5) / 2.0f;
        rhaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < aiaVar.m.size(); i++) {
            ((zha) aiaVar.m.get(i)).a();
        }
    }
}
