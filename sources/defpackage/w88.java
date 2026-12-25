package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class w88 implements Runnable {
    public final byte a = 1;
    public final v28 b;
    public final r28[] c;

    public w88(v28 v28Var, r28[] r28VarArr) {
        this.b = v28Var;
        this.c = r28VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r28[] r28VarArr = this.c;
        v28 v28Var = this.b;
        switch (b) {
            case 0:
                r28 r28Var = r28VarArr[0];
                if (r28Var != null) {
                    v28Var.n(r28Var, 1);
                    r28VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(v28Var, r28VarArr);
                return;
        }
    }

    public w88(r28[] r28VarArr, v28 v28Var) {
        this.c = r28VarArr;
        this.b = v28Var;
    }
}
