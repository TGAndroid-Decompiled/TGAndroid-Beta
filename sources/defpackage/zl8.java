package defpackage;

import java.util.ArrayList;
public final class zl8 implements ku4 {
    public final byte a = 1;

    public zl8() {
    }

    @Override
    public final Object invoke() {
        bea[] beaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (beaVarArr = (bea[]) arrayList.toArray(new bea[0])) == null) {
                    return nnd.a;
                }
                return beaVarArr;
            default:
                xib xibVar = xib.a;
                return new sa6(ot8.a);
        }
    }

    public zl8(am8 am8Var) {
    }
}
