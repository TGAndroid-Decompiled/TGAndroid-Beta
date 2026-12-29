package defpackage;
public final class vv7 implements ubf {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final v87 d;
    public final boolean e;

    public vv7(boolean[] zArr, int[] iArr, boolean z, v87 v87Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = v87Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        v87 v87Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (v87Var = this.d) != null) {
            xu7 xu7Var = (xu7) v87Var.b;
            if (!xu7Var.h) {
                if (this.e) {
                    xu7Var.y1(1, true);
                }
                nm.i3(new xt7(xu7Var, (byte) 4), 150L);
            }
        }
    }
}
