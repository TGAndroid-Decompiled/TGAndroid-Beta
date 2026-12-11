package defpackage;

import java.util.ArrayList;
public final class ze4 implements Runnable {
    public final byte a;
    public final gf4 b;

    public ze4(gf4 gf4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                if4[] if4VarArr = gf4Var.c;
                if4[] if4VarArr2 = gf4Var.b;
                for (int i = 0; i < if4VarArr2.length; i++) {
                    if (((ArrayList) if4VarArr2[i].d).size() > 0 || ((ArrayList) if4VarArr[i].d).size() > 0) {
                        lf4.b("download queue: dc" + (i + 1) + " account=" + gf4Var.currentAccount + " small_operations=" + ((ArrayList) if4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) if4VarArr[i].d).size());
                    }
                }
                if (o21.a) {
                    gf4.K.a(gf4Var.I);
                    gf4.K.c(gf4Var.I, 10000L);
                    return;
                }
                return;
            default:
                gf4Var.getNotificationCenter().k(310, new Object[0]);
                return;
        }
    }
}
