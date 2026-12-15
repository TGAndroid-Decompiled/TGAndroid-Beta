package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class wod {
    public static final String v;
    public final el6 a;
    public final String b;
    public en9 c;
    public final List d;
    public long e;
    public q67 f;
    public Long g;
    public u89 h;
    public int i;
    public final spd j;
    public final spd k;
    public final spd l;
    public final spd m;
    public final spd n;
    public final spd o;
    public final spd p;
    public final spd q;
    public final spd r;
    public final spd s;
    public final spd t;
    public final spd u;

    static {
        Pattern pattern = ef1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public wod() {
        String str = v;
        ef1.b(str);
        this.b = str;
        this.a = new el6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        spd spdVar = new spd(86400000L, "load");
        this.j = spdVar;
        spd spdVar2 = new spd(86400000L, "pause");
        this.k = spdVar2;
        spd spdVar3 = new spd(86400000L, "play");
        this.l = spdVar3;
        spd spdVar4 = new spd(86400000L, "stop");
        spd spdVar5 = new spd(10000L, "seek");
        this.m = spdVar5;
        spd spdVar6 = new spd(86400000L, "volume");
        this.n = spdVar6;
        spd spdVar7 = new spd(86400000L, "mute");
        this.o = spdVar7;
        spd spdVar8 = new spd(86400000L, "status");
        this.p = spdVar8;
        spd spdVar9 = new spd(86400000L, "activeTracks");
        spd spdVar10 = new spd(86400000L, "trackStyle");
        spd spdVar11 = new spd(86400000L, "queueInsert");
        spd spdVar12 = new spd(86400000L, "queueUpdate");
        this.q = spdVar12;
        spd spdVar13 = new spd(86400000L, "queueRemove");
        spd spdVar14 = new spd(86400000L, "queueReorder");
        spd spdVar15 = new spd(86400000L, "queueFetchItemIds");
        this.r = spdVar15;
        spd spdVar16 = new spd(86400000L, "queueFetchItemRange");
        this.t = spdVar16;
        this.s = new spd(86400000L, "queueFetchItems");
        spd spdVar17 = new spd(86400000L, "setPlaybackRate");
        this.u = spdVar17;
        spd spdVar18 = new spd(86400000L, "skipAd");
        k(spdVar);
        k(spdVar2);
        k(spdVar3);
        k(spdVar4);
        k(spdVar5);
        k(spdVar6);
        k(spdVar7);
        k(spdVar8);
        k(spdVar9);
        k(spdVar10);
        k(spdVar11);
        k(spdVar12);
        k(spdVar13);
        k(spdVar14);
        k(spdVar15);
        k(spdVar16);
        k(spdVar16);
        k(spdVar17);
        k(spdVar18);
        d();
    }

    public static ood c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = ef1.a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return obj;
    }

    public static int[] j(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            iArr[i] = jSONArray.getInt(i);
        }
        return iArr;
    }

    public final void a(dpd dpdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = u4f.b(num);
            if (b != null) {
                jSONObject.put("repeatMode", b);
            }
            int i2 = this.i;
            if (i2 != -1) {
                jSONObject.put("sequenceNumber", i2);
            }
        } catch (JSONException unused) {
        }
        n(l, jSONObject.toString());
        this.q.a(l, new hza(this, dpdVar, false, (byte) 14));
    }

    public final long b(double d, long j, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        if (elapsedRealtime < 0) {
            elapsedRealtime = 0;
        }
        if (elapsedRealtime == 0) {
            return j;
        }
        long j3 = j + ((long) (elapsedRealtime * d));
        if (j2 > 0 && j3 > j2) {
            return j2;
        }
        if (j3 < 0) {
            return 0L;
        }
        return j3;
    }

    public final void d() {
        this.e = 0L;
        this.f = null;
        for (spd spdVar : this.d) {
            spdVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        el6 el6Var = this.a;
        Log.w(el6Var.a, el6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        u89 u89Var = this.h;
        if (u89Var != null) {
            xi9 xi9Var = (xi9) u89Var.b;
            Iterator it = xi9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = xi9Var.i.iterator();
                while (it2.hasNext()) {
                    ((wi9) it2.next()).c();
                }
                return;
            }
            throw g37.l(it);
        }
    }

    public final void g() {
        u89 u89Var = this.h;
        if (u89Var != null) {
            xi9 xi9Var = (xi9) u89Var.b;
            Iterator it = xi9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = xi9Var.i.iterator();
                while (it2.hasNext()) {
                    ((wi9) it2.next()).d();
                }
                return;
            }
            throw g37.l(it);
        }
    }

    public final void h() {
        u89 u89Var = this.h;
        if (u89Var != null) {
            xi9 xi9Var = (xi9) u89Var.b;
            Iterator it = xi9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = xi9Var.i.iterator();
                while (it2.hasNext()) {
                    ((wi9) it2.next()).e();
                }
                return;
            }
            throw g37.l(it);
        }
    }

    public final void i() {
        u89 u89Var = this.h;
        if (u89Var != null) {
            xi9 xi9Var = (xi9) u89Var.b;
            Iterator it = xi9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!xi9Var.h()) {
                        if (!xi9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                rfc.e();
                return;
            }
            Iterator it2 = xi9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = xi9Var.i.iterator();
                while (it3.hasNext()) {
                    ((wi9) it3.next()).g();
                }
                return;
            }
            throw g37.l(it2);
        }
    }

    public final void k(spd spdVar) {
        this.d.add(spdVar);
    }

    public final long l() {
        en9 en9Var = this.c;
        if (en9Var == null) {
            el6 el6Var = this.a;
            Log.e(el6Var.a, el6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) en9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (spd spdVar : this.d) {
                spdVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        en9 en9Var = this.c;
        if (en9Var == null) {
            el6 el6Var = this.a;
            Log.e(el6Var.a, el6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        wud wudVar = (wud) en9Var.b;
        if (wudVar != null) {
            String str2 = this.b;
            ef1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    dub b = eub.b();
                    b.a = new dsd(wudVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    wudVar.e(1, b.a()).addOnFailureListener(new jj2(en9Var, j, (byte) 10));
                    return;
                }
                el6 el6Var2 = wud.H;
                Log.w(el6Var2.a, el6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                ji6.j("Message exceeds maximum size524288");
                return;
            }
            ji6.j("The message payload cannot be null or empty");
            return;
        }
        vrb.b("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        qz6 qz6Var;
        q67 q67Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (q67Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = q67Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && q67Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    q67 q67Var2 = this.f;
                    if (q67Var2.L != null) {
                        long longValue = l.longValue();
                        q67 q67Var3 = this.f;
                        if (q67Var3 != null && (qz6Var = q67Var3.L) != null) {
                            long j3 = qz6Var.b;
                            j2 = !qz6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (q67Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = q67Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        q67 q67Var4 = this.f;
                        if (q67Var4 != null) {
                            mediaInfo3 = q67Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = q67Var.d;
                long j4 = q67Var.h;
                int i = q67Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        q67 q67Var = this.f;
        if (q67Var != null) {
            return q67Var.b;
        }
        throw new Exception();
    }
}
