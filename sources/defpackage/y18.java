package defpackage;
public final class y18 implements kyc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final ei3 d;
    public final boolean e;

    public y18(boolean[] zArr, int[] iArr, boolean z, ei3 ei3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = ei3Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        ei3 ei3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (ei3Var = this.d) != null) {
            c18 c18Var = (c18) ei3Var.a;
            if (!c18Var.h) {
                if (this.e) {
                    c18Var.y1(1, true);
                }
                cn.h3(new c08(c18Var, (byte) 4), 150L);
            }
        }
    }
}
