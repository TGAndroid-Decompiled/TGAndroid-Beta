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
public final class x3e implements Runnable {
    public final byte a;
    public Object b;

    public x3e(muf mufVar) {
        this.a = (byte) 7;
        jlf jlfVar = jlf.UNKNOWN_EVENT;
        this.b = mufVar;
    }

    @Override
    public final void run() {
        u2e u2eVar;
        hzd hzdVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                o4e o4eVar = (o4e) this.b;
                if (o4eVar != null && (u2eVar = o4eVar.n) != null) {
                    this.b = null;
                    if (u2eVar.isDone()) {
                        Object obj = o4eVar.a;
                        if (obj == null) {
                            if (u2eVar.isDone()) {
                                if (wzd.h.f(o4eVar, null, o4e.h(u2eVar))) {
                                    o4e.j(o4eVar);
                                    return;
                                }
                                return;
                            }
                            fzd fzdVar = new fzd(o4eVar, u2eVar);
                            if (wzd.h.f(o4eVar, null, fzdVar)) {
                                try {
                                    u2eVar.c(fzdVar, w0e.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        hzdVar = new hzd(th);
                                    } catch (Error | Exception unused) {
                                        hzdVar = hzd.b;
                                    }
                                    wzd.h.f(o4eVar, fzdVar, hzdVar);
                                    return;
                                }
                            }
                            obj = o4eVar.a;
                        }
                        if (obj instanceof ezd) {
                            u2eVar.cancel(((ezd) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = o4eVar.r;
                        o4eVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (wzd.h.f(o4eVar, null, new hzd(new TimeoutException(str + ": " + u2eVar.toString())))) {
                            o4e.j(o4eVar);
                        }
                        u2eVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        u2eVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 1:
                List list = ((k4e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 2:
                y7f y7fVar = (y7f) this.b;
                hcf hcfVar = y7fVar.g;
                if (hcfVar != null) {
                    y7fVar.a.a((tjf) y7fVar.c.b(hcfVar).a(), 223);
                }
                y7fVar.e();
                return;
            case 3:
                clf clfVar = (clf) this.b;
                HashSet hashSet = clfVar.f;
                SharedPreferences sharedPreferences = clfVar.b;
                HashSet hashSet2 = clfVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = clfVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        clf.i.b("Upload the feature usage report.", new Object[0]);
                        ajf l = djf.l();
                        String str2 = clf.j;
                        l.c();
                        djf.n((djf) l.b, str2);
                        String str3 = clfVar.c;
                        l.c();
                        djf.m((djf) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        hif l2 = kif.l();
                        l2.c();
                        kif.n((kif) l2.b, arrayList);
                        l2.c();
                        kif.m((kif) l2.b, (djf) l.a());
                        rjf m = tjf.m();
                        m.c();
                        tjf.s((tjf) m.b, (kif) l2.a());
                        clfVar.a.a((tjf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((ehf) it.next()).a);
                                String j4 = o40.j("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(j4)) {
                                    j4 = o40.j("feature_usage_timestamp_detected_feature_", num);
                                }
                                String j5 = o40.j("feature_usage_timestamp_reported_feature_", num);
                                if (!TextUtils.equals(j4, j5)) {
                                    long j6 = j2;
                                    long j7 = sharedPreferences.getLong(j4, j6);
                                    edit.remove(j4);
                                    if (j7 != j6) {
                                        edit.putLong(j5, j7);
                                    }
                                    j2 = j6;
                                }
                            }
                        }
                        clfVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ujf ujfVar = (ujf) this.b;
                y8f y8fVar = y8f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = ujfVar.j;
                gnd gndVar = (gnd) hashMap.get(y8fVar);
                if (gndVar != null) {
                    gnd gndVar2 = gndVar;
                    ald aldVar = gndVar2.a;
                    if (aldVar == null) {
                        gnd gndVar3 = gndVar2;
                        ald aldVar2 = new ald(gndVar3, gndVar3.c);
                        gndVar2.a = aldVar2;
                        aldVar = aldVar2;
                    }
                    Iterator it2 = aldVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) gndVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(gndVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(gndVar, next, list2, (m3) null);
                        }
                        ArrayList arrayList2 = new ArrayList(m3Var);
                        Collections.sort(arrayList2);
                        ?? obj3 = new Object();
                        int size = arrayList2.size();
                        long j8 = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj4 = arrayList2.get(i2);
                            i2++;
                            j8 = ((Long) obj4).longValue() + j8;
                        }
                        obj3.c = Long.valueOf((j8 / arrayList2.size()) & Long.MAX_VALUE);
                        obj3.a = Long.valueOf(ujf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(ujf.a(arrayList2, 75.0d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(ujf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(ujf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(ujf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        n5f n5fVar = new n5f(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = n8f.TYPE_THIN;
                        dyd dydVar = new dyd((byte) 3);
                        dydVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        dydVar.b = (x4e) next;
                        dydVar.d = n5fVar;
                        obj5.f = new j5e(dydVar);
                        n4c.c(1, new re1(ujfVar, new oy((eq) obj5, 0), y8fVar, ujfVar.b(), (byte) 4));
                    }
                    hashMap.remove(y8fVar);
                    return;
                }
                return;
            case 5:
                ((ewf) this.b).g(false);
                return;
            case 6:
                DataHolder dataHolder = (DataHolder) this.b;
                int i3 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                muf mufVar = (muf) this.b;
                jlf jlfVar = jlf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = mufVar.j;
                pxf pxfVar = (pxf) hashMap2.get(jlfVar);
                if (pxfVar != null) {
                    pxf pxfVar2 = pxfVar;
                    rff rffVar = pxfVar2.a;
                    if (rffVar == null) {
                        pxf pxfVar3 = pxfVar2;
                        rff rffVar2 = new rff(pxfVar3, pxfVar3.c);
                        pxfVar2.a = rffVar2;
                        rffVar = rffVar2;
                    }
                    Iterator it3 = rffVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) pxfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(pxfVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(pxfVar, next2, list3, m3Var3);
                        }
                        ArrayList arrayList3 = new ArrayList(m3Var2);
                        Collections.sort(arrayList3);
                        ?? obj7 = new Object();
                        int size3 = arrayList3.size();
                        long j9 = 0;
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj8 = arrayList3.get(i4);
                            i4++;
                            j9 = ((Long) obj8).longValue() + j9;
                        }
                        obj7.c = Long.valueOf((j9 / arrayList3.size()) & Long.MAX_VALUE);
                        obj7.a = Long.valueOf(muf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(muf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(muf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(muf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(muf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        xif xifVar = new xif(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = pkf.TYPE_THIN;
                        dyd dydVar2 = new dyd((byte) 5);
                        dydVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        dydVar2.b = (d8e) next2;
                        dydVar2.d = xifVar;
                        obj9.h = new n8e(dydVar2);
                        muf mufVar2 = mufVar;
                        jlf jlfVar2 = jlfVar;
                        n4c.c(1, new re1(mufVar2, new oy((hh4) obj9, 0), jlfVar2, mufVar.c(), (byte) 5));
                        jlfVar = jlfVar2;
                        mufVar = mufVar2;
                        i = 3;
                        m3Var3 = null;
                    }
                    hashMap2.remove(jlfVar);
                    return;
                }
                return;
        }
    }

    public x3e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public x3e(bld bldVar, DataHolder dataHolder) {
        this.a = (byte) 6;
        this.b = dataHolder;
    }

    public x3e() {
        this.a = (byte) 0;
    }
}
