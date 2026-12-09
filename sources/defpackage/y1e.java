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
public final class y1e implements Runnable {
    public final byte a;
    public Object b;

    public y1e(nsf nsfVar) {
        this.a = (byte) 7;
        ljf ljfVar = ljf.UNKNOWN_EVENT;
        this.b = nsfVar;
    }

    @Override
    public final void run() {
        u0e u0eVar;
        ixd ixdVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        double d = 75.0d;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                p2e p2eVar = (p2e) this.b;
                if (p2eVar != null && (u0eVar = p2eVar.n) != null) {
                    this.b = null;
                    if (u0eVar.isDone()) {
                        Object obj = p2eVar.a;
                        if (obj == null) {
                            if (u0eVar.isDone()) {
                                if (xxd.h.f(p2eVar, null, p2e.h(u0eVar))) {
                                    p2e.j(p2eVar);
                                    return;
                                }
                                return;
                            }
                            gxd gxdVar = new gxd(p2eVar, u0eVar);
                            if (xxd.h.f(p2eVar, null, gxdVar)) {
                                try {
                                    u0eVar.c(gxdVar, xyd.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        ixdVar = new ixd(th);
                                    } catch (Error | Exception unused) {
                                        ixdVar = ixd.b;
                                    }
                                    xxd.h.f(p2eVar, gxdVar, ixdVar);
                                    return;
                                }
                            }
                            obj = p2eVar.a;
                        }
                        if (obj instanceof fxd) {
                            u0eVar.cancel(((fxd) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = p2eVar.r;
                        p2eVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (xxd.h.f(p2eVar, null, new ixd(new TimeoutException(str + ": " + u0eVar.toString())))) {
                            p2e.j(p2eVar);
                        }
                        u0eVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        u0eVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 1:
                List list = ((l2e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 2:
                a6f a6fVar = (a6f) this.b;
                jaf jafVar = a6fVar.g;
                if (jafVar != null) {
                    a6fVar.a.a((vhf) a6fVar.c.b(jafVar).a(), 223);
                }
                a6fVar.e();
                return;
            case 3:
                ejf ejfVar = (ejf) this.b;
                HashSet hashSet = ejfVar.f;
                SharedPreferences sharedPreferences = ejfVar.b;
                HashSet hashSet2 = ejfVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = ejfVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        ejf.i.b("Upload the feature usage report.", new Object[0]);
                        chf l = fhf.l();
                        String str2 = ejf.j;
                        l.c();
                        fhf.n((fhf) l.b, str2);
                        String str3 = ejfVar.c;
                        l.c();
                        fhf.m((fhf) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        jgf l2 = mgf.l();
                        l2.c();
                        mgf.n((mgf) l2.b, arrayList);
                        l2.c();
                        mgf.m((mgf) l2.b, (fhf) l.a());
                        thf m = vhf.m();
                        m.c();
                        vhf.s((vhf) m.b, (mgf) l2.a());
                        ejfVar.a.a((vhf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((gff) it.next()).a);
                                String i2 = k10.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = k10.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = k10.i("feature_usage_timestamp_reported_feature_", num);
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
                        ejfVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                whf whfVar = (whf) this.b;
                a7f a7fVar = a7f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = whfVar.j;
                hld hldVar = (hld) hashMap.get(a7fVar);
                if (hldVar != null) {
                    hld hldVar2 = hldVar;
                    bjd bjdVar = hldVar2.a;
                    if (bjdVar == null) {
                        hld hldVar3 = hldVar2;
                        bjd bjdVar2 = new bjd(hldVar3, hldVar3.c);
                        hldVar2.a = bjdVar2;
                        bjdVar = bjdVar2;
                    }
                    Iterator it2 = bjdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) hldVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(hldVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(hldVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(whf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(whf.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(whf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(whf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(whf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        p3f p3fVar = new p3f(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = p6f.TYPE_THIN;
                        z0e z0eVar = new z0e((byte) 1);
                        z0eVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        z0eVar.b = (y2e) next;
                        z0eVar.d = p3fVar;
                        obj5.f = new k3e(z0eVar);
                        kwb.c(1, new oe1(whfVar, new oy((dq) obj5, 0), a7fVar, whfVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(a7fVar);
                    return;
                }
                return;
            case 5:
                ((fuf) this.b).g(false);
                return;
            case 6:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                nsf nsfVar = (nsf) this.b;
                ljf ljfVar = ljf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = nsfVar.j;
                rvf rvfVar = (rvf) hashMap2.get(ljfVar);
                if (rvfVar != null) {
                    rvf rvfVar2 = rvfVar;
                    tdf tdfVar = rvfVar2.a;
                    if (tdfVar == null) {
                        rvf rvfVar3 = rvfVar2;
                        tdf tdfVar2 = new tdf(rvfVar3, rvfVar3.c);
                        rvfVar2.a = tdfVar2;
                        tdfVar = tdfVar2;
                    }
                    Iterator it3 = tdfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) rvfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(rvfVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(rvfVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(nsf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(nsf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(nsf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(nsf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(nsf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        zgf zgfVar = new zgf(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = rif.TYPE_THIN;
                        z0e z0eVar2 = new z0e((byte) 3);
                        z0eVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        z0eVar2.b = (e6e) next2;
                        z0eVar2.d = zgfVar;
                        obj9.h = new o6e(z0eVar2);
                        nsf nsfVar2 = nsfVar;
                        ljf ljfVar2 = ljfVar;
                        kwb.c(1, new oe1(nsfVar2, new oy((rg4) obj9, 0), ljfVar2, nsfVar.c(), (byte) 5));
                        ljfVar = ljfVar2;
                        nsfVar = nsfVar2;
                        i = 3;
                        m3Var3 = null;
                    }
                    hashMap2.remove(ljfVar);
                    return;
                }
                return;
        }
    }

    public y1e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public y1e(cjd cjdVar, DataHolder dataHolder) {
        this.a = (byte) 6;
        this.b = dataHolder;
    }

    public y1e() {
        this.a = (byte) 0;
    }
}
