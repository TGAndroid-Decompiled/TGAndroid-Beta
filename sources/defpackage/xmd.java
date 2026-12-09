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
public final class xmd {
    public static final String v;
    public final ek6 a;
    public final String b;
    public kv9 c;
    public final List d;
    public long e;
    public b67 f;
    public Long g;
    public ehd h;
    public int i;
    public final tnd j;
    public final tnd k;
    public final tnd l;
    public final tnd m;
    public final tnd n;
    public final tnd o;
    public final tnd p;
    public final tnd q;
    public final tnd r;
    public final tnd s;
    public final tnd t;
    public final tnd u;

    static {
        Pattern pattern = bf1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public xmd() {
        String str = v;
        bf1.b(str);
        this.b = str;
        this.a = new ek6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        tnd tndVar = new tnd(86400000L, "load");
        this.j = tndVar;
        tnd tndVar2 = new tnd(86400000L, "pause");
        this.k = tndVar2;
        tnd tndVar3 = new tnd(86400000L, "play");
        this.l = tndVar3;
        tnd tndVar4 = new tnd(86400000L, "stop");
        tnd tndVar5 = new tnd(10000L, "seek");
        this.m = tndVar5;
        tnd tndVar6 = new tnd(86400000L, "volume");
        this.n = tndVar6;
        tnd tndVar7 = new tnd(86400000L, "mute");
        this.o = tndVar7;
        tnd tndVar8 = new tnd(86400000L, "status");
        this.p = tndVar8;
        tnd tndVar9 = new tnd(86400000L, "activeTracks");
        tnd tndVar10 = new tnd(86400000L, "trackStyle");
        tnd tndVar11 = new tnd(86400000L, "queueInsert");
        tnd tndVar12 = new tnd(86400000L, "queueUpdate");
        this.q = tndVar12;
        tnd tndVar13 = new tnd(86400000L, "queueRemove");
        tnd tndVar14 = new tnd(86400000L, "queueReorder");
        tnd tndVar15 = new tnd(86400000L, "queueFetchItemIds");
        this.r = tndVar15;
        tnd tndVar16 = new tnd(86400000L, "queueFetchItemRange");
        this.t = tndVar16;
        this.s = new tnd(86400000L, "queueFetchItems");
        tnd tndVar17 = new tnd(86400000L, "setPlaybackRate");
        this.u = tndVar17;
        tnd tndVar18 = new tnd(86400000L, "skipAd");
        k(tndVar);
        k(tndVar2);
        k(tndVar3);
        k(tndVar4);
        k(tndVar5);
        k(tndVar6);
        k(tndVar7);
        k(tndVar8);
        k(tndVar9);
        k(tndVar10);
        k(tndVar11);
        k(tndVar12);
        k(tndVar13);
        k(tndVar14);
        k(tndVar15);
        k(tndVar16);
        k(tndVar16);
        k(tndVar17);
        k(tndVar18);
        d();
    }

    public static pmd c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = bf1.a;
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

    public final void a(end endVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = t2f.b(num);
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
        this.q.a(l, new yxa(this, endVar, false, (byte) 14));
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
        for (tnd tndVar : this.d) {
            tndVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        ek6 ek6Var = this.a;
        Log.w(ek6Var.a, ek6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        ehd ehdVar = this.h;
        if (ehdVar != null) {
            yh9 yh9Var = (yh9) ehdVar.b;
            Iterator it = yh9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = yh9Var.i.iterator();
                while (it2.hasNext()) {
                    ((xh9) it2.next()).c();
                }
                return;
            }
            throw j07.l(it);
        }
    }

    public final void g() {
        ehd ehdVar = this.h;
        if (ehdVar != null) {
            yh9 yh9Var = (yh9) ehdVar.b;
            Iterator it = yh9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = yh9Var.i.iterator();
                while (it2.hasNext()) {
                    ((xh9) it2.next()).d();
                }
                return;
            }
            throw j07.l(it);
        }
    }

    public final void h() {
        ehd ehdVar = this.h;
        if (ehdVar != null) {
            yh9 yh9Var = (yh9) ehdVar.b;
            Iterator it = yh9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = yh9Var.i.iterator();
                while (it2.hasNext()) {
                    ((xh9) it2.next()).e();
                }
                return;
            }
            throw j07.l(it);
        }
    }

    public final void i() {
        ehd ehdVar = this.h;
        if (ehdVar != null) {
            yh9 yh9Var = (yh9) ehdVar.b;
            Iterator it = yh9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!yh9Var.h()) {
                        if (!yh9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                ffc.d();
                return;
            }
            Iterator it2 = yh9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = yh9Var.i.iterator();
                while (it3.hasNext()) {
                    ((xh9) it3.next()).g();
                }
                return;
            }
            throw j07.l(it2);
        }
    }

    public final void k(tnd tndVar) {
        this.d.add(tndVar);
    }

    public final long l() {
        kv9 kv9Var = this.c;
        if (kv9Var == null) {
            ek6 ek6Var = this.a;
            Log.e(ek6Var.a, ek6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) kv9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (tnd tndVar : this.d) {
                tndVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        kv9 kv9Var = this.c;
        if (kv9Var == null) {
            ek6 ek6Var = this.a;
            Log.e(ek6Var.a, ek6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        xsd xsdVar = (xsd) kv9Var.b;
        if (xsdVar != null) {
            String str2 = this.b;
            bf1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    isb b = jsb.b();
                    b.a = new eqd(xsdVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    xsdVar.e(1, b.a()).addOnFailureListener(new xi2(kv9Var, j, (byte) 9));
                    return;
                }
                ek6 ek6Var2 = xsd.H;
                Log.w(ek6Var2.a, ek6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                jh6.j("Message exceeds maximum size524288");
                return;
            }
            jh6.j("The message payload cannot be null or empty");
            return;
        }
        bqb.d("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        bz6 bz6Var;
        b67 b67Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (b67Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = b67Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && b67Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    b67 b67Var2 = this.f;
                    if (b67Var2.L != null) {
                        long longValue = l.longValue();
                        b67 b67Var3 = this.f;
                        if (b67Var3 != null && (bz6Var = b67Var3.L) != null) {
                            long j3 = bz6Var.b;
                            j2 = !bz6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (b67Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = b67Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        b67 b67Var4 = this.f;
                        if (b67Var4 != null) {
                            mediaInfo3 = b67Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = b67Var.d;
                long j4 = b67Var.h;
                int i = b67Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        b67 b67Var = this.f;
        if (b67Var != null) {
            return b67Var.b;
        }
        throw new Exception();
    }
}
