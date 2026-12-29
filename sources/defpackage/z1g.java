package defpackage;

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.utils.twidget.z;
public abstract class z1g {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final uua e = new uua((byte) 27);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final v1g l = new v1g((byte) 0);

    public static void A(w1g w1gVar) {
        f2g f2gVar = w1gVar.v;
        if (w1gVar.L) {
            if (w1gVar.D >= 2) {
                return;
            }
            w1gVar.L = false;
            f2gVar.n();
        }
        f2gVar.a();
    }

    public static String B(int i2, int i3, long j2) {
        return i2 + "/" + j2 + "/" + i3;
    }

    public static String C(String str) {
        if (str != null && !str.isEmpty()) {
            return str;
        }
        return null;
    }

    public static void D() {
        ArrayList arrayList = new ArrayList();
        for (w1g w1gVar : a.values()) {
            if (w1gVar.v != null && w1gVar.z == 0 && !g.contains(w1gVar)) {
                arrayList.add(w1gVar);
            }
        }
        Collections.sort(arrayList, new wxf((byte) 3));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            f2g f2gVar = ((w1g) arrayList.get(i2)).v;
            if (i2 >= 4) {
                f2gVar.n();
            }
            if (i2 >= 12 && f2gVar.e == null) {
                f2gVar.f = null;
            }
        }
    }

    public static void E() {
        long j2;
        f2g f2gVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (w1g w1gVar : a.values()) {
            long j4 = w1gVar.l;
            boolean z = w1gVar.o;
            if (j4 != 0 || z) {
                if (!w1gVar.k && w1gVar.z != 0 && !j && (f2gVar = w1gVar.v) != null && f2gVar.e != null && f2gVar.z) {
                    int i2 = w1gVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = w1gVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = w1gVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), w1gVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                y1g y1gVar = (y1g) entry.getValue();
                nm.r(y1gVar.g);
                if (y1gVar.f != 0) {
                    ConnectionsManager.getInstance(y1gVar.a).cancelRequest(y1gVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                w1g w1gVar2 = (w1g) entry2.getValue();
                int i3 = w1gVar2.b;
                long j5 = w1gVar2.l;
                if (w1gVar2.o) {
                    j2 = w1gVar2.n;
                } else {
                    j2 = 0;
                }
                y1g y1gVar2 = new y1g(j5, i3, j2);
                y1gVar2.d = w1gVar2.s;
                hashMap2.put((String) entry2.getKey(), y1gVar2);
                nm.i3(y1gVar2.g, y1gVar2.e * 1000);
            }
        }
    }

    public static boolean F(w1g w1gVar) {
        if (w1gVar.i && !w1gVar.k && mk7.w1(w1gVar.b).r4.D0.f) {
            return true;
        }
        return false;
    }

    public static void a(w1g w1gVar, String str, String str2) {
        if (!TextUtils.equals(w1gVar.q, str) || !TextUtils.equals(w1gVar.r, str2)) {
            w1gVar.q = str;
            w1gVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = w1gVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = w1gVar.s;
            }
            f2g f2gVar = w1gVar.v;
            if (f2gVar != null) {
                f2gVar.i(f(str, str2));
            }
        }
    }

    public static void b() {
        ArrayList arrayList = h;
        if (!arrayList.isEmpty() && z()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                nm.h3((Runnable) obj);
            }
        }
    }

    public static int c(String str, f2g f2gVar, int i2) {
        w1g w1gVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            w1gVar = (w1g) a.get(str);
        } else {
            w1gVar = null;
        }
        int i6 = 0;
        if (w1gVar == null) {
            return 0;
        }
        if (w1gVar.f > 0) {
            return nm.M(Math.max(50, Math.min(600, i3)));
        }
        if (f2gVar != null && Math.abs(f2gVar.j - i2) <= 1) {
            i4 = f2gVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(nm.M(600.0f), Math.max(nm.M(50.0f), i4));
        }
        x1g x1gVar = (x1g) b.get(w1gVar.a());
        if (x1gVar != null) {
            int e2 = e(i2);
            synchronized (x1gVar) {
                ArrayList arrayList = x1gVar.a;
                int size = arrayList.size();
                int i7 = Integer.MAX_VALUE;
                i5 = 0;
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    int[] iArr = (int[]) obj;
                    int abs = Math.abs(iArr[0] - e2);
                    if (abs < i7) {
                        i5 = iArr[1];
                        i7 = abs;
                    }
                }
            }
            i6 = i5;
        }
        if (i6 <= 0) {
            i6 = 160;
        }
        return nm.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(w1g w1gVar) {
        k2d k2dVar;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = w1gVar.h;
            boolean z2 = w1gVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", w1gVar.j);
            jSONObject.put("preview", w1gVar.k);
            jSONObject.put("wallet", F(w1gVar));
            Object obj = w1gVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (w1gVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                k2dVar = t9f.h(w1gVar.b).f();
            } else {
                k2dVar = null;
            }
            if (k2dVar != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", k2dVar.id);
                if (!TextUtils.isEmpty(k2dVar.first_name)) {
                    jSONObject2.put("firstName", k2dVar.first_name);
                }
                if (!TextUtils.isEmpty(k2dVar.last_name)) {
                    jSONObject2.put("lastName", k2dVar.last_name);
                }
                String p = faf.p(k2dVar);
                if (!TextUtils.isEmpty(p)) {
                    jSONObject2.put("username", p);
                }
                jSONObject2.put("isPremium", k2dVar.premium);
                jSONObject.put("viewer", jSONObject2);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public static int e(int i2) {
        return Math.round(i2 / nm.p);
    }

    public static String f(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            Object obj = str;
            if (str == null) {
                obj = JSONObject.NULL;
            }
            jSONObject.put("chatData", obj);
            Object obj2 = str2;
            if (str2 == null) {
                obj2 = JSONObject.NULL;
            }
            jSONObject.put("publicData", obj2);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public static w1g g(f2g f2gVar) {
        if (f2gVar == null) {
            return null;
        }
        return (w1g) a.get(f2gVar.a);
    }

    public static f2g h(String str) {
        w1g w1gVar;
        String str2;
        if (m(str)) {
            w1gVar = (w1g) a.get(str);
        } else {
            w1gVar = null;
        }
        if (w1gVar == null || z.a()) {
            return null;
        }
        synchronized (w1gVar) {
            f2g f2gVar = w1gVar.v;
            if (f2gVar == null) {
                String str3 = w1gVar.u;
                if (str3 == null) {
                    str3 = l(w1gVar.g);
                    w1gVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                f2g f2gVar2 = new f2g(a.b, w1gVar.a, w1gVar.u);
                try {
                    str2 = fj6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                f2gVar2.s = str2;
                f2gVar2.t = null;
                int i2 = w1gVar.b;
                long j2 = w1gVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                f2gVar2.A = j3;
                String d2 = d(w1gVar);
                if (d2 != null) {
                    f2gVar2.v = d2;
                }
                f2gVar2.i(f(w1gVar.q, w1gVar.r));
                f2gVar2.d = l;
                w1gVar.v = f2gVar2;
                f2gVar = f2gVar2;
            }
            return f2gVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        nm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (w1g w1gVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(w1gVar.a());
            if (jSONObject2 != null) {
                jSONObject = jSONObject2.optJSONObject("local");
            } else {
                jSONObject = null;
            }
            if (jSONObject != null && jSONObject.length() != 0) {
                str = jSONObject.toString();
            } else {
                str = "";
            }
            String str2 = str;
            cn7 c0 = cn7.c0(w1gVar.b);
            c0.a.b(new ef7(c0, str2, w1gVar.c, w1gVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, f2g f2gVar, int i2) {
        w1g w1gVar;
        int[] iArr = null;
        if (m(str)) {
            w1gVar = (w1g) a.get(str);
        } else {
            w1gVar = null;
        }
        if (w1gVar == null) {
            return "none";
        }
        if (w1gVar.f > 0) {
            return "anchor " + w1gVar.f;
        } else if (f2gVar != null && Math.abs(f2gVar.j - i2) <= 1 && f2gVar.h > 0) {
            return "frame";
        } else {
            x1g x1gVar = (x1g) b.get(w1gVar.a());
            if (x1gVar != null) {
                int e2 = e(i2);
                synchronized (x1gVar) {
                    ArrayList arrayList = x1gVar.a;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        int[] iArr2 = (int[]) obj;
                        if (iArr == null || Math.abs(iArr2[0] - e2) < Math.abs(iArr[0] - e2)) {
                            iArr = iArr2;
                        }
                    }
                }
            }
            if (iArr != null && iArr[1] > 0) {
                if (iArr[0] == e(i2)) {
                    return "cache";
                }
                return "cache of width " + iArr[0];
            }
            return "placeholder";
        }
    }

    public static x1g k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        x1g x1gVar = (x1g) concurrentHashMap.get(str);
        if (x1gVar == null) {
            x1g x1gVar2 = new x1g();
            x1g x1gVar3 = (x1g) concurrentHashMap.putIfAbsent(str, x1gVar2);
            if (x1gVar3 == null) {
                return x1gVar2;
            }
            return x1gVar3;
        }
        return x1gVar;
    }

    public static String l(byte[] bArr) {
        boolean z;
        InputStream inflaterInputStream;
        String str;
        if (bArr == null) {
            return null;
        }
        if (bArr.length >= 2 && (bArr[0] & 255) == 31 && (bArr[1] & 255) == 139) {
            z = true;
        } else {
            z = false;
        }
        try {
            if (z) {
                inflaterInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            } else {
                inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr));
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length << 2);
            try {
                byte[] bArr2 = new byte[8192];
                while (true) {
                    int read = inflaterInputStream.read(bArr2);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr2, 0, read);
                }
                if (z21.a) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("widget payload: ");
                    if (z) {
                        str = "gzip";
                    } else {
                        str = "zlib";
                    }
                    sb.append(str);
                    sb.append(", ");
                    sb.append(bArr.length);
                    sb.append(" -> ");
                    sb.append(byteArrayOutputStream.size());
                    sb.append(" bytes");
                    ug4.b(sb.toString());
                }
                String str2 = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                byteArrayOutputStream.close();
                inflaterInputStream.close();
                return str2;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        if (str != null && str.startsWith("tg-widget:")) {
            return true;
        }
        return false;
    }

    public static qoc n(String str) {
        TL_iv.pageBlockEmbed pageblockembed = new TL_iv.pageBlockEmbed();
        pageblockembed.url = str;
        pageblockembed.html = "";
        ?? tLObject = new TLObject();
        pageblockembed.caption = tLObject;
        tLObject.text = new TL_iv.textEmpty();
        pageblockembed.caption.credit = new TL_iv.textEmpty();
        qoc qocVar = new qoc();
        qocVar.blocks.add(pageblockembed);
        return qocVar;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() < 3 && !j) {
                ArrayList arrayList2 = f;
                long j2 = Long.MAX_VALUE;
                w1g w1gVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    w1g w1gVar2 = (w1g) arrayList2.get(size);
                    if (w1gVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (w1g w1gVar3 : a.values()) {
                            if (w1gVar3.z != 0 && w1gVar3.b == w1gVar2.b && w1gVar3.c == w1gVar2.c) {
                                j3 = Math.min(j3, Math.abs(w1gVar3.d - w1gVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            w1gVar = w1gVar2;
                            j2 = j3;
                        }
                    }
                }
                if (w1gVar != null) {
                    arrayList2.remove(w1gVar);
                    f2g f2gVar = w1gVar.v;
                    if (f2gVar != null && !w1gVar.L && w1gVar.z <= 0) {
                        String j4 = j(w1gVar.a, f2gVar, w1gVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            f2gVar.m(w1gVar.M);
                            if (f2gVar.r == null) {
                                f2gVar.k(q2g.a(null, w1gVar.N));
                            }
                            if (!f2gVar.n) {
                                arrayList.add(w1gVar);
                                A(w1gVar);
                                nm.i3(w1gVar.O, 4000L);
                            }
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public static ew9 p(ArrayList arrayList) {
        int size = arrayList.size();
        ew9 ew9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ew9 ew9Var2 = (ew9) obj;
            if (ew9Var == null || ew9Var2.i0 > ew9Var.i0) {
                ew9Var = ew9Var2;
            }
        }
        return ew9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (w1g w1gVar : a.values()) {
            f2g f2gVar = w1gVar.v;
            if (f2gVar != null && f2gVar.o != z) {
                f2gVar.o = z;
                z zVar = f2gVar.e;
                if (zVar != null) {
                    if (f2gVar.m && !z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zVar.g(z2);
                }
            }
        }
        if (z) {
            i();
        } else {
            o();
        }
        E();
    }

    public static void r(f2g f2gVar) {
        w1g g2 = g(f2gVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(w1g w1gVar) {
        nm.r(w1gVar.O);
        if (!g.remove(w1gVar)) {
            return;
        }
        D();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (w1g w1gVar : a.values()) {
            if (w1gVar.o && w1gVar.b == i2 && w1gVar.n == j2) {
                a(w1gVar, C(str), w1gVar.r);
            }
        }
    }

    public static void u(f2g f2gVar) {
        boolean z;
        w1g g2 = g(f2gVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (f2gVar.o != z2) {
            f2gVar.o = z2;
            z zVar = f2gVar.e;
            if (zVar != null) {
                if (f2gVar.m && !z2) {
                    z = true;
                } else {
                    z = false;
                }
                zVar.g(z);
            }
        }
        if (g2.B) {
            A(g2);
        } else {
            g2.C = true;
        }
        D();
        E();
    }

    public static void v(int i2) {
        nm.h3(new wx0(i2, (byte) 17));
    }

    public static String w(int i2, ntb ntbVar) {
        mtb mtbVar = (mtb) ntbVar.send_message;
        StringBuilder m = mob.m(i2, "tg-widget:preview/", "/");
        m.append(ntbVar.query_id);
        m.append("/");
        m.append(ntbVar.id);
        m.append("/");
        m.append(Arrays.hashCode(mtbVar.payload));
        String sb = m.toString();
        ConcurrentHashMap concurrentHashMap = a;
        if (!concurrentHashMap.containsKey(sb)) {
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
            tL_messageMediaWidget.width = mtbVar.width;
            tL_messageMediaWidget.height = mtbVar.height;
            tL_messageMediaWidget.payload = mtbVar.payload;
            tL_messageMediaWidget.public_data = mtbVar.public_data;
            tL_messageMediaWidget.public_data_hash = mtbVar.public_data_hash;
            tL_messageMediaWidget.chat_data = mtbVar.chat_data;
            tL_messageMediaWidget.widget_id = mtbVar.widget_id;
            w1g w1gVar = new w1g(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            w1gVar.B = true;
            concurrentHashMap.putIfAbsent(sb, w1gVar);
        }
        return sb;
    }

    public static void x(w1g w1gVar, f2g f2gVar, long j2, n5d n5dVar, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int i2 = w1gVar.b;
        int[] iArr = new int[1];
        sh7 sh7Var = new sh7(zArr, ConnectionsManager.getInstance(i2), iArr, f2gVar, j2, (byte) 25);
        final fp3 fp3Var = new fp3(zArr, sh7Var, f2gVar, j2);
        if (w1gVar.o) {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = mk7.w1(i2).s1(w1gVar.n);
            tLMethod.query_type = n5dVar;
            tLMethod.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    fp3 fp3Var2 = fp3Var;
                    hdd hddVar = (hdd) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b2) {
                        case 0:
                            fp3Var2.a(hddVar, tL_error);
                            return;
                        default:
                            fp3Var2.a(hddVar, tL_error);
                            return;
                    }
                }
            });
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.peer = mk7.w1(i2).n1(w1gVar.c);
            tLMethod2.msg_id = w1gVar.d;
            tLMethod2.query_type = n5dVar;
            tLMethod2.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod2, new lc((byte) 0), new nbf() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    fp3 fp3Var2 = fp3Var;
                    hdd hddVar = (hdd) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b2) {
                        case 0:
                            fp3Var2.a(hddVar, tL_error);
                            return;
                        default:
                            fp3Var2.a(hddVar, tL_error);
                            return;
                    }
                }
            });
        }
        nm.i3(sh7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static boolean z() {
        for (w1g w1gVar : a.values()) {
            f2g f2gVar = w1gVar.v;
            ew9 ew9Var = w1gVar.y;
            if (w1gVar.z != 0 && f2gVar != null && ew9Var != null && !w1gVar.L && !f2gVar.e()) {
                String j2 = j(w1gVar.a, f2gVar, ew9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
