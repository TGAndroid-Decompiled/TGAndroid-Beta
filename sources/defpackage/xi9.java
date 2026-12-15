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
public final class xi9 {
    public static final el6 k = new el6("RemoteMediaClient", null);
    public final wod c;
    public final en9 d;
    public final j07 e;
    public wud f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final di9 b = new di9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = wod.v;
    }

    public xi9(wod wodVar) {
        en9 en9Var = new en9(this);
        this.d = en9Var;
        this.c = wodVar;
        wodVar.h = new u89(this, (byte) 27);
        wodVar.c = en9Var;
        this.e = new j07(this);
    }

    public static dcb t() {
        dcb dcbVar = new dcb(null, (byte) 1);
        dcbVar.a(new tsd(new Status(17, null, null, null), (byte) 0));
        return dcbVar;
    }

    public static final void x(ktd ktdVar) {
        try {
            ktdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            ktdVar.a(new tsd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            q67 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final m07 c() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (m07) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            q67 q67Var = this.c.f;
            if (q67Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = q67Var.a;
            }
        }
        return mediaInfo;
    }

    public final q67 e() {
        q67 q67Var;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            q67Var = this.c.f;
        }
        return q67Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            q67 e = e();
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
            n7f.e("Must be called from the main thread.");
            q67 q67Var = this.c.f;
            if (q67Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = q67Var.a;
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
        n7f.e("Must be called from the main thread.");
        if (!i()) {
            n7f.e("Must be called from the main thread.");
            q67 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        n7f.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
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
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        if (e != null && e.I) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        q67 q67Var;
        int[] j;
        wod wodVar = this.c;
        spd spdVar = wodVar.o;
        spd spdVar2 = wodVar.n;
        spd spdVar3 = wodVar.j;
        List<spd> list = wodVar.d;
        el6 el6Var = wodVar.a;
        el6Var.b("message received: %s", str);
        String str2 = el6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            spdVar3.b(optLong, 2101, wod.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            wodVar.s.b(optLong, 0, null);
                            wodVar.e("QUEUE_ITEMS", jSONObject);
                            if (wodVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                m07[] m07VarArr = new m07[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    m07VarArr[i3] = new xl4(jSONArray.getJSONObject(i3)).i();
                                }
                                Iterator it = ((xi9) wodVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((wi9) it.next()).k(m07VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, el6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (spd spdVar4 : list) {
                                spdVar4.b(optLong, 2001, wod.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            spdVar3.b(optLong, 2100, wod.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (spd spdVar5 : list) {
                                spdVar5.b(optLong, 2100, wod.c(jSONObject));
                            }
                            if (wodVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((xi9) wodVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((wi9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            wodVar.t.b(optLong, 0, null);
                            wodVar.e("QUEUE_CHANGE", jSONObject);
                            if (wodVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = wod.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((xi9) wodVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((wi9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((xi9) wodVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((wi9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = wod.j(jSONObject.getJSONArray("itemIds"));
                                                n7f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = ef1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = wod.j(optJSONArray);
                                                    n7f.h(j4);
                                                    ArrayList c3 = ef1.c(j4);
                                                    Iterator it5 = ((xi9) wodVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((wi9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((xi9) wodVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((wi9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((xi9) wodVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((wi9) it7.next()).n(j2);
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
                            Log.w(str2, el6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (spd spdVar6 : list) {
                                spdVar6.b(optLong, 2100, wod.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = spdVar3.c(optLong);
                                if ((spdVar2.d() && !spdVar2.c(optLong)) || (spdVar.d() && !spdVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (q67Var = wodVar.f) != null) {
                                    i2 = q67Var.b(jSONObject2, i);
                                } else {
                                    q67 q67Var2 = new q67(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    q67Var2.b(jSONObject2, 0);
                                    wodVar.f = q67Var2;
                                    wodVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    wodVar.e = SystemClock.elapsedRealtime();
                                    wodVar.i = -1;
                                    wodVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    wodVar.e = SystemClock.elapsedRealtime();
                                    wodVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    wodVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    wodVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    wodVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    wodVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    wodVar.e = SystemClock.elapsedRealtime();
                                    u89 u89Var = wodVar.h;
                                    if (u89Var != null) {
                                        xi9 xi9Var = (xi9) u89Var.b;
                                        Iterator it8 = xi9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = xi9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((wi9) it9.next()).a();
                                            }
                                        } else {
                                            throw g37.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    wodVar.e = SystemClock.elapsedRealtime();
                                    wodVar.i();
                                }
                            } else {
                                wodVar.f = null;
                                wodVar.i();
                                wodVar.f();
                                wodVar.h();
                                wodVar.g();
                            }
                            for (spd spdVar7 : list) {
                                spdVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            wodVar.r.b(optLong, 0, null);
                            wodVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (wodVar.h != null && (j = wod.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((xi9) wodVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((wi9) it10.next()).i(j);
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
                Log.w(str2, el6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(wi9 wi9Var) {
        n7f.e("Must be called from the main thread.");
        if (wi9Var != null) {
            this.i.add(wi9Var);
        }
    }

    public final BasePendingResult q(y27 y27Var) {
        n7f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        mpd mpdVar = new mpd(this, y27Var, (byte) 2);
        x(mpdVar);
        return mpdVar;
    }

    public final void r() {
        n7f.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            n7f.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new uld(this, (byte) 6));
                return;
            }
        }
        n7f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new uld(this, (byte) 5));
        }
    }

    public final int s() {
        m07 c;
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
        wud wudVar = this.f;
        if (wudVar == null) {
            return;
        }
        n7f.e("Must be called from the main thread.");
        String str = this.c.b;
        ef1.b(str);
        synchronized (wudVar.D) {
            wudVar.D.put(str, this);
        }
        dub b = eub.b();
        b.a = new wrd(wudVar, str, this);
        b.d = (char) 8413;
        wudVar.e(1, b.a());
        n7f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new uld(this, (byte) 0));
        }
    }

    public final void v(wud wudVar) {
        xi9 xi9Var;
        wud wudVar2 = this.f;
        if (wudVar2 != wudVar) {
            if (wudVar2 != null) {
                this.c.m();
                this.e.b();
                n7f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (wudVar2.D) {
                        xi9Var = (xi9) wudVar2.D.remove(str);
                    }
                    dub b = eub.b();
                    b.a = new wrd(wudVar2, xi9Var, str);
                    b.d = (char) 8414;
                    wudVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    ji6.j("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = wudVar;
            if (wudVar != null) {
                this.d.b = wudVar;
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
