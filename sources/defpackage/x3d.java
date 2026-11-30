package defpackage;
public final class x3d {
    public final a3d a;
    public final y3d[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final e4d g;
    public final boolean h;
    public final boolean i;

    public x3d(a3d a3dVar, y3d[] y3dVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, e4d e4dVar, boolean z, boolean z2) {
        this.g = e4dVar;
        this.h = z;
        this.i = z2;
        this.a = a3dVar;
        this.b = y3dVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (y3d y3dVar : this.b) {
                if (y3dVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
