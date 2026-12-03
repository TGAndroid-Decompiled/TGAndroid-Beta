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
public final class y70 implements ss6, pv4, t07 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public y70(android.content.Context r23, defpackage.mo8 r24, final defpackage.x70 r25, boolean r26, int r27, defpackage.stb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y70.<init>(android.content.Context, mo8, x70, boolean, int, stb):void");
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
        o17 o17Var = ((o27) this.e).p;
        String str = ueaVar.b;
        o17Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((e17) o17Var.b).a.sendSessionEvent(str, bundle);
        } else {
            pf6.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, fl8 fl8Var) {
        byte b;
        o27 o27Var = (o27) this.e;
        w17 w17Var = o27Var.j;
        w17Var.t();
        ul8 ul8Var = w17Var.t;
        if (ul8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (o27Var.v != b) {
            o27Var.v = b;
            ((e17) o27Var.p.b).a.setFlags(b | 3);
        }
        o27Var.q0(ul8Var);
    }

    @Override
    public final void i(int i, qfa qfaVar, boolean z, boolean z2, int i2) {
        o27 o27Var = (o27) this.e;
        w17 w17Var = o27Var.j;
        w17Var.t();
        o27Var.q0(w17Var.t);
    }

    public final boolean j() {
        return ((pkc) this.b).V;
    }

    @Override
    public final void k(Throwable th) {
        if (this != ((o27) ((y70) this.e).e).u) {
            return;
        }
        amd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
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
            rs6 rs6Var = (rs6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            pkc pkcVar2 = rs6Var.b;
            boolean z = pkcVar2.W;
            if (z) {
                pkcVar2.W = false;
            }
            pl.e3(new or6(mediaController, false, false, rs6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((x70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        o00 o00Var;
        o27 o27Var = (o27) this.e;
        w17 w17Var = o27Var.j;
        w17Var.t();
        ul8 ul8Var = w17Var.t;
        ul8Var.H().getClass();
        o17 o17Var = o27Var.p;
        if (ul8Var.m0(21)) {
            o00Var = ul8Var.F();
        } else {
            o00Var = o00.i;
        }
        ((e17) o17Var.b).a.setPlaybackToLocal(o00Var.b());
    }

    public final void o(dx6 dx6Var) {
        v();
        o27 o27Var = (o27) this.e;
        o17 o17Var = o27Var.p;
        if (dx6Var == null) {
            ((e17) o17Var.b).a.setRatingType(0);
        } else {
            ((e17) o17Var.b).a.setRatingType(l66.e(dx6Var.d.i));
        }
        w17 w17Var = o27Var.j;
        w17Var.t();
        o27Var.q0(w17Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        o27 o27Var = (o27) ((y70) this.e).e;
        if (this != o27Var.u) {
            return;
        }
        o27Var.p.S(l66.b((lx6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        w17 w17Var = o27Var.j;
        hic.X(w17Var.o, new q17(w17Var, (byte) 0));
    }

    public final void p(int i, ul8 ul8Var) {
        lx6 lx6Var;
        byte b;
        o27 o27Var = (o27) this.e;
        t(ul8Var.T0());
        if (ul8Var.m0(18)) {
            lx6Var = ul8Var.g0();
        } else {
            lx6Var = lx6.M;
        }
        q(lx6Var);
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
        if (o27Var.v != b) {
            o27Var.v = b;
            ((e17) o27Var.p.b).a.setFlags(b | 3);
        }
        o(ul8Var.S0());
    }

    public final void q(lx6 lx6Var) {
        o27 o27Var = (o27) this.e;
        o17 o17Var = o27Var.p;
        CharSequence queueTitle = ((ws6) ((do4) o17Var.c).b).a.getQueueTitle();
        CharSequence charSequence = lx6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!o27Var.l0()) {
                charSequence = null;
            }
            ((e17) o17Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        o17 o17Var = ((o27) this.e).p;
        int i2 = l66.a;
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
        e17 e17Var = (e17) o17Var.b;
        if (e17Var.j != b) {
            e17Var.j = b;
            synchronized (e17Var.d) {
                int beginBroadcast = e17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = e17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((fo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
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
        o17 o17Var = ((o27) this.e).p;
        int i = l66.a;
        e17 e17Var = (e17) o17Var.b;
        if (e17Var.k != z) {
            e17Var.k = z ? 1 : 0;
            synchronized (e17Var.d) {
                int beginBroadcast = e17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = e17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((fo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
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
            pl.e3(new he(this, i, (byte) 7));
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
        lx6 lx6Var;
        Uri uri3;
        o27 o27Var = (o27) this.e;
        w17 w17Var = o27Var.j;
        w17Var.t();
        ul8 ul8Var = w17Var.t;
        dx6 S0 = ul8Var.S0();
        lx6 U0 = ul8Var.U0();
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
        if (Objects.equals((lx6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        wb6 F = w17Var.m.F(U0);
        if (F != null) {
            o27Var.u = null;
            if (F.isDone()) {
                try {
                    bitmap = (Bitmap) due.a(F);
                } catch (CancellationException | ExecutionException e) {
                    amd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                lx6Var = U0;
                y70 y70Var = new y70(this, lx6Var, str2, uri2, j);
                str2 = str2;
                o27Var.u = y70Var;
                Handler handler = w17Var.l;
                Objects.requireNonNull(handler);
                F.b(new qv4(F, y70Var, (byte) 0), new f50(handler, (byte) 1));
                o27Var.p.S(l66.b(lx6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        lx6Var = U0;
        o27Var.p.S(l66.b(lx6Var, str2, uri2, j, bitmap));
    }

    public final void w(wxb wxbVar) {
        o27 o27Var = (o27) this.e;
        w17 w17Var = o27Var.j;
        if (o27Var.l0() && !wxbVar.p()) {
            int i = l66.a;
            ArrayList arrayList = new ArrayList();
            vxb vxbVar = new vxb();
            for (int i2 = 0; i2 < wxbVar.o(); i2++) {
                arrayList.add(wxbVar.m(i2, vxbVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            m27 m27Var = new m27(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((dx6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    m27Var.run();
                } else {
                    wb6 O = w17Var.m.O(bArr);
                    arrayList2.add(O);
                    Handler handler = w17Var.l;
                    Objects.requireNonNull(handler);
                    O.b(m27Var, new f50(handler, (byte) 1));
                }
            }
            return;
        }
        o27Var.p.W(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, s66 s66Var) {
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

    public y70(o27 o27Var) {
        this.e = o27Var;
        this.b = lx6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public y70(y70 y70Var, lx6 lx6Var, String str, Uri uri, long j) {
        this.e = y70Var;
        this.b = lx6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public y70(MediaController mediaController, pkc pkcVar, File file, rs6 rs6Var) {
        this.e = mediaController;
        this.b = pkcVar;
        this.c = file;
        this.d = rs6Var;
        this.a = 0L;
    }
}
