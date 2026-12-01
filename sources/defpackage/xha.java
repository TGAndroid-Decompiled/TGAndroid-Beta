package defpackage;
public final class xha extends yha {
    public final qha f;
    public final float g;
    public final float h;
    public final zha i;

    public xha(zha zhaVar, qha qhaVar, boolean z, boolean z2) {
        float f;
        this.i = zhaVar;
        this.b = false;
        this.f = qhaVar;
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
        qha qhaVar = this.f;
        if (qhaVar != null) {
            float f = (this.g * qhaVar.d) + qhaVar.b;
            float f2 = qhaVar.c;
            zha zhaVar = this.i;
            zhaVar.c(f, (this.h * qhaVar.e) + f2, true);
            float[] fArr = zhaVar.p;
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
        qha qhaVar = this.f;
        float f3 = ((-this.g) * qhaVar.d) + qhaVar.b;
        float f4 = ((-this.h) * qhaVar.e) + qhaVar.c;
        zha zhaVar = this.i;
        zhaVar.c(f, f2, false);
        zhaVar.c(f3, f4, true);
        float[] fArr = zhaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - qhaVar.h;
        qhaVar.d = ((float) Math.abs(Math.cos(atan2) * zye.a(f, f2, f5, f6))) / 2.0f;
        qhaVar.e = ((float) Math.abs(Math.sin(atan2) * zye.a(f, f2, f5, f6))) / 2.0f;
        qhaVar.b = (f + f5) / 2.0f;
        qhaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < zhaVar.m.size(); i++) {
            ((yha) zhaVar.m.get(i)).a();
        }
    }
}
