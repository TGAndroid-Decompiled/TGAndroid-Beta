package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.xml.sax.Attributes;
public final class xhb implements g3a, hp3, OnCompleteListener, me9, sid, rjd {
    public final byte a;
    public Object b;
    public Object c;

    public xhb(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = klb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new ilb(k));
            return;
        }
        String k2 = klb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                ilb ilbVar = (ilb) hashMap.get(str.trim());
                if (ilbVar != null) {
                    ((ArrayList) this.b).add(ilbVar);
                }
            }
        }
    }

    public static String s(xhb xhbVar) {
        List<String> list = (List) xhbVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) xhbVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                te6.i("Invalid application ID: ".concat(str));
                return null;
            }
        }
        if (list != null) {
            if (!list.isEmpty()) {
                if (str == null) {
                    sb.append("/");
                }
                sb.append("/");
                boolean z = true;
                for (String str2 : list) {
                    ee1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!ee1.a.matcher(str2).matches()) {
                        StringBuilder sb2 = new StringBuilder(str2.length());
                        for (int i = 0; i < str2.length(); i++) {
                            char charAt = str2.charAt(i);
                            if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && ((charAt < '0' || charAt > '9') && charAt != '_' && charAt != '-' && charAt != '.' && charAt != ':'))) {
                                sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                            } else {
                                sb2.append(charAt);
                            }
                        }
                        str2 = sb2.toString();
                    }
                    sb.append(str2);
                    z = false;
                }
            } else {
                te6.i("Must specify at least one namespace");
                return null;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override
    public final void a(String str, String str2) {
        btc btcVar = (btc) this.c;
        ip3 ip3Var = (ip3) this.b;
        if (!btcVar.K) {
            if (ip3Var == btcVar.f) {
                btcVar.a(str, str2);
            }
        } else if (ip3Var == btcVar.V) {
            btcVar.V = null;
            if (!str.isEmpty()) {
                btcVar.w(ip3Var, str);
            }
            btcVar.i();
            Log.d("VoiceLive", "field: final words in (" + btcVar.M.size() + " words)");
            btcVar.q();
        } else if (ip3Var != btcVar.f) {
        } else {
            Log.d("VoiceLive", "field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                btcVar.w(ip3Var, str);
            }
            btcVar.f = null;
            if (n8f.a == btcVar) {
                n8f.a = null;
            }
            btcVar.d = null;
            btcVar.e = null;
            btcVar.i();
            btcVar.q();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 10:
                jdd jddVar = new jdd((nc4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                add addVar = (add) ((xdd) obj).k();
                Parcel c = addVar.c();
                ocd.c(c, jddVar);
                ocd.b(c, (eo) this.c);
                c.writeStrongBinder(null);
                addVar.d(c, 2);
                return;
            default:
                nc4 nc4Var = (nc4) this.b;
                kxd kxdVar = (kxd) obj;
                f9e f9eVar = new f9e(nc4Var, (TaskCompletionSource) obj2);
                Context context = nc4Var.a;
                try {
                    i = b9d.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                rd9 rd9Var = (rd9) this.c;
                rd9Var.f = i;
                l3e l3eVar = (l3e) kxdVar.k();
                ho hoVar = new ho(new fr2(-1, -1, 0, true), true);
                hoVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = vqd.a;
                obtain.writeStrongBinder(f9eVar);
                obtain.writeInt(1);
                rd9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                hoVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    l3eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override
    public final void b(n28 n28Var) {
        obc obcVar = (obc) this.c;
        SparseArray sparseArray = obcVar.h;
        ne1 ne1Var = (ne1) this.b;
        if (n28Var.A() == 0 && (n28Var.A() & 128) != 0) {
            n28Var.O(6);
            int a = n28Var.a() / 4;
            for (int i = 0; i < a; i++) {
                n28Var.k(0, 4, ne1Var.b);
                ne1Var.l(0);
                int f = ne1Var.f(16);
                ne1Var.n(3);
                if (f == 0) {
                    ne1Var.n(13);
                } else {
                    int f2 = ne1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new h3a(new i7c(obcVar, f2)));
                        obcVar.n++;
                    }
                }
            }
            if (obcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void c0(String str, long j, int i, djd djdVar, long j2, long j3) {
        int i2;
        kjd kjdVar = (kjd) this.c;
        if (((rjd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(kjdVar.i)};
                oh6 oh6Var = kjdVar.a;
                Log.w(oh6Var.a, oh6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((pe9) kjdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((oe9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((rjd) this.b).c0(str, j, i2, djdVar, j2, j3);
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        ip3 ip3Var = (ip3) this.b;
        btc btcVar = (btc) this.c;
        if (ip3Var == btcVar.f) {
            String[] j = ho3.j(strArr, fArr, i);
            btcVar.J = j;
            etc etcVar = btcVar.h;
            if (etcVar != null) {
                etcVar.setDetected(j);
            }
            tsc tscVar = btcVar.L;
            if (tscVar != null) {
                tscVar.setDetected(btcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        ip3 ip3Var = (ip3) this.b;
        btc btcVar = (btc) this.c;
        if (ip3Var == btcVar.f) {
            btcVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((btc) this.c).p((ip3) this.b, str, -1);
    }

    @Override
    public final void g(int i, String str) {
        ((btc) this.c).p((ip3) this.b, str, i);
    }

    @Override
    public final void h(String str) {
        ip3 ip3Var = (ip3) this.b;
        btc btcVar = (btc) this.c;
        if (ip3Var == btcVar.f) {
            btcVar.h(str);
        }
    }

    public final void i(zc9 zc9Var, e59 e59Var) {
        os osVar = (os) this.b;
        tmc tmcVar = (tmc) osVar.get(zc9Var);
        if (tmcVar == null) {
            tmcVar = tmc.a();
            osVar.put(zc9Var, tmcVar);
        }
        tmcVar.c = e59Var;
        tmcVar.a |= 8;
    }

    public final void j(va3 va3Var) {
        synchronized (va3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new blc(this, va3Var, (byte) 1));
        }
    }

    public final String k(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((ilb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return klb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer l(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xhb.l(java.lang.String):java.lang.Integer");
    }

    public final boolean m() {
        dwc dwcVar = (dwc) this.c;
        if (dwcVar.R0 <= 0.0f && !dwcVar.u0()) {
            return false;
        }
        return true;
    }

    public final e59 n(zc9 zc9Var, int i) {
        tmc tmcVar;
        e59 e59Var;
        os osVar = (os) this.b;
        int d = osVar.d(zc9Var);
        if (d >= 0 && (tmcVar = (tmc) osVar.i(d)) != null) {
            int i2 = tmcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                tmcVar.a = i3;
                if (i == 4) {
                    e59Var = tmcVar.b;
                } else if (i == 8) {
                    e59Var = tmcVar.c;
                } else {
                    te6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    osVar.g(d);
                    tmcVar.a = 0;
                    tmcVar.b = null;
                    tmcVar.c = null;
                    tmc.d.q0(tmcVar);
                }
                return e59Var;
            }
        }
        return null;
    }

    public final void o(zc9 zc9Var) {
        tmc tmcVar = (tmc) ((os) this.b).get(zc9Var);
        if (tmcVar == null) {
            return;
        }
        tmcVar.a &= -2;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 8:
                r9d r9dVar = (r9d) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (r9dVar.f) {
                    r9dVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((qob) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public final void p(zc9 zc9Var) {
        os osVar = (os) this.b;
        fl6 fl6Var = (fl6) this.c;
        int m = fl6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (zc9Var == fl6Var.n(m)) {
                Object[] objArr = fl6Var.c;
                Object obj = objArr[m];
                Object obj2 = cld.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    fl6Var.a = true;
                }
            } else {
                m--;
            }
        }
        tmc tmcVar = (tmc) osVar.get(zc9Var);
        if (tmcVar != null) {
            osVar.remove(zc9Var);
            tmcVar.a = 0;
            tmcVar.b = null;
            tmcVar.c = null;
            tmc.d.q0(tmcVar);
        }
    }

    public final void q(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new lab(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void r(nlc nlcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new j9c(this, nlcVar, (byte) 24));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return "Bounds{lower=" + ((kt5) this.b) + " upper=" + ((kt5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u0(String str, long j, long j2, long j3) {
        rjd rjdVar = (rjd) this.b;
        if (rjdVar != null) {
            rjdVar.u0(str, j, j2, j3);
        }
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        sgd sgdVar = (sgd) this.b;
        bgd bgdVar = (bgd) this.c;
        bgdVar.getClass();
        if (sgd.e()) {
            z = ((Boolean) sgd.c(new vy7("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = bgdVar.a();
        } else {
            map = bgdVar.e;
        }
        if (map == null) {
            synchronized (bgdVar.d) {
                Map map2 = bgdVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = bgdVar.a();
                    bgdVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(sgdVar.b);
    }

    @Override
    public final void c(zxb zxbVar, m94 m94Var, qbc qbcVar) {
    }

    public xhb(Context context) {
        this.a = (byte) 15;
        this.b = context;
    }

    public xhb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public xhb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public xhb(String str, List list) {
        this.a = (byte) 21;
        this.b = str;
        this.c = list;
    }

    public xhb(qob qobVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 11;
        this.b = taskCompletionSource;
        Objects.requireNonNull(qobVar);
        this.c = qobVar;
    }

    public xhb(d3d d3dVar) {
        this.a = (byte) 19;
        this.b = d3dVar == null ? null : d3dVar.b;
    }

    public xhb(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new vqa(0);
                this.c = new fl6();
                return;
        }
    }

    public xhb(Handler handler, clc clcVar) {
        this.a = (byte) 3;
        if (clcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = clcVar;
    }

    public xhb(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 7;
        this.b = o7d.f(bounds);
        this.c = o7d.e(bounds);
    }

    public xhb(btc btcVar) {
        this.a = (byte) 5;
        this.c = btcVar;
    }

    public xhb(obc obcVar) {
        this.a = (byte) 2;
        this.c = obcVar;
        this.b = new ne1(4, new byte[4]);
    }

    public xhb(byte b, boolean z) {
        this.a = b;
    }
}
