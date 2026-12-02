package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class yx7 implements Runnable {
    public final byte a = 1;
    public final es7 b;
    public final as7[] c;

    public yx7(es7 es7Var, as7[] as7VarArr) {
        this.b = es7Var;
        this.c = as7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        as7[] as7VarArr = this.c;
        es7 es7Var = this.b;
        switch (b) {
            case 0:
                as7 as7Var = as7VarArr[0];
                if (as7Var != null) {
                    es7Var.n(as7Var, 1);
                    as7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(es7Var, as7VarArr);
                return;
        }
    }

    public yx7(as7[] as7VarArr, es7 es7Var) {
        this.c = as7VarArr;
        this.b = es7Var;
    }
}
