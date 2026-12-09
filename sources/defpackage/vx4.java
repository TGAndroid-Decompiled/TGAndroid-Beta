package defpackage;

import java.util.Arrays;
public final class vx4 {
    public final byte a;
    public final int b;
    public final String c;
    public final xw4 d;
    public xw4[] e;
    public int f;
    public int g = -1;

    public vx4(int i, int i2, String str, xw4 xw4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = xw4Var;
        this.e = new xw4[Math.max(1, i3)];
    }

    public final void a(xw4 xw4Var) {
        if (xw4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        xw4[] xw4VarArr = this.e;
        if (i == xw4VarArr.length) {
            xw4VarArr = (xw4[]) Arrays.copyOf(xw4VarArr, i << 1);
            this.e = xw4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        xw4VarArr[i2] = xw4Var;
    }

    public final uw4 b(boolean z) {
        xw4[] xw4VarArr;
        int i;
        int i2;
        if (z && (i = this.g) > 0 && i < (i2 = this.f)) {
            xw4[] xw4VarArr2 = this.e;
            xw4VarArr = xx4.e(xw4VarArr2, i, xw4VarArr2, i, i2);
        } else {
            int i3 = this.f;
            xw4[] xw4VarArr3 = this.e;
            if (i3 == xw4VarArr3.length) {
                xw4VarArr = xw4VarArr3;
            } else {
                xw4VarArr = (xw4[]) Arrays.copyOf(xw4VarArr3, i3);
            }
        }
        return new uw4(this.a, this.b, this.c, this.d, xw4VarArr);
    }
}
