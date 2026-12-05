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
public final class y27 extends l17 {
    public static final int B;
    public mm8 A;
    public final z17 g;
    public final ct h;
    public final ct i;
    public final g27 j;
    public final qt9 k;
    public final y70 l;
    public final d1 m;
    public final boolean n;
    public final jk o;
    public final y17 p;
    public final ik q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public y70 u;
    public byte v;
    public final Bundle w;
    public rs5 x;
    public rs5 y;
    public cga z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public y27(defpackage.g27 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.yf9 r18, defpackage.yf9 r19, defpackage.cga r20, defpackage.mm8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y27.<init>(g27, android.net.Uri, android.os.Handler, android.os.Bundle, yf9, yf9, cga, mm8, android.os.Bundle):void");
    }

    public static nx6 e0(String str, Uri uri, String str2, Bundle bundle) {
        ax6 ax6Var = new ax6();
        if (str == null) {
            str = "";
        }
        ax6Var.a = str;
        oo3 oo3Var = new oo3((byte) 17, false);
        oo3Var.b = uri;
        oo3Var.c = str2;
        oo3Var.d = bundle;
        ax6Var.i = new jx6(oo3Var);
        return ax6Var.a();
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
    public final void E(vw6 vw6Var) {
        if (vw6Var == null) {
            return;
        }
        g0(20, new p27(this, vw6Var, (byte) 1), ((o17) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new k27(this, (byte) 4), ((o17) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new j27(this, j, (byte) 1), ((o17) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new x27() {
            @Override
            public final void a(f17 f17Var) {
                g27 g27Var = y27.this.j;
                g27Var.t();
                g27Var.t.e(f);
            }
        }, ((o17) this.p.b).c(), true);
    }

    @Override
    public final void K(n99 n99Var) {
        L(n99Var);
    }

    @Override
    public final void L(n99 n99Var) {
        l99 c = u66.c(n99Var);
        if (c == null) {
            qnd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + n99Var);
            return;
        }
        h0(null, 40010, new k27(this, c), ((o17) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new m27(this, i, (byte) 0), ((o17) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new m27(this, i, (byte) 1), ((o17) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        g27 g27Var = this.j;
        g27Var.t();
        boolean m0 = g27Var.t.m0(9);
        y17 y17Var = this.p;
        if (m0) {
            g0(9, new k27(this, (byte) 10), ((o17) y17Var.b).c(), true);
        } else {
            g0(8, new k27(this, (byte) 11), ((o17) y17Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        g27 g27Var = this.j;
        g27Var.t();
        boolean m0 = g27Var.t.m0(7);
        y17 y17Var = this.p;
        if (m0) {
            g0(7, new k27(this, (byte) 2), ((o17) y17Var.b).c(), true);
        } else {
            g0(6, new k27(this, (byte) 3), ((o17) y17Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new j27(this, j, (byte) 0), ((o17) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new k27(this, (byte) 8), ((o17) this.p.b).c(), true);
    }

    @Override
    public final void c(vw6 vw6Var) {
        if (vw6Var != null) {
            g0(20, new l27(this, vw6Var, -1), ((o17) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(vw6 vw6Var, int i) {
        if (vw6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new l27(this, vw6Var, i), ((o17) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            eha ehaVar = this.j.j;
            ehaVar.getClass();
            Bundle bundle2 = new Bundle();
            fha fhaVar = ehaVar.a;
            bundle2.putInt(eha.b, 0);
            String str2 = eha.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(fha.f, fhaVar.a);
            bundle3.putInt(fha.g, 0);
            bundle3.putInt(fha.h, 1011001300);
            bundle3.putString(fha.i, fhaVar.b);
            bundle3.putString(fha.j, "");
            bundle3.putBinder(fha.l, fhaVar.c);
            bundle3.putParcelable(fha.k, null);
            bundle3.putBundle(fha.m, fhaVar.d);
            bundle3.putInt(fha.n, 10);
            MediaSession.Token token = fhaVar.e;
            if (token != null) {
                bundle3.putParcelable(fha.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final bga bgaVar = new bga(str, Bundle.EMPTY);
        h0(bgaVar, 0, new x27(bgaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(f17 f17Var) {
                g27 g27Var = y27.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                fs5 m = g27Var.m(f17Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new kq6(m, resultReceiver2, (byte) 15), oq3.a);
                }
            }
        }, ((o17) this.p.b).c());
    }

    public final fm8 f0(bn8 bn8Var) {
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
        f84 U = bn8Var.U();
        if (bn8Var.m0(16) && !bn8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !wjc.d0(bn8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = u66.a;
            if (bn8Var.U() != null) {
                i = 7;
            } else {
                int h = bn8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                zf6.i(io9.j(h, "Unrecognized State: "));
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
        mm8 a = a2f.a(this.A, bn8Var.q());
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
        fm8 fm8Var = obj;
        if (!this.y.isEmpty() && so2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && so2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (bn8Var.m0(17)) {
            int l0 = bn8Var.l0();
            int i8 = u66.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = bn8Var.i().a;
        if (bn8Var.g() && z) {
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
        nx6 S0 = bn8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            bn8Var.k();
            j6 = bn8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            so2 so2Var = (so2) this.x.get(i9);
            bga bgaVar = so2Var.a;
            Bundle bundle2 = so2Var.d;
            if (bgaVar != null) {
                Bundle bundle3 = bgaVar.c;
                String str3 = bgaVar.b;
                if (so2Var.f && bgaVar.a == 0) {
                    cga cgaVar = this.z;
                    if ((bgaVar != null && cgaVar.a.contains(bgaVar)) || (((i5 = so2Var.b) != -1 && a.a(i5)) || so2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            zf6.i("You must specify a name to build a CustomAction");
                            return fm8Var;
                        }
                        zf6.i("You must specify an action to build a CustomAction");
                        return fm8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = u66.a;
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
            str = fm8Var;
            i3 = 0;
        }
        return new fm8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y27.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, x27 x27Var, z27 z27Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (z27Var == null) {
            qnd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new dm3(this, z27Var, i, x27Var, z));
    }

    @Override
    public final void h() {
        g0(12, new k27(this, (byte) 5), ((o17) this.p.b).c(), true);
    }

    public final void h0(final bga bgaVar, final int i, final x27 x27Var, final z27 z27Var) {
        if (z27Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = bgaVar;
            if (bgaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            qnd.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final y27 y27Var = y27.this;
                final bga bgaVar2 = bgaVar;
                final char c = i;
                final x27 x27Var2 = x27Var;
                y27Var.j0(z27Var, new x27() {
                    @Override
                    public final void a(f17 f17Var) {
                        x27 x27Var3 = x27Var2;
                        z17 z17Var = y27.this.g;
                        bga bgaVar3 = bgaVar2;
                        if (bgaVar3 != null) {
                            if (!z17Var.d0(f17Var, bgaVar3)) {
                                return;
                            }
                        } else if (!z17Var.c0(f17Var, c)) {
                            return;
                        }
                        try {
                            x27Var3.a(f17Var);
                        } catch (RemoteException e) {
                            qnd.g("MediaSessionLegacyStub", "Exception in " + f17Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y27.i(android.content.Intent):boolean");
    }

    public final void j0(z27 z27Var, x27 x27Var) {
        if (this.j.i()) {
            return;
        }
        if (!((o17) this.p.b).a.isActive()) {
            qnd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + z27Var.a.b);
            return;
        }
        f17 O = this.g.O(z27Var);
        if (O != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, O);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, O), j);
            try {
                x27Var.a(O);
            } catch (RemoteException e) {
                qnd.g("MediaSessionLegacyStub", "Exception in " + O, e);
            }
        } else if (this.h.containsKey(z27Var)) {
            List list = (List) this.i.get(z27Var);
            list.getClass();
            list.add(x27Var);
        } else {
            v27 v27Var = new v27(z27Var);
            f17 f17Var = new f17(z27Var, 0, 0, this.k.B(z27Var), v27Var, Bundle.EMPTY);
            gc6 l = this.j.l(f17Var);
            Future future = (Future) this.h.put(z27Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(x27Var);
            this.i.put(z27Var, arrayList);
            l.b(new yv4(l, new oo3(this, z27Var, v27Var, f17Var), (byte) 0), new fg2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new k27(this, (byte) 12), ((o17) this.p.b).c(), true);
    }

    public final void k0(final nx6 nx6Var, final boolean z, final boolean z2) {
        g0(31, new x27() {
            @Override
            public final void a(f17 f17Var) {
                y27 y27Var = y27.this;
                aia o = y27Var.j.o(f17Var, rs5.u(nx6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = y27Var;
                obj.c = f17Var;
                obj.a = z;
                obj.b = z2;
                o.b(new yv4(o, (Object) obj, (byte) 0), new fg2(y27Var, (byte) 4));
            }
        }, ((o17) this.p.b).c(), false);
    }

    public final boolean l0() {
        g27 g27Var = this.j;
        g27Var.t();
        bn8 bn8Var = g27Var.t;
        if (this.A.a(17) && bn8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        wjc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new k27(this, (byte) 6), ((o17) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        g27 g27Var = this.j;
        y17 y17Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((o17) y17Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", g27Var.b);
                intent.setComponent(componentName);
                ((o17) y17Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(g27Var.f, 0, intent, B));
            }
        }
        ik ikVar = this.q;
        if (ikVar != null) {
            g27Var.f.unregisterReceiver(ikVar);
        }
        jk jkVar = this.o;
        if (jkVar != null && !jkVar.f.getAndSet(true)) {
            jkVar.c.execute(new hk(jkVar, (byte) 0));
        }
        o17 o17Var = (o17) y17Var.b;
        MediaSession mediaSession = o17Var.a;
        o17Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                qnd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        o17Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        jk jkVar;
        int i;
        rs5 rs5Var = this.y;
        cga cgaVar = this.z;
        mm8 mm8Var = this.A;
        String str = so2.h;
        ?? js5Var = new js5(4);
        for (int i2 = 0; i2 < rs5Var.size(); i2++) {
            so2 so2Var = (so2) rs5Var.get(i2);
            bga bgaVar = so2Var.a;
            if ((bgaVar != null && cgaVar.a.contains(bgaVar)) || ((i = so2Var.b) != -1 && mm8Var.a(i))) {
                js5Var.c(so2Var);
            } else {
                if (so2Var.f) {
                    so2Var = new so2(so2Var.a, so2Var.b, so2Var.c, new Bundle(so2Var.d), false, so2Var.e, so2Var.g);
                }
                js5Var.c(so2Var);
            }
        }
        this.x = so2.f(js5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((jkVar = this.o) != null && jkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !so2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !so2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || so2.b(2, this.x)) ? false : false);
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
        ((o17) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(bn8 bn8Var) {
        m0(new s27(this, bn8Var, (byte) 1));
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
        g0(2, new k27(this, (byte) 7), ((o17) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
