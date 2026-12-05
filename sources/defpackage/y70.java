package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
public final class y70 implements ct6, xv4, e17 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public y70(android.content.Context r23, defpackage.up8 r24, final defpackage.x70 r25, boolean r26, int r27, defpackage.hvb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y70.<init>(android.content.Context, up8, x70, boolean, int, hvb):void");
    }

    @Override
    public final void a(int i, bga bgaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = bgaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        y17 y17Var = ((y27) this.e).p;
        String str = bgaVar.b;
        y17Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((o17) y17Var.b).a.sendSessionEvent(str, bundle);
        } else {
            zf6.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, mm8 mm8Var) {
        byte b;
        y27 y27Var = (y27) this.e;
        g27 g27Var = y27Var.j;
        g27Var.t();
        bn8 bn8Var = g27Var.t;
        if (bn8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (y27Var.v != b) {
            y27Var.v = b;
            ((o17) y27Var.p.b).a.setFlags(b | 3);
        }
        y27Var.q0(bn8Var);
    }

    @Override
    public final void i(int i, xga xgaVar, boolean z, boolean z2, int i2) {
        y27 y27Var = (y27) this.e;
        g27 g27Var = y27Var.j;
        g27Var.t();
        y27Var.q0(g27Var.t);
    }

    @Override
    public final void j(Throwable th) {
        if (this != ((y27) ((y70) this.e).e).u) {
            return;
        }
        qnd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final boolean k() {
        return ((emc) this.b).V;
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        emc emcVar = (emc) this.b;
        if (!emcVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!emcVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            bt6 bt6Var = (bt6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            emc emcVar2 = bt6Var.b;
            boolean z = emcVar2.W;
            if (z) {
                emcVar2.W = false;
            }
            pl.e3(new yr6(mediaController, false, false, bt6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((x70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        o00 o00Var;
        y27 y27Var = (y27) this.e;
        g27 g27Var = y27Var.j;
        g27Var.t();
        bn8 bn8Var = g27Var.t;
        bn8Var.H().getClass();
        y17 y17Var = y27Var.p;
        if (bn8Var.m0(21)) {
            o00Var = bn8Var.F();
        } else {
            o00Var = o00.i;
        }
        ((o17) y17Var.b).a.setPlaybackToLocal(o00Var.b());
    }

    public final void o(nx6 nx6Var) {
        v();
        y27 y27Var = (y27) this.e;
        y17 y17Var = y27Var.p;
        if (nx6Var == null) {
            ((o17) y17Var.b).a.setRatingType(0);
        } else {
            ((o17) y17Var.b).a.setRatingType(u66.e(nx6Var.d.i));
        }
        g27 g27Var = y27Var.j;
        g27Var.t();
        y27Var.q0(g27Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        y27 y27Var = (y27) ((y70) this.e).e;
        if (this != y27Var.u) {
            return;
        }
        y27Var.p.T(u66.b((vx6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        g27 g27Var = y27Var.j;
        wjc.X(g27Var.o, new a27(g27Var, (byte) 0));
    }

    public final void p(int i, bn8 bn8Var) {
        vx6 vx6Var;
        byte b;
        y27 y27Var = (y27) this.e;
        t(bn8Var.T0());
        if (bn8Var.m0(18)) {
            vx6Var = bn8Var.g0();
        } else {
            vx6Var = vx6.M;
        }
        q(vx6Var);
        bn8Var.U0();
        v();
        s(bn8Var.F0());
        r(bn8Var.x0());
        bn8Var.H();
        n();
        if (bn8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (y27Var.v != b) {
            y27Var.v = b;
            ((o17) y27Var.p.b).a.setFlags(b | 3);
        }
        o(bn8Var.S0());
    }

    public final void q(vx6 vx6Var) {
        y27 y27Var = (y27) this.e;
        y17 y17Var = y27Var.p;
        CharSequence queueTitle = ((gt6) ((yi4) y17Var.c).b).a.getQueueTitle();
        CharSequence charSequence = vx6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!y27Var.l0()) {
                charSequence = null;
            }
            ((o17) y17Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        y17 y17Var = ((y27) this.e).p;
        int i2 = u66.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    qnd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        o17 o17Var = (o17) y17Var.b;
        if (o17Var.j != b) {
            o17Var.j = b;
            synchronized (o17Var.d) {
                int beginBroadcast = o17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = o17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((mo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            qnd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void s(boolean z) {
        y17 y17Var = ((y27) this.e).p;
        int i = u66.a;
        o17 o17Var = (o17) y17Var.b;
        if (o17Var.k != z) {
            o17Var.k = z ? 1 : 0;
            synchronized (o17Var.d) {
                int beginBroadcast = o17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = o17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((mo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            qnd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(nzb nzbVar) {
        w(nzbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            pl.e3(new he(this, i, (byte) 7));
            return;
        }
        b8 b8Var = (b8) this.c;
        if (i == 0) {
            b8Var.setVisibility(8);
        } else {
            b8Var.setVisibility(0);
        }
    }

    public final void v() {
        String str;
        Uri uri;
        long j;
        Uri uri2;
        vx6 vx6Var;
        Uri uri3;
        y27 y27Var = (y27) this.e;
        g27 g27Var = y27Var.j;
        g27Var.t();
        bn8 bn8Var = g27Var.t;
        nx6 S0 = bn8Var.S0();
        vx6 U0 = bn8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!bn8Var.m0(16) || !bn8Var.P0()) && bn8Var.m0(16)) {
            j2 = bn8Var.getDuration();
        }
        if (S0 != null) {
            str = S0.a;
        } else {
            str = "";
        }
        String str2 = str;
        Bitmap bitmap = null;
        if (S0 != null && (uri3 = S0.f.a) != null) {
            uri = uri3;
        } else {
            uri = null;
        }
        if (Objects.equals((vx6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        gc6 G = g27Var.m.G(U0);
        if (G != null) {
            y27Var.u = null;
            if (G.isDone()) {
                try {
                    bitmap = (Bitmap) tve.a(G);
                } catch (CancellationException | ExecutionException e) {
                    qnd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                vx6Var = U0;
                y70 y70Var = new y70(this, vx6Var, str2, uri2, j);
                str2 = str2;
                y27Var.u = y70Var;
                Handler handler = g27Var.l;
                Objects.requireNonNull(handler);
                G.b(new yv4(G, y70Var, (byte) 0), new f50(handler, (byte) 1));
                y27Var.p.T(u66.b(vx6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        vx6Var = U0;
        y27Var.p.T(u66.b(vx6Var, str2, uri2, j, bitmap));
    }

    public final void w(nzb nzbVar) {
        y27 y27Var = (y27) this.e;
        g27 g27Var = y27Var.j;
        if (y27Var.l0() && !nzbVar.p()) {
            int i = u66.a;
            ArrayList arrayList = new ArrayList();
            mzb mzbVar = new mzb();
            for (int i2 = 0; i2 < nzbVar.o(); i2++) {
                arrayList.add(nzbVar.m(i2, mzbVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            w27 w27Var = new w27(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((nx6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    w27Var.run();
                } else {
                    gc6 O = g27Var.m.O(bArr);
                    arrayList2.add(O);
                    Handler handler = g27Var.l;
                    Objects.requireNonNull(handler);
                    O.b(w27Var, new f50(handler, (byte) 1));
                }
            }
            return;
        }
        y27Var.p.W(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, b76 b76Var) {
    }

    @Override
    public final void g(int i, aha ahaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, xm8 xm8Var, mm8 mm8Var, boolean z, boolean z2) {
    }

    public y70(y27 y27Var) {
        this.e = y27Var;
        this.b = vx6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public y70(y70 y70Var, vx6 vx6Var, String str, Uri uri, long j) {
        this.e = y70Var;
        this.b = vx6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public y70(MediaController mediaController, emc emcVar, File file, bt6 bt6Var) {
        this.e = mediaController;
        this.b = emcVar;
        this.c = file;
        this.d = bt6Var;
        this.a = 0L;
    }
}
