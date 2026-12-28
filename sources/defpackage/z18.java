package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class z18 implements Runnable {
    public final byte a = 1;
    public final yv7 b;
    public final uv7[] c;

    public z18(yv7 yv7Var, uv7[] uv7VarArr) {
        this.b = yv7Var;
        this.c = uv7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uv7[] uv7VarArr = this.c;
        yv7 yv7Var = this.b;
        switch (b) {
            case 0:
                uv7 uv7Var = uv7VarArr[0];
                if (uv7Var != null) {
                    yv7Var.n(uv7Var, 1);
                    uv7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(yv7Var, uv7VarArr);
                return;
        }
    }

    public z18(uv7[] uv7VarArr, yv7 yv7Var) {
        this.c = uv7VarArr;
        this.b = yv7Var;
    }
}
