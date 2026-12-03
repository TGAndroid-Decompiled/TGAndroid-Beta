package defpackage;
public final class yb8 implements zr7 {
    public final int a;
    public final pic b;
    public final zr7[] c;

    public yb8(int i, pic picVar, zr7[] zr7VarArr) {
        this.a = i;
        this.b = picVar;
        this.c = zr7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                pic picVar = this.b;
                if (picVar != null) {
                    picVar.a(iArr);
                }
                ds7.e().n(this.c[0], i3);
            }
        }
    }
}
