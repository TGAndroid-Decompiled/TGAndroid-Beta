package defpackage;

import android.content.Context;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class zq3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public op3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final xq3 I;
    public long J;
    public final xq3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final yq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final fr3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public op3 l;
    public jp3 m;
    public boolean n;
    public mp3 o;
    public String p;
    public final HashMap q;
    public String r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public zq3(Context context, int i, long j, boolean z, yq3 yq3Var) {
        fr3 fr3Var = new fr3();
        this.g = fr3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new xq3(this, (byte) 0);
        this.K = new xq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = yq3Var;
        fr3Var.g = new yc3((byte) 23);
    }

    public final String a() {
        if (!this.u && DictationAsr.A()) {
            String[] Q = DictationAsr.Q();
            if (Q.length == 0) {
                return null;
            }
            return TextUtils.join(",", Q);
        }
        String[] strArr = DictationLid.d;
        jp3 jp3Var = this.m;
        hp3[] hp3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (((ArrayList) jp3Var.d) != null && DictationAsr.A()) {
            linkedHashSet.addAll((ArrayList) jp3Var.d);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.V(str, jp3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.M += j;
        this.f.postAtTime(new uj3(this, runnable, (byte) 19), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        mp3 mp3Var = this.o;
        if (mp3Var != null) {
            mp3Var.p = true;
        }
        op3 op3Var = this.l;
        if (op3Var != null) {
            op3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        String m;
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        mp3 mp3Var = this.o;
        if (mp3Var != null) {
            mp3Var.p = true;
        }
        op3 op3Var = this.l;
        if (op3Var != null) {
            op3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = zs8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        zf4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        mp3 mp3Var = this.o;
        if (mp3Var == null) {
            op3 op3Var = this.l;
            if (op3Var != null) {
                op3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        mp3Var.s = new qq3(this, (byte) 1);
        mp3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            fr3 fr3Var = this.g;
            boolean g = fr3Var.g(i);
            StringBuilder l = ms9.l(i, "Dictation: session ", " final ");
            l.append(fr3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            ms9.r(str2, l);
            if (g) {
                if (!fr3Var.g(i)) {
                    StringBuilder l2 = ms9.l(i, "session ", " STALE final ignored (current ");
                    l2.append(fr3Var.e);
                    l2.append(", open ");
                    l2.append(fr3Var.f);
                    l2.append("): ");
                    l2.append(fr3.b(str));
                    fr3Var.i(l2.toString());
                    z = false;
                } else {
                    String m = fr3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = fr3.n(trim);
                        ArrayList n2 = fr3.n(fr3Var.b);
                        if (!n2.isEmpty() && fr3.l(n, n2, Math.min(3, n2.size()))) {
                            fr3Var.b = "";
                            fr3Var.c = trim;
                        } else {
                            fr3Var.a(trim, fr3Var.d);
                        }
                    }
                    fr3Var.c("final");
                    z = !m.equals(fr3Var.m());
                }
                if (z) {
                    this.d.f(fr3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            fr3 fr3Var = this.g;
            boolean z = false;
            if (!fr3Var.g(i)) {
                StringBuilder l = ms9.l(i, "session ", " STALE partial ignored (current ");
                l.append(fr3Var.e);
                l.append(", open ");
                l.append(fr3Var.f);
                l.append("): ");
                l.append(fr3.b(str));
                fr3Var.i(l.toString());
            } else {
                String m = fr3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                fr3Var.a(trim, z);
                z = !m.equals(fr3Var.m());
            }
            if (z && !this.h) {
                this.d.f(fr3Var.m());
            }
        }
    }

    public final jp3 h() {
        hp3 W;
        ArrayList f = dq3.f(this.a);
        int size = f.size();
        int i = 0;
        while (i < size) {
            Object obj = f.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (W = DictationAsr.W(language)) != null) {
                return new jp3(W, language, this.k, (byte) 0);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            op3 op3Var = this.B;
            if (op3Var != null) {
                this.l = op3Var;
                op3Var.g = new uq3(this, (byte) 0);
                this.m = DictationAsr.i0(dq3.d(this.a, this.b, this.c));
                return;
            }
            jp3 i0 = DictationAsr.i0(dq3.d(this.a, this.b, this.c));
            this.m = i0;
            if (i0 != null) {
                op3 op3Var2 = new op3();
                this.l = op3Var2;
                uq3 uq3Var = new uq3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    op3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = op3Var2.e;
                } catch (Exception e) {
                    zf4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = op3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    op3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    op3Var2.e = null;
                    zf4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new uj3(op3Var2, uq3Var, (byte) 14), "DictationAudio");
                op3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(jp3 jp3Var) {
        k(jp3Var, this.A);
    }

    public final void k(final jp3 jp3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = jp3Var;
        final String str = ((hp3) jp3Var.b).a + ":" + ((String) jp3Var.c);
        DictationAsr.z0((hp3) jp3Var.b, z, new ip3() {
            @Override
            public final void a(boolean z2) {
                lp3 lp3Var;
                int i2;
                String str2;
                lp3 lp3Var2;
                lp3 lp3Var3;
                zq3 zq3Var = zq3.this;
                int i3 = i;
                String str3 = str;
                jp3 jp3Var2 = jp3Var;
                if (!zq3Var.i && i3 == zq3Var.s) {
                    if (!z2) {
                        zq3Var.d("speech model download failed");
                        return;
                    }
                    if (zq3Var.o != null) {
                        if (!DictationAsr.D() && (str2 = zq3Var.p) != null && (lp3Var2 = zq3Var.o.h) != null && ((lp3Var3 = (lp3) zq3Var.q.get(str2)) == null || lp3Var2.c >= lp3Var3.c)) {
                            zq3Var.q.put(zq3Var.p, lp3Var2);
                        }
                        zq3Var.o.p = true;
                    }
                    if (!DictationAsr.D()) {
                        lp3Var = (lp3) zq3Var.q.get(str3);
                    } else {
                        lp3Var = null;
                    }
                    zq3Var.p = str3;
                    zq3Var.o = new mp3(zq3Var.l, jp3Var2, lp3Var, new wf(zq3Var, i3, jp3Var2, (byte) 4));
                    if (lp3Var != null) {
                        StringBuilder p = zs8.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(lp3Var.a.length());
                        p.append(" chars) from ");
                        p.append(lp3Var.c / 32);
                        p.append(" ms");
                        zf4.b(p.toString());
                    }
                    mp3 mp3Var = zq3Var.o;
                    if (lp3Var != null) {
                        i2 = lp3Var.c;
                    } else {
                        i2 = 0;
                    }
                    mp3Var.getClass();
                    new Thread(new f33(mp3Var, i2, (byte) 2), "DictationAsr").start();
                    if (zq3Var.h) {
                        zq3Var.e();
                    }
                }
            }
        });
    }

    public final void l(hq3 hq3Var) {
        String str = this.H;
        if (str != null && hq3Var != null && str.equals(hq3Var.a) && hq3Var.b >= 0.6f) {
            String str2 = this.H;
            ExecutorService executorService = DictationLid.a;
            if (str2 != null && !str2.equals(ij7.e1().getString("tinylid_lang", null))) {
                ij7.e1().edit().putString("tinylid_lang", str2).apply();
            }
        }
    }

    public final void m(String str) {
        hp3 W;
        if (!this.i && this.n && this.l != null && (W = DictationAsr.W(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.I);
            n(str);
            k(new jp3(W, str, this.k, (byte) 0), true);
        }
    }

    public final void n(String str) {
        if (str != null && !dq3.g(str, this.C)) {
            this.C = str;
            this.d.j(str);
        }
    }

    public final void o() {
        String str;
        String str2;
        boolean z;
        jp3 jp3Var;
        long j;
        final byte b;
        long j2;
        byte b2;
        int i;
        String str3;
        byte b3;
        StringBuilder sb = new StringBuilder("Dictation: start ");
        boolean z2 = this.e;
        if (z2) {
            str = "SIMULATED";
        } else {
            str = "real";
        }
        sb.append(str);
        sb.append(" sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(" locale=");
        sb.append(Locale.getDefault());
        char c = ' ';
        if (this.l != null) {
            str2 = " (captured " + (this.l.c() / 32) + " ms already)";
        } else {
            str2 = "";
        }
        ms9.r(str2, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new vc((byte) 10), 500L);
            int i2 = 0;
            while (i2 < 5) {
                final int i3 = i2 + 1;
                String[] strArr = O[i2];
                String str4 = strArr[b4];
                final String str5 = strArr[b5];
                if (i2 == 0) {
                    j = j3;
                } else {
                    j = 140;
                }
                b(new Runnable(this) {
                    public final zq3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i4 = i3;
                        zq3 zq3Var = this.b;
                        switch (b6) {
                            case 0:
                                zq3Var.j = i4;
                                fr3 fr3Var = zq3Var.g;
                                if (fr3Var.f) {
                                    fr3Var.c("superseded");
                                }
                                fr3Var.e = i4;
                                fr3Var.f = true;
                                fr3Var.b = "";
                                fr3Var.c = "";
                                fr3Var.d = false;
                                fr3Var.i("session " + i4 + " begin");
                                zf4.b("Dictation: session " + i4 + " start (simulated)");
                                return;
                            default:
                                fr3 fr3Var2 = zq3Var.g;
                                if (!zq3Var.i) {
                                    if (!fr3Var2.g(i4) && i4 != zq3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder l = ms9.l(i4, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    ms9.r(str6, l);
                                    if (z3) {
                                        fr3Var2.f(i4, "no match");
                                        zq3Var.d.f(fr3Var2.m());
                                        if (zq3Var.h) {
                                            zq3Var.d(null);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                }, j);
                int i4 = 3;
                if (i2 == 2) {
                    b(new qq3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final zq3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i42 = i3;
                            zq3 zq3Var = this.b;
                            switch (b6) {
                                case 0:
                                    zq3Var.j = i42;
                                    fr3 fr3Var = zq3Var.g;
                                    if (fr3Var.f) {
                                        fr3Var.c("superseded");
                                    }
                                    fr3Var.e = i42;
                                    fr3Var.f = true;
                                    fr3Var.b = "";
                                    fr3Var.c = "";
                                    fr3Var.d = false;
                                    fr3Var.i("session " + i42 + " begin");
                                    zf4.b("Dictation: session " + i42 + " start (simulated)");
                                    return;
                                default:
                                    fr3 fr3Var2 = zq3Var.g;
                                    if (!zq3Var.i) {
                                        if (!fr3Var2.g(i42) && i42 != zq3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder l = ms9.l(i42, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        ms9.r(str6, l);
                                        if (z3) {
                                            fr3Var2.f(i42, "no match");
                                            zq3Var.d.f(fr3Var2.m());
                                            if (zq3Var.h) {
                                                zq3Var.d(null);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, 5000L);
                } else {
                    String[] split = str4.split(" \\| ");
                    int length = split.length;
                    int i5 = b4;
                    while (i5 < length) {
                        String[] split2 = split[i5].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i6 = b4;
                        while (i6 < split2.length) {
                            if (i6 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i6]);
                            final String sb3 = sb2.toString();
                            if (i2 == i4) {
                                if (split2[i6].equals("now")) {
                                    b3 = 300;
                                } else if (split2[i6].equals("text")) {
                                    b3 = 800;
                                } else if (split2[i6].equals("word")) {
                                    b3 = 1100;
                                } else if (split2[i6].equals("pause")) {
                                    b3 = 1500;
                                } else {
                                    b3 = b4;
                                }
                                j2 = b3;
                            } else {
                                j2 = 0;
                            }
                            long length2 = (split2[i6].length() * 24) + j2 + 170 + ((long) (Math.random() * 60.0d));
                            if (!split2[i6].equals("feature")) {
                                if (split2[i6].equals("office")) {
                                    b2 = 0;
                                } else {
                                    b(new Runnable(this) {
                                        public final zq3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i7 = i3;
                                            zq3 zq3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    zq3Var.g(i7, str6);
                                                    return;
                                                case 1:
                                                    zq3Var.f(i7, str6);
                                                    return;
                                                case 2:
                                                    zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    zq3Var.g(i7, str6);
                                                    return;
                                                default:
                                                    zq3Var.g(i7, str6);
                                                    return;
                                            }
                                        }
                                    }, length2);
                                    i = 3;
                                    i6++;
                                    i4 = i;
                                    b4 = 0;
                                    c = ' ';
                                }
                            } else {
                                b2 = b4;
                            }
                            String substring = sb3.substring(b2, sb3.length() - split2[i6].length());
                            if (split2[i6].equals("feature")) {
                                str3 = "feet";
                            } else {
                                str3 = "offers";
                            }
                            final String concat = substring.concat(str3);
                            b(new Runnable(this) {
                                public final zq3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i7 = i3;
                                    zq3 zq3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                            zq3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            zq3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                            zq3Var.g(i7, str6);
                                            return;
                                        default:
                                            zq3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final zq3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i7 = i3;
                                    zq3 zq3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                            zq3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            zq3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                            zq3Var.g(i7, str6);
                                            return;
                                        default:
                                            zq3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, 180L);
                            i6++;
                            i4 = i;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new vc((byte) 10), 650L);
                        i5++;
                        b4 = 0;
                        c = ' ';
                    }
                    if (str5.startsWith("!")) {
                        b = 1;
                        str5 = str5.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) {
                        public final zq3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i7 = i3;
                            zq3 zq3Var = this.b;
                            switch (b6) {
                                case 0:
                                    zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                    zq3Var.g(i7, str6);
                                    return;
                                case 1:
                                    zq3Var.f(i7, str6);
                                    return;
                                case 2:
                                    zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                    zq3Var.g(i7, str6);
                                    return;
                                default:
                                    zq3Var.g(i7, str6);
                                    return;
                            }
                        }
                    }, 900L);
                }
                i2 = i3;
                b4 = 0;
                c = ' ';
                b5 = 1;
                j3 = 0;
            }
            b(new qq3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i7 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = dq3.d(context, i7, j4);
        if (this.m == null) {
            d("speech recognition unavailable");
        } else if (this.l == null) {
            d("microphone error");
        } else {
            this.n = true;
            boolean A = DictationAsr.A();
            boolean F = DictationAsr.F();
            this.t = F;
            if (F) {
                if (this.A) {
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                } else {
                    ExecutorService executorService2 = DictationLid.a;
                    if (DictationAsr.F()) {
                        hp3[] X = DictationAsr.X();
                        int length3 = X.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length3) {
                                hp3 hp3Var = X[i8];
                                if (DictationAsr.B(hp3Var) && DictationAsr.J(hp3Var)) {
                                    z = true;
                                    break;
                                }
                                i8++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        DictationLid.a(context, z, true);
                    }
                }
                if (A && DictationAsr.D()) {
                    String string = ij7.e1().getString("tinylid_lang", null);
                    if (string != null) {
                        jp3Var = DictationAsr.l0(string, this.m);
                    } else {
                        jp3Var = null;
                    }
                    if (jp3Var != null) {
                        this.m = jp3Var;
                    }
                } else {
                    ArrayList f = dq3.f(context);
                    int size = f.size();
                    jp3 jp3Var2 = null;
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = f.get(i9);
                        i9++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (jp3Var2 = DictationAsr.l0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (jp3Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = ij7.e1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            jp3Var2 = DictationAsr.l0(string2, this.m);
                        }
                    }
                    if (jp3Var2 == null) {
                        jp3 jp3Var3 = this.m;
                        jp3Var2 = new jp3((hp3) jp3Var3.b, jp3Var3.s(), (ArrayList) this.m.d, (byte) 0);
                    }
                    this.m = jp3Var2;
                }
                handler.postDelayed(this.I, 700L);
            } else {
                n(this.m.s());
            }
            StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
            sb4.append(this.m);
            sb4.append(" (candidates ");
            sb4.append(this.k);
            sb4.append(", last sure ");
            ExecutorService executorService4 = DictationLid.a;
            sb4.append(ij7.e1().getString("tinylid_lang", null));
            sb4.append(")");
            zf4.b(sb4.toString());
            if (this.t && A && !DictationAsr.G((hp3) this.m.b) && !DictationAsr.B((hp3) this.m.b)) {
                ms9.r(((hp3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void p() {
        boolean z;
        jp3 h;
        op3 op3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        zf4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.f(this.g.m());
            handler.postDelayed(new qq3(this, (byte) 2), 350L);
        } else if (this.n) {
            final boolean z2 = this.w;
            final hq3 l = DictationLid.l(0.0f, this.G);
            if (z2 && (l == null || l.b >= 0.8f)) {
                z = false;
            } else {
                z = true;
            }
            if (this.t && z && !this.x && DictationLid.c != 0 && (op3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                op3Var.d();
                op3 op3Var2 = this.l;
                final byte[] b = op3Var2.b(0, op3Var2.c());
                final rq3 rq3Var = new rq3(i2, this, z2);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new uj3(b, new qmc() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            zq3 zq3Var = zq3.this;
                            if (!zq3Var.i) {
                                if (i2 == zq3Var.s) {
                                    if (z2 && num.intValue() - zq3Var.E < 1000) {
                                        zq3Var.l(l);
                                        zq3Var.e();
                                        return;
                                    }
                                    int intValue = num.intValue();
                                    int i4 = zq3Var.E;
                                    rq3 rq3Var2 = rq3Var;
                                    if (intValue <= i4) {
                                        rq3Var2.a(zq3Var.G, 0L, i4);
                                        return;
                                    }
                                    DictationLid.i(i3, rq3Var2, zq3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 18));
                    return;
                } else {
                    DictationLid.i(i3, rq3Var, a(), b);
                    return;
                }
            }
            if (z2) {
                l(l);
            }
            if (!this.u && (h = h()) != null) {
                op3 op3Var3 = this.l;
                if (op3Var3 != null) {
                    op3Var3.d();
                }
                n(h.s());
                j(h);
                return;
            }
            e();
        } else {
            d(null);
        }
    }
}
