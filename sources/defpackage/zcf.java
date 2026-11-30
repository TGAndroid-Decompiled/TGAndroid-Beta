package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class zcf implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public zcf(xnf xnfVar, o1e o1eVar, long j) {
        vef vefVar = vef.UNKNOWN_EVENT;
        this.c = xnfVar;
        this.d = o1eVar;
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
                fdf fdfVar = (fdf) obj2;
                iyd iydVar = (iyd) obj;
                HashMap hashMap = fdfVar.j;
                l2f l2fVar = l2f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(l2fVar)) {
                    vp2 vp2Var = new vp2((byte) 2);
                    ?? obj3 = new Object();
                    if (vp2Var.isEmpty()) {
                        obj3.c = vp2Var;
                        hashMap.put(l2fVar, obj3);
                    } else {
                        vd8.d();
                        throw null;
                    }
                }
                rgd rgdVar = (rgd) hashMap.get(l2fVar);
                Long valueOf = Long.valueOf(j);
                vp2 vp2Var2 = rgdVar.c;
                Collection collection = (Collection) vp2Var2.get(iydVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        rgdVar.d++;
                        vp2Var2.put(iydVar, arrayList);
                    } else {
                        j17.c("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    rgdVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (fdfVar.c(l2fVar, elapsedRealtime)) {
                    fdfVar.i.put(l2fVar, Long.valueOf(elapsedRealtime));
                    irb.c(1, new ixd(fdfVar, (byte) 3));
                    return;
                }
                return;
            default:
                xnf xnfVar = (xnf) obj2;
                vef vefVar = vef.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                o1e o1eVar = (o1e) obj;
                HashMap hashMap2 = xnfVar.j;
                if (!hashMap2.containsKey(vefVar)) {
                    vp2 vp2Var3 = new vp2((byte) 1);
                    ?? obj4 = new Object();
                    if (vp2Var3.isEmpty()) {
                        obj4.c = vp2Var3;
                        hashMap2.put(vefVar, obj4);
                    } else {
                        vd8.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                vp2 vp2Var4 = ((arf) hashMap2.get(vefVar)).c;
                Collection collection2 = (Collection) vp2Var4.get(o1eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        vp2Var4.put(o1eVar, arrayList2);
                    } else {
                        j17.c("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (xnfVar.d(vefVar, elapsedRealtime2)) {
                    xnfVar.i.put(vefVar, Long.valueOf(elapsedRealtime2));
                    irb.c(1, new ixd(xnfVar));
                    return;
                }
                return;
        }
    }

    public zcf(fdf fdfVar, iyd iydVar, long j) {
        this.c = fdfVar;
        this.d = iydVar;
        this.b = j;
    }
}
