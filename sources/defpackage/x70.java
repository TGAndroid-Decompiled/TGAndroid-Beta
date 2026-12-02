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
public final class x70 implements rs6, ov4, t07 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public x70(android.content.Context r23, defpackage.mo8 r24, final defpackage.w70 r25, boolean r26, int r27, defpackage.stb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x70.<init>(android.content.Context, mo8, w70, boolean, int, stb):void");
    }

    @Override
    public final void a(int i, uea ueaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = ueaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        n17 n17Var = ((n27) this.e).p;
        String str = ueaVar.b;
        n17Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((d17) n17Var.b).a.sendSessionEvent(str, bundle);
        } else {
            of6.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, fl8 fl8Var) {
        byte b;
        n27 n27Var = (n27) this.e;
        v17 v17Var = n27Var.j;
        v17Var.t();
        ul8 ul8Var = v17Var.t;
        if (ul8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (n27Var.v != b) {
            n27Var.v = b;
            ((d17) n27Var.p.b).a.setFlags(b | 3);
        }
        n27Var.q0(ul8Var);
    }

    @Override
    public final void i(int i, qfa qfaVar, boolean z, boolean z2, int i2) {
        n27 n27Var = (n27) this.e;
        v17 v17Var = n27Var.j;
        v17Var.t();
        n27Var.q0(v17Var.t);
    }

    public final boolean j() {
        return ((pkc) this.b).V;
    }

    @Override
    public final void k(Throwable th) {
        if (this != ((n27) ((x70) this.e).e).u) {
            return;
        }
        bmd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        pkc pkcVar = (pkc) this.b;
        if (!pkcVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!pkcVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            qs6 qs6Var = (qs6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            pkc pkcVar2 = qs6Var.b;
            boolean z = pkcVar2.W;
            if (z) {
                pkcVar2.W = false;
            }
            ol.d3(new nr6(mediaController, false, false, qs6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((w70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        n00 n00Var;
        n27 n27Var = (n27) this.e;
        v17 v17Var = n27Var.j;
        v17Var.t();
        ul8 ul8Var = v17Var.t;
        ul8Var.H().getClass();
        n17 n17Var = n27Var.p;
        if (ul8Var.m0(21)) {
            n00Var = ul8Var.F();
        } else {
            n00Var = n00.i;
        }
        ((d17) n17Var.b).a.setPlaybackToLocal(n00Var.b());
    }

    public final void o(cx6 cx6Var) {
        v();
        n27 n27Var = (n27) this.e;
        n17 n17Var = n27Var.p;
        if (cx6Var == null) {
            ((d17) n17Var.b).a.setRatingType(0);
        } else {
            ((d17) n17Var.b).a.setRatingType(k66.e(cx6Var.d.i));
        }
        v17 v17Var = n27Var.j;
        v17Var.t();
        n27Var.q0(v17Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        n27 n27Var = (n27) ((x70) this.e).e;
        if (this != n27Var.u) {
            return;
        }
        n27Var.p.S(k66.b((kx6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        v17 v17Var = n27Var.j;
        hic.X(v17Var.o, new p17(v17Var, (byte) 0));
    }

    public final void p(int i, ul8 ul8Var) {
        kx6 kx6Var;
        byte b;
        n27 n27Var = (n27) this.e;
        t(ul8Var.T0());
        if (ul8Var.m0(18)) {
            kx6Var = ul8Var.g0();
        } else {
            kx6Var = kx6.M;
        }
        q(kx6Var);
        ul8Var.U0();
        v();
        s(ul8Var.F0());
        r(ul8Var.x0());
        ul8Var.H();
        n();
        if (ul8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (n27Var.v != b) {
            n27Var.v = b;
            ((d17) n27Var.p.b).a.setFlags(b | 3);
        }
        o(ul8Var.S0());
    }

    public final void q(kx6 kx6Var) {
        n27 n27Var = (n27) this.e;
        n17 n17Var = n27Var.p;
        CharSequence queueTitle = ((vs6) ((co4) n17Var.c).b).a.getQueueTitle();
        CharSequence charSequence = kx6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!n27Var.l0()) {
                charSequence = null;
            }
            ((d17) n17Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        n17 n17Var = ((n27) this.e).p;
        int i2 = k66.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    bmd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        d17 d17Var = (d17) n17Var.b;
        if (d17Var.j != b) {
            d17Var.j = b;
            synchronized (d17Var.d) {
                int beginBroadcast = d17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = d17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((eo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            bmd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        n17 n17Var = ((n27) this.e).p;
        int i = k66.a;
        d17 d17Var = (d17) n17Var.b;
        if (d17Var.k != z) {
            d17Var.k = z ? 1 : 0;
            synchronized (d17Var.d) {
                int beginBroadcast = d17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = d17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((eo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            bmd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(xxb xxbVar) {
        w(xxbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            ol.d3(new ge(this, i, (byte) 7));
            return;
        }
        a8 a8Var = (a8) this.c;
        if (i == 0) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
    }

    public final void v() {
        String str;
        Uri uri;
        long j;
        Uri uri2;
        kx6 kx6Var;
        Uri uri3;
        n27 n27Var = (n27) this.e;
        v17 v17Var = n27Var.j;
        v17Var.t();
        ul8 ul8Var = v17Var.t;
        cx6 S0 = ul8Var.S0();
        kx6 U0 = ul8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!ul8Var.m0(16) || !ul8Var.P0()) && ul8Var.m0(16)) {
            j2 = ul8Var.getDuration();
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
        if (Objects.equals((kx6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        vb6 F = v17Var.m.F(U0);
        if (F != null) {
            n27Var.u = null;
            if (F.isDone()) {
                try {
                    bitmap = (Bitmap) eue.a(F);
                } catch (CancellationException | ExecutionException e) {
                    bmd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                kx6Var = U0;
                x70 x70Var = new x70(this, kx6Var, str2, uri2, j);
                str2 = str2;
                n27Var.u = x70Var;
                Handler handler = v17Var.l;
                Objects.requireNonNull(handler);
                F.b(new pv4(F, x70Var, (byte) 0), new e50(handler, (byte) 1));
                n27Var.p.S(k66.b(kx6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        kx6Var = U0;
        n27Var.p.S(k66.b(kx6Var, str2, uri2, j, bitmap));
    }

    public final void w(xxb xxbVar) {
        n27 n27Var = (n27) this.e;
        v17 v17Var = n27Var.j;
        if (n27Var.l0() && !xxbVar.p()) {
            int i = k66.a;
            ArrayList arrayList = new ArrayList();
            wxb wxbVar = new wxb();
            for (int i2 = 0; i2 < xxbVar.o(); i2++) {
                arrayList.add(xxbVar.m(i2, wxbVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            l27 l27Var = new l27(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((cx6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    l27Var.run();
                } else {
                    vb6 O = v17Var.m.O(bArr);
                    arrayList2.add(O);
                    Handler handler = v17Var.l;
                    Objects.requireNonNull(handler);
                    O.b(l27Var, new e50(handler, (byte) 1));
                }
            }
            return;
        }
        n27Var.p.W(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, r66 r66Var) {
    }

    @Override
    public final void g(int i, tfa tfaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, ql8 ql8Var, fl8 fl8Var, boolean z, boolean z2) {
    }

    public x70(n27 n27Var) {
        this.e = n27Var;
        this.b = kx6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public x70(x70 x70Var, kx6 kx6Var, String str, Uri uri, long j) {
        this.e = x70Var;
        this.b = kx6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public x70(MediaController mediaController, pkc pkcVar, File file, qs6 qs6Var) {
        this.e = mediaController;
        this.b = pkcVar;
        this.c = file;
        this.d = qs6Var;
        this.a = 0L;
    }
}
