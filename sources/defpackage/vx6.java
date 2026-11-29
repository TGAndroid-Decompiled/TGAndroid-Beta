package defpackage;

import java.util.ArrayList;
public final class vx6 implements Runnable {
    public final byte a;
    public final ci4 b;
    public final cx6 c;
    public final ArrayList d;
    public final xx6 e;

    public vx6(xx6 xx6Var, ci4 ci4Var, cx6 cx6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = xx6Var;
        this.b = ci4Var;
        this.c = cx6Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        cx6 cx6Var = this.c;
        xx6 xx6Var = this.e;
        ci4 ci4Var = this.b;
        switch (b) {
            case 0:
                ci4Var.Q(xx6Var, cx6Var, arrayList);
                return;
            default:
                ci4Var.Q(xx6Var, cx6Var, arrayList);
                return;
        }
    }
}
