package defpackage;

import java.util.ArrayList;
public final class yl8 implements ju4 {
    public final byte a = 1;

    public yl8() {
    }

    @Override
    public final Object invoke() {
        aea[] aeaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (aeaVarArr = (aea[]) arrayList.toArray(new aea[0])) == null) {
                    return mnd.a;
                }
                return aeaVarArr;
            default:
                wib wibVar = wib.a;
                return new ra6(nt8.a);
        }
    }

    public yl8(zl8 zl8Var) {
    }
}
