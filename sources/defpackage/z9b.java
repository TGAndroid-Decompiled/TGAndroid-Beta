package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaExtractor;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.xml.sax.Attributes;
public final class z9b implements eab, w0a, lo3, OnCompleteListener, ac9, wfd, vgd {
    public final byte a;
    public Object b;
    public Object c;

    public z9b(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 2;
        this.c = attributes;
        String k = xib.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new vib(k));
            return;
        }
        String k2 = xib.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                vib vibVar = (vib) hashMap.get(str.trim());
                if (vibVar != null) {
                    ((ArrayList) this.b).add(vibVar);
                }
            }
        }
    }

    public static String u(z9b z9bVar) {
        List<String> list = (List) z9bVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) z9bVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                kr5.i("Invalid application ID: ".concat(str));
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
                    sd1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!sd1.a.matcher(str2).matches()) {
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
                kr5.i("Must specify at least one namespace");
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
        mqc mqcVar = (mqc) this.c;
        mo3 mo3Var = (mo3) this.b;
        if (!mqcVar.K) {
            if (mo3Var == mqcVar.f) {
                mqcVar.a(str, str2);
            }
        } else if (mo3Var == mqcVar.V) {
            mqcVar.V = null;
            if (!str.isEmpty()) {
                mqcVar.w(mo3Var, str);
            }
            mqcVar.g();
            Log.d("VoiceLive", "field: final words in (" + mqcVar.M.size() + " words)");
            mqcVar.q();
        } else if (mo3Var != mqcVar.f) {
        } else {
            Log.d("VoiceLive", "field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                mqcVar.w(mo3Var, str);
            }
            mqcVar.f = null;
            if (p5f.a == mqcVar) {
                p5f.a = null;
            }
            mqcVar.d = null;
            mqcVar.e = null;
            mqcVar.g();
            mqcVar.q();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 11:
                nad nadVar = new nad((mb4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                ead eadVar = (ead) ((bbd) obj).k();
                Parcel c = eadVar.c();
                s9d.c(c, nadVar);
                s9d.b(c, (eo) this.c);
                c.writeStrongBinder(null);
                eadVar.d(c, 2);
                return;
            default:
                mb4 mb4Var = (mb4) this.b;
                oud oudVar = (oud) obj;
                i6e i6eVar = new i6e(mb4Var, (TaskCompletionSource) obj2);
                Context context = mb4Var.a;
                try {
                    i = e6d.a(context).a(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                fb9 fb9Var = (fb9) this.c;
                fb9Var.f = i;
                p0e p0eVar = (p0e) oudVar.k();
                ho hoVar = new ho(new lq2(-1, -1, 0, true), true);
                hoVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = znd.a;
                obtain.writeStrongBinder(i6eVar);
                obtain.writeInt(1);
                fb9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                hoVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    p0eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override
    public final void b(b08 b08Var) {
        z8c z8cVar = (z8c) this.c;
        SparseArray sparseArray = z8cVar.h;
        be1 be1Var = (be1) this.b;
        if (b08Var.A() == 0 && (b08Var.A() & 128) != 0) {
            b08Var.O(6);
            int a = b08Var.a() / 4;
            for (int i = 0; i < a; i++) {
                b08Var.k(0, 4, be1Var.b);
                be1Var.l(0);
                int f = be1Var.f(16);
                be1Var.n(3);
                if (f == 0) {
                    be1Var.n(13);
                } else {
                    int f2 = be1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new x0a(new u4c(z8cVar, f2)));
                        z8cVar.n++;
                    }
                }
            }
            if (z8cVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void b0(String str, long j, int i, hgd hgdVar, long j2, long j3) {
        int i2;
        ogd ogdVar = (ogd) this.c;
        if (((vgd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(ogdVar.i)};
                mf6 mf6Var = ogdVar.a;
                Log.w(mf6Var.a, mf6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((dc9) ogdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((cc9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((vgd) this.b).b0(str, j, i2, hgdVar, j2, j3);
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        mo3 mo3Var = (mo3) this.b;
        mqc mqcVar = (mqc) this.c;
        if (mo3Var == mqcVar.f) {
            String[] j = ln3.j(strArr, fArr, i);
            mqcVar.J = j;
            pqc pqcVar = mqcVar.h;
            if (pqcVar != null) {
                pqcVar.setDetected(j);
            }
            eqc eqcVar = mqcVar.L;
            if (eqcVar != null) {
                eqcVar.setDetected(mqcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        mo3 mo3Var = (mo3) this.b;
        mqc mqcVar = (mqc) this.c;
        if (mo3Var == mqcVar.f) {
            mqcVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((mqc) this.c).p((mo3) this.b, str, -1);
    }

    @Override
    public final String g() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override
    public final void h(int i, String str) {
        ((mqc) this.c).p((mo3) this.b, str, i);
    }

    @Override
    public final void i(String str) {
        mo3 mo3Var = (mo3) this.b;
        mqc mqcVar = (mqc) this.c;
        if (mo3Var == mqcVar.f) {
            mqcVar.i(str);
        }
    }

    @Override
    public final Closeable j(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void k(na9 na9Var, u29 u29Var) {
        ps psVar = (ps) this.b;
        dkc dkcVar = (dkc) psVar.get(na9Var);
        if (dkcVar == null) {
            dkcVar = dkc.a();
            psVar.put(na9Var, dkcVar);
        }
        dkcVar.c = u29Var;
        dkcVar.a |= 8;
    }

    public final void l(y93 y93Var) {
        synchronized (y93Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new lic(this, y93Var, (byte) 1));
        }
    }

    public final String m(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((vib) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return xib.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer n(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9b.n(java.lang.String):java.lang.Integer");
    }

    public final boolean o() {
        otc otcVar = (otc) this.c;
        if (otcVar.M0 <= 0.0f && !otcVar.s0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 9:
                v6d v6dVar = (v6d) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (v6dVar.f) {
                    v6dVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((qkc) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public final u29 p(na9 na9Var, int i) {
        dkc dkcVar;
        u29 u29Var;
        ps psVar = (ps) this.b;
        int d = psVar.d(na9Var);
        if (d >= 0 && (dkcVar = (dkc) psVar.i(d)) != null) {
            int i2 = dkcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                dkcVar.a = i3;
                if (i == 4) {
                    u29Var = dkcVar.b;
                } else if (i == 8) {
                    u29Var = dkcVar.c;
                } else {
                    kr5.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    psVar.g(d);
                    dkcVar.a = 0;
                    dkcVar.b = null;
                    dkcVar.c = null;
                    dkc.d.r0(dkcVar);
                }
                return u29Var;
            }
        }
        return null;
    }

    public final void q(na9 na9Var) {
        dkc dkcVar = (dkc) ((ps) this.b).get(na9Var);
        if (dkcVar == null) {
            return;
        }
        dkcVar.a &= -2;
    }

    public final void r(na9 na9Var) {
        ps psVar = (ps) this.b;
        ej6 ej6Var = (ej6) this.c;
        int m = ej6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (na9Var == ej6Var.n(m)) {
                Object[] objArr = ej6Var.c;
                Object obj = objArr[m];
                Object obj2 = fid.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    ej6Var.a = true;
                }
            } else {
                m--;
            }
        }
        dkc dkcVar = (dkc) psVar.get(na9Var);
        if (dkcVar != null) {
            psVar.remove(na9Var);
            dkcVar.a = 0;
            dkcVar.b = null;
            dkcVar.c = null;
            dkc.d.r0(dkcVar);
        }
    }

    public final void s(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new z7b(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void t(xic xicVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new n9c(this, xicVar, (byte) 22));
        }
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        vgd vgdVar = (vgd) this.b;
        if (vgdVar != null) {
            vgdVar.t0(str, j, j2, j3);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return "Bounds{lower=" + ((lr5) this.b) + " upper=" + ((lr5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        wdd wddVar = (wdd) this.b;
        fdd fddVar = (fdd) this.c;
        fddVar.getClass();
        if (wdd.e()) {
            z = ((Boolean) wdd.c(new vt2("gms:phenotype:phenotype_flag:debug_disable_caching", (byte) 3))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = fddVar.a();
        } else {
            map = fddVar.e;
        }
        if (map == null) {
            synchronized (fddVar.d) {
                Map map2 = fddVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = fddVar.a();
                    fddVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(wddVar.b);
    }

    @Override
    public final void c(kvb kvbVar, p84 p84Var, b9c b9cVar) {
    }

    public z9b(Context context) {
        this.a = (byte) 16;
        this.b = context;
    }

    public z9b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public z9b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public z9b(String str, List list) {
        this.a = (byte) 22;
        this.b = str;
        this.c = list;
    }

    public z9b(qkc qkcVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 12;
        this.b = taskCompletionSource;
        Objects.requireNonNull(qkcVar);
        this.c = qkcVar;
    }

    public z9b(h0d h0dVar) {
        this.a = (byte) 20;
        this.b = h0dVar == null ? null : h0dVar.b;
    }

    public z9b(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new goa(0);
                this.c = new ej6();
                return;
        }
    }

    public z9b(Handler handler, mic micVar) {
        this.a = (byte) 4;
        if (micVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = micVar;
    }

    public z9b(mqc mqcVar) {
        this.a = (byte) 6;
        this.c = mqcVar;
    }

    public z9b(z8c z8cVar) {
        this.a = (byte) 3;
        this.c = z8cVar;
        this.b = new be1(4, new byte[4]);
    }

    public z9b(byte b, boolean z) {
        this.a = b;
    }
}
