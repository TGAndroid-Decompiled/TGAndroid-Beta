package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class xx7 implements Runnable {
    public final byte a = 1;
    public final ds7 b;
    public final zr7[] c;

    public xx7(ds7 ds7Var, zr7[] zr7VarArr) {
        this.b = ds7Var;
        this.c = zr7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zr7[] zr7VarArr = this.c;
        ds7 ds7Var = this.b;
        switch (b) {
            case 0:
                zr7 zr7Var = zr7VarArr[0];
                if (zr7Var != null) {
                    ds7Var.n(zr7Var, 1);
                    zr7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(ds7Var, zr7VarArr);
                return;
        }
    }

    public xx7(zr7[] zr7VarArr, ds7 ds7Var) {
        this.c = zr7VarArr;
        this.b = ds7Var;
    }
}
