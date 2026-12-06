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
public abstract class z8d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final eva e = new eva((byte) 25);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final lcf m = new lcf((byte) 29);

    public static boolean A() {
        for (w8d w8dVar : a.values()) {
            f9d f9dVar = w8dVar.v;
            nt9 nt9Var = w8dVar.y;
            if (w8dVar.z != 0 && f9dVar != null && nt9Var != null && !w8dVar.L && !f9dVar.e()) {
                String j2 = j(w8dVar.a, f9dVar, nt9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(w8d w8dVar) {
        f9d f9dVar = w8dVar.v;
        if (w8dVar.L) {
            if (w8dVar.D >= 2) {
                return;
            }
            w8dVar.L = false;
            f9dVar.n();
        }
        f9dVar.a();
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
        for (w8d w8dVar : a.values()) {
            if (w8dVar.v != null && w8dVar.z == 0 && !g.contains(w8dVar)) {
                arrayList.add(w8dVar);
            }
        }
        Collections.sort(arrayList, new ena((byte) 19));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            f9d f9dVar = ((w8d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                f9dVar.n();
            }
            if (i2 >= 12 && f9dVar.e == null) {
                f9dVar.f = null;
            }
        }
    }

    public static void F() {
        long j2;
        f9d f9dVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (w8d w8dVar : a.values()) {
            long j4 = w8dVar.l;
            boolean z = w8dVar.o;
            if (j4 != 0 || z) {
                if (!w8dVar.k && w8dVar.z != 0 && !j && (f9dVar = w8dVar.v) != null && f9dVar.e != null && f9dVar.z) {
                    int i2 = w8dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = w8dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = w8dVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), w8dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                y8d y8dVar = (y8d) entry.getValue();
                ul.r(y8dVar.g);
                if (y8dVar.f != 0) {
                    ConnectionsManager.getInstance(y8dVar.a).cancelRequest(y8dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                w8d w8dVar2 = (w8d) entry2.getValue();
                int i3 = w8dVar2.b;
                long j5 = w8dVar2.l;
                if (w8dVar2.o) {
                    j2 = w8dVar2.n;
                } else {
                    j2 = 0;
                }
                y8d y8dVar2 = new y8d(j5, i3, j2);
                y8dVar2.d = w8dVar2.s;
                hashMap2.put((String) entry2.getKey(), y8dVar2);
                ul.f3(y8dVar2.g, y8dVar2.e * 1000);
            }
        }
    }

    public static boolean G(w8d w8dVar) {
        if (w8dVar.i && !w8dVar.k && qh7.s1(w8dVar.b).n4.x0.f) {
            return true;
        }
        return false;
    }

    public static void a(w8d w8dVar, String str, String str2) {
        if (!TextUtils.equals(w8dVar.q, str) || !TextUtils.equals(w8dVar.r, str2)) {
            w8dVar.q = str;
            w8dVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = w8dVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = w8dVar.s;
            }
            f9d f9dVar = w8dVar.v;
            if (f9dVar != null) {
                f9dVar.i(f(str, str2));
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
                ul.e3((Runnable) obj);
            }
        }
    }

    public static int c(String str, f9d f9dVar, int i2) {
        w8d w8dVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            w8dVar = (w8d) a.get(str);
        } else {
            w8dVar = null;
        }
        int i6 = 0;
        if (w8dVar == null) {
            return 0;
        }
        if (w8dVar.f > 0) {
            return ul.M(Math.max(50, Math.min(600, i3)));
        }
        if (f9dVar != null && Math.abs(f9dVar.j - i2) <= 1) {
            i4 = f9dVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(ul.M(600.0f), Math.max(ul.M(50.0f), i4));
        }
        x8d x8dVar = (x8d) b.get(w8dVar.a());
        if (x8dVar != null) {
            int e2 = e(i2);
            synchronized (x8dVar) {
                ArrayList arrayList = x8dVar.a;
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
        return ul.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(w8d w8dVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = w8dVar.h;
            boolean z2 = w8dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", w8dVar.j);
            jSONObject.put("preview", w8dVar.k);
            jSONObject.put("wallet", G(w8dVar));
            Object obj = w8dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (w8dVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = uic.h(w8dVar.b).f();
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
                String p = ijc.p(user);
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
        return Math.round(i2 / ul.p);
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

    public static w8d g(f9d f9dVar) {
        if (f9dVar == null) {
            return null;
        }
        return (w8d) a.get(f9dVar.a);
    }

    public static f9d h(String str) {
        w8d w8dVar;
        String str2;
        if (m(str)) {
            w8dVar = (w8d) a.get(str);
        } else {
            w8dVar = null;
        }
        if (w8dVar == null || z.a()) {
            return null;
        }
        synchronized (w8dVar) {
            f9d f9dVar = w8dVar.v;
            if (f9dVar == null) {
                String str3 = w8dVar.u;
                if (str3 == null) {
                    str3 = l(w8dVar.g);
                    w8dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                f9d f9dVar2 = new f9d(a.b, w8dVar.a, w8dVar.u);
                try {
                    str2 = fg6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                f9dVar2.s = str2;
                f9dVar2.t = null;
                int i2 = w8dVar.b;
                long j2 = w8dVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                f9dVar2.A = j3;
                String d2 = d(w8dVar);
                if (d2 != null) {
                    f9dVar2.v = d2;
                }
                f9dVar2.i(f(w8dVar.q, w8dVar.r));
                f9dVar2.d = m;
                w8dVar.v = f9dVar2;
                f9dVar = f9dVar2;
            }
            return f9dVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        ul.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (w8d w8dVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(w8dVar.a());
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
            gk7 a0 = gk7.a0(w8dVar.b);
            a0.a.b(new nc7(a0, str2, w8dVar.c, w8dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, f9d f9dVar, int i2) {
        w8d w8dVar;
        int[] iArr = null;
        if (m(str)) {
            w8dVar = (w8d) a.get(str);
        } else {
            w8dVar = null;
        }
        if (w8dVar == null) {
            return "none";
        }
        if (w8dVar.f > 0) {
            return "anchor " + w8dVar.f;
        } else if (f9dVar != null && Math.abs(f9dVar.j - i2) <= 1 && f9dVar.h > 0) {
            return "frame";
        } else {
            x8d x8dVar = (x8d) b.get(w8dVar.a());
            if (x8dVar != null) {
                int e2 = e(i2);
                synchronized (x8dVar) {
                    ArrayList arrayList = x8dVar.a;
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

    public static x8d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        x8d x8dVar = (x8d) concurrentHashMap.get(str);
        if (x8dVar == null) {
            x8d x8dVar2 = new x8d();
            x8d x8dVar3 = (x8d) concurrentHashMap.putIfAbsent(str, x8dVar2);
            if (x8dVar3 == null) {
                return x8dVar2;
            }
            return x8dVar3;
        }
        return x8dVar;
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
                if (j21.a) {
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
                    if4.b(sb.toString());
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
            if4.g(e2, true);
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
                w8d w8dVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    w8d w8dVar2 = (w8d) arrayList2.get(size);
                    if (w8dVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (w8d w8dVar3 : a.values()) {
                            if (w8dVar3.z != 0 && w8dVar3.b == w8dVar2.b && w8dVar3.c == w8dVar2.c) {
                                j3 = Math.min(j3, Math.abs(w8dVar3.d - w8dVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            w8dVar = w8dVar2;
                            j2 = j3;
                        }
                    }
                }
                if (w8dVar != null) {
                    arrayList2.remove(w8dVar);
                    f9d f9dVar = w8dVar.v;
                    if (f9dVar != null && !w8dVar.L && w8dVar.z <= 0) {
                        String j4 = j(w8dVar.a, f9dVar, w8dVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            f9dVar.m(w8dVar.M);
                            if (f9dVar.r == null) {
                                f9dVar.k(q9d.a(null, w8dVar.N));
                            }
                            if (!f9dVar.n) {
                                arrayList.add(w8dVar);
                                B(w8dVar);
                                ul.f3(w8dVar.O, 4000L);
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

    public static nt9 p(ArrayList arrayList) {
        int size = arrayList.size();
        nt9 nt9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            nt9 nt9Var2 = (nt9) obj;
            if (nt9Var == null || nt9Var2.f0 > nt9Var.f0) {
                nt9Var = nt9Var2;
            }
        }
        return nt9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (w8d w8dVar : a.values()) {
            f9d f9dVar = w8dVar.v;
            if (f9dVar != null && f9dVar.o != z) {
                f9dVar.o = z;
                z zVar = f9dVar.e;
                if (zVar != null) {
                    if (f9dVar.m && !z) {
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

    public static void r(f9d f9dVar) {
        w8d g2 = g(f9dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(w8d w8dVar) {
        ul.r(w8dVar.O);
        if (!g.remove(w8dVar)) {
            return;
        }
        E();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (w8d w8dVar : a.values()) {
            if (w8dVar.o && w8dVar.b == i2 && w8dVar.n == j2) {
                a(w8dVar, D(str), w8dVar.r);
            }
        }
    }

    public static void u(f9d f9dVar) {
        boolean z;
        w8d g2 = g(f9dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (f9dVar.o != z2) {
            f9dVar.o = z2;
            z zVar = f9dVar.e;
            if (zVar != null) {
                if (f9dVar.m && !z2) {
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
        ul.e3(new jx0(i2, (byte) 16));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m2 = to9.m(i2, "tg-widget:preview/", "/");
        m2.append(botInlineResult.query_id);
        m2.append("/");
        m2.append(botInlineResult.id);
        m2.append("/");
        m2.append(Arrays.hashCode(tL_botInlineMessageWidget.payload));
        String sb = m2.toString();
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
            w8d w8dVar = new w8d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            w8dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, w8dVar);
        }
        return sb;
    }

    public static void x(w8d w8dVar, f9d f9dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        af7 af7Var = new af7(zArr, ConnectionsManager.getInstance(w8dVar.b), iArr, f9dVar, j2, (byte) 24);
        z(w8dVar, widgetQueryType, bArr, iArr, new do3(zArr, af7Var, f9dVar, j2));
        ul.f3(af7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(w8d w8dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, do3 do3Var) {
        boolean z;
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer;
        if ((widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet) {
            z = true;
        } else {
            z = false;
        }
        int i2 = w8dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            ul.e3(new pxc(do3Var, tL_error, (byte) 28));
        } else if (w8dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = qh7.s1(i2).o1(w8dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new sc((byte) 0), new x6b(do3Var, (byte) 16));
        } else {
            if (z2) {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233();
            } else {
                tL_messages_getBotWidgetQueryAnswer = new TLRPC.TL_messages_getBotWidgetQueryAnswer();
            }
            tL_messages_getBotWidgetQueryAnswer.peer = qh7.s1(i2).j1(w8dVar.c);
            tL_messages_getBotWidgetQueryAnswer.msg_id = w8dVar.d;
            tL_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tL_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer, new sc((byte) 0), new y85(z2, w8dVar, widgetQueryType, bArr, iArr, do3Var));
        }
    }
}
