package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class wu7 implements Runnable {
    public final byte a = 1;
    public final ep7 b;
    public final ap7[] c;

    public wu7(ep7 ep7Var, ap7[] ap7VarArr) {
        this.b = ep7Var;
        this.c = ap7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ap7[] ap7VarArr = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ap7 ap7Var = ap7VarArr[0];
                if (ap7Var != null) {
                    ep7Var.n(ap7Var, 1);
                    ap7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(ep7Var, ap7VarArr);
                return;
        }
    }

    public wu7(ap7[] ap7VarArr, ep7 ep7Var) {
        this.c = ap7VarArr;
        this.b = ep7Var;
    }
}
