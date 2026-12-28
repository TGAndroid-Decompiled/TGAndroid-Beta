package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class w5i implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public w5i(sgi sgiVar, mug mugVar, long j) {
        r7i r7iVar = r7i.UNKNOWN_EVENT;
        this.c = sgiVar;
        this.d = mugVar;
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
                c6i c6iVar = (c6i) obj2;
                frg frgVar = (frg) obj;
                HashMap hashMap = c6iVar.j;
                fvh fvhVar = fvh.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(fvhVar)) {
                    hr2 hr2Var = new hr2((byte) 2);
                    ?? obj3 = new Object();
                    if (hr2Var.isEmpty()) {
                        obj3.c = hr2Var;
                        hashMap.put(fvhVar, obj3);
                    } else {
                        q78.d();
                        throw null;
                    }
                }
                s9g s9gVar = (s9g) hashMap.get(fvhVar);
                Long valueOf = Long.valueOf(j);
                hr2 hr2Var2 = s9gVar.c;
                Collection collection = (Collection) hr2Var2.get(frgVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        s9gVar.d++;
                        hr2Var2.put(frgVar, arrayList);
                    } else {
                        yl7.j("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    s9gVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (c6iVar.c(fvhVar, elapsedRealtime)) {
                    c6iVar.i.put(fvhVar, Long.valueOf(elapsedRealtime));
                    fhg.a(1, new u5g(c6iVar, (byte) 9));
                    return;
                }
                return;
            default:
                sgi sgiVar = (sgi) obj2;
                r7i r7iVar = r7i.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                mug mugVar = (mug) obj;
                HashMap hashMap2 = sgiVar.j;
                if (!hashMap2.containsKey(r7iVar)) {
                    hr2 hr2Var3 = new hr2((byte) 1);
                    ?? obj4 = new Object();
                    if (hr2Var3.isEmpty()) {
                        obj4.c = hr2Var3;
                        hashMap2.put(r7iVar, obj4);
                    } else {
                        q78.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                hr2 hr2Var4 = ((vji) hashMap2.get(r7iVar)).c;
                Collection collection2 = (Collection) hr2Var4.get(mugVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        hr2Var4.put(mugVar, arrayList2);
                    } else {
                        yl7.j("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (sgiVar.d(r7iVar, elapsedRealtime2)) {
                    sgiVar.i.put(r7iVar, Long.valueOf(elapsedRealtime2));
                    fhg.a(1, new u5g(sgiVar));
                    return;
                }
                return;
        }
    }

    public w5i(c6i c6iVar, frg frgVar, long j) {
        this.c = c6iVar;
        this.d = frgVar;
        this.b = j;
    }
}
