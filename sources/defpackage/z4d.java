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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.utils.twidget.z;
public abstract class z4d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final jwa e = new jwa((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final o8f m = new o8f((byte) 29);

    public static boolean A() {
        for (w4d w4dVar : a.values()) {
            f5d f5dVar = w4dVar.v;
            dq9 dq9Var = w4dVar.y;
            if (w4dVar.z != 0 && f5dVar != null && dq9Var != null && !w4dVar.L && !f5dVar.e()) {
                String j2 = j(w4dVar.a, f5dVar, dq9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(w4d w4dVar) {
        f5d f5dVar = w4dVar.v;
        if (w4dVar.L) {
            if (w4dVar.D >= 2) {
                return;
            }
            w4dVar.L = false;
            f5dVar.n();
        }
        f5dVar.a();
    }

    public static String C(int i2, int i3, long j2) {
        return i2 + "/" + j2 + "/" + i3;
    }

    public static String D(String str) {
        if (str != null && !str.isEmpty()) {
            return str;
        }
        return null;
    }

    public static void E() {
        ArrayList arrayList = new ArrayList();
        for (w4d w4dVar : a.values()) {
            if (w4dVar.v != null && w4dVar.z == 0 && !g.contains(w4dVar)) {
                arrayList.add(w4dVar);
            }
        }
        Collections.sort(arrayList, new ara((byte) 18));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            f5d f5dVar = ((w4d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                f5dVar.n();
            }
            if (i2 >= 12 && f5dVar.e == null) {
                f5dVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        f5d f5dVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (w4d w4dVar : a.values()) {
            long j4 = w4dVar.l;
            boolean z = w4dVar.o;
            if (j4 != 0 || z) {
                if (!w4dVar.k && w4dVar.z != 0 && !j && (f5dVar = w4dVar.v) != null && f5dVar.e != null && f5dVar.z) {
                    int i2 = w4dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = w4dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = w4dVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), w4dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                y4d y4dVar = (y4d) entry.getValue();
                hl.r(y4dVar.g);
                if (y4dVar.f != 0) {
                    ConnectionsManager.getInstance(y4dVar.a).cancelRequest(y4dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                w4d w4dVar2 = (w4d) entry2.getValue();
                int i3 = w4dVar2.b;
                long j5 = w4dVar2.l;
                if (w4dVar2.o) {
                    j2 = w4dVar2.n;
                } else {
                    j2 = 0;
                }
                y4d y4dVar2 = new y4d(j5, i3, j2);
                y4dVar2.d = w4dVar2.s;
                hashMap2.put((String) entry2.getKey(), y4dVar2);
                hl.e3(y4dVar2.g, y4dVar2.e * 1000);
            }
        }
    }

    public static boolean G(w4d w4dVar) {
        if (w4dVar.i && !w4dVar.k && ef7.s1(w4dVar.b).l4.v0.f) {
            return true;
        }
        return false;
    }

    public static void a(w4d w4dVar, String str, String str2) {
        if (!TextUtils.equals(w4dVar.q, str) || !TextUtils.equals(w4dVar.r, str2)) {
            w4dVar.q = str;
            w4dVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = w4dVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = w4dVar.s;
            }
            f5d f5dVar = w4dVar.v;
            if (f5dVar != null) {
                f5dVar.i(f(str, str2));
            }
        }
    }

    public static void b() {
        ArrayList arrayList = h;
        if (!arrayList.isEmpty() && A()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                hl.d3((Runnable) obj);
            }
        }
    }

    public static int c(String str, f5d f5dVar, int i2) {
        w4d w4dVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            w4dVar = (w4d) a.get(str);
        } else {
            w4dVar = null;
        }
        int i6 = 0;
        if (w4dVar == null) {
            return 0;
        }
        if (w4dVar.f > 0) {
            return hl.M(Math.max(50, Math.min(600, i3)));
        }
        if (f5dVar != null && Math.abs(f5dVar.j - i2) <= 1) {
            i4 = f5dVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(hl.M(600.0f), Math.max(hl.M(50.0f), i4));
        }
        x4d x4dVar = (x4d) b.get(w4dVar.a());
        if (x4dVar != null) {
            int e2 = e(i2);
            synchronized (x4dVar) {
                ArrayList arrayList = x4dVar.a;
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
        return hl.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(w4d w4dVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = w4dVar.h;
            boolean z2 = w4dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", w4dVar.j);
            jSONObject.put("preview", w4dVar.k);
            jSONObject.put("wallet", G(w4dVar));
            Object obj = w4dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (w4dVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = wec.h(w4dVar.b).f();
            } else {
                user = null;
            }
            if (user != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", user.id);
                if (!TextUtils.isEmpty(user.first_name)) {
                    jSONObject2.put("firstName", user.first_name);
                }
                if (!TextUtils.isEmpty(user.last_name)) {
                    jSONObject2.put("lastName", user.last_name);
                }
                String p = jfc.p(user);
                if (!TextUtils.isEmpty(p)) {
                    jSONObject2.put("username", p);
                }
                jSONObject2.put("isPremium", user.premium);
                jSONObject.put("viewer", jSONObject2);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public static int e(int i2) {
        return Math.round(i2 / hl.p);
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

    public static w4d g(f5d f5dVar) {
        if (f5dVar == null) {
            return null;
        }
        return (w4d) a.get(f5dVar.a);
    }

    public static f5d h(String str) {
        w4d w4dVar;
        String str2;
        if (m(str)) {
            w4dVar = (w4d) a.get(str);
        } else {
            w4dVar = null;
        }
        if (w4dVar == null || z.a()) {
            return null;
        }
        synchronized (w4dVar) {
            f5d f5dVar = w4dVar.v;
            if (f5dVar == null) {
                String str3 = w4dVar.u;
                if (str3 == null) {
                    str3 = l(w4dVar.g);
                    w4dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                f5d f5dVar2 = new f5d(a.b, w4dVar.a, w4dVar.u);
                try {
                    str2 = xd6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                f5dVar2.s = str2;
                f5dVar2.t = null;
                int i2 = w4dVar.b;
                long j2 = w4dVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                f5dVar2.A = j3;
                String d2 = d(w4dVar);
                if (d2 != null) {
                    f5dVar2.v = d2;
                }
                f5dVar2.i(f(w4dVar.q, w4dVar.r));
                f5dVar2.d = m;
                w4dVar.v = f5dVar2;
                f5dVar = f5dVar2;
            }
            return f5dVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        hl.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (w4d w4dVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(w4dVar.a());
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
            uh7 a0 = uh7.a0(w4dVar.b);
            a0.a.c(new aa7(a0, str2, w4dVar.c, w4dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, f5d f5dVar, int i2) {
        w4d w4dVar;
        int[] iArr = null;
        if (m(str)) {
            w4dVar = (w4d) a.get(str);
        } else {
            w4dVar = null;
        }
        if (w4dVar == null) {
            return "none";
        }
        if (w4dVar.f > 0) {
            return "anchor " + w4dVar.f;
        } else if (f5dVar != null && Math.abs(f5dVar.j - i2) <= 1 && f5dVar.h > 0) {
            return "frame";
        } else {
            x4d x4dVar = (x4d) b.get(w4dVar.a());
            if (x4dVar != null) {
                int e2 = e(i2);
                synchronized (x4dVar) {
                    ArrayList arrayList = x4dVar.a;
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

    public static x4d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        x4d x4dVar = (x4d) concurrentHashMap.get(str);
        if (x4dVar == null) {
            x4d x4dVar2 = new x4d();
            x4d x4dVar3 = (x4d) concurrentHashMap.putIfAbsent(str, x4dVar2);
            if (x4dVar3 == null) {
                return x4dVar2;
            }
            return x4dVar3;
        }
        return x4dVar;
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
                if (g11.a) {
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
                    ed4.b(sb.toString());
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
            ed4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        if (str != null && str.startsWith("tg-widget:")) {
            return true;
        }
        return false;
    }

    public static TL_iv.RichMessage n(String str) {
        TL_iv.pageBlockEmbed pageblockembed = new TL_iv.pageBlockEmbed();
        pageblockembed.url = str;
        pageblockembed.html = "";
        TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
        pageblockembed.caption = pageCaption;
        pageCaption.text = new TL_iv.textEmpty();
        pageblockembed.caption.credit = new TL_iv.textEmpty();
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        richMessage.blocks.add(pageblockembed);
        return richMessage;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() < 3 && !j) {
                ArrayList arrayList2 = f;
                long j2 = Long.MAX_VALUE;
                w4d w4dVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    w4d w4dVar2 = (w4d) arrayList2.get(size);
                    if (w4dVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (w4d w4dVar3 : a.values()) {
                            if (w4dVar3.z != 0 && w4dVar3.b == w4dVar2.b && w4dVar3.c == w4dVar2.c) {
                                j3 = Math.min(j3, Math.abs(w4dVar3.d - w4dVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            w4dVar = w4dVar2;
                            j2 = j3;
                        }
                    }
                }
                if (w4dVar != null) {
                    arrayList2.remove(w4dVar);
                    f5d f5dVar = w4dVar.v;
                    if (f5dVar != null && !w4dVar.L && w4dVar.z <= 0) {
                        String j4 = j(w4dVar.a, f5dVar, w4dVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            f5dVar.m(w4dVar.M);
                            if (f5dVar.r == null) {
                                f5dVar.k(r5d.a(null, w4dVar.N));
                            }
                            if (!f5dVar.n) {
                                arrayList.add(w4dVar);
                                B(w4dVar);
                                hl.e3(w4dVar.O, 4000L);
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

    public static dq9 p(ArrayList arrayList) {
        int size = arrayList.size();
        dq9 dq9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dq9 dq9Var2 = (dq9) obj;
            if (dq9Var == null || dq9Var2.f0 > dq9Var.f0) {
                dq9Var = dq9Var2;
            }
        }
        return dq9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (w4d w4dVar : a.values()) {
            f5d f5dVar = w4dVar.v;
            if (f5dVar != null && f5dVar.o != z) {
                f5dVar.o = z;
                z zVar = f5dVar.e;
                if (zVar != null) {
                    if (f5dVar.m && !z) {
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
        F();
    }

    public static void r(f5d f5dVar) {
        w4d g2 = g(f5dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(w4d w4dVar) {
        hl.r(w4dVar.O);
        if (!g.remove(w4dVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (w4d w4dVar : a.values()) {
            if (w4dVar.o && w4dVar.b == i2 && w4dVar.n == j2) {
                a(w4dVar, D(str), w4dVar.r);
            }
        }
    }

    public static void u(f5d f5dVar) {
        boolean z;
        w4d g2 = g(f5dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (f5dVar.o != z2) {
            f5dVar.o = z2;
            z zVar = f5dVar.e;
            if (zVar != null) {
                if (f5dVar.m && !z2) {
                    z = true;
                } else {
                    z = false;
                }
                zVar.g(z);
            }
        }
        if (g2.B) {
            B(g2);
        } else {
            g2.C = true;
        }
        E();
        F();
    }

    public static void v(int i2) {
        hl.d3(new gw0(i2, (byte) 15));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder l2 = jl9.l(i2, "tg-widget:preview/", "/");
        l2.append(botInlineResult.query_id);
        l2.append("/");
        l2.append(botInlineResult.id);
        l2.append("/");
        l2.append(Arrays.hashCode(tL_botInlineMessageWidget.payload));
        String sb = l2.toString();
        ConcurrentHashMap concurrentHashMap = a;
        if (!concurrentHashMap.containsKey(sb)) {
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
            tL_messageMediaWidget.width = tL_botInlineMessageWidget.width;
            tL_messageMediaWidget.height = tL_botInlineMessageWidget.height;
            tL_messageMediaWidget.payload = tL_botInlineMessageWidget.payload;
            tL_messageMediaWidget.public_data = tL_botInlineMessageWidget.public_data;
            tL_messageMediaWidget.public_data_hash = tL_botInlineMessageWidget.public_data_hash;
            tL_messageMediaWidget.chat_data = tL_botInlineMessageWidget.chat_data;
            tL_messageMediaWidget.widget_id = tL_botInlineMessageWidget.widget_id;
            w4d w4dVar = new w4d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            w4dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, w4dVar);
        }
        return sb;
    }

    public static void x(w4d w4dVar, f5d f5dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        nc7 nc7Var = new nc7(zArr, ConnectionsManager.getInstance(w4dVar.b), iArr, f5dVar, j2, (byte) 24);
        z(w4dVar, widgetQueryType, bArr, iArr, new mm3(zArr, nc7Var, f5dVar, j2));
        hl.e3(nc7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(w4d w4dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, mm3 mm3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = w4dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            hl.d3(new uyc(mm3Var, tL_error, (byte) 16));
        } else if (w4dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = ef7.s1(i2).o1(w4dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new ic((byte) 0), new b8b(mm3Var, (byte) 15));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = ef7.s1(i2).j1(w4dVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = w4dVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new ic((byte) 0), new r65(z2, w4dVar, widgetQueryType, bArr, iArr, mm3Var));
        }
    }
}
