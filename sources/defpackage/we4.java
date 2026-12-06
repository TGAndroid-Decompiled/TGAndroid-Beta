package defpackage;

import java.util.ArrayList;
public final class we4 implements Runnable {
    public final byte a;
    public final df4 b;

    public we4(df4 df4Var, byte b) {
        this.a = b;
        this.b = df4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df4 df4Var = this.b;
        switch (b) {
            case 0:
                ff4[] ff4VarArr = df4Var.c;
                ff4[] ff4VarArr2 = df4Var.b;
                for (int i = 0; i < ff4VarArr2.length; i++) {
                    if (((ArrayList) ff4VarArr2[i].d).size() > 0 || ((ArrayList) ff4VarArr[i].d).size() > 0) {
                        if4.b("download queue: dc" + (i + 1) + " account=" + df4Var.currentAccount + " small_operations=" + ((ArrayList) ff4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) ff4VarArr[i].d).size());
                    }
                }
                if (j21.a) {
                    df4.K.a(df4Var.I);
                    df4.K.c(df4Var.I, 10000L);
                    return;
                }
                return;
            default:
                df4Var.getNotificationCenter().k(310, new Object[0]);
                return;
        }
    }
}
