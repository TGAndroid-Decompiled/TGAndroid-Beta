package defpackage;

import android.content.Context;
public final class wy3 extends aab {
    public final boolean H3;
    public final xy3 I3;

    public wy3(xy3 xy3Var, Context context, int i, hvb hvbVar, boolean z) {
        super(i, hvbVar, context);
        this.I3 = xy3Var;
        this.H3 = z;
    }

    @Override
    public final x9b[] K1(x9b[] x9bVarArr) {
        if (x9bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i < x9bVarArr.length) {
                    x9b x9bVar = x9bVarArr[i];
                    if (x9bVar != null && x9bVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = x9bVarArr.length;
                x9b[] x9bVarArr2 = new x9b[length];
                x9bVarArr2[0] = x9bVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    x9bVarArr2[i2] = x9bVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return x9bVarArr2;
            }
        }
        return x9bVarArr;
    }

    @Override
    public final void N1(int i) {
        super.N1(i);
        this.I3.d(false);
    }
}
