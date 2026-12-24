package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class wz2 implements Runnable {
    public final byte a;
    public final j03 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public wz2(j03 j03Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = j03Var;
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
        j03 j03Var = this.b;
        switch (b) {
            case 0:
                j03Var.E(hashMap2, arrayList, hashMap, true);
                j03Var.N();
                j03Var.getNotificationCenter().k(25, new Object[0]);
                j03Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                j03Var.E(hashMap2, arrayList, hashMap, true);
                j03Var.N();
                j03Var.getNotificationCenter().k(25, new Object[0]);
                j03Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                j03Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                j03Var.E(hashMap2, arrayList, hashMap, true);
                j03Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                j03Var.g0 = arrayList;
                j03Var.h0 = hashMap2;
                j03Var.f0 = hashMap;
                return;
        }
    }

    public wz2(j03 j03Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = j03Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
