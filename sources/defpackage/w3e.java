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
public final class w3e implements Runnable {
    public final byte a;
    public Object b;

    public w3e(v5g v5gVar) {
        this.a = (byte) 8;
        uwf uwfVar = uwf.UNKNOWN_EVENT;
        this.b = v5gVar;
    }

    @Override
    public final void run() {
        hee heeVar;
        uae uaeVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        double d = 75.0d;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                e4e e4eVar = (e4e) this.b;
                qk0 qk0Var = e4eVar.d;
                qk0Var.k(0);
                bl0 bl0Var = zae.i;
                qk0Var.j(24, bl0Var);
                e4eVar.c(bl0Var);
                return;
            case 1:
                age ageVar = (age) this.b;
                if (ageVar != null && (heeVar = ageVar.n) != null) {
                    this.b = null;
                    if (heeVar.isDone()) {
                        Object obj = ageVar.a;
                        if (obj == null) {
                            if (heeVar.isDone()) {
                                if (jbe.h.f(ageVar, null, age.h(heeVar))) {
                                    age.j(ageVar);
                                    return;
                                }
                                return;
                            }
                            sae saeVar = new sae(ageVar, heeVar);
                            if (jbe.h.f(ageVar, null, saeVar)) {
                                try {
                                    heeVar.c(saeVar, jce.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        uaeVar = new uae(th);
                                    } catch (Error | Exception unused) {
                                        uaeVar = uae.b;
                                    }
                                    jbe.h.f(ageVar, saeVar, uaeVar);
                                    return;
                                }
                            }
                            obj = ageVar.a;
                        }
                        if (obj instanceof rae) {
                            heeVar.cancel(((rae) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = ageVar.r;
                        ageVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (jbe.h.f(ageVar, null, new uae(new TimeoutException(str + ": " + heeVar.toString())))) {
                            age.j(ageVar);
                        }
                        heeVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        heeVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 2:
                List list = ((wfe) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                jjf jjfVar = (jjf) this.b;
                rnf rnfVar = jjfVar.g;
                if (rnfVar != null) {
                    jjfVar.a.a((dvf) jjfVar.c.b(rnfVar).a(), 223);
                }
                jjfVar.e();
                return;
            case 4:
                nwf nwfVar = (nwf) this.b;
                HashSet hashSet = nwfVar.f;
                SharedPreferences sharedPreferences = nwfVar.b;
                HashSet hashSet2 = nwfVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = nwfVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        nwf.i.b("Upload the feature usage report.", new Object[0]);
                        kuf l = nuf.l();
                        String str2 = nwf.j;
                        l.c();
                        nuf.n((nuf) l.b, str2);
                        String str3 = nwfVar.c;
                        l.c();
                        nuf.m((nuf) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        stf l2 = vtf.l();
                        l2.c();
                        vtf.n((vtf) l2.b, arrayList);
                        l2.c();
                        vtf.m((vtf) l2.b, (nuf) l.a());
                        bvf m = dvf.m();
                        m.c();
                        dvf.s((dvf) m.b, (vtf) l2.a());
                        nwfVar.a.a((dvf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((osf) it.next()).a);
                                String i2 = y50.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = y50.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = y50.i("feature_usage_timestamp_reported_feature_", num);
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
                        nwfVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                evf evfVar = (evf) this.b;
                jkf jkfVar = jkf.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = evfVar.j;
                vyd vydVar = (vyd) hashMap.get(jkfVar);
                if (vydVar != null) {
                    vyd vydVar2 = vydVar;
                    swd swdVar = vydVar2.a;
                    if (swdVar == null) {
                        vyd vydVar3 = vydVar2;
                        swd swdVar2 = new swd(vydVar3, vydVar3.c);
                        vydVar2.a = swdVar2;
                        swdVar = swdVar2;
                    }
                    Iterator it2 = swdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) vydVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(vydVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(vydVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(evf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(evf.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(evf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(evf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(evf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        ygf ygfVar = new ygf(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = yjf.TYPE_THIN;
                        x3e x3eVar = new x3e((byte) 7);
                        x3eVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        x3eVar.b = (jge) next;
                        x3eVar.d = ygfVar;
                        obj5.f = new vge(x3eVar);
                        u9e.a(1, new gg1(evfVar, new tz((fr) obj5, 0), jkfVar, evfVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(jkfVar);
                    return;
                }
                return;
            case 6:
                ((n7g) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                v5g v5gVar = (v5g) this.b;
                uwf uwfVar = uwf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = v5gVar.j;
                y8g y8gVar = (y8g) hashMap2.get(uwfVar);
                if (y8gVar != null) {
                    y8g y8gVar2 = y8gVar;
                    brf brfVar = y8gVar2.a;
                    if (brfVar == null) {
                        y8g y8gVar3 = y8gVar2;
                        brf brfVar2 = new brf(y8gVar3, y8gVar3.c);
                        y8gVar2.a = brfVar2;
                        brfVar = brfVar2;
                    }
                    Iterator it3 = brfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) y8gVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(y8gVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(y8gVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(v5g.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(v5g.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(v5g.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(v5g.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(v5g.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        huf hufVar = new huf(obj7);
                        int size4 = arrayList3.size();
                        ehc ehcVar = new ehc((byte) 4);
                        ehcVar.d = awf.TYPE_THIN;
                        x3e x3eVar2 = new x3e((byte) 9);
                        x3eVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        x3eVar2.b = (qje) next2;
                        x3eVar2.d = hufVar;
                        ehcVar.h = new ake(x3eVar2);
                        v5g v5gVar2 = v5gVar;
                        uwf uwfVar2 = uwfVar;
                        u9e.a(1, new gg1(v5gVar2, new tz(ehcVar, 0), uwfVar2, v5gVar.c(), (byte) 5));
                        uwfVar = uwfVar2;
                        v5gVar = v5gVar2;
                        m3Var3 = null;
                        i = 3;
                    }
                    hashMap2.remove(uwfVar);
                    return;
                }
                return;
        }
    }

    public w3e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public w3e(twd twdVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public w3e() {
        this.a = (byte) 1;
    }
}
