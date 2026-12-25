package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class yuf implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public yuf(v5g v5gVar, qje qjeVar, long j) {
        uwf uwfVar = uwf.UNKNOWN_EVENT;
        this.c = v5gVar;
        this.d = qjeVar;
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
                evf evfVar = (evf) obj2;
                jge jgeVar = (jge) obj;
                HashMap hashMap = evfVar.j;
                jkf jkfVar = jkf.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(jkfVar)) {
                    cu2 cu2Var = new cu2((byte) 2);
                    ?? obj3 = new Object();
                    if (cu2Var.isEmpty()) {
                        obj3.c = cu2Var;
                        hashMap.put(jkfVar, obj3);
                    } else {
                        qe8.d();
                        throw null;
                    }
                }
                vyd vydVar = (vyd) hashMap.get(jkfVar);
                Long valueOf = Long.valueOf(j);
                cu2 cu2Var2 = vydVar.c;
                Collection collection = (Collection) cu2Var2.get(jgeVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        vydVar.d++;
                        cu2Var2.put(jgeVar, arrayList);
                    } else {
                        rs7.h("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    vydVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (evfVar.c(jkfVar, elapsedRealtime)) {
                    evfVar.i.put(jkfVar, Long.valueOf(elapsedRealtime));
                    u9e.a(1, new w3e(evfVar, (byte) 5));
                    return;
                }
                return;
            default:
                v5g v5gVar = (v5g) obj2;
                uwf uwfVar = uwf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                qje qjeVar = (qje) obj;
                HashMap hashMap2 = v5gVar.j;
                if (!hashMap2.containsKey(uwfVar)) {
                    cu2 cu2Var3 = new cu2((byte) 1);
                    ?? obj4 = new Object();
                    if (cu2Var3.isEmpty()) {
                        obj4.c = cu2Var3;
                        hashMap2.put(uwfVar, obj4);
                    } else {
                        qe8.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                cu2 cu2Var4 = ((y8g) hashMap2.get(uwfVar)).c;
                Collection collection2 = (Collection) cu2Var4.get(qjeVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        cu2Var4.put(qjeVar, arrayList2);
                    } else {
                        rs7.h("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (v5gVar.d(uwfVar, elapsedRealtime2)) {
                    v5gVar.i.put(uwfVar, Long.valueOf(elapsedRealtime2));
                    u9e.a(1, new w3e(v5gVar));
                    return;
                }
                return;
        }
    }

    public yuf(evf evfVar, jge jgeVar, long j) {
        this.c = evfVar;
        this.d = jgeVar;
        this.b = j;
    }
}
