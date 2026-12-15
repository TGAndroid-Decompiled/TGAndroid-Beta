package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
public final class x47 extends k37 {
    public static final int B;
    public wo8 A;
    public final y37 g;
    public final pt h;
    public final pt i;
    public final g47 j;
    public final bw9 k;
    public final j80 l;
    public final d1 m;
    public final boolean n;
    public final vk o;
    public final x37 p;
    public final uk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public j80 u;
    public byte v;
    public final Bundle w;
    public bv5 x;
    public bv5 y;
    public qia z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public x47(defpackage.g47 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.li9 r18, defpackage.li9 r19, defpackage.qia r20, defpackage.wo8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x47.<init>(g47, android.net.Uri, android.os.Handler, android.os.Bundle, li9, li9, qia, wo8, android.os.Bundle):void");
    }

    public static nz6 e0(String str, Uri uri, String str2, Bundle bundle) {
        az6 az6Var = new az6();
        if (str == null) {
            str = "";
        }
        az6Var.a = str;
        lp3 lp3Var = new lp3((byte) 17, false);
        lp3Var.b = uri;
        lp3Var.c = str2;
        lp3Var.d = bundle;
        az6Var.i = new jz6(lp3Var);
        return az6Var.a();
    }

    public static ComponentName i0(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
            ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
            return new ComponentName(serviceInfo.packageName, serviceInfo.name);
        }
        return null;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override
    public final void E(vy6 vy6Var) {
        if (vy6Var == null) {
            return;
        }
        g0(20, new p47(this, vy6Var, (byte) 1), ((n37) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new k47(this, (byte) 4), ((n37) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new j47(this, j, (byte) 1), ((n37) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new w47() {
            @Override
            public final void a(d37 d37Var) {
                g47 g47Var = x47.this.j;
                g47Var.t();
                g47Var.t.c(f);
            }
        }, ((n37) this.p.b).c(), true);
    }

    @Override
    public final void K(zb9 zb9Var) {
        L(zb9Var);
    }

    @Override
    public final void L(zb9 zb9Var) {
        xb9 c = f96.c(zb9Var);
        if (c == null) {
            nqd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + zb9Var);
            return;
        }
        h0(null, 40010, new k47(this, c), ((n37) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new m47(this, i, (byte) 0), ((n37) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new m47(this, i, (byte) 1), ((n37) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        g47 g47Var = this.j;
        g47Var.t();
        boolean m0 = g47Var.t.m0(9);
        x37 x37Var = this.p;
        if (m0) {
            g0(9, new k47(this, (byte) 10), ((n37) x37Var.b).c(), true);
        } else {
            g0(8, new k47(this, (byte) 11), ((n37) x37Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        g47 g47Var = this.j;
        g47Var.t();
        boolean m0 = g47Var.t.m0(7);
        x37 x37Var = this.p;
        if (m0) {
            g0(7, new k47(this, (byte) 2), ((n37) x37Var.b).c(), true);
        } else {
            g0(6, new k47(this, (byte) 3), ((n37) x37Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new j47(this, j, (byte) 0), ((n37) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new k47(this, (byte) 8), ((n37) this.p.b).c(), true);
    }

    @Override
    public final void c(vy6 vy6Var) {
        if (vy6Var != null) {
            g0(20, new l47(this, vy6Var, -1), ((n37) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(vy6 vy6Var, int i) {
        if (vy6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new l47(this, vy6Var, i), ((n37) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            tja tjaVar = this.j.j;
            tjaVar.getClass();
            Bundle bundle2 = new Bundle();
            uja ujaVar = tjaVar.a;
            bundle2.putInt(tja.b, 0);
            String str2 = tja.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(uja.f, ujaVar.a);
            bundle3.putInt(uja.g, 0);
            bundle3.putInt(uja.h, 1011001300);
            bundle3.putString(uja.i, ujaVar.b);
            bundle3.putString(uja.j, "");
            bundle3.putBinder(uja.l, ujaVar.c);
            bundle3.putParcelable(uja.k, null);
            bundle3.putBundle(uja.m, ujaVar.d);
            bundle3.putInt(uja.n, 10);
            MediaSession.Token token = ujaVar.e;
            if (token != null) {
                bundle3.putParcelable(uja.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final pia piaVar = new pia(str, Bundle.EMPTY);
        h0(piaVar, 0, new w47(piaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(d37 d37Var) {
                g47 g47Var = x47.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                pu5 m = g47Var.m(d37Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new qo6(m, resultReceiver2, (byte) 17), mr3.a);
                }
            }
        }, ((n37) this.p.b).c());
    }

    public final po8 f0(lp8 lp8Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        long j;
        float f;
        Bundle bundle;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        d94 U = lp8Var.U();
        if (lp8Var.m0(16) && !lp8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !smc.d0(lp8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = f96.a;
            if (lp8Var.U() != null) {
                i = 7;
            } else {
                int h = lp8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                ji6.j(ss9.j(h, "Unrecognized State: "));
                                return null;
                            }
                        } else {
                            if (!z2) {
                                i = 3;
                            }
                            i = 2;
                        }
                    } else {
                        if (!z2) {
                            i = 6;
                        }
                        i = 2;
                    }
                } else {
                    i = 0;
                }
            }
            i2 = i;
        }
        wo8 a = a5f.a(this.A, lp8Var.q());
        long j4 = 128;
        int i7 = 0;
        while (i7 < a.a.a.size()) {
            int a2 = a.a.a(i7);
            Object obj2 = obj;
            if (a2 != 1) {
                if (a2 != 2) {
                    if (a2 != 3) {
                        if (a2 != 31) {
                            switch (a2) {
                                case 5:
                                    j3 = 256;
                                    continue;
                                case 6:
                                case 7:
                                    j3 = 16;
                                    continue;
                                case 8:
                                case 9:
                                    j3 = 32;
                                    continue;
                                case 10:
                                    j3 = 4096;
                                    continue;
                                case 11:
                                    j3 = 8;
                                    continue;
                                case 12:
                                    j3 = 64;
                                    continue;
                                case 13:
                                    j3 = 4194304;
                                    continue;
                                case 14:
                                    j3 = 2621440;
                                    continue;
                                case 15:
                                    j3 = 262144;
                                    continue;
                                default:
                                    j3 = 0;
                                    continue;
                            }
                        } else {
                            j3 = 240640;
                        }
                    } else {
                        j3 = 1;
                    }
                } else {
                    j3 = 16384;
                }
            } else if (z2) {
                j3 = 516;
            } else {
                j3 = 514;
            }
            j4 |= j3;
            i7++;
            obj = obj2;
        }
        po8 po8Var = obj;
        if (!this.y.isEmpty() && np2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && np2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (lp8Var.m0(17)) {
            int l0 = lp8Var.l0();
            int i8 = f96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = lp8Var.e().a;
        if (lp8Var.k() && z) {
            f = f2;
        } else {
            f = 0.0f;
        }
        if (U != null) {
            bundle = new Bundle(U.c);
        } else {
            bundle = new Bundle();
        }
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f2);
        nz6 S0 = lp8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            lp8Var.n();
            j6 = lp8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            np2 np2Var = (np2) this.x.get(i9);
            pia piaVar = np2Var.a;
            Bundle bundle2 = np2Var.d;
            if (piaVar != null) {
                Bundle bundle3 = piaVar.c;
                String str3 = piaVar.b;
                if (np2Var.f && piaVar.a == 0) {
                    qia qiaVar = this.z;
                    if ((piaVar != null && qiaVar.a.contains(piaVar)) || (((i5 = np2Var.b) != -1 && a.a(i5)) || np2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            ji6.j("You must specify a name to build a CustomAction");
                            return po8Var;
                        }
                        ji6.j("You must specify an action to build a CustomAction");
                        return po8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = f96.a;
            int i11 = U.a;
            if (i11 != -110) {
                if (i11 != -109) {
                    if (i11 != -6) {
                        if (i11 != -2) {
                            if (i11 != 1) {
                                switch (i11) {
                                    case -107:
                                        i4 = 9;
                                        break;
                                    case -106:
                                        i4 = 7;
                                        break;
                                    case -105:
                                        i4 = 6;
                                        break;
                                    case -104:
                                        i4 = 5;
                                        break;
                                    case -103:
                                        i4 = 4;
                                        break;
                                    case -102:
                                        i4 = 3;
                                        break;
                                    default:
                                        i4 = 0;
                                        break;
                                }
                            } else {
                                i4 = 10;
                            }
                        } else {
                            i4 = 1;
                        }
                    } else {
                        i4 = 2;
                    }
                } else {
                    i4 = 11;
                }
            } else {
                i4 = 8;
            }
            i3 = i4;
            str = U.getMessage();
        } else {
            str = po8Var;
            i3 = 0;
        }
        return new po8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x47.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, w47 w47Var, y47 y47Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (y47Var == null) {
            nqd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new zm3(this, y47Var, i, w47Var, z));
    }

    @Override
    public final void h() {
        g0(12, new k47(this, (byte) 5), ((n37) this.p.b).c(), true);
    }

    public final void h0(final pia piaVar, final int i, final w47 w47Var, final y47 y47Var) {
        if (y47Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = piaVar;
            if (piaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            nqd.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final x47 x47Var = x47.this;
                final pia piaVar2 = piaVar;
                final char c = i;
                final w47 w47Var2 = w47Var;
                x47Var.j0(y47Var, new w47() {
                    @Override
                    public final void a(d37 d37Var) {
                        w47 w47Var3 = w47Var2;
                        y37 y37Var = x47.this.g;
                        pia piaVar3 = piaVar2;
                        if (piaVar3 != null) {
                            if (!y37Var.b0(d37Var, piaVar3)) {
                                return;
                            }
                        } else if (!y37Var.a0(d37Var, c)) {
                            return;
                        }
                        try {
                            w47Var3.a(d37Var);
                        } catch (RemoteException e) {
                            nqd.g("MediaSessionLegacyStub", "Exception in " + d37Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x47.i(android.content.Intent):boolean");
    }

    public final void j0(y47 y47Var, w47 w47Var) {
        if (this.j.i()) {
            return;
        }
        if (!((n37) this.p.b).a.isActive()) {
            nqd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + y47Var.a.b);
            return;
        }
        d37 M = this.g.M(y47Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                w47Var.a(M);
            } catch (RemoteException e) {
                nqd.g("MediaSessionLegacyStub", "Exception in " + M, e);
            }
        } else if (this.h.containsKey(y47Var)) {
            List list = (List) this.i.get(y47Var);
            list.getClass();
            list.add(w47Var);
        } else {
            v47 v47Var = new v47(y47Var);
            d37 d37Var = new d37(y47Var, 0, 0, this.k.F(y47Var), v47Var, Bundle.EMPTY);
            qe6 l = this.j.l(d37Var);
            Future future = (Future) this.h.put(y47Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(w47Var);
            this.i.put(y47Var, arrayList);
            l.b(new yw4(l, new lp3(this, y47Var, v47Var, d37Var), (byte) 0), new wg2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new k47(this, (byte) 12), ((n37) this.p.b).c(), true);
    }

    public final void k0(final nz6 nz6Var, final boolean z, final boolean z2) {
        g0(31, new w47() {
            @Override
            public final void a(d37 d37Var) {
                x47 x47Var = x47.this;
                pka o = x47Var.j.o(d37Var, bv5.u(nz6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = x47Var;
                obj.c = d37Var;
                obj.a = z;
                obj.b = z2;
                o.b(new yw4(o, (Object) obj, (byte) 0), new wg2(x47Var, (byte) 4));
            }
        }, ((n37) this.p.b).c(), false);
    }

    public final boolean l0() {
        g47 g47Var = this.j;
        g47Var.t();
        lp8 lp8Var = g47Var.t;
        if (this.A.a(17) && lp8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        smc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new k47(this, (byte) 6), ((n37) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        g47 g47Var = this.j;
        x37 x37Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((n37) x37Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", g47Var.b);
                intent.setComponent(componentName);
                ((n37) x37Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(g47Var.f, 0, intent, B));
            }
        }
        uk ukVar = this.q;
        if (ukVar != null) {
            g47Var.f.unregisterReceiver(ukVar);
        }
        vk vkVar = this.o;
        if (vkVar != null && !vkVar.f.getAndSet(true)) {
            vkVar.c.execute(new tk(vkVar, (byte) 0));
        }
        n37 n37Var = (n37) x37Var.b;
        MediaSession mediaSession = n37Var.a;
        n37Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                nqd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        n37Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        vk vkVar;
        int i;
        bv5 bv5Var = this.y;
        qia qiaVar = this.z;
        wo8 wo8Var = this.A;
        String str = np2.h;
        ?? tu5Var = new tu5(4);
        for (int i2 = 0; i2 < bv5Var.size(); i2++) {
            np2 np2Var = (np2) bv5Var.get(i2);
            pia piaVar = np2Var.a;
            if ((piaVar != null && qiaVar.a.contains(piaVar)) || ((i = np2Var.b) != -1 && wo8Var.a(i))) {
                tu5Var.c(np2Var);
            } else {
                if (np2Var.f) {
                    np2Var = new np2(np2Var.a, np2Var.b, np2Var.c, new Bundle(np2Var.d), false, np2Var.e, np2Var.g);
                }
                tu5Var.c(np2Var);
            }
        }
        this.x = np2.f(tu5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((vkVar = this.o) != null && vkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !np2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !np2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || np2.b(2, this.x)) ? false : false);
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
    }

    public final void p0() {
        Bundle bundle = this.w;
        boolean z = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        o0();
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z && bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z2) {
            return;
        }
        ((n37) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(lp8 lp8Var) {
        m0(new s47(this, lp8Var, (byte) 1));
    }

    @Override
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override
    public final void w() {
        g0(2, new k47(this, (byte) 7), ((n37) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
