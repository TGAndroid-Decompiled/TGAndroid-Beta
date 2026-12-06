package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class xgf implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public xgf(urf urfVar, l5e l5eVar, long j) {
        sif sifVar = sif.UNKNOWN_EVENT;
        this.c = urfVar;
        this.d = l5eVar;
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
                dhf dhfVar = (dhf) obj2;
                f2e f2eVar = (f2e) obj;
                HashMap hashMap = dhfVar.j;
                g6f g6fVar = g6f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(g6fVar)) {
                    gr2 gr2Var = new gr2((byte) 2);
                    ?? obj3 = new Object();
                    if (gr2Var.isEmpty()) {
                        obj3.c = gr2Var;
                        hashMap.put(g6fVar, obj3);
                    } else {
                        hb8.i();
                        throw null;
                    }
                }
                okd okdVar = (okd) hashMap.get(g6fVar);
                Long valueOf = Long.valueOf(j);
                gr2 gr2Var2 = okdVar.c;
                Collection collection = (Collection) gr2Var2.get(f2eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        okdVar.d++;
                        gr2Var2.put(f2eVar, arrayList);
                    } else {
                        s37.b("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    okdVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (dhfVar.c(g6fVar, elapsedRealtime)) {
                    dhfVar.i.put(g6fVar, Long.valueOf(elapsedRealtime));
                    pvb.c(1, new f1e(dhfVar, (byte) 4));
                    return;
                }
                return;
            default:
                urf urfVar = (urf) obj2;
                sif sifVar = sif.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                l5e l5eVar = (l5e) obj;
                HashMap hashMap2 = urfVar.j;
                if (!hashMap2.containsKey(sifVar)) {
                    gr2 gr2Var3 = new gr2((byte) 1);
                    ?? obj4 = new Object();
                    if (gr2Var3.isEmpty()) {
                        obj4.c = gr2Var3;
                        hashMap2.put(sifVar, obj4);
                    } else {
                        hb8.i();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                gr2 gr2Var4 = ((yuf) hashMap2.get(sifVar)).c;
                Collection collection2 = (Collection) gr2Var4.get(l5eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        gr2Var4.put(l5eVar, arrayList2);
                    } else {
                        s37.b("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (urfVar.d(sifVar, elapsedRealtime2)) {
                    urfVar.i.put(sifVar, Long.valueOf(elapsedRealtime2));
                    pvb.c(1, new f1e(urfVar));
                    return;
                }
                return;
        }
    }

    public xgf(dhf dhfVar, f2e f2eVar, long j) {
        this.c = dhfVar;
        this.d = f2eVar;
        this.b = j;
    }
}
