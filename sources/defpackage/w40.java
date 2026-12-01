package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.List;
public final class w40 implements d10 {
    public static final lkb k = g5f.a(new v40((byte) 0));
    public final Context a;
    public final ck7 b;
    public final lb3 c;
    public final xl6 d;
    public ib6 e;
    public ulb f;
    public d00 g;
    public g00 h;
    public Looper i;
    public Context j;

    public w40(a4d a4dVar) {
        xl6 xl6Var;
        Context context = (Context) a4dVar.b;
        this.a = context;
        lb3 lb3Var = (lb3) a4dVar.c;
        lb3Var.getClass();
        this.c = lb3Var;
        this.b = (ck7) a4dVar.d;
        this.g = (d00) a4dVar.e;
        if (context == null) {
            xl6Var = null;
        } else {
            xl6Var = new xl6(this, (byte) 7);
        }
        this.d = xl6Var;
        this.f = ulb.a;
    }

    public final u40 a(c10 c10Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = c10Var.h;
            int i2 = c10Var.i;
            if (i2 != -1 && (context2 = this.a) != null && Build.VERSION.SDK_INT >= 34) {
                Context context3 = this.j;
                if (context3 == null || context3.getDeviceId() != i2) {
                    this.j = context2.createDeviceContext(i2);
                }
                context = this.j;
                i = 0;
            } else {
                context = null;
            }
            AudioFormat build = new AudioFormat.Builder().setSampleRate(c10Var.b).setChannelMask(c10Var.c).setEncoding(c10Var.a).build();
            a00 a00Var = c10Var.g;
            if (c10Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = a00Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(c10Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(c10Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new u40(build2, c10Var, this.d, this.f);
            }
            try {
                build2.release();
            } catch (Exception unused) {
            }
            throw new Exception();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new Exception(e);
        }
    }

    public final z00 b(y00 y00Var) {
        e(y00Var);
        jq4 jq4Var = (jq4) y00Var.a;
        a00 a00Var = (a00) y00Var.b;
        v00 a = this.c.a(a00Var, jq4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = jq4Var.t;
        int i = jq4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(a00Var, jq4Var) != null : i == 2) {
            b = 2;
        }
        obj.d = b;
        boolean z = a.a;
        obj.a = z;
        boolean z2 = a.b;
        obj.b = z2;
        boolean z3 = a.c;
        obj.c = z3;
        if (!z && (z2 || z3)) {
            nmb.g("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.c10 c(defpackage.y00 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w40.c(y00):c10");
    }

    public final void d() {
        ita itaVar;
        ib6 ib6Var = this.e;
        if (ib6Var != null) {
            ib6Var.d();
        }
        g00 g00Var = this.h;
        if (g00Var != null) {
            Context context = (Context) g00Var.b;
            if (g00Var.a) {
                g00Var.r = null;
                t00.e(context).unregisterAudioDeviceCallback((e00) g00Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (itaVar = (ita) g00Var.n) != null) {
                    itaVar.e();
                    g00Var.n = null;
                }
                context.unregisterReceiver((zj) g00Var.f);
                f00 f00Var = (f00) g00Var.h;
                if (f00Var != null) {
                    f00Var.a.unregisterContentObserver(f00Var);
                }
                g00Var.a = false;
            }
        }
    }

    public final void e(y00 y00Var) {
        d00 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) y00Var.c;
        a00 a00Var = (a00) y00Var.b;
        f();
        g00 g00Var = this.h;
        if (g00Var == null) {
            Context context = this.a;
            if (context != null) {
                g00 g00Var2 = new g00(context, new m0(this, (byte) 24), a00Var, audioDeviceInfo);
                this.h = g00Var2;
                Handler handler = (Handler) g00Var2.d;
                Context context2 = (Context) g00Var2.b;
                if (g00Var2.a) {
                    b = (d00) g00Var2.r;
                    b.getClass();
                } else {
                    g00Var2.a = true;
                    f00 f00Var = (f00) g00Var2.h;
                    if (f00Var != null) {
                        f00Var.a.registerContentObserver(f00Var.b, false, f00Var);
                    }
                    t00.e(context2).registerAudioDeviceCallback((e00) g00Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((ita) g00Var2.n) == null) {
                        g00Var2.n = new ita(context2, new rz(g00Var2, (byte) 3), Boolean.valueOf(ghc.Q(context2)));
                    }
                    b = d00.b(context2, context2.registerReceiver((zj) g00Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (a00) g00Var2.w, (AudioDeviceInfo) g00Var2.s, g00Var2.m());
                    g00Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) g00Var.s)) {
                g00Var.s = audioDeviceInfo;
                Context context3 = (Context) g00Var.b;
                List m = g00Var.m();
                zd9 zd9Var = d00.e;
                g00Var.n(d00.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (a00) g00Var.w, audioDeviceInfo, m));
            }
            g00 g00Var3 = this.h;
            if (!Objects.equals(a00Var, (a00) g00Var3.w)) {
                g00Var3.w = a00Var;
                Context context4 = (Context) g00Var3.b;
                List m2 = g00Var3.m();
                zd9 zd9Var2 = d00.e;
                g00Var3.n(d00.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), a00Var, (AudioDeviceInfo) g00Var3.s, m2));
            }
        }
        this.g.getClass();
    }

    public final void f() {
        boolean z;
        String name;
        if (this.a == null) {
            return;
        }
        Looper myLooper = Looper.myLooper();
        Looper looper = this.i;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        String str = "null";
        if (looper == null) {
            name = "null";
        } else {
            name = looper.getThread().getName();
        }
        if (myLooper != null) {
            str = myLooper.getThread().getName();
        }
        if (z) {
            this.i = myLooper;
        } else {
            nmb.g(y4f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
