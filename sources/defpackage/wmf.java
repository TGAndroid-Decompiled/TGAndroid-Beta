package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class wmf implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public wmf(uxf uxfVar, lbe lbeVar, long j) {
        rof rofVar = rof.UNKNOWN_EVENT;
        this.c = uxfVar;
        this.d = lbeVar;
        this.b = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                cnf cnfVar = (cnf) obj2;
                f8e f8eVar = (f8e) obj;
                HashMap hashMap = cnfVar.j;
                gcf gcfVar = gcf.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(gcfVar)) {
                    ur2 ur2Var = new ur2((byte) 2);
                    ?? obj3 = new Object();
                    if (ur2Var.isEmpty()) {
                        obj3.c = ur2Var;
                        hashMap.put(gcfVar, obj3);
                    } else {
                        ze8.h();
                        throw null;
                    }
                }
                oqd oqdVar = (oqd) hashMap.get(gcfVar);
                Long valueOf = Long.valueOf(j);
                ur2 ur2Var2 = oqdVar.c;
                Collection collection = (Collection) ur2Var2.get(f8eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        oqdVar.d++;
                        ur2Var2.put(f8eVar, arrayList);
                    } else {
                        o67.b("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    oqdVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (cnfVar.c(gcfVar, elapsedRealtime)) {
                    cnfVar.i.put(gcfVar, Long.valueOf(elapsedRealtime));
                    m0c.c(1, new uvd(cnfVar, (byte) 5));
                    return;
                }
                return;
            default:
                uxf uxfVar = (uxf) obj2;
                rof rofVar = rof.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                lbe lbeVar = (lbe) obj;
                HashMap hashMap2 = uxfVar.j;
                if (!hashMap2.containsKey(rofVar)) {
                    ur2 ur2Var3 = new ur2((byte) 1);
                    ?? obj4 = new Object();
                    if (ur2Var3.isEmpty()) {
                        obj4.c = ur2Var3;
                        hashMap2.put(rofVar, obj4);
                    } else {
                        ze8.h();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                ur2 ur2Var4 = ((x0g) hashMap2.get(rofVar)).c;
                Collection collection2 = (Collection) ur2Var4.get(lbeVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        ur2Var4.put(lbeVar, arrayList2);
                    } else {
                        o67.b("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (uxfVar.d(rofVar, elapsedRealtime2)) {
                    uxfVar.i.put(rofVar, Long.valueOf(elapsedRealtime2));
                    m0c.c(1, new uvd(uxfVar));
                    return;
                }
                return;
        }
    }

    public wmf(cnf cnfVar, f8e f8eVar, long j) {
        this.c = cnfVar;
        this.d = f8eVar;
        this.b = j;
    }
}
