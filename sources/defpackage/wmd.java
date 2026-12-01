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
public final class wmd implements Runnable {
    public final byte a;
    public Object b;

    public wmd(wof wofVar) {
        this.a = (byte) 8;
        uff uffVar = uff.UNKNOWN_EVENT;
        this.b = wofVar;
    }

    @Override
    public final void run() {
        exd exdVar;
        std stdVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        double d = 75.0d;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                dnd dndVar = (dnd) this.b;
                fi0 fi0Var = dndVar.e;
                fi0Var.k(0);
                ri0 ri0Var = xtd.i;
                fi0Var.j(24, dndVar.d, ri0Var);
                dndVar.c(ri0Var);
                return;
            case 1:
                yyd yydVar = (yyd) this.b;
                if (yydVar != null && (exdVar = yydVar.n) != null) {
                    this.b = null;
                    if (exdVar.isDone()) {
                        Object obj = yydVar.a;
                        if (obj == null) {
                            if (exdVar.isDone()) {
                                if (hud.h.f(yydVar, null, yyd.h(exdVar))) {
                                    yyd.j(yydVar);
                                    return;
                                }
                                return;
                            }
                            qtd qtdVar = new qtd(yydVar, exdVar);
                            if (hud.h.f(yydVar, null, qtdVar)) {
                                try {
                                    exdVar.c(qtdVar, hvd.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        stdVar = new std(th);
                                    } catch (Error | Exception unused) {
                                        stdVar = std.b;
                                    }
                                    hud.h.f(yydVar, qtdVar, stdVar);
                                    return;
                                }
                            }
                            obj = yydVar.a;
                        }
                        if (obj instanceof ptd) {
                            exdVar.cancel(((ptd) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = yydVar.r;
                        yydVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (hud.h.f(yydVar, null, new std(new TimeoutException(str + ": " + exdVar.toString())))) {
                            yyd.j(yydVar);
                        }
                        exdVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        exdVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 2:
                List list = ((uyd) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                k2f k2fVar = (k2f) this.b;
                s6f s6fVar = k2fVar.g;
                if (s6fVar != null) {
                    k2fVar.a.a((def) k2fVar.c.b(s6fVar).a(), 223);
                }
                k2fVar.e();
                return;
            case 4:
                nff nffVar = (nff) this.b;
                HashSet hashSet = nffVar.f;
                SharedPreferences sharedPreferences = nffVar.b;
                HashSet hashSet2 = nffVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = nffVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        nff.i.b("Upload the feature usage report.", new Object[0]);
                        ldf l = odf.l();
                        String str2 = nff.j;
                        l.c();
                        odf.n((odf) l.b, str2);
                        String str3 = nffVar.c;
                        l.c();
                        odf.m((odf) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        scf l2 = vcf.l();
                        l2.c();
                        vcf.n((vcf) l2.b, arrayList);
                        l2.c();
                        vcf.m((vcf) l2.b, (odf) l.a());
                        bef m = def.m();
                        m.c();
                        def.s((def) m.b, (vcf) l2.a());
                        nffVar.a.a((def) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((pbf) it.next()).a);
                                String i2 = m00.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = m00.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = m00.i("feature_usage_timestamp_reported_feature_", num);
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
                        nffVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                eef eefVar = (eef) this.b;
                k3f k3fVar = k3f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = eefVar.j;
                rhd rhdVar = (rhd) hashMap.get(k3fVar);
                if (rhdVar != null) {
                    rhd rhdVar2 = rhdVar;
                    lfd lfdVar = rhdVar2.a;
                    if (lfdVar == null) {
                        rhd rhdVar3 = rhdVar2;
                        lfd lfdVar2 = new lfd(rhdVar3, rhdVar3.c);
                        rhdVar2.a = lfdVar2;
                        lfdVar = lfdVar2;
                    }
                    Iterator it2 = lfdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) rhdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(rhdVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(rhdVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(eef.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(eef.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(eef.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(eef.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(eef.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        zze zzeVar = new zze(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = z2f.TYPE_THIN;
                        jxd jxdVar = new jxd((byte) 1);
                        jxdVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        jxdVar.b = (hzd) next;
                        jxdVar.d = zzeVar;
                        obj5.f = new tzd(jxdVar);
                        ksb.c(1, new rd1(eefVar, new px((dp) obj5, 0), k3fVar, eefVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(k3fVar);
                    return;
                }
                return;
            case 6:
                ((oqf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                wof wofVar = (wof) this.b;
                uff uffVar = uff.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = wofVar.j;
                zrf zrfVar = (zrf) hashMap2.get(uffVar);
                if (zrfVar != null) {
                    zrf zrfVar2 = zrfVar;
                    caf cafVar = zrfVar2.a;
                    if (cafVar == null) {
                        zrf zrfVar3 = zrfVar2;
                        caf cafVar2 = new caf(zrfVar3, zrfVar3.c);
                        zrfVar2.a = cafVar2;
                        cafVar = cafVar2;
                    }
                    Iterator it3 = cafVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) zrfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(zrfVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(zrfVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(wof.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(wof.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(wof.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(wof.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(wof.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        idf idfVar = new idf(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = aff.TYPE_THIN;
                        jxd jxdVar2 = new jxd((byte) 3);
                        jxdVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        jxdVar2.b = (n2e) next2;
                        jxdVar2.d = idfVar;
                        obj9.h = new x2e(jxdVar2);
                        wof wofVar2 = wofVar;
                        uff uffVar2 = uffVar;
                        ksb.c(1, new rd1(wofVar2, new px((df4) obj9, 0), uffVar2, wofVar.c(), (byte) 5));
                        uffVar = uffVar2;
                        wofVar = wofVar2;
                        i = 3;
                        m3Var3 = null;
                    }
                    hashMap2.remove(uffVar);
                    return;
                }
                return;
        }
    }

    public wmd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wmd(mfd mfdVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public wmd() {
        this.a = (byte) 1;
    }
}
