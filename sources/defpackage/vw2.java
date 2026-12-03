package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class vw2 implements Runnable {
    public final byte a;
    public final jx2 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public vw2(jx2 jx2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = jx2Var;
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
        jx2 jx2Var = this.b;
        switch (b) {
            case 0:
                jx2Var.E(hashMap2, arrayList, hashMap, true);
                jx2Var.N();
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                jx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                jx2Var.E(hashMap2, arrayList, hashMap, true);
                jx2Var.N();
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                jx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                jx2Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                jx2Var.E(hashMap2, arrayList, hashMap, true);
                jx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                jx2Var.d0 = arrayList;
                jx2Var.e0 = hashMap2;
                jx2Var.c0 = hashMap;
                return;
        }
    }

    public vw2(jx2 jx2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = jx2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
