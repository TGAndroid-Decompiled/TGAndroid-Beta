package defpackage;
public final class z9d {
    public final c9d a;
    public final aad[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final gad g;
    public final boolean h;
    public final boolean i;

    public z9d(c9d c9dVar, aad[] aadVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, gad gadVar, boolean z, boolean z2) {
        this.g = gadVar;
        this.h = z;
        this.i = z2;
        this.a = c9dVar;
        this.b = aadVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (aad aadVar : this.b) {
                if (aadVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
