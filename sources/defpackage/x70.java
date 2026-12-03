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
public final class x70 implements qs6, nv4, s07 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public x70(android.content.Context r23, defpackage.lo8 r24, final defpackage.w70 r25, boolean r26, int r27, defpackage.rtb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x70.<init>(android.content.Context, lo8, w70, boolean, int, rtb):void");
    }

    @Override
    public final void a(int i, tea teaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = teaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        m17 m17Var = ((m27) this.e).p;
        String str = teaVar.b;
        m17Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((c17) m17Var.b).a.sendSessionEvent(str, bundle);
        } else {
            nf6.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, el8 el8Var) {
        byte b;
        m27 m27Var = (m27) this.e;
        u17 u17Var = m27Var.j;
        u17Var.t();
        tl8 tl8Var = u17Var.t;
        if (tl8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (m27Var.v != b) {
            m27Var.v = b;
            ((c17) m27Var.p.b).a.setFlags(b | 3);
        }
        m27Var.q0(tl8Var);
    }

    @Override
    public final void i(int i, pfa pfaVar, boolean z, boolean z2, int i2) {
        m27 m27Var = (m27) this.e;
        u17 u17Var = m27Var.j;
        u17Var.t();
        m27Var.q0(u17Var.t);
    }

    public final boolean j() {
        return ((okc) this.b).V;
    }

    @Override
    public final void k(Throwable th) {
        if (this != ((m27) ((x70) this.e).e).u) {
            return;
        }
        amd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        okc okcVar = (okc) this.b;
        if (!okcVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!okcVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            ps6 ps6Var = (ps6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            okc okcVar2 = ps6Var.b;
            boolean z = okcVar2.W;
            if (z) {
                okcVar2.W = false;
            }
            ol.d3(new mr6(mediaController, false, false, ps6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((w70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        n00 n00Var;
        m27 m27Var = (m27) this.e;
        u17 u17Var = m27Var.j;
        u17Var.t();
        tl8 tl8Var = u17Var.t;
        tl8Var.H().getClass();
        m17 m17Var = m27Var.p;
        if (tl8Var.m0(21)) {
            n00Var = tl8Var.F();
        } else {
            n00Var = n00.i;
        }
        ((c17) m17Var.b).a.setPlaybackToLocal(n00Var.b());
    }

    public final void o(bx6 bx6Var) {
        v();
        m27 m27Var = (m27) this.e;
        m17 m17Var = m27Var.p;
        if (bx6Var == null) {
            ((c17) m17Var.b).a.setRatingType(0);
        } else {
            ((c17) m17Var.b).a.setRatingType(j66.e(bx6Var.d.i));
        }
        u17 u17Var = m27Var.j;
        u17Var.t();
        m27Var.q0(u17Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        m27 m27Var = (m27) ((x70) this.e).e;
        if (this != m27Var.u) {
            return;
        }
        m27Var.p.S(j66.b((jx6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        u17 u17Var = m27Var.j;
        gic.X(u17Var.o, new o17(u17Var, (byte) 0));
    }

    public final void p(int i, tl8 tl8Var) {
        jx6 jx6Var;
        byte b;
        m27 m27Var = (m27) this.e;
        t(tl8Var.T0());
        if (tl8Var.m0(18)) {
            jx6Var = tl8Var.g0();
        } else {
            jx6Var = jx6.M;
        }
        q(jx6Var);
        tl8Var.U0();
        v();
        s(tl8Var.F0());
        r(tl8Var.x0());
        tl8Var.H();
        n();
        if (tl8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (m27Var.v != b) {
            m27Var.v = b;
            ((c17) m27Var.p.b).a.setFlags(b | 3);
        }
        o(tl8Var.S0());
    }

    public final void q(jx6 jx6Var) {
        m27 m27Var = (m27) this.e;
        m17 m17Var = m27Var.p;
        CharSequence queueTitle = ((us6) ((bo4) m17Var.c).b).a.getQueueTitle();
        CharSequence charSequence = jx6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!m27Var.l0()) {
                charSequence = null;
            }
            ((c17) m17Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        m17 m17Var = ((m27) this.e).p;
        int i2 = j66.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    amd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        c17 c17Var = (c17) m17Var.b;
        if (c17Var.j != b) {
            c17Var.j = b;
            synchronized (c17Var.d) {
                int beginBroadcast = c17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = c17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((do5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            amd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        m17 m17Var = ((m27) this.e).p;
        int i = j66.a;
        c17 c17Var = (c17) m17Var.b;
        if (c17Var.k != z) {
            c17Var.k = z ? 1 : 0;
            synchronized (c17Var.d) {
                int beginBroadcast = c17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = c17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((do5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            amd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(wxb wxbVar) {
        w(wxbVar);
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
        jx6 jx6Var;
        Uri uri3;
        m27 m27Var = (m27) this.e;
        u17 u17Var = m27Var.j;
        u17Var.t();
        tl8 tl8Var = u17Var.t;
        bx6 S0 = tl8Var.S0();
        jx6 U0 = tl8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!tl8Var.m0(16) || !tl8Var.P0()) && tl8Var.m0(16)) {
            j2 = tl8Var.getDuration();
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
        if (Objects.equals((jx6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        ub6 F = u17Var.m.F(U0);
        if (F != null) {
            m27Var.u = null;
            if (F.isDone()) {
                try {
                    bitmap = (Bitmap) due.a(F);
                } catch (CancellationException | ExecutionException e) {
                    amd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                jx6Var = U0;
                x70 x70Var = new x70(this, jx6Var, str2, uri2, j);
                str2 = str2;
                m27Var.u = x70Var;
                Handler handler = u17Var.l;
                Objects.requireNonNull(handler);
                F.b(new ov4(F, x70Var, (byte) 0), new e50(handler, (byte) 1));
                m27Var.p.S(j66.b(jx6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        jx6Var = U0;
        m27Var.p.S(j66.b(jx6Var, str2, uri2, j, bitmap));
    }

    public final void w(wxb wxbVar) {
        m27 m27Var = (m27) this.e;
        u17 u17Var = m27Var.j;
        if (m27Var.l0() && !wxbVar.p()) {
            int i = j66.a;
            ArrayList arrayList = new ArrayList();
            vxb vxbVar = new vxb();
            for (int i2 = 0; i2 < wxbVar.o(); i2++) {
                arrayList.add(wxbVar.m(i2, vxbVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            k27 k27Var = new k27(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((bx6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    k27Var.run();
                } else {
                    ub6 O = u17Var.m.O(bArr);
                    arrayList2.add(O);
                    Handler handler = u17Var.l;
                    Objects.requireNonNull(handler);
                    O.b(k27Var, new e50(handler, (byte) 1));
                }
            }
            return;
        }
        m27Var.p.W(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, q66 q66Var) {
    }

    @Override
    public final void g(int i, sfa sfaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, pl8 pl8Var, el8 el8Var, boolean z, boolean z2) {
    }

    public x70(m27 m27Var) {
        this.e = m27Var;
        this.b = jx6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public x70(x70 x70Var, jx6 jx6Var, String str, Uri uri, long j) {
        this.e = x70Var;
        this.b = jx6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public x70(MediaController mediaController, okc okcVar, File file, ps6 ps6Var) {
        this.e = mediaController;
        this.b = okcVar;
        this.c = file;
        this.d = ps6Var;
        this.a = 0L;
    }
}
