package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.StateSet;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
public abstract class z7c {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
    public static uc1 W;
    private Path C;
    private Path D;
    public int E;
    public int F;
    public float G;
    public float H;
    public Paint I;
    public Paint J;
    public Paint K;
    public float L;
    private Path M;
    public float[] N;
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public Paint f;
    public Paint g;
    private Path h;
    public boolean i;
    public final lm j;
    public boolean k;
    public final lm l;
    public int m;
    public final t69 n;
    public int o;
    public final t69 p;
    public rf0 q;
    public final yc2 r;
    public final s3a s;
    public final Rect u;
    public final Rect v;
    public final boolean x;
    public boolean y;
    public boolean z;
    public static final int[] O = {16842910, 16842919};
    public static final Set S = DesugarCollections.synchronizedSet(new HashSet());
    public static final HashMap T = new HashMap();
    public static final HashMap U = new HashMap();
    public static final HashMap V = new HashMap();
    public boolean w = false;
    public boolean A = false;
    public final da4 B = new da4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public z7c(yc2 yc2Var, s3a s3aVar) {
        boolean z = false;
        this.r = yc2Var;
        this.s = s3aVar;
        Rect rect = new Rect(0, 0, gl.M(30.0f), gl.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(gl.M(8.0f), gl.M(8.0f));
        t69 t69Var = new t69(2131624299, gl.M(26.0f), gl.M(26.0f));
        this.p = t69Var;
        t69Var.H(0);
        t69Var.setCallback(yc2Var);
        t69Var.N(19, new Runnable(this) {
            public final z7c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                z7c z7cVar = this.b;
                switch (b) {
                    case 0:
                        z7cVar.p.stop();
                        t69 t69Var2 = z7cVar.n;
                        t69Var2.stop();
                        z7cVar.z = true;
                        z7cVar.y = true;
                        t69Var2.H(0);
                        return;
                    default:
                        z7cVar.n.stop();
                        t69 t69Var3 = z7cVar.p;
                        t69Var3.stop();
                        z7cVar.z = false;
                        z7cVar.y = false;
                        t69Var3.H(0);
                        return;
                }
            }
        });
        t69Var.E(true);
        t69 t69Var2 = new t69(2131624298, gl.M(26.0f), gl.M(26.0f));
        this.n = t69Var2;
        t69Var2.H(0);
        t69Var2.setCallback(yc2Var);
        t69Var2.M(yc2Var);
        t69Var2.N(19, new Runnable(this) {
            public final z7c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                z7c z7cVar = this.b;
                switch (b) {
                    case 0:
                        z7cVar.p.stop();
                        t69 t69Var22 = z7cVar.n;
                        t69Var22.stop();
                        z7cVar.z = true;
                        z7cVar.y = true;
                        t69Var22.H(0);
                        return;
                    default:
                        z7cVar.n.stop();
                        t69 t69Var3 = z7cVar.p;
                        t69Var3.stop();
                        z7cVar.z = false;
                        z7cVar.y = false;
                        t69Var3.H(0);
                        return;
                }
            }
        });
        t69Var2.E(true);
        this.y = false;
        this.z = false;
        if (yc2Var.getMessageObject() != null && dgc.h(yc2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        q53 q53Var = q53.h;
        this.l = new lm(250L, yc2Var, q53Var);
        this.j = new lm(250L, yc2Var, q53Var);
    }

    public static boolean A(z77 z77Var) {
        if (z77Var != null) {
            int i = z77Var.K1;
            if (z77Var.k == null || l(z77Var) || F(z77Var) || !TextUtils.isEmpty(z77Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            fg7 s1 = fg7.s1(i);
            if (!dgc.h(i).p() && s1.I3 != 0 && connectionsManager.getCurrentTime() <= s1.I3 && s1.J3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(z77 z77Var) {
        Integer valueOf = Integer.valueOf(v(z77Var));
        z77 z77Var2 = (z77) T.remove(valueOf);
        Runnable runnable = (Runnable) U.remove(valueOf);
        q(valueOf);
        if (z77Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        z77[] z77VarArr = {z77Var2, z77Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = z77VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (r11.a) {
            zd4.b("local transcription of msg_id=" + z77Var.e1() + " stopped");
        }
        or7.f(z77Var2.K1).k(or7.A1, z77Var2);
    }

    public static void C(z77 z77Var, sc2 sc2Var) {
        int i = z77Var.K1;
        if (Q == null) {
            Q = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(z77Var));
        Q.put(valueOf, z77Var);
        T.put(valueOf, z77Var);
        ud4.H(i);
        File O2 = ud4.O(z77Var.k, false, true);
        if (O2 != null && O2.exists()) {
            D(z77Var, O2.getAbsolutePath());
            return;
        }
        String s = ud4.s(null, z77Var.F0());
        or7 f = or7.f(i);
        w7c w7cVar = new w7c(s, f, z77Var, sc2Var);
        f.a(w7cVar, or7.Y1);
        f.a(w7cVar, or7.Z1);
        U.put(valueOf, new pdb(f, w7cVar, (byte) 27));
        ud4.H(i).Z(z77Var.F0(), z77Var, 3, 0);
    }

    public static void D(z77 z77Var, String str) {
        int i = z77Var.K1;
        long B0 = z77.B0(z77Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        un3 Y = DictationAsr.Y(oo3.d(B0));
        if (r11.a) {
            zd4.b("local transcription of msg_id=" + z77Var.e1() + " with " + Y);
        }
        Integer valueOf = Integer.valueOf(v(z77Var));
        HashMap hashMap = U;
        x7c x7cVar = new x7c(valueOf, z77Var, i, B0, elapsedRealtime);
        boolean z = false;
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        sn3[] O2 = DictationAsr.O();
        int length = O2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            sn3 sn3Var = O2[i2];
            if (DictationAsr.z(sn3Var) && DictationAsr.D(sn3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        new Thread(new po1(str, zArr, x7cVar, Y, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new cn1(zArr, (byte) 2));
    }

    public static void E(final z77 z77Var, boolean z, final sc2 sc2Var) {
        if (z77Var != null && z77Var.k != null && z77Var.p4()) {
            final int i = z77Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer m1 = fg7.s1(i).m1(z77Var.k.peer_id);
            final long m = bh3.m(m1);
            TLRPC.Message message = z77Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(z77Var))) {
                    u(z77Var);
                    z77Var.k.voiceTranscriptionOpen = true;
                    vi7 a0 = vi7.a0(i);
                    a0.a.c(new bb7(a0, i2, m, z77Var.k, (byte) 11));
                    gl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            z77 z77Var2 = z77Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    or7 f = or7.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(116, z77Var2, null, null, bool, bool);
                                    return;
                                default:
                                    or7.f(i4).k(116, z77Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(z77Var)) {
                    un3 Y = DictationAsr.Y(oo3.d(z77.B0(z77Var.k)));
                    if (Y != null && !DictationAsr.Q((sn3) Y.b)) {
                        C(z77Var, sc2Var);
                        return;
                    } else {
                        s(z77Var);
                        return;
                    }
                } else if (m(z77Var)) {
                    r(z77Var);
                    return;
                } else {
                    if (r11.a) {
                        zd4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
                    tL_messages_transcribeAudio.peer = m1;
                    tL_messages_transcribeAudio.msg_id = i2;
                    if (Q == null) {
                        Q = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(z77Var));
                    Q.put(valueOf, z77Var);
                    S.remove(valueOf);
                    if (!dgc.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            long j;
                            boolean z2;
                            String str;
                            boolean remove = z7c.S.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (r11.a) {
                                    zd4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            sc2 sc2Var2 = sc2Var;
                            z77 z77Var2 = z77Var;
                            String str2 = "";
                            if (z3) {
                                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) tLObject;
                                String str3 = tL_messages_transcribedAudio.text;
                                long j2 = tL_messages_transcribedAudio.transcription_id;
                                boolean z4 = tL_messages_transcribedAudio.pending;
                                boolean z5 = !z4;
                                if (TextUtils.isEmpty(str3)) {
                                    if (z4) {
                                        str2 = null;
                                    }
                                } else {
                                    str2 = str3;
                                }
                                if ((tL_messages_transcribedAudio.flags & 2) != 0) {
                                    fg7 s1 = fg7.s1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != s1.J3) {
                                        s1.J3 = i6;
                                        s1.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", s1.J3).apply();
                                    }
                                    fg7 s12 = fg7.s1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != s12.I3) {
                                        s12.I3 = i7;
                                        s12.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", s12.I3).apply();
                                        gl.d3(new vb7(s12, (byte) 8));
                                    }
                                    gl.d3(new pdb(sc2Var2, tL_messages_transcribedAudio, (byte) 26));
                                }
                                HashMap hashMap = z7c.P;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    z7c.P = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), z77Var2);
                                z77Var2.k.voiceTranscriptionId = j2;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                                fg7 s13 = fg7.s1(i5);
                                if (s13.J3 != 0) {
                                    s13.J3 = 0;
                                    s13.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", s13.J3).apply();
                                }
                                fg7 s14 = fg7.s1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != s14.I3) {
                                    s14.I3 = intValue;
                                    s14.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", s14.I3).apply();
                                    gl.d3(new vb7(s14, (byte) 8));
                                }
                                gl.d3(new z39(z77Var2, sc2Var2, i5, (byte) 29));
                                return;
                            } else {
                                j = 0;
                                z2 = true;
                            }
                            String str4 = str2;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            z7c.u(z77Var2);
                            TLRPC.Message message2 = z77Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (r11.a) {
                                zd4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str4);
                            }
                            vi7 a02 = vi7.a0(i5);
                            a02.a.c(new hz(a02, i4, m, z77Var2.k, str4, (byte) 6));
                            if (z2) {
                                gl.e3(new s7c(z77Var2, j, str4, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(z77Var);
            HashMap hashMap = Q;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(z77Var)));
            }
            z77Var.k.voiceTranscriptionOpen = false;
            vi7 a02 = vi7.a0(i);
            a02.a.c(new bb7(a02, i2, m, z77Var.k, (byte) 11));
            gl.d3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    z77 z77Var2 = z77Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            or7 f = or7.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(116, z77Var2, null, null, bool, bool);
                            return;
                        default:
                            or7.f(i4).k(116, z77Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(z77 z77Var) {
        if (z77Var != null) {
            int i = z77Var.K1;
            if ((z77.Q4(z77Var.k) || z77Var.g4()) && ((m(z77Var) || DictationAsr.C(i)) && DictationAsr.x(i) && wo3.h() && z77Var.L0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = bze.a(f, 0.0f, 1.0f);
        float a2 = bze.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            gl.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            gl.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            gl.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            gl.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(gl.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
    }

    public static void b(Path path, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        if (f > f2) {
            float f5 = f4 - f3;
            a(path, i, i2, i3, i4, (f - f3) / f5, 1.0f);
            a(path, i, i2, i3, i4, 0.0f, (f2 - f3) / f5);
            return;
        }
        float f6 = f4 - f3;
        a(path, i, i2, i3, i4, Math.max(0.0f, f - f3) / f6, (Math.min(f2, f4) - f3) / f6);
    }

    public static void c(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        if (i != i3 || i2 != i4) {
            float a = bze.a(f, 0.0f, 1.0f);
            float a2 = bze.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(gl.V1(a, i, i3), gl.V1(a, i2, i4));
            path.lineTo(gl.V1(a2, i, i3), gl.V1(a2, i2, i4));
        }
    }

    public static void d(Path path, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        if (i == i3 && i2 == i4) {
            return;
        }
        if (f > f2) {
            float f5 = f4 - f3;
            c(path, i, i2, i3, i4, (f - f3) / f5, 1.0f);
            c(path, i, i2, i3, i4, 0.0f, (f2 - f3) / f5);
            return;
        }
        float f6 = f4 - f3;
        c(path, i, i2, i3, i4, Math.max(0.0f, f - f3) / f6, (Math.min(f2, f4) - f3) / f6);
    }

    public static boolean e(z77 z77Var) {
        if (z77Var != null) {
            int i = z77Var.K1;
            if (z77Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                fg7 s1 = fg7.s1(i);
                if (!l(z77Var)) {
                    if (s1.H3 > 0 && z77Var.L0() <= s1.l4.Y1.f()) {
                        if (s1.I3 == 0 || connectionsManager.getCurrentTime() > s1.I3 || s1.J3 > 0) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static void f(z77 z77Var) {
        if (k(z77Var)) {
            int i = z77Var.K1;
            Integer valueOf = Integer.valueOf(v(z77Var));
            TLRPC.Message message = z77Var.k;
            HashMap hashMap = Q;
            if (hashMap != null && hashMap.remove(valueOf) != null) {
                S.add(valueOf);
            }
            HashMap hashMap2 = P;
            if (hashMap2 != null) {
                long j = message.voiceTranscriptionId;
                if (j != 0) {
                    hashMap2.remove(Long.valueOf(j));
                }
            }
            message.voiceTranscription = null;
            message.voiceTranscriptionWords = null;
            message.voiceTranscriptionId = 0L;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = false;
            vi7 a0 = vi7.a0(i);
            a0.a.c(new hz(a0, z77Var.e1(), z77.B0(z77Var.k), message, (Object) null, (byte) 6));
            if (r11.a) {
                zd4.b("server transcription of msg_id=" + z77Var.e1() + " pending while on-device now: transcribing on the device");
            }
            un3 Y = DictationAsr.Y(oo3.d(z77.B0(z77Var.k)));
            int i2 = or7.A1;
            if (Y != null && !DictationAsr.Q((sn3) Y.b)) {
                C(z77Var, null);
                or7.f(i).k(i2, z77Var);
                return;
            }
            or7.f(i).k(i2, z77Var, null, null, Boolean.FALSE, null);
        } else if (!n(z77Var)) {
        } else {
            E(z77Var, false, null);
        }
    }

    public static boolean h(z77 z77Var, long j, String str) {
        z77 z77Var2;
        z77 z77Var3;
        try {
            HashMap hashMap = P;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                z77Var2 = (z77) P.remove(Long.valueOf(j));
            } else {
                z77Var2 = null;
            }
            if (z77Var == null) {
                z77Var3 = z77Var2;
            } else {
                z77Var3 = z77Var;
            }
            if (z77Var3 != null && z77Var3.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(z77Var3)));
                }
                TLRPC.Message message = z77Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                vi7 a0 = vi7.a0(z77Var3.K1);
                a0.a.c(new hz(a0, z77Var3.e1(), z77.B0(z77Var3.k), z77Var3.k, str, (byte) 6));
                gl.d3(new s7c(z77Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        fg7 s1 = fg7.s1(i);
        if (s1.H3 <= 0) {
            return 0;
        }
        if (s1.I3 != 0 && connectionsManager.getCurrentTime() <= s1.I3) {
            return s1.J3;
        }
        return s1.H3;
    }

    public static boolean k(z77 z77Var) {
        if (z77Var != null && z77Var.k != null && F(z77Var) && !m(z77Var)) {
            TLRPC.Message message = z77Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!T.containsKey(Integer.valueOf(v(z77Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(z77Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(z77 z77Var) {
        if (z77Var != null && z77Var.k != null) {
            fg7 s1 = fg7.s1(z77Var.K1);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(z77Var.x0()));
            if (ae2.n0(M0) && M0.level >= s1.l4.i2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean m(z77 z77Var) {
        if (z77Var != null && bh3.B(z77.B0(z77Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(z77 z77Var) {
        TLRPC.Message message;
        if (z77Var != null && (message = z77Var.k) != null && ((z77.Q4(message) || z77Var.g4()) && z77Var.p4())) {
            TLRPC.Message message2 = z77Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(z77Var) && ((dgc.h(z77Var.K1).p() || e(z77Var)) && !o(z77Var))) {
                return true;
            }
        }
        if (k(z77Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(z77 z77Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap == null || (!hashMap.containsValue(z77Var) && !Q.containsKey(Integer.valueOf(v(z77Var))))) {
            HashMap hashMap2 = P;
            if (hashMap2 != null && z77Var != null && (message = z77Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(z77 z77Var) {
        if (R != null) {
            if (!z77Var.g4() || R.contains(Integer.valueOf(v(z77Var)))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void q(Integer num) {
        uc1 uc1Var;
        HashMap hashMap = V;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (uc1Var = W) != null) {
            uc1Var.e();
            W = null;
        }
    }

    public static void r(z77 z77Var) {
        q(Integer.valueOf(v(z77Var)));
        T.remove(Integer.valueOf(v(z77Var)));
        U.remove(Integer.valueOf(v(z77Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(z77Var)));
        }
        if (r11.a) {
            zd4.b("local transcription of msg_id=" + z77Var.e1() + " failed");
        }
        or7.f(z77Var.K1).k(or7.A1, z77Var);
    }

    public static void s(z77 z77Var) {
        r(z77Var);
        if (r11.a) {
            zd4.b("local transcription of msg_id=" + z77Var.e1() + ": no model and no auto-download, opening speech settings");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new vta());
        }
    }

    public static void u(z77 z77Var) {
        if (z77Var != null && !p(z77Var)) {
            ArrayList arrayList = R;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                R = arrayList;
            }
            arrayList.add(Integer.valueOf(v(z77Var)));
        }
    }

    public static int v(z77 z77Var) {
        if (z77Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(z77Var.K1), Long.valueOf(z77.B0(z77Var.k)), Integer.valueOf(z77Var.e1()));
    }

    public static void z(z77 z77Var, boolean z) {
        TLRPC.Message message = z77Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            vi7 a0 = vi7.a0(z77Var.K1);
            long B0 = z77.B0(z77Var.k);
            a0.a.c(new bb7(a0, z77Var.e1(), B0, z77Var.k, (byte) 11));
            if (z) {
                gl.d3(new qt1(z77Var, (byte) 4));
            }
        }
    }

    public final int G() {
        return this.u.width();
    }

    public final void g(Canvas canvas, float f) {
        float f2;
        char c;
        float f3;
        boolean z;
        float[] fArr;
        float f4;
        int i;
        Paint c2;
        Rect rect = this.u;
        this.v.set(rect.left - gl.M(8.0f), rect.top - gl.M(8.0f), gl.M(8.0f) + rect.right, gl.M(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = gl.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f5 = this.E;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f6 = this.e * f;
        if (f6 > 0.0f) {
            yc2 yc2Var = ((hc2) this).X.a;
            if (yc2Var.Q5.O5()) {
                c2 = yc2Var.c2("paintChatActionBackground");
            } else {
                c2 = yc2Var.c2("paintChatTimeBackground");
            }
            int alpha = c2.getAlpha();
            c2.setAlpha((int) (alpha * f6));
            yc2Var.y();
            canvas.drawRect(rect, c2);
            if (c2 == yc2Var.c2("paintChatActionBackground") && yc2Var.i2()) {
                int alpha2 = etb.h2.getAlpha();
                etb.h2.setAlpha((int) (alpha2 * f6));
                canvas.drawRect(rect, etb.h2);
                etb.h2.setAlpha(alpha2);
            }
            c2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha3 = paint.getAlpha();
            this.f.setAlpha((int) (alpha3 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha3);
        }
        rf0 rf0Var = this.q;
        if (rf0Var != null) {
            rf0Var.setBounds(rect);
            this.q.draw(canvas);
        }
        canvas.restore();
        if (this.k) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        char c3 = 0;
        float e = this.l.e(false, f2);
        if (e > 0.0f) {
            long elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - this.t)) * 0.75f;
            float[] fArr2 = this.N;
            if (fArr2 == null) {
                fArr2 = new float[2];
                this.N = fArr2;
            }
            long j = elapsedRealtime % 5400;
            float f7 = ((float) (1520 * j)) / 5400.0f;
            fArr2[0] = f7 - 20.0f;
            fArr2[1] = f7;
            int i2 = 0;
            while (true) {
                fArr = this.N;
                if (i2 >= 4) {
                    break;
                }
                char c4 = c3;
                da4 da4Var = this.B;
                fArr[1] = (da4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.N;
                fArr3[c4] = (da4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c4];
                i2++;
                c3 = c4;
            }
            c = c3;
            f3 = 1.0f;
            Path path3 = this.h;
            if (path3 == null) {
                this.h = new Path();
            } else {
                path3.rewind();
            }
            float max = Math.max(40.0f * e, fArr[1] - fArr[c]);
            float f8 = fArr[c];
            float f9 = (1.0f - e) * max;
            if (this.k) {
                f4 = 0.0f;
            } else {
                f4 = 1.0f;
            }
            float f10 = (f9 * f4) + f8;
            float f11 = (max * e) + f10;
            float f12 = f10 % 360.0f;
            float f13 = f11 % 360.0f;
            if (f12 < 0.0f) {
                f12 += 360.0f;
            }
            float f14 = f12;
            if (f13 < 0.0f) {
                f13 += 360.0f;
            }
            float f15 = f13;
            Path path4 = this.h;
            int centerX = rect.centerX();
            int i3 = rect.top;
            d(path4, centerX, i3, rect.right - this.E, i3, f14, f15, 0.0f, this.G);
            b(this.h, rect.right, rect.top, this.F, 1, f14, f15, this.G, this.H);
            Path path5 = this.h;
            int i4 = rect.right;
            int i5 = rect.top;
            int i6 = this.E;
            int i7 = i5 + i6;
            int i8 = rect.bottom - i6;
            float f16 = this.H;
            d(path5, i4, i7, i4, i8, f14, f15, f16, 180.0f - f16);
            b(this.h, rect.right, rect.bottom, this.F, 2, f14, f15, 180.0f - this.H, 180.0f - this.G);
            Path path6 = this.h;
            int i9 = rect.right;
            int i10 = this.E;
            int i11 = i9 - i10;
            int i12 = rect.bottom;
            int i13 = rect.left + i10;
            float f17 = this.G;
            d(path6, i11, i12, i13, i12, f14, f15, 180.0f - f17, f17 + 180.0f);
            b(this.h, rect.left, rect.bottom, this.F, 3, f14, f15, this.G + 180.0f, this.H + 180.0f);
            Path path7 = this.h;
            int i14 = rect.left;
            int i15 = rect.bottom;
            int i16 = this.E;
            int i17 = i15 - i16;
            int i18 = rect.top + i16;
            float f18 = this.H;
            d(path7, i14, i17, i14, i18, f14, f15, f18 + 180.0f, 360.0f - f18);
            b(this.h, rect.left, rect.top, this.F, 4, f14, f15, 360.0f - this.H, 360.0f - this.G);
            d(this.h, rect.left + this.E, rect.top, rect.centerX(), rect.top, f14, f15, 360.0f - this.G, 360.0f);
            this.g.setStrokeWidth(gl.M(1.5f));
            int alpha4 = this.g.getAlpha();
            this.g.setAlpha((int) (alpha4 * f));
            canvas.drawPath(this.h, this.g);
            this.g.setAlpha(alpha4);
            this.r.invalidate();
        } else {
            c = 0;
            f3 = 1.0f;
        }
        canvas.save();
        canvas.translate(gl.M(-13.0f) + rect.centerX(), gl.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, gl.M(26.0f), gl.M(26.0f), 255, 31);
        if (this.y) {
            t69 t69Var = this.n;
            t69Var.setAlpha((int) (this.m * f));
            t69Var.draw(canvas);
        } else {
            t69 t69Var2 = this.p;
            t69Var2.setAlpha((int) (this.o * f));
            t69Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float d = this.j.d(z);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(gl.M(18.0f), gl.M(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, -gl.M(0.4f), gl.M(6.666f), gl.M(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, gl.M(2.0f), gl.M(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, gl.M(3.33f), gl.M(6.666f), gl.M(8.33f));
            canvas.drawRoundRect(rectF2, gl.M(1.33f), gl.M(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - gl.p) > 0.1f) {
                this.L = gl.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(gl.M(1.66f), gl.M(3.33f));
                this.M.lineTo(gl.M(1.66f), gl.M(2.0f));
                rectF2.set(gl.M(1.66f), gl.M(0.33f), gl.M(4.99f), gl.M(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, c);
                this.M.lineTo(gl.M(5.0f), gl.M(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(gl.M(f3));
            this.K.setColor(this.c);
            this.K.setAlpha(i19);
            canvas.drawPath(this.M, this.K);
            canvas.restore();
        }
        canvas.restore();
        canvas.restore();
    }

    public final int j() {
        return this.u.height();
    }

    public final void t() {
        boolean z;
        yc2 yc2Var = this.r;
        if (yc2Var != null) {
            this.w = false;
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(yc2Var.getMessageObject()) || F(yc2Var.getMessageObject())) && yc2Var.getMessageObject().p4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            rf0 rf0Var = this.q;
            if (rf0Var != null) {
                rf0Var.setState(StateSet.NOTHING);
                yc2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(yc2Var.getMessageObject()) && !F(yc2Var.getMessageObject()) && (yc2Var.getMessageObject() == null || yc2Var.getMessageObject().k == null || TextUtils.isEmpty(yc2Var.getMessageObject().k.voiceTranscription))) {
                        if (yc2Var.getDelegate() != null) {
                            if (fg7.s1(yc2Var.a6).H3 > 0) {
                                yc2Var.getDelegate().Y(3);
                                return;
                            } else {
                                yc2Var.getDelegate().Y(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(yc2Var.getMessageObject(), z3, yc2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(yc2Var.getMessageObject(), z3, yc2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        s3a s3aVar = this.s;
        if (!s3aVar.z && z && s3aVar.B.c <= 0.0f) {
            s3aVar.A = SystemClock.elapsedRealtime();
        }
        s3aVar.z = z;
        yc2 yc2Var = s3aVar.n;
        if (yc2Var != null) {
            yc2Var.invalidate();
        }
        lm lmVar = this.l;
        if (!z2) {
            lmVar.f(this.k, true);
        } else if (lmVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        yc2 yc2Var2 = this.r;
        if (yc2Var2 != null) {
            yc2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        yc2 yc2Var;
        if (this.i != z && (yc2Var = this.r) != null) {
            yc2Var.invalidate();
        }
        this.i = z;
        if (!z2) {
            this.j.f(z, true);
        }
    }

    public final void y(boolean z, boolean z2) {
        boolean z3 = this.z;
        if (!z3 && z && this.w) {
            this.w = false;
            ((hc2) this).X.a.T2 = true;
        }
        this.z = z;
        t69 t69Var = this.p;
        t69 t69Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    t69Var2.H(0);
                    t69Var.H(0);
                    t69Var.start();
                }
            } else if (z3) {
                this.y = true;
                t69Var.H(0);
                t69Var2.H(0);
                t69Var2.start();
            }
        } else {
            this.y = z;
            t69Var2.stop();
            t69Var.stop();
            t69Var2.H(0);
            t69Var.H(0);
        }
        yc2 yc2Var = this.r;
        if (yc2Var != null) {
            yc2Var.invalidate();
        }
    }
}
