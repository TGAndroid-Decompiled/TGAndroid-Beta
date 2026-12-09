package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class yh9 {
    public static final ek6 k = new ek6("RemoteMediaClient", null);
    public final xmd c;
    public final kv9 d;
    public final uz6 e;
    public xsd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final eh9 b = new eh9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = xmd.v;
    }

    public yh9(xmd xmdVar) {
        kv9 kv9Var = new kv9(this);
        this.d = kv9Var;
        this.c = xmdVar;
        xmdVar.h = new ehd(this, (byte) 3);
        xmdVar.c = kv9Var;
        this.e = new uz6(this);
    }

    public static pab t() {
        pab pabVar = new pab(null, (byte) 1);
        pabVar.a(new uqd(new Status(17, null, null, null), (byte) 0));
        return pabVar;
    }

    public static final void x(lrd lrdVar) {
        try {
            lrdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            lrdVar.a(new uqd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            o5f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            o5f.e("Must be called from the main thread.");
            b67 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final xz6 c() {
        o5f.e("Must be called from the main thread.");
        b67 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (xz6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            o5f.e("Must be called from the main thread.");
            b67 b67Var = this.c.f;
            if (b67Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = b67Var.a;
            }
        }
        return mediaInfo;
    }

    public final b67 e() {
        b67 b67Var;
        synchronized (this.a) {
            o5f.e("Must be called from the main thread.");
            b67Var = this.c.f;
        }
        return b67Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            o5f.e("Must be called from the main thread.");
            b67 e = e();
            if (e != null) {
                i = e.e;
            } else {
                i = 1;
            }
        }
        return i;
    }

    public final long g() {
        MediaInfo mediaInfo;
        long j;
        synchronized (this.a) {
            o5f.e("Must be called from the main thread.");
            b67 b67Var = this.c.f;
            if (b67Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = b67Var.a;
            }
            if (mediaInfo != null) {
                j = mediaInfo.e;
            } else {
                j = 0;
            }
        }
        return j;
    }

    public final boolean h() {
        o5f.e("Must be called from the main thread.");
        if (!i()) {
            o5f.e("Must be called from the main thread.");
            b67 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        o5f.e("Must be called from the main thread.");
        b67 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        o5f.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        o5f.e("Must be called from the main thread.");
        b67 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        o5f.e("Must be called from the main thread.");
        b67 e = e();
        if (e == null) {
            return false;
        }
        if (e.e == 3) {
            return true;
        }
        if (!j() || b() != 2) {
            return false;
        }
        return true;
    }

    public final boolean m() {
        o5f.e("Must be called from the main thread.");
        b67 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        o5f.e("Must be called from the main thread.");
        b67 e = e();
        if (e != null && e.I) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        b67 b67Var;
        int[] j;
        xmd xmdVar = this.c;
        tnd tndVar = xmdVar.o;
        tnd tndVar2 = xmdVar.n;
        tnd tndVar3 = xmdVar.j;
        List<tnd> list = xmdVar.d;
        ek6 ek6Var = xmdVar.a;
        ek6Var.b("message received: %s", str);
        String str2 = ek6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            tndVar3.b(optLong, 2101, xmd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            xmdVar.s.b(optLong, 0, null);
                            xmdVar.e("QUEUE_ITEMS", jSONObject);
                            if (xmdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                xz6[] xz6VarArr = new xz6[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    xz6VarArr[i3] = new wr3(jSONArray.getJSONObject(i3)).t();
                                }
                                Iterator it = ((yh9) xmdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((xh9) it.next()).k(xz6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, ek6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (tnd tndVar4 : list) {
                                tndVar4.b(optLong, 2001, xmd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            tndVar3.b(optLong, 2100, xmd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (tnd tndVar5 : list) {
                                tndVar5.b(optLong, 2100, xmd.c(jSONObject));
                            }
                            if (xmdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((yh9) xmdVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((xh9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            xmdVar.t.b(optLong, 0, null);
                            xmdVar.e("QUEUE_CHANGE", jSONObject);
                            if (xmdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = xmd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((yh9) xmdVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((xh9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((yh9) xmdVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((xh9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = xmd.j(jSONObject.getJSONArray("itemIds"));
                                                o5f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = bf1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = xmd.j(optJSONArray);
                                                    o5f.h(j4);
                                                    ArrayList c3 = bf1.c(j4);
                                                    Iterator it5 = ((yh9) xmdVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((xh9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((yh9) xmdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((xh9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((yh9) xmdVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((xh9) it7.next()).n(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 431600379:
                        if (string.equals("INVALID_PLAYER_STATE")) {
                            Log.w(str2, ek6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (tnd tndVar6 : list) {
                                tndVar6.b(optLong, 2100, xmd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = tndVar3.c(optLong);
                                if ((tndVar2.d() && !tndVar2.c(optLong)) || (tndVar.d() && !tndVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (b67Var = xmdVar.f) != null) {
                                    i2 = b67Var.b(jSONObject2, i);
                                } else {
                                    b67 b67Var2 = new b67(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    b67Var2.b(jSONObject2, 0);
                                    xmdVar.f = b67Var2;
                                    xmdVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    xmdVar.e = SystemClock.elapsedRealtime();
                                    xmdVar.i = -1;
                                    xmdVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    xmdVar.e = SystemClock.elapsedRealtime();
                                    xmdVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    xmdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    xmdVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    xmdVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    xmdVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    xmdVar.e = SystemClock.elapsedRealtime();
                                    ehd ehdVar = xmdVar.h;
                                    if (ehdVar != null) {
                                        yh9 yh9Var = (yh9) ehdVar.b;
                                        Iterator it8 = yh9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = yh9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((xh9) it9.next()).a();
                                            }
                                        } else {
                                            throw j07.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    xmdVar.e = SystemClock.elapsedRealtime();
                                    xmdVar.i();
                                }
                            } else {
                                xmdVar.f = null;
                                xmdVar.i();
                                xmdVar.f();
                                xmdVar.h();
                                xmdVar.g();
                            }
                            for (tnd tndVar7 : list) {
                                tndVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            xmdVar.r.b(optLong, 0, null);
                            xmdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (xmdVar.h != null && (j = xmd.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((yh9) xmdVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((xh9) it10.next()).i(j);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        return;
                }
            } catch (JSONException e) {
                e = e;
                Object[] objArr = new Object[2];
                objArr[0] = e.getMessage();
                objArr[c] = str;
                Log.w(str2, ek6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(xh9 xh9Var) {
        o5f.e("Must be called from the main thread.");
        if (xh9Var != null) {
            this.i.add(xh9Var);
        }
    }

    public final BasePendingResult q(k27 k27Var) {
        o5f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        nnd nndVar = new nnd(this, k27Var, (byte) 2);
        x(nndVar);
        return nndVar;
    }

    public final void r() {
        o5f.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            o5f.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new vjd(this, (byte) 6));
                return;
            }
        }
        o5f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new vjd(this, (byte) 5));
        }
    }

    public final int s() {
        xz6 c;
        if (d() != null && h()) {
            if (i()) {
                return 6;
            }
            if (m()) {
                return 3;
            }
            if (l()) {
                return 2;
            }
            if (k() && (c = c()) != null && c.a != null) {
                return 6;
            }
        }
        return 0;
    }

    public final void u() {
        xsd xsdVar = this.f;
        if (xsdVar == null) {
            return;
        }
        o5f.e("Must be called from the main thread.");
        String str = this.c.b;
        bf1.b(str);
        synchronized (xsdVar.D) {
            xsdVar.D.put(str, this);
        }
        isb b = jsb.b();
        b.a = new xpd(xsdVar, str, this);
        b.d = (char) 8413;
        xsdVar.e(1, b.a());
        o5f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new vjd(this, (byte) 0));
        }
    }

    public final void v(xsd xsdVar) {
        yh9 yh9Var;
        xsd xsdVar2 = this.f;
        if (xsdVar2 != xsdVar) {
            if (xsdVar2 != null) {
                this.c.m();
                this.e.b();
                o5f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (xsdVar2.D) {
                        yh9Var = (yh9) xsdVar2.D.remove(str);
                    }
                    isb b = jsb.b();
                    b.a = new xpd(xsdVar2, yh9Var, str);
                    b.d = (char) 8414;
                    xsdVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    jh6.j("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = xsdVar;
            if (xsdVar != null) {
                this.d.b = xsdVar;
            }
        }
    }

    public final boolean w() {
        if (this.f != null) {
            return true;
        }
        return false;
    }
}
