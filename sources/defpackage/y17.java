package defpackage;

import java.util.ArrayList;
public final class y17 implements Runnable {
    public final byte a;
    public final t64 b;
    public final f17 c;
    public final ArrayList d;
    public final a27 e;

    public y17(a27 a27Var, t64 t64Var, f17 f17Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = a27Var;
        this.b = t64Var;
        this.c = f17Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        f17 f17Var = this.c;
        a27 a27Var = this.e;
        t64 t64Var = this.b;
        switch (b) {
            case 0:
                t64Var.n0(a27Var, f17Var, arrayList);
                return;
            default:
                t64Var.n0(a27Var, f17Var, arrayList);
                return;
        }
    }
}
