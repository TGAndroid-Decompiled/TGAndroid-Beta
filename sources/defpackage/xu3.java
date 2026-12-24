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
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class xu3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public lt3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final vu3 I;
    public long J;
    public final vu3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final wu3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final dv3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public lt3 l;
    public b73 m;
    public boolean n;
    public jt3 o;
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

    public xu3(Context context, int i, long j, boolean z, wu3 wu3Var) {
        dv3 dv3Var = new dv3();
        this.g = dv3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new vu3(this, (byte) 0);
        this.K = new vu3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = wu3Var;
        dv3Var.g = new mf3((byte) 28);
    }

    public final String a() {
        if (!this.u && DictationAsr.M()) {
            String[] c0 = DictationAsr.c0();
            if (c0.length == 0) {
                return null;
            }
            return TextUtils.join(",", c0);
        }
        return DictationAsr.d0(DictationLid.d, this.m);
    }

    public final void b(Runnable runnable, long j) {
        this.M += j;
        this.f.postAtTime(new dk3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        jt3 jt3Var = this.o;
        if (jt3Var != null) {
            jt3Var.p = true;
        }
        lt3 lt3Var = this.l;
        if (lt3Var != null) {
            lt3Var.d();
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
        jt3 jt3Var = this.o;
        if (jt3Var != null) {
            jt3Var.p = true;
        }
        lt3 lt3Var = this.l;
        if (lt3Var != null) {
            lt3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = j19.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        tk4.b(p.toString());
        this.d.e(m, str);
    }

    public final void e() {
        jt3 jt3Var = this.o;
        if (jt3Var == null) {
            lt3 lt3Var = this.l;
            if (lt3Var != null) {
                lt3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        jt3Var.s = new ou3(this, (byte) 1);
        jt3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            dv3 dv3Var = this.g;
            boolean g = dv3Var.g(i);
            StringBuilder k = xyb.k(i, "Dictation: session ", " final ");
            k.append(dv3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            dg9.s(str2, k);
            if (g) {
                if (!dv3Var.g(i)) {
                    StringBuilder k2 = xyb.k(i, "session ", " STALE final ignored (current ");
                    k2.append(dv3Var.e);
                    k2.append(", open ");
                    k2.append(dv3Var.f);
                    k2.append("): ");
                    k2.append(dv3.b(str));
                    dv3Var.i(k2.toString());
                    z = false;
                } else {
                    String m = dv3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = dv3.n(trim);
                        ArrayList n2 = dv3.n(dv3Var.b);
                        if (!n2.isEmpty() && dv3.l(n, n2, Math.min(3, n2.size()))) {
                            dv3Var.b = "";
                            dv3Var.c = trim;
                        } else {
                            dv3Var.a(trim, dv3Var.d);
                        }
                    }
                    dv3Var.c("final");
                    z = !m.equals(dv3Var.m());
                }
                if (z) {
                    this.d.i(dv3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            dv3 dv3Var = this.g;
            boolean z = false;
            if (!dv3Var.g(i)) {
                StringBuilder k = xyb.k(i, "session ", " STALE partial ignored (current ");
                k.append(dv3Var.e);
                k.append(", open ");
                k.append(dv3Var.f);
                k.append("): ");
                k.append(dv3.b(str));
                dv3Var.i(k.toString());
            } else {
                String m = dv3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                dv3Var.a(trim, z);
                z = !m.equals(dv3Var.m());
            }
            if (z && !this.h) {
                this.d.i(dv3Var.m());
            }
        }
    }

    public final b73 h() {
        ft3 j0;
        ArrayList h = au3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new b73(j0, language, this.k, (byte) 5);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            lt3 lt3Var = this.B;
            if (lt3Var != null) {
                this.l = lt3Var;
                lt3Var.g = new su3(this, (byte) 0);
                this.m = DictationAsr.w0(au3.f(this.a, this.b, this.c));
                return;
            }
            b73 w0 = DictationAsr.w0(au3.f(this.a, this.b, this.c));
            this.m = w0;
            if (w0 != null) {
                lt3 lt3Var2 = new lt3();
                this.l = lt3Var2;
                su3 su3Var = new su3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    lt3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = lt3Var2.e;
                } catch (Exception e) {
                    tk4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = lt3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    lt3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    lt3Var2.e = null;
                    tk4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new dk3(lt3Var2, su3Var, (byte) 17), "DictationAudio");
                lt3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(b73 b73Var) {
        k(b73Var, this.A);
    }

    public final void k(final b73 b73Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = b73Var;
        final String str = ((ft3) b73Var.b).a + ":" + ((String) b73Var.c);
        DictationAsr.O0((ft3) b73Var.b, z, new gt3() {
            @Override
            public final void a(boolean z2) {
                it3 it3Var;
                int i2;
                String str2;
                it3 it3Var2;
                it3 it3Var3;
                xu3 xu3Var = xu3.this;
                int i3 = i;
                String str3 = str;
                b73 b73Var2 = b73Var;
                if (!xu3Var.i && i3 == xu3Var.s) {
                    if (!z2) {
                        xu3Var.d("speech model download failed");
                        return;
                    }
                    if (xu3Var.o != null) {
                        if (!DictationAsr.P() && (str2 = xu3Var.p) != null && (it3Var2 = xu3Var.o.h) != null && ((it3Var3 = (it3) xu3Var.q.get(str2)) == null || it3Var2.c >= it3Var3.c)) {
                            xu3Var.q.put(xu3Var.p, it3Var2);
                        }
                        xu3Var.o.p = true;
                    }
                    if (!DictationAsr.P()) {
                        it3Var = (it3) xu3Var.q.get(str3);
                    } else {
                        it3Var = null;
                    }
                    xu3Var.p = str3;
                    jt3 jt3Var = new jt3(xu3Var.l, b73Var2, it3Var, new xg(xu3Var, i3, b73Var2, (byte) 4));
                    xu3Var.o = jt3Var;
                    jt3Var.t = DictationAsr.z(xu3Var.b, xu3Var.c, null);
                    if (it3Var != null) {
                        StringBuilder p = j19.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(it3Var.a.length());
                        p.append(" chars) from ");
                        p.append(it3Var.c / 32);
                        p.append(" ms");
                        tk4.b(p.toString());
                    }
                    jt3 jt3Var2 = xu3Var.o;
                    if (it3Var != null) {
                        i2 = it3Var.c;
                    } else {
                        i2 = 0;
                    }
                    jt3Var2.getClass();
                    new Thread(new n53(jt3Var2, i2, (byte) 2), "DictationAsr").start();
                    if (xu3Var.h) {
                        xu3Var.e();
                    }
                }
            }
        });
    }

    public final void l(fu3 fu3Var) {
        String str = this.H;
        if (str != null && fu3Var != null && str.equals(fu3Var.a) && fu3Var.b >= 0.6f) {
            String str2 = this.H;
            ExecutorService executorService = DictationLid.a;
            if (str2 != null && !str2.equals(pq7.f1().getString("tinylid_lang", null))) {
                pq7.f1().edit().putString("tinylid_lang", str2).apply();
            }
        }
    }

    public final void m(String str) {
        ft3 j0;
        if (!this.i && this.n && this.l != null && (j0 = DictationAsr.j0(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.I);
            n(str);
            k(new b73(j0, str, this.k, (byte) 5), true);
        }
    }

    public final void n(String str) {
        if (str != null && !au3.i(str, this.C)) {
            this.C = str;
            this.d.o(str);
        }
    }

    public final void o() {
        String str;
        String str2;
        boolean z;
        b73 b73Var;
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
        dg9.s(str2, sb);
        int i2 = 5;
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new wd((byte) 10), 500L);
            int i3 = 0;
            while (i3 < i2) {
                final int i4 = i3 + 1;
                String[] strArr = O[i3];
                String str4 = strArr[b4];
                final String str5 = strArr[b5];
                if (i3 == 0) {
                    j = j3;
                } else {
                    j = 140;
                }
                b(new Runnable(this) {
                    public final xu3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i5 = i4;
                        xu3 xu3Var = this.b;
                        switch (b6) {
                            case 0:
                                xu3Var.j = i5;
                                dv3 dv3Var = xu3Var.g;
                                if (dv3Var.f) {
                                    dv3Var.c("superseded");
                                }
                                dv3Var.e = i5;
                                dv3Var.f = true;
                                dv3Var.b = "";
                                dv3Var.c = "";
                                dv3Var.d = false;
                                dv3Var.i("session " + i5 + " begin");
                                tk4.b("Dictation: session " + i5 + " start (simulated)");
                                return;
                            default:
                                dv3 dv3Var2 = xu3Var.g;
                                if (!xu3Var.i) {
                                    if (!dv3Var2.g(i5) && i5 != xu3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder k = xyb.k(i5, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    dg9.s(str6, k);
                                    if (z3) {
                                        dv3Var2.f(i5, "no match");
                                        xu3Var.d.i(dv3Var2.m());
                                        if (xu3Var.h) {
                                            xu3Var.d(null);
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
                int i5 = 3;
                if (i3 == 2) {
                    b(new ou3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final xu3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i52 = i4;
                            xu3 xu3Var = this.b;
                            switch (b6) {
                                case 0:
                                    xu3Var.j = i52;
                                    dv3 dv3Var = xu3Var.g;
                                    if (dv3Var.f) {
                                        dv3Var.c("superseded");
                                    }
                                    dv3Var.e = i52;
                                    dv3Var.f = true;
                                    dv3Var.b = "";
                                    dv3Var.c = "";
                                    dv3Var.d = false;
                                    dv3Var.i("session " + i52 + " begin");
                                    tk4.b("Dictation: session " + i52 + " start (simulated)");
                                    return;
                                default:
                                    dv3 dv3Var2 = xu3Var.g;
                                    if (!xu3Var.i) {
                                        if (!dv3Var2.g(i52) && i52 != xu3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder k = xyb.k(i52, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        dg9.s(str6, k);
                                        if (z3) {
                                            dv3Var2.f(i52, "no match");
                                            xu3Var.d.i(dv3Var2.m());
                                            if (xu3Var.h) {
                                                xu3Var.d(null);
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
                    int i6 = b4;
                    while (i6 < length) {
                        String[] split2 = split[i6].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i7 = b4;
                        while (i7 < split2.length) {
                            if (i7 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i7]);
                            final String sb3 = sb2.toString();
                            if (i3 == i5) {
                                if (split2[i7].equals("now")) {
                                    b3 = 300;
                                } else if (split2[i7].equals("text")) {
                                    b3 = 800;
                                } else if (split2[i7].equals("word")) {
                                    b3 = 1100;
                                } else if (split2[i7].equals("pause")) {
                                    b3 = 1500;
                                } else {
                                    b3 = b4;
                                }
                                j2 = b3;
                            } else {
                                j2 = 0;
                            }
                            long length2 = (split2[i7].length() * 24) + j2 + 170 + ((long) (Math.random() * 60.0d));
                            if (!split2[i7].equals("feature")) {
                                if (split2[i7].equals("office")) {
                                    b2 = 0;
                                } else {
                                    b(new Runnable(this) {
                                        public final xu3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i8 = i4;
                                            xu3 xu3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    xu3Var.g(i8, str6);
                                                    return;
                                                case 1:
                                                    xu3Var.f(i8, str6);
                                                    return;
                                                case 2:
                                                    xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    xu3Var.g(i8, str6);
                                                    return;
                                                default:
                                                    xu3Var.g(i8, str6);
                                                    return;
                                            }
                                        }
                                    }, length2);
                                    i = 3;
                                    i7++;
                                    i5 = i;
                                    b4 = 0;
                                    c = ' ';
                                }
                            } else {
                                b2 = b4;
                            }
                            String substring = sb3.substring(b2, sb3.length() - split2[i7].length());
                            if (split2[i7].equals("feature")) {
                                str3 = "feet";
                            } else {
                                str3 = "offers";
                            }
                            final String concat = substring.concat(str3);
                            b(new Runnable(this) {
                                public final xu3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i8 = i4;
                                    xu3 xu3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            xu3Var.g(i8, str6);
                                            return;
                                        case 1:
                                            xu3Var.f(i8, str6);
                                            return;
                                        case 2:
                                            xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            xu3Var.g(i8, str6);
                                            return;
                                        default:
                                            xu3Var.g(i8, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final xu3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i8 = i4;
                                    xu3 xu3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            xu3Var.g(i8, str6);
                                            return;
                                        case 1:
                                            xu3Var.f(i8, str6);
                                            return;
                                        case 2:
                                            xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            xu3Var.g(i8, str6);
                                            return;
                                        default:
                                            xu3Var.g(i8, str6);
                                            return;
                                    }
                                }
                            }, 180L);
                            i7++;
                            i5 = i;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new wd((byte) 10), 650L);
                        i6++;
                        i5 = i5;
                        c = ' ';
                        b4 = 0;
                    }
                    if (str5.startsWith("!")) {
                        b = 1;
                        str5 = str5.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) {
                        public final xu3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i8 = i4;
                            xu3 xu3Var = this.b;
                            switch (b6) {
                                case 0:
                                    xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                    xu3Var.g(i8, str6);
                                    return;
                                case 1:
                                    xu3Var.f(i8, str6);
                                    return;
                                case 2:
                                    xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                    xu3Var.g(i8, str6);
                                    return;
                                default:
                                    xu3Var.g(i8, str6);
                                    return;
                            }
                        }
                    }, 900L);
                }
                i3 = i4;
                i2 = 5;
                b4 = 0;
                c = ' ';
                b5 = 1;
                j3 = 0;
            }
            b(new ou3(this, (byte) 0), 1300L);
            return;
        }
        int i8 = 0;
        if (this.l == null) {
            i();
        }
        int i9 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = au3.f(context, i9, j4);
        if (this.m == null) {
            d("speech recognition unavailable");
        } else if (this.l == null) {
            d("microphone error");
        } else {
            this.n = true;
            boolean M = DictationAsr.M();
            boolean R = DictationAsr.R();
            this.t = R;
            if (R) {
                if (this.A) {
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                } else {
                    ExecutorService executorService2 = DictationLid.a;
                    if (DictationAsr.R()) {
                        ft3[] k0 = DictationAsr.k0();
                        int length3 = k0.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 < length3) {
                                ft3 ft3Var = k0[i10];
                                if (DictationAsr.N(ft3Var) && DictationAsr.V(ft3Var)) {
                                    z = true;
                                    break;
                                }
                                i10++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        DictationLid.a(context, z, true);
                    }
                }
                if (M && DictationAsr.P()) {
                    String string = pq7.f1().getString("tinylid_lang", null);
                    if (string != null) {
                        b73Var = DictationAsr.z0(string, this.m);
                    } else {
                        b73Var = null;
                    }
                    if (b73Var != null) {
                        this.m = b73Var;
                    }
                } else {
                    ArrayList h = au3.h(context);
                    int size = h.size();
                    b73 b73Var2 = null;
                    while (i8 < size) {
                        Object obj = h.get(i8);
                        i8++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (b73Var2 = DictationAsr.z0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (b73Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = pq7.f1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            b73Var2 = DictationAsr.z0(string2, this.m);
                        }
                    }
                    if (b73Var2 == null) {
                        b73 b73Var3 = this.m;
                        b73Var2 = new b73((ft3) b73Var3.b, b73Var3.o(), (List) this.m.d, (byte) 5);
                    }
                    this.m = b73Var2;
                }
                handler.postDelayed(this.I, 700L);
            } else {
                n(this.m.o());
            }
            StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
            sb4.append(this.m);
            sb4.append(" (candidates ");
            sb4.append(this.k);
            sb4.append(", last sure ");
            ExecutorService executorService4 = DictationLid.a;
            sb4.append(pq7.f1().getString("tinylid_lang", null));
            sb4.append(")");
            tk4.b(sb4.toString());
            if (this.t && M && !DictationAsr.S((ft3) this.m.b) && !DictationAsr.N((ft3) this.m.b)) {
                dg9.s(((ft3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void p() {
        boolean z;
        b73 h;
        lt3 lt3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        tk4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.i(this.g.m());
            handler.postDelayed(new ou3(this, (byte) 2), 350L);
        } else if (this.n) {
            final boolean z2 = this.w;
            final fu3 n = DictationLid.n(0.0f, this.G);
            if (z2 && (n == null || n.b >= 0.8f)) {
                z = false;
            } else {
                z = true;
            }
            if (this.t && z && !this.x && DictationLid.c != 0 && (lt3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                lt3Var.d();
                lt3 lt3Var2 = this.l;
                final byte[] b = lt3Var2.b(0, lt3Var2.c());
                final pu3 pu3Var = new pu3(i2, this, z2);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new dk3(b, new kyc() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            xu3 xu3Var = xu3.this;
                            if (!xu3Var.i) {
                                if (i2 == xu3Var.s) {
                                    if (z2 && num.intValue() - xu3Var.E < 1000) {
                                        xu3Var.l(n);
                                        xu3Var.e();
                                        return;
                                    }
                                    int intValue = num.intValue();
                                    int i4 = xu3Var.E;
                                    pu3 pu3Var2 = pu3Var;
                                    if (intValue <= i4) {
                                        pu3Var2.d(i4, 0L, xu3Var.G);
                                        return;
                                    }
                                    DictationLid.j(i3, pu3Var2, xu3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 21));
                    return;
                } else {
                    DictationLid.j(i3, pu3Var, a(), b);
                    return;
                }
            }
            if (z2) {
                l(n);
            }
            if (!this.u && (h = h()) != null) {
                lt3 lt3Var3 = this.l;
                if (lt3Var3 != null) {
                    lt3Var3.d();
                }
                n(h.o());
                j(h);
                return;
            }
            e();
        } else {
            d(null);
        }
    }
}
