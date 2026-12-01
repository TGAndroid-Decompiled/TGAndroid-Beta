package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class ydf implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public ydf(wof wofVar, n2e n2eVar, long j) {
        uff uffVar = uff.UNKNOWN_EVENT;
        this.c = wofVar;
        this.d = n2eVar;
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
                eef eefVar = (eef) obj2;
                hzd hzdVar = (hzd) obj;
                HashMap hashMap = eefVar.j;
                k3f k3fVar = k3f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(k3fVar)) {
                    oq2 oq2Var = new oq2((byte) 2);
                    ?? obj3 = new Object();
                    if (oq2Var.isEmpty()) {
                        obj3.c = oq2Var;
                        hashMap.put(k3fVar, obj3);
                    } else {
                        we8.d();
                        throw null;
                    }
                }
                rhd rhdVar = (rhd) hashMap.get(k3fVar);
                Long valueOf = Long.valueOf(j);
                oq2 oq2Var2 = rhdVar.c;
                Collection collection = (Collection) oq2Var2.get(hzdVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        rhdVar.d++;
                        oq2Var2.put(hzdVar, arrayList);
                    } else {
                        h27.c("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    rhdVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (eefVar.c(k3fVar, elapsedRealtime)) {
                    eefVar.i.put(k3fVar, Long.valueOf(elapsedRealtime));
                    ksb.c(1, new wmd(eefVar, (byte) 5));
                    return;
                }
                return;
            default:
                wof wofVar = (wof) obj2;
                uff uffVar = uff.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                n2e n2eVar = (n2e) obj;
                HashMap hashMap2 = wofVar.j;
                if (!hashMap2.containsKey(uffVar)) {
                    oq2 oq2Var3 = new oq2((byte) 1);
                    ?? obj4 = new Object();
                    if (oq2Var3.isEmpty()) {
                        obj4.c = oq2Var3;
                        hashMap2.put(uffVar, obj4);
                    } else {
                        we8.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                oq2 oq2Var4 = ((zrf) hashMap2.get(uffVar)).c;
                Collection collection2 = (Collection) oq2Var4.get(n2eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        oq2Var4.put(n2eVar, arrayList2);
                    } else {
                        h27.c("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (wofVar.d(uffVar, elapsedRealtime2)) {
                    wofVar.i.put(uffVar, Long.valueOf(elapsedRealtime2));
                    ksb.c(1, new wmd(wofVar));
                    return;
                }
                return;
        }
    }

    public ydf(eef eefVar, hzd hzdVar, long j) {
        this.c = eefVar;
        this.d = hzdVar;
        this.b = j;
    }
}
