package defpackage;

import java.util.ArrayList;
public final class yu6 implements Runnable {
    public final byte a;
    public final zv6 b;
    public final ArrayList c;
    public final String d;

    public yu6(zv6 zv6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = zv6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        zv6 zv6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new yu6(zv6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                zv6Var.c(str, arrayList);
                return;
            default:
                zv6Var.c(str, arrayList);
                return;
        }
    }
}
