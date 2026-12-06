package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class zw2 implements Runnable {
    public final byte a;
    public final nx2 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public zw2(nx2 nx2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = nx2Var;
        this.d = arrayList;
        this.c = hashMap;
        this.e = hashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.e;
        HashMap hashMap2 = this.c;
        ArrayList arrayList = this.d;
        nx2 nx2Var = this.b;
        switch (b) {
            case 0:
                nx2Var.E(hashMap2, arrayList, hashMap, true);
                nx2Var.N();
                nx2Var.getNotificationCenter().k(25, new Object[0]);
                nx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                nx2Var.E(hashMap2, arrayList, hashMap, true);
                nx2Var.N();
                nx2Var.getNotificationCenter().k(25, new Object[0]);
                nx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                nx2Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                nx2Var.E(hashMap2, arrayList, hashMap, true);
                nx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                nx2Var.d0 = arrayList;
                nx2Var.e0 = hashMap2;
                nx2Var.c0 = hashMap;
                return;
        }
    }

    public zw2(nx2 nx2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = nx2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
