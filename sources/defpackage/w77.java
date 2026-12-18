package defpackage;

import java.util.ArrayList;
public final class w77 implements Runnable {
    public final byte a;
    public final ah3 b;
    public final d77 c;
    public final ArrayList d;
    public final y77 e;

    public w77(y77 y77Var, ah3 ah3Var, d77 d77Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = y77Var;
        this.b = ah3Var;
        this.c = d77Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        d77 d77Var = this.c;
        y77 y77Var = this.e;
        ah3 ah3Var = this.b;
        switch (b) {
            case 0:
                ah3Var.H0(y77Var, d77Var, arrayList);
                return;
            default:
                ah3Var.H0(y77Var, d77Var, arrayList);
                return;
        }
    }
}
