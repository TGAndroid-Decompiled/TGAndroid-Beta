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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tlgen.TLMethod_bots_getProfileWidgetQueryAnswer;
import org.telegram.tlgen.TLMethod_messages_getBotWidgetQueryAnswer;
import org.telegram.utils.twidget.z;
public abstract class zed {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final g4b e = new g4b((byte) 24);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final kif l = new kif((byte) 29);

    public static void A(wed wedVar) {
        ffd ffdVar = wedVar.v;
        if (wedVar.L) {
            if (wedVar.D >= 2) {
                return;
            }
            wedVar.L = false;
            ffdVar.n();
        }
        ffdVar.a();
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
        for (wed wedVar : a.values()) {
            if (wedVar.v != null && wedVar.z == 0 && !g.contains(wedVar)) {
                arrayList.add(wedVar);
            }
        }
        Collections.sort(arrayList, new jla((byte) 25));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ffd ffdVar = ((wed) arrayList.get(i2)).v;
            if (i2 >= 4) {
                ffdVar.n();
            }
            if (i2 >= 12 && ffdVar.e == null) {
                ffdVar.f = null;
            }
        }
    }

    public static void E() {
        long j2;
        ffd ffdVar;
        StringBuilder sb;
        long j3;
        HashMap hashMap = new HashMap();
        for (wed wedVar : a.values()) {
            long j4 = wedVar.l;
            boolean z = wedVar.o;
            if (j4 != 0 || z) {
                if (!wedVar.k && wedVar.z != 0 && !j && (ffdVar = wedVar.v) != null && ffdVar.e != null && ffdVar.z) {
                    int i2 = wedVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j3 = wedVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j3 = wedVar.l;
                    }
                    sb.append(j3);
                    hashMap.put(sb.toString(), wedVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                yed yedVar = (yed) entry.getValue();
                bm.r(yedVar.g);
                if (yedVar.f != 0) {
                    ConnectionsManager.getInstance(yedVar.a).cancelRequest(yedVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                wed wedVar2 = (wed) entry2.getValue();
                int i3 = wedVar2.b;
                long j5 = wedVar2.l;
                if (wedVar2.o) {
                    j2 = wedVar2.n;
                } else {
                    j2 = 0;
                }
                yed yedVar2 = new yed(j5, i3, j2);
                yedVar2.d = wedVar2.s;
                hashMap2.put((String) entry2.getKey(), yedVar2);
                bm.h3(yedVar2.g, yedVar2.e * 1000);
            }
        }
    }

    public static boolean F(wed wedVar) {
        if (wedVar.i && !wedVar.k && pk7.u1(wedVar.b).n4.B0.f) {
            return true;
        }
        return false;
    }

    public static void a(wed wedVar, String str, String str2) {
        if (!TextUtils.equals(wedVar.q, str) || !TextUtils.equals(wedVar.r, str2)) {
            wedVar.q = str;
            wedVar.r = str2;
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = wedVar.t;
            if (tL_messageMediaWidget != null) {
                tL_messageMediaWidget.chat_data = str;
                tL_messageMediaWidget.public_data = str2;
                tL_messageMediaWidget.public_data_hash = wedVar.s;
            }
            ffd ffdVar = wedVar.v;
            if (ffdVar != null) {
                ffdVar.i(f(str, str2));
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
                bm.g3((Runnable) obj);
            }
        }
    }

    public static int c(String str, ffd ffdVar, int i2) {
        wed wedVar;
        int i3;
        int i4;
        int i5;
        if (m(str)) {
            wedVar = (wed) a.get(str);
        } else {
            wedVar = null;
        }
        int i6 = 0;
        if (wedVar == null) {
            return 0;
        }
        if (wedVar.f > 0) {
            return bm.M(Math.max(50, Math.min(600, i3)));
        }
        if (ffdVar != null && Math.abs(ffdVar.j - i2) <= 1) {
            i4 = ffdVar.h;
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            return Math.min(bm.M(600.0f), Math.max(bm.M(50.0f), i4));
        }
        xed xedVar = (xed) b.get(wedVar.a());
        if (xedVar != null) {
            int e2 = e(i2);
            synchronized (xedVar) {
                ArrayList arrayList = xedVar.a;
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
        return bm.M(Math.max(50, Math.min(600, i6)));
    }

    public static String d(wed wedVar) {
        TLRPC.User user;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = wedVar.h;
            boolean z2 = wedVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", wedVar.j);
            jSONObject.put("preview", wedVar.k);
            jSONObject.put("wallet", F(wedVar));
            Object obj = wedVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (wedVar.o) {
                jSONObject.put("surface", "profile");
            }
            if (z2) {
                user = znc.h(wedVar.b).f();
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
                String p = moc.p(user);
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
        return Math.round(i2 / bm.p);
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

    public static wed g(ffd ffdVar) {
        if (ffdVar == null) {
            return null;
        }
        return (wed) a.get(ffdVar.a);
    }

    public static ffd h(String str) {
        wed wedVar;
        String str2;
        if (m(str)) {
            wedVar = (wed) a.get(str);
        } else {
            wedVar = null;
        }
        if (wedVar == null || z.a()) {
            return null;
        }
        synchronized (wedVar) {
            ffd ffdVar = wedVar.v;
            if (ffdVar == null) {
                String str3 = wedVar.u;
                if (str3 == null) {
                    str3 = l(wedVar.g);
                    wedVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                ffd ffdVar2 = new ffd(a.b, wedVar.a, wedVar.u);
                try {
                    str2 = wi6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                ffdVar2.s = str2;
                ffdVar2.t = null;
                int i2 = wedVar.b;
                long j2 = wedVar.n;
                long j3 = 0;
                if (j2 != 0) {
                    j3 = j2 ^ ((i2 + 1) << 56);
                }
                ffdVar2.A = j3;
                String d2 = d(wedVar);
                if (d2 != null) {
                    ffdVar2.v = d2;
                }
                ffdVar2.i(f(wedVar.q, wedVar.r));
                ffdVar2.d = l;
                wedVar.v = ffdVar2;
                ffdVar = ffdVar2;
            }
            return ffdVar;
        }
    }

    public static void i() {
        JSONObject jSONObject;
        String str;
        bm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (wed wedVar : hashMap.values()) {
            JSONObject jSONObject2 = (JSONObject) c.get(wedVar.a());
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
            en7 a0 = en7.a0(wedVar.b);
            a0.a.b(new kf7(a0, str2, wedVar.c, wedVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, ffd ffdVar, int i2) {
        wed wedVar;
        int[] iArr = null;
        if (m(str)) {
            wedVar = (wed) a.get(str);
        } else {
            wedVar = null;
        }
        if (wedVar == null) {
            return "none";
        }
        if (wedVar.f > 0) {
            return "anchor " + wedVar.f;
        } else if (ffdVar != null && Math.abs(ffdVar.j - i2) <= 1 && ffdVar.h > 0) {
            return "frame";
        } else {
            xed xedVar = (xed) b.get(wedVar.a());
            if (xedVar != null) {
                int e2 = e(i2);
                synchronized (xedVar) {
                    ArrayList arrayList = xedVar.a;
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

    public static xed k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        xed xedVar = (xed) concurrentHashMap.get(str);
        if (xedVar == null) {
            xed xedVar2 = new xed();
            xed xedVar3 = (xed) concurrentHashMap.putIfAbsent(str, xedVar2);
            if (xedVar3 == null) {
                return xedVar2;
            }
            return xedVar3;
        }
        return xedVar;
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
                if (l21.a) {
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
                    zf4.b(sb.toString());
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
            zf4.g(e2, true);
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
                wed wedVar = null;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    wed wedVar2 = (wed) arrayList2.get(size);
                    if (wedVar2.B) {
                        long j3 = 9223372036854775806L;
                        for (wed wedVar3 : a.values()) {
                            if (wedVar3.z != 0 && wedVar3.b == wedVar2.b && wedVar3.c == wedVar2.c) {
                                j3 = Math.min(j3, Math.abs(wedVar3.d - wedVar2.d));
                            }
                        }
                        if (j3 < j2) {
                            wedVar = wedVar2;
                            j2 = j3;
                        }
                    }
                }
                if (wedVar != null) {
                    arrayList2.remove(wedVar);
                    ffd ffdVar = wedVar.v;
                    if (ffdVar != null && !wedVar.L && wedVar.z <= 0) {
                        String j4 = j(wedVar.a, ffdVar, wedVar.M);
                        if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                            ffdVar.m(wedVar.M);
                            if (ffdVar.r == null) {
                                ffdVar.k(rfd.a(null, wedVar.N));
                            }
                            if (!ffdVar.n) {
                                arrayList.add(wedVar);
                                A(wedVar);
                                bm.h3(wedVar.O, 4000L);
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

    public static hx9 p(ArrayList arrayList) {
        int size = arrayList.size();
        hx9 hx9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            hx9 hx9Var2 = (hx9) obj;
            if (hx9Var == null || hx9Var2.f0 > hx9Var.f0) {
                hx9Var = hx9Var2;
            }
        }
        return hx9Var;
    }

    public static void q(boolean z) {
        boolean z2;
        if (j == z) {
            return;
        }
        j = z;
        for (wed wedVar : a.values()) {
            ffd ffdVar = wedVar.v;
            if (ffdVar != null && ffdVar.o != z) {
                ffdVar.o = z;
                z zVar = ffdVar.e;
                if (zVar != null) {
                    if (ffdVar.m && !z) {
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

    public static void r(ffd ffdVar) {
        wed g2 = g(ffdVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(wed wedVar) {
        bm.r(wedVar.O);
        if (!g.remove(wedVar)) {
            return;
        }
        D();
        o();
    }

    public static void t(int i2, String str, long j2) {
        for (wed wedVar : a.values()) {
            if (wedVar.o && wedVar.b == i2 && wedVar.n == j2) {
                a(wedVar, C(str), wedVar.r);
            }
        }
    }

    public static void u(ffd ffdVar) {
        boolean z;
        wed g2 = g(ffdVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z2 = j;
        if (ffdVar.o != z2) {
            ffdVar.o = z2;
            z zVar = ffdVar.e;
            if (zVar != null) {
                if (ffdVar.m && !z2) {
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
        bm.g3(new kx0(i2, (byte) 17));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m = nu9.m(i2, "tg-widget:preview/", "/");
        m.append(botInlineResult.query_id);
        m.append("/");
        m.append(botInlineResult.id);
        m.append("/");
        m.append(Arrays.hashCode(tL_botInlineMessageWidget.payload));
        String sb = m.toString();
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
            wed wedVar = new wed(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            wedVar.B = true;
            concurrentHashMap.putIfAbsent(sb, wedVar);
        }
        return sb;
    }

    public static void x(wed wedVar, ffd ffdVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int i2 = wedVar.b;
        int[] iArr = new int[1];
        rh7 rh7Var = new rh7(zArr, ConnectionsManager.getInstance(i2), iArr, ffdVar, j2, (byte) 24);
        final to3 to3Var = new to3(zArr, rh7Var, ffdVar, j2);
        if (wedVar.o) {
            TLMethod_bots_getProfileWidgetQueryAnswer tLMethod_bots_getProfileWidgetQueryAnswer = new TLMethod_bots_getProfileWidgetQueryAnswer();
            tLMethod_bots_getProfileWidgetQueryAnswer.bot = pk7.u1(i2).q1(wedVar.n);
            tLMethod_bots_getProfileWidgetQueryAnswer.query_type = widgetQueryType;
            tLMethod_bots_getProfileWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_bots_getProfileWidgetQueryAnswer, new tc((byte) 0), new vpc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    to3 to3Var2 = to3Var;
                    TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b2) {
                        case 0:
                            to3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            return;
                        default:
                            to3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            return;
                    }
                }
            });
        } else {
            TLMethod_messages_getBotWidgetQueryAnswer tLMethod_messages_getBotWidgetQueryAnswer = new TLMethod_messages_getBotWidgetQueryAnswer();
            tLMethod_messages_getBotWidgetQueryAnswer.peer = pk7.u1(i2).l1(wedVar.c);
            tLMethod_messages_getBotWidgetQueryAnswer.msg_id = wedVar.d;
            tLMethod_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tLMethod_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getBotWidgetQueryAnswer, new tc((byte) 0), new vpc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    byte b2 = r2;
                    to3 to3Var2 = to3Var;
                    TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b2) {
                        case 0:
                            to3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            return;
                        default:
                            to3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            return;
                    }
                }
            });
        }
        bm.h3(rh7Var, 30000L);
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
        for (wed wedVar : a.values()) {
            ffd ffdVar = wedVar.v;
            hx9 hx9Var = wedVar.y;
            if (wedVar.z != 0 && ffdVar != null && hx9Var != null && !wedVar.L && !ffdVar.e()) {
                String j2 = j(wedVar.a, ffdVar, hx9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
