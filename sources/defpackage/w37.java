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
public final class w37 extends j27 {
    public static final int B;
    public qn8 A;
    public final x27 g;
    public final ot h;
    public final ot i;
    public final e37 j;
    public final ou9 k;
    public final i80 l;
    public final d1 m;
    public final boolean n;
    public final uk o;
    public final w27 p;
    public final tk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public i80 u;
    public byte v;
    public final Bundle w;
    public bu5 x;
    public bu5 y;
    public aha z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public w37(defpackage.e37 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.dh9 r18, defpackage.dh9 r19, defpackage.aha r20, defpackage.qn8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.<init>(e37, android.net.Uri, android.os.Handler, android.os.Bundle, dh9, dh9, aha, qn8, android.os.Bundle):void");
    }

    public static my6 e0(String str, Uri uri, String str2, Bundle bundle) {
        zx6 zx6Var = new zx6();
        if (str == null) {
            str = "";
        }
        zx6Var.a = str;
        wo3 wo3Var = new wo3((byte) 17, false);
        wo3Var.b = uri;
        wo3Var.c = str2;
        wo3Var.d = bundle;
        zx6Var.i = new iy6(wo3Var);
        return zx6Var.a();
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
    public final void E(ux6 ux6Var) {
        if (ux6Var == null) {
            return;
        }
        g0(20, new n37(this, ux6Var, (byte) 1), ((m27) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new i37(this, (byte) 4), ((m27) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new h37(this, j, (byte) 1), ((m27) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new v37() {
            @Override
            public final void a(d27 d27Var) {
                e37 e37Var = w37.this.j;
                e37Var.t();
                e37Var.t.d(f);
            }
        }, ((m27) this.p.b).c(), true);
    }

    @Override
    public final void K(sa9 sa9Var) {
        L(sa9Var);
    }

    @Override
    public final void L(sa9 sa9Var) {
        qa9 c = e86.c(sa9Var);
        if (c == null) {
            hod.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + sa9Var);
            return;
        }
        h0(null, 40010, new i37(this, c), ((m27) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new k37(this, i, (byte) 0), ((m27) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new k37(this, i, (byte) 1), ((m27) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        e37 e37Var = this.j;
        e37Var.t();
        boolean m0 = e37Var.t.m0(9);
        w27 w27Var = this.p;
        if (m0) {
            g0(9, new i37(this, (byte) 10), ((m27) w27Var.b).c(), true);
        } else {
            g0(8, new i37(this, (byte) 11), ((m27) w27Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        e37 e37Var = this.j;
        e37Var.t();
        boolean m0 = e37Var.t.m0(7);
        w27 w27Var = this.p;
        if (m0) {
            g0(7, new i37(this, (byte) 2), ((m27) w27Var.b).c(), true);
        } else {
            g0(6, new i37(this, (byte) 3), ((m27) w27Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new h37(this, j, (byte) 0), ((m27) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new i37(this, (byte) 8), ((m27) this.p.b).c(), true);
    }

    @Override
    public final void c(ux6 ux6Var) {
        if (ux6Var != null) {
            g0(20, new j37(this, ux6Var, -1), ((m27) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(ux6 ux6Var, int i) {
        if (ux6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new j37(this, ux6Var, i), ((m27) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            cia ciaVar = this.j.j;
            ciaVar.getClass();
            Bundle bundle2 = new Bundle();
            dia diaVar = ciaVar.a;
            bundle2.putInt(cia.b, 0);
            String str2 = cia.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(dia.f, diaVar.a);
            bundle3.putInt(dia.g, 0);
            bundle3.putInt(dia.h, 1011001300);
            bundle3.putString(dia.i, diaVar.b);
            bundle3.putString(dia.j, "");
            bundle3.putBinder(dia.l, diaVar.c);
            bundle3.putParcelable(dia.k, null);
            bundle3.putBundle(dia.m, diaVar.d);
            bundle3.putInt(dia.n, 10);
            MediaSession.Token token = diaVar.e;
            if (token != null) {
                bundle3.putParcelable(dia.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final zga zgaVar = new zga(str, Bundle.EMPTY);
        h0(zgaVar, 0, new v37(zgaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(d27 d27Var) {
                e37 e37Var = w37.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                pt5 m = e37Var.m(d27Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new jn6(m, resultReceiver2, (byte) 18), vq3.a);
                }
            }
        }, ((m27) this.p.b).c());
    }

    public final jn8 f0(fo8 fo8Var) {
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
        m84 U = fo8Var.U();
        if (fo8Var.m0(16) && !fo8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !nkc.d0(fo8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = e86.a;
            if (fo8Var.U() != null) {
                i = 7;
            } else {
                int h = fo8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                ih6.i(gp9.k(h, "Unrecognized State: "));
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
        qn8 a = q2f.a(this.A, fo8Var.q());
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
        jn8 jn8Var = obj;
        if (!this.y.isEmpty() && bp2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && bp2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (fo8Var.m0(17)) {
            int l0 = fo8Var.l0();
            int i8 = e86.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = fo8Var.j().a;
        if (fo8Var.f() && z) {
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
        my6 S0 = fo8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            fo8Var.k();
            j6 = fo8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            bp2 bp2Var = (bp2) this.x.get(i9);
            zga zgaVar = bp2Var.a;
            Bundle bundle2 = bp2Var.d;
            if (zgaVar != null) {
                Bundle bundle3 = zgaVar.c;
                String str3 = zgaVar.b;
                if (bp2Var.f && zgaVar.a == 0) {
                    aha ahaVar = this.z;
                    if ((zgaVar != null && ahaVar.a.contains(zgaVar)) || (((i5 = bp2Var.b) != -1 && a.a(i5)) || bp2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            ih6.i("You must specify a name to build a CustomAction");
                            return jn8Var;
                        }
                        ih6.i("You must specify an action to build a CustomAction");
                        return jn8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = e86.a;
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
            str = jn8Var;
            i3 = 0;
        }
        return new jn8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, v37 v37Var, x37 x37Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (x37Var == null) {
            hod.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new mm3(this, x37Var, i, v37Var, z));
    }

    @Override
    public final void h() {
        g0(12, new i37(this, (byte) 5), ((m27) this.p.b).c(), true);
    }

    public final void h0(final zga zgaVar, final int i, final v37 v37Var, final x37 x37Var) {
        if (x37Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = zgaVar;
            if (zgaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            hod.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final w37 w37Var = w37.this;
                final zga zgaVar2 = zgaVar;
                final char c = i;
                final v37 v37Var2 = v37Var;
                w37Var.j0(x37Var, new v37() {
                    @Override
                    public final void a(d27 d27Var) {
                        v37 v37Var3 = v37Var2;
                        x27 x27Var = w37.this.g;
                        zga zgaVar3 = zgaVar2;
                        if (zgaVar3 != null) {
                            if (!x27Var.c0(d27Var, zgaVar3)) {
                                return;
                            }
                        } else if (!x27Var.b0(d27Var, c)) {
                            return;
                        }
                        try {
                            v37Var3.a(d27Var);
                        } catch (RemoteException e) {
                            hod.g("MediaSessionLegacyStub", "Exception in " + d27Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.i(android.content.Intent):boolean");
    }

    public final void j0(x37 x37Var, v37 v37Var) {
        if (this.j.i()) {
            return;
        }
        if (!((m27) this.p.b).a.isActive()) {
            hod.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + x37Var.a.b);
            return;
        }
        d27 N = this.g.N(x37Var);
        if (N != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, N);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, N), j);
            try {
                v37Var.a(N);
            } catch (RemoteException e) {
                hod.g("MediaSessionLegacyStub", "Exception in " + N, e);
            }
        } else if (this.h.containsKey(x37Var)) {
            List list = (List) this.i.get(x37Var);
            list.getClass();
            list.add(v37Var);
        } else {
            t37 t37Var = new t37(x37Var);
            d27 d27Var = new d27(x37Var, 0, 0, this.k.E(x37Var), t37Var, Bundle.EMPTY);
            pd6 l = this.j.l(d27Var);
            Future future = (Future) this.h.put(x37Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(v37Var);
            this.i.put(x37Var, arrayList);
            l.b(new gw4(l, new wo3(this, x37Var, t37Var, d27Var), (byte) 0), new ng2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new i37(this, (byte) 12), ((m27) this.p.b).c(), true);
    }

    public final void k0(final my6 my6Var, final boolean z, final boolean z2) {
        g0(31, new v37() {
            @Override
            public final void a(d27 d27Var) {
                w37 w37Var = w37.this;
                zia o = w37Var.j.o(d27Var, bu5.u(my6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = w37Var;
                obj.c = d27Var;
                obj.a = z;
                obj.b = z2;
                o.b(new gw4(o, (Object) obj, (byte) 0), new ng2(w37Var, (byte) 4));
            }
        }, ((m27) this.p.b).c(), false);
    }

    public final boolean l0() {
        e37 e37Var = this.j;
        e37Var.t();
        fo8 fo8Var = e37Var.t;
        if (this.A.a(17) && fo8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        nkc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new i37(this, (byte) 6), ((m27) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        e37 e37Var = this.j;
        w27 w27Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((m27) w27Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", e37Var.b);
                intent.setComponent(componentName);
                ((m27) w27Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(e37Var.f, 0, intent, B));
            }
        }
        tk tkVar = this.q;
        if (tkVar != null) {
            e37Var.f.unregisterReceiver(tkVar);
        }
        uk ukVar = this.o;
        if (ukVar != null && !ukVar.f.getAndSet(true)) {
            ukVar.c.execute(new sk(ukVar, (byte) 0));
        }
        m27 m27Var = (m27) w27Var.b;
        MediaSession mediaSession = m27Var.a;
        m27Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                hod.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        m27Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        uk ukVar;
        int i;
        bu5 bu5Var = this.y;
        aha ahaVar = this.z;
        qn8 qn8Var = this.A;
        String str = bp2.h;
        ?? tt5Var = new tt5(4);
        for (int i2 = 0; i2 < bu5Var.size(); i2++) {
            bp2 bp2Var = (bp2) bu5Var.get(i2);
            zga zgaVar = bp2Var.a;
            if ((zgaVar != null && ahaVar.a.contains(zgaVar)) || ((i = bp2Var.b) != -1 && qn8Var.a(i))) {
                tt5Var.c(bp2Var);
            } else {
                if (bp2Var.f) {
                    bp2Var = new bp2(bp2Var.a, bp2Var.b, bp2Var.c, new Bundle(bp2Var.d), false, bp2Var.e, bp2Var.g);
                }
                tt5Var.c(bp2Var);
            }
        }
        this.x = bp2.f(tt5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((ukVar = this.o) != null && ukVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !bp2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !bp2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || bp2.b(2, this.x)) ? false : false);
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
        ((m27) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(fo8 fo8Var) {
        m0(new q37(this, fo8Var, (byte) 1));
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
        g0(2, new i37(this, (byte) 7), ((m27) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
