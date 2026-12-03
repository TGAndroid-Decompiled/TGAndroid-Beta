package defpackage;
public final class zb8 implements as7 {
    public final int a;
    public final qic b;
    public final as7[] c;

    public zb8(int i, qic qicVar, as7[] as7VarArr) {
        this.a = i;
        this.b = qicVar;
        this.c = as7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                qic qicVar = this.b;
                if (qicVar != null) {
                    qicVar.a(iArr);
                }
                es7.e().n(this.c[0], i3);
            }
        }
    }
}
