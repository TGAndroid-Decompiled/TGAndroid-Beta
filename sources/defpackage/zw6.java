package defpackage;

import java.util.ArrayList;
public final class zw6 implements Runnable {
    public final byte a;
    public final ay6 b;
    public final ArrayList c;
    public final String d;

    public zw6(ay6 ay6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = ay6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        ay6 ay6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new zw6(ay6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                ay6Var.h(str, arrayList);
                return;
            default:
                ay6Var.h(str, arrayList);
                return;
        }
    }
}
