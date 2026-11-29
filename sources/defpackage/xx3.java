package defpackage;

import android.content.Context;
public final class xx3 extends p5b {
    public final boolean H3;
    public final yx3 I3;

    public xx3(yx3 yx3Var, Context context, int i, wqb wqbVar, boolean z) {
        super(i, wqbVar, context);
        this.I3 = yx3Var;
        this.H3 = z;
    }

    @Override
    public final m5b[] G1(m5b[] m5bVarArr) {
        if (m5bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i < m5bVarArr.length) {
                    m5b m5bVar = m5bVarArr[i];
                    if (m5bVar != null && m5bVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = m5bVarArr.length;
                m5b[] m5bVarArr2 = new m5b[length];
                m5bVarArr2[0] = m5bVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    m5bVarArr2[i2] = m5bVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return m5bVarArr2;
            }
        }
        return m5bVarArr;
    }

    @Override
    public final void J1(int i) {
        super.J1(i);
        this.I3.d(false);
    }
}
