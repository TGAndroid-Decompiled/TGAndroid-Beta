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
public final class zkf {
    public static final String v;
    public final lr6 a;
    public final String b;
    public nof c;
    public final List d;
    public long e;
    public ld7 f;
    public Long g;
    public g9a h;
    public int i;
    public final vlf j;
    public final vlf k;
    public final vlf l;
    public final vlf m;
    public final vlf n;
    public final vlf o;
    public final vlf p;
    public final vlf q;
    public final vlf r;
    public final vlf s;
    public final vlf t;
    public final vlf u;

    static {
        Pattern pattern = pg1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public zkf() {
        String str = v;
        pg1.b(str);
        this.b = str;
        this.a = new lr6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        vlf vlfVar = new vlf(86400000L, "load");
        this.j = vlfVar;
        vlf vlfVar2 = new vlf(86400000L, "pause");
        this.k = vlfVar2;
        vlf vlfVar3 = new vlf(86400000L, "play");
        this.l = vlfVar3;
        vlf vlfVar4 = new vlf(86400000L, "stop");
        vlf vlfVar5 = new vlf(10000L, "seek");
        this.m = vlfVar5;
        vlf vlfVar6 = new vlf(86400000L, "volume");
        this.n = vlfVar6;
        vlf vlfVar7 = new vlf(86400000L, "mute");
        this.o = vlfVar7;
        vlf vlfVar8 = new vlf(86400000L, "status");
        this.p = vlfVar8;
        vlf vlfVar9 = new vlf(86400000L, "activeTracks");
        vlf vlfVar10 = new vlf(86400000L, "trackStyle");
        vlf vlfVar11 = new vlf(86400000L, "queueInsert");
        vlf vlfVar12 = new vlf(86400000L, "queueUpdate");
        this.q = vlfVar12;
        vlf vlfVar13 = new vlf(86400000L, "queueRemove");
        vlf vlfVar14 = new vlf(86400000L, "queueReorder");
        vlf vlfVar15 = new vlf(86400000L, "queueFetchItemIds");
        this.r = vlfVar15;
        vlf vlfVar16 = new vlf(86400000L, "queueFetchItemRange");
        this.t = vlfVar16;
        this.s = new vlf(86400000L, "queueFetchItems");
        vlf vlfVar17 = new vlf(86400000L, "setPlaybackRate");
        this.u = vlfVar17;
        vlf vlfVar18 = new vlf(86400000L, "skipAd");
        k(vlfVar);
        k(vlfVar2);
        k(vlfVar3);
        k(vlfVar4);
        k(vlfVar5);
        k(vlfVar6);
        k(vlfVar7);
        k(vlfVar8);
        k(vlfVar9);
        k(vlfVar10);
        k(vlfVar11);
        k(vlfVar12);
        k(vlfVar13);
        k(vlfVar14);
        k(vlfVar15);
        k(vlfVar16);
        k(vlfVar16);
        k(vlfVar17);
        k(vlfVar18);
        d();
    }

    public static s8f c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = pg1.a;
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

    public final void a(glf glfVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = f1h.b(num);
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
        this.q.a(l, new x5b(this, glfVar, false, (byte) 15));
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
        for (vlf vlfVar : this.d) {
            vlfVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        lr6 lr6Var = this.a;
        Log.w(lr6Var.a, lr6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        g9a g9aVar = this.h;
        if (g9aVar != null) {
            fr9 fr9Var = (fr9) g9aVar.b;
            Iterator it = fr9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = fr9Var.i.iterator();
                while (it2.hasNext()) {
                    ((er9) it2.next()).c();
                }
                return;
            }
            throw qz6.k(it);
        }
    }

    public final void g() {
        g9a g9aVar = this.h;
        if (g9aVar != null) {
            fr9 fr9Var = (fr9) g9aVar.b;
            Iterator it = fr9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = fr9Var.i.iterator();
                while (it2.hasNext()) {
                    ((er9) it2.next()).d();
                }
                return;
            }
            throw qz6.k(it);
        }
    }

    public final void h() {
        g9a g9aVar = this.h;
        if (g9aVar != null) {
            fr9 fr9Var = (fr9) g9aVar.b;
            Iterator it = fr9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = fr9Var.i.iterator();
                while (it2.hasNext()) {
                    ((er9) it2.next()).e();
                }
                return;
            }
            throw qz6.k(it);
        }
    }

    public final void i() {
        g9a g9aVar = this.h;
        if (g9aVar != null) {
            fr9 fr9Var = (fr9) g9aVar.b;
            Iterator it = fr9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!fr9Var.h()) {
                        if (!fr9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                zwd.f();
                return;
            }
            Iterator it2 = fr9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = fr9Var.i.iterator();
                while (it3.hasNext()) {
                    ((er9) it3.next()).g();
                }
                return;
            }
            throw qz6.k(it2);
        }
    }

    public final void k(vlf vlfVar) {
        this.d.add(vlfVar);
    }

    public final long l() {
        nof nofVar = this.c;
        if (nofVar == null) {
            lr6 lr6Var = this.a;
            Log.e(lr6Var.a, lr6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) nofVar.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (vlf vlfVar : this.d) {
                vlfVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        nof nofVar = this.c;
        if (nofVar == null) {
            lr6 lr6Var = this.a;
            Log.e(lr6Var.a, lr6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        yqf yqfVar = (yqf) nofVar.b;
        if (yqfVar != null) {
            String str2 = this.b;
            pg1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    knd b = lnd.b();
                    b.a = new fof(yqfVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    yqfVar.e(1, b.a()).addOnFailureListener(new gl2(nofVar, j, (byte) 12));
                    return;
                }
                lr6 lr6Var2 = yqf.H;
                Log.w(lr6Var2.a, lr6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                po6.j("Message exceeds maximum size524288");
                return;
            }
            po6.j("The message payload cannot be null or empty");
            return;
        }
        dld.b("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        o67 o67Var;
        ld7 ld7Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (ld7Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = ld7Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && ld7Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    ld7 ld7Var2 = this.f;
                    if (ld7Var2.O != null) {
                        long longValue = l.longValue();
                        ld7 ld7Var3 = this.f;
                        if (ld7Var3 != null && (o67Var = ld7Var3.O) != null) {
                            long j3 = o67Var.b;
                            j2 = !o67Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (ld7Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = ld7Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        ld7 ld7Var4 = this.f;
                        if (ld7Var4 != null) {
                            mediaInfo3 = ld7Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = ld7Var.d;
                long j4 = ld7Var.h;
                int i = ld7Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        ld7 ld7Var = this.f;
        if (ld7Var != null) {
            return ld7Var.b;
        }
        throw new Exception();
    }
}
