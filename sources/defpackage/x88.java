package defpackage;
public final class x88 implements ap7 {
    public final int a;
    public final gfc b;
    public final ap7[] c;

    public x88(int i, gfc gfcVar, ap7[] ap7VarArr) {
        this.a = i;
        this.b = gfcVar;
        this.c = ap7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                gfc gfcVar = this.b;
                if (gfcVar != null) {
                    gfcVar.a(iArr);
                }
                ep7.e().n(this.c[0], i3);
            }
        }
    }
}
