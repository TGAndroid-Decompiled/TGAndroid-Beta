package defpackage;

import android.content.Context;
public final class xy3 extends l5b {
    public final boolean K3;
    public final yy3 L3;

    public xy3(yy3 yy3Var, Context context, int i, wue wueVar, boolean z) {
        super(i, wueVar, context);
        this.L3 = yy3Var;
        this.K3 = z;
    }

    @Override
    public final j5b[] N1(j5b[] j5bVarArr) {
        if (j5bVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i < j5bVarArr.length) {
                    j5b j5bVar = j5bVarArr[i];
                    if (j5bVar != null && j5bVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = j5bVarArr.length;
                j5b[] j5bVarArr2 = new j5b[length];
                j5bVarArr2[0] = j5bVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    j5bVarArr2[i2] = j5bVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return j5bVarArr2;
            }
        }
        return j5bVarArr;
    }

    @Override
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
