package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.data.DataHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
public final class znd implements Runnable {
    public final byte a;
    public Object b;

    public znd(zpf zpfVar) {
        this.a = (byte) 8;
        xgf xgfVar = xgf.UNKNOWN_EVENT;
        this.b = zpfVar;
    }

    @Override
    public final void run() {
        hyd hydVar;
        uud uudVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        double d = 75.0d;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                god godVar = (god) this.b;
                si0 si0Var = godVar.e;
                si0Var.k(0);
                ej0 ej0Var = zud.i;
                si0Var.j(24, godVar.d, ej0Var);
                godVar.c(ej0Var);
                return;
            case 1:
                b0e b0eVar = (b0e) this.b;
                if (b0eVar != null && (hydVar = b0eVar.n) != null) {
                    this.b = null;
                    if (hydVar.isDone()) {
                        Object obj = b0eVar.a;
                        if (obj == null) {
                            if (hydVar.isDone()) {
                                if (jvd.h.f(b0eVar, null, b0e.h(hydVar))) {
                                    b0e.j(b0eVar);
                                    return;
                                }
                                return;
                            }
                            sud sudVar = new sud(b0eVar, hydVar);
                            if (jvd.h.f(b0eVar, null, sudVar)) {
                                try {
                                    hydVar.c(sudVar, jwd.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        uudVar = new uud(th);
                                    } catch (Error | Exception unused) {
                                        uudVar = uud.b;
                                    }
                                    jvd.h.f(b0eVar, sudVar, uudVar);
                                    return;
                                }
                            }
                            obj = b0eVar.a;
                        }
                        if (obj instanceof rud) {
                            hydVar.cancel(((rud) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = b0eVar.r;
                        b0eVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (jvd.h.f(b0eVar, null, new uud(new TimeoutException(str + ": " + hydVar.toString())))) {
                            b0e.j(b0eVar);
                        }
                        hydVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        hydVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 2:
                List list = ((xzd) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                l3f l3fVar = (l3f) this.b;
                u7f u7fVar = l3fVar.g;
                if (u7fVar != null) {
                    l3fVar.a.a((gff) l3fVar.c.b(u7fVar).a(), 223);
                }
                l3fVar.e();
                return;
            case 4:
                qgf qgfVar = (qgf) this.b;
                HashSet hashSet = qgfVar.f;
                SharedPreferences sharedPreferences = qgfVar.b;
                HashSet hashSet2 = qgfVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = qgfVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        qgf.i.b("Upload the feature usage report.", new Object[0]);
                        oef l = ref.l();
                        String str2 = qgf.j;
                        l.c();
                        ref.n((ref) l.b, str2);
                        String str3 = qgfVar.c;
                        l.c();
                        ref.m((ref) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        vdf l2 = ydf.l();
                        l2.c();
                        ydf.n((ydf) l2.b, arrayList);
                        l2.c();
                        ydf.m((ydf) l2.b, (ref) l.a());
                        eff m = gff.m();
                        m.c();
                        gff.s((gff) m.b, (ydf) l2.a());
                        qgfVar.a.a((gff) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((scf) it.next()).a);
                                String i2 = z00.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = z00.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = z00.i("feature_usage_timestamp_reported_feature_", num);
                                if (!TextUtils.equals(i2, i3)) {
                                    long j4 = j2;
                                    long j5 = sharedPreferences.getLong(i2, j4);
                                    edit.remove(i2);
                                    if (j5 != j4) {
                                        edit.putLong(i3, j5);
                                    }
                                    j2 = j4;
                                }
                            }
                        }
                        qgfVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                hff hffVar = (hff) this.b;
                l4f l4fVar = l4f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = hffVar.j;
                tid tidVar = (tid) hashMap.get(l4fVar);
                if (tidVar != null) {
                    tid tidVar2 = tidVar;
                    ngd ngdVar = tidVar2.a;
                    if (ngdVar == null) {
                        tid tidVar3 = tidVar2;
                        ngd ngdVar2 = new ngd(tidVar3, tidVar3.c);
                        tidVar2.a = ngdVar2;
                        ngdVar = ngdVar2;
                    }
                    Iterator it2 = ngdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) tidVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(tidVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(tidVar, next, list2, (m3) null);
                        }
                        ArrayList arrayList2 = new ArrayList(m3Var);
                        Collections.sort(arrayList2);
                        ?? obj3 = new Object();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj4 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj4).longValue() + j6;
                        }
                        obj3.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        obj3.a = Long.valueOf(hff.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(hff.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(hff.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(hff.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(hff.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        a1f a1fVar = new a1f(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = a4f.TYPE_THIN;
                        myd mydVar = new myd((byte) 1);
                        mydVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        mydVar.b = (k0e) next;
                        mydVar.d = a1fVar;
                        obj5.f = new w0e(mydVar);
                        ttb.c(1, new de1(hffVar, new dy((qp) obj5, 0), l4fVar, hffVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(l4fVar);
                    return;
                }
                return;
            case 6:
                ((rrf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                zpf zpfVar = (zpf) this.b;
                xgf xgfVar = xgf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = zpfVar.j;
                ctf ctfVar = (ctf) hashMap2.get(xgfVar);
                if (ctfVar != null) {
                    ctf ctfVar2 = ctfVar;
                    fbf fbfVar = ctfVar2.a;
                    if (fbfVar == null) {
                        ctf ctfVar3 = ctfVar2;
                        fbf fbfVar2 = new fbf(ctfVar3, ctfVar3.c);
                        ctfVar2.a = fbfVar2;
                        fbfVar = fbfVar2;
                    }
                    Iterator it3 = fbfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) ctfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(ctfVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(ctfVar, next2, list3, m3Var3);
                        }
                        ArrayList arrayList3 = new ArrayList(m3Var2);
                        Collections.sort(arrayList3);
                        ?? obj7 = new Object();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj8 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj8).longValue() + j7;
                        }
                        obj7.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        obj7.a = Long.valueOf(zpf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(zpf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(zpf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(zpf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(zpf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        lef lefVar = new lef(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = dgf.TYPE_THIN;
                        myd mydVar2 = new myd((byte) 3);
                        mydVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        mydVar2.b = (q3e) next2;
                        mydVar2.d = lefVar;
                        obj9.h = new a4e(mydVar2);
                        zpf zpfVar2 = zpfVar;
                        xgf xgfVar2 = xgfVar;
                        ttb.c(1, new de1(zpfVar2, new dy((yf4) obj9, 0), xgfVar2, zpfVar.c(), (byte) 5));
                        xgfVar = xgfVar2;
                        zpfVar = zpfVar2;
                        i = 3;
                        m3Var3 = null;
                    }
                    hashMap2.remove(xgfVar);
                    return;
                }
                return;
        }
    }

    public znd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public znd(ogd ogdVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public znd() {
        this.a = (byte) 1;
    }
}
