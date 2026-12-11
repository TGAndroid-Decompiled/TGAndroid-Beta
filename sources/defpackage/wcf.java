package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class wcf implements ss2, j43, mh9, ebc, gde, zm5, u49, IMapsProvider, fhc, nd2, ypc, x40 {
    public static wcf G;
    public static wcf b;
    public final byte a;
    public static final wcf c = new wcf((byte) 1);
    public static final wcf d = new wcf((byte) 2);
    public static final wcf e = new wcf((byte) 3);
    public static final wcf f = new wcf((byte) 4);
    public static final wcf h = new wcf((byte) 5);
    public static final wcf n = new wcf((byte) 6);
    public static final wcf r = new wcf((byte) 7);
    public static final wcf s = new wcf((byte) 8);
    public static final wcf w = new wcf((byte) 9);
    public static final wcf x = new wcf((byte) 10);
    public static final wcf y = new wcf((byte) 11);
    public static final wcf E = new wcf((byte) 12);
    public static final wcf F = new wcf((byte) 13);

    public wcf(byte b2) {
        this.a = b2;
    }

    public static void d(q9d q9dVar, boolean z) {
        String str;
        at0 at0Var;
        au9 au9Var;
        g9d g = j9d.g(q9dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(q9dVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        gp9.s(str, sb);
        if (z && g != null && (au9Var = g.y) != null) {
            if (au9Var.h0 && au9Var.a0 != null) {
                au9Var.t0();
                au9Var.s0();
            }
        } else if (z && g != null && (at0Var = g.p) != null && at0Var.G) {
            at0Var.g();
            at0Var.e();
        }
    }

    public static synchronized void o() {
        synchronized (wcf.class) {
            if (b == null) {
                b = new wcf((byte) 0);
            }
        }
    }

    @Override
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean D1(an anVar) {
        return false;
    }

    @Override
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final ul8 J1() {
        return null;
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override
    public final qw1 R() {
        return null;
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    public final void a(w54 w54Var) {
        w54Var.a(uve.class, b8e.a);
        w54Var.a(o6f.class, pke.a);
        w54Var.a(vve.class, f8e.a);
        w54Var.a(nwe.class, q8e.a);
        w54Var.a(bwe.class, p8e.a);
        w54Var.a(jwe.class, z8e.a);
        w54Var.a(zqe.class, y3e.a);
        w54Var.a(wqe.class, u3e.a);
        w54Var.a(wse.class, a6e.a);
        w54Var.a(f5f.class, gie.a);
        w54Var.a(vqe.class, o3e.a);
        w54Var.a(nqe.class, i3e.a);
        w54Var.a(fye.class, vae.a);
        w54Var.a(m9f.class, j5e.a);
        w54Var.a(dse.class, u5e.a);
        w54Var.a(xre.class, d5e.a);
        w54Var.a(gye.class, dbe.a);
        w54Var.a(s4f.class, rhe.a);
        w54Var.a(t4f.class, whe.a);
        w54Var.a(n4f.class, khe.a);
        w54Var.a(exe.class, bae.a);
        w54Var.a(h9f.class, lzd.a);
        w54Var.a(mxe.class, gae.a);
        w54Var.a(oye.class, ibe.a);
        w54Var.a(cze.class, tbe.a);
        w54Var.a(uye.class, rbe.a);
        w54Var.a(tye.class, jbe.a);
        w54Var.a(z1f.class, kde.a);
        w54Var.a(a2f.class, pde.a);
        w54Var.a(n2f.class, bee.a);
        w54Var.a(i2f.class, vde.a);
        w54Var.a(dxe.class, x9e.a);
        w54Var.a(o2f.class, gee.a);
        w54Var.a(y2f.class, nfe.a);
        w54Var.a(d3f.class, sfe.a);
        w54Var.a(e3f.class, cge.a);
        w54Var.a(e4f.class, yge.a);
        w54Var.a(d4f.class, ehe.a);
        w54Var.a(u1f.class, zbe.a);
        w54Var.a(zte.class, p7e.a);
        w54Var.a(u0f.class, vce.a);
        w54Var.a(rze.class, oce.a);
        w54Var.a(k1f.class, bde.a);
        w54Var.a(a5f.class, bie.a);
        w54Var.a(a7f.class, lle.a);
        w54Var.a(nne.class, j0e.a);
        w54Var.a(ane.class, yzd.a);
        w54Var.a(ume.class, uzd.a);
        w54Var.a(fne.class, e0e.a);
        w54Var.a(yne.class, n1e.a);
        w54Var.a(sne.class, h1e.a);
        w54Var.a(eoe.class, s1e.a);
        w54Var.a(poe.class, a2e.a);
        w54Var.a(uoe.class, f2e.a);
        w54Var.a(yoe.class, j2e.a);
        w54Var.a(ipe.class, p2e.a);
        w54Var.a(bsd.class, tyd.a);
        w54Var.a(nsd.class, bzd.a);
        w54Var.a(gsd.class, zyd.a);
        w54Var.a(gte.class, d7e.a);
        w54Var.a(ere.class, f4e.a);
        w54Var.a(wnd.class, wsd.a);
        w54Var.a(ond.class, btd.a);
        w54Var.a(lre.class, q4e.a);
        w54Var.a(hod.class, ftd.a);
        w54Var.a(cod.class, ktd.a);
        w54Var.a(aqd.class, ovd.a);
        w54Var.a(spd.class, uvd.a);
        w54Var.a(qod.class, otd.a);
        w54Var.a(lod.class, utd.a);
        w54Var.a(jqd.class, yvd.a);
        w54Var.a(dqd.class, dwd.a);
        w54Var.a(qqd.class, mwd.a);
        w54Var.a(oqd.class, qwd.a);
        w54Var.a(yrd.class, hyd.a);
        w54Var.a(vrd.class, nyd.a);
        w54Var.a(brd.class, wwd.a);
        w54Var.a(vqd.class, exd.a);
        w54Var.a(ird.class, mxd.a);
        w54Var.a(frd.class, sxd.a);
        w54Var.a(nlb.class, zie.a);
        w54Var.a(i7f.class, j4e.a);
        w54Var.a(y7f.class, s9e.a);
        w54Var.a(u7f.class, n9e.a);
        w54Var.a(m7f.class, o5e.a);
        w54Var.a(i8f.class, rie.a);
        w54Var.a(a8f.class, lie.a);
        w54Var.a(n8f.class, eje.a);
        w54Var.a(n7f.class, e6e.a);
        w54Var.a(y8f.class, ule.a);
        w54Var.a(vqb.class, ame.a);
        w54Var.a(u8f.class, tle.a);
        w54Var.a(g5f.class, wje.a);
        w54Var.a(bte.class, l6e.a);
        w54Var.a(hue.class, w7e.a);
        w54Var.a(pme.class, ozd.a);
        w54Var.a(ise.class, z5e.a);
        w54Var.a(lte.class, j7e.a);
        w54Var.a(rre.class, w4e.a);
        w54Var.a(xwe.class, i9e.a);
        w54Var.a(owe.class, e9e.a);
        w54Var.a(ind.class, tsd.a);
        w54Var.a(p6f.class, vke.a);
        w54Var.a(z6f.class, hle.a);
        w54Var.a(w6f.class, ale.a);
        w54Var.a(jme.class, fzd.a);
        w54Var.a(hqe.class, b3e.a);
        w54Var.a(aqe.class, v2e.a);
        w54Var.a(jpe.class, u2e.a);
        w54Var.a(rxe.class, kae.a);
        w54Var.a(aye.class, rae.a);
        w54Var.a(sxe.class, qae.a);
        w54Var.a(opd.class, bvd.a);
        w54Var.a(jpd.class, hvd.a);
        w54Var.a(n3f.class, dge.a);
        w54Var.a(y3f.class, sge.a);
        w54Var.a(r3f.class, hge.a);
        w54Var.a(s3f.class, rge.a);
        w54Var.a(rrd.class, yxd.a);
        w54Var.a(mrd.class, eyd.a);
        w54Var.a(b6f.class, jke.a);
        w54Var.a(x5f.class, dke.a);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        dk6 dk6Var = rsd.H;
        nkd nkdVar = (nkd) ((zuf) obj).k();
        nkdVar.W(nkdVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    public final c8f c(sr4 sr4Var) {
        String str = sr4Var.t;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1354451219:
                    if (str.equals("application/vnd.dvb.ait")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1348231605:
                    if (str.equals("application/x-icy")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1248341703:
                    if (str.equals("application/id3")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 1154383568:
                    if (str.equals("application/x-emsg")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 1652648887:
                    if (str.equals("application/x-scte35")) {
                        c2 = 4;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return new ps((byte) 0);
                case 1:
                    return new dr5();
                case 2:
                    return new ir5(null);
                case 3:
                    return new ps((byte) 1);
                case 4:
                    return new gxa();
            }
        }
        ih6.i(j10.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new i89(we0.class, Executor.class));
                f2.getClass();
                return new x74((Executor) f2);
            default:
                return new z6e((zl7) ao2Var.a(zl7.class));
        }
    }

    @Override
    public final vpc e(Class cls, k43 k43Var) {
        k43Var.getClass();
        return new f1a();
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final Object mo8get() {
        return new zj5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748926;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final s58 h(vm5 vm5Var, rm5 rm5Var) {
        return new ym5(vm5Var, rm5Var);
    }

    @Override
    public final vpc i(ik2 ik2Var, k43 k43Var) {
        return gwb.a(this, ik2Var, k43Var);
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (qq6.class) {
            qq6.a(context);
        }
    }

    @Override
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override
    public final s58 l() {
        return new ym5(vm5.o, null);
    }

    @Override
    public final mub l2() {
        return null;
    }

    @Override
    public final ip5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    lye.a(openRawResource);
                    lye.a(byteArrayOutputStream);
                    hq6 hq6Var = new hq6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = hq6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    public final boolean m(sr4 sr4Var) {
        String str = sr4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean m1() {
        return false;
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override
    public final ep5 newCameraUpdateLatLng(mp5 mp5Var) {
        LatLng latLng = new LatLng(mp5Var.a, mp5Var.b);
        try {
            zod zodVar = b4e.a;
            f5f.i(zodVar, "CameraUpdateFactory is not initialized");
            Parcel R = zodVar.R();
            iud.b(R, latLng);
            Parcel Q = zodVar.Q(R, 8);
            mq5 T = hy7.T(Q.readStrongBinder());
            Q.recycle();
            return new x55(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            t8d.j(e2);
            return null;
        }
    }

    @Override
    public final ep5 newCameraUpdateLatLngBounds(gp5 gp5Var, int i) {
        LatLngBounds latLngBounds = ((y55) gp5Var).a;
        try {
            zod zodVar = b4e.a;
            f5f.i(zodVar, "CameraUpdateFactory is not initialized");
            Parcel R = zodVar.R();
            iud.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = zodVar.Q(R, 10);
            mq5 T = hy7.T(Q.readStrongBinder());
            Q.recycle();
            return new x55(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            t8d.j(e2);
            return null;
        }
    }

    @Override
    public final ep5 newCameraUpdateLatLngZoom(mp5 mp5Var, float f2) {
        LatLng latLng = new LatLng(mp5Var.a, mp5Var.b);
        try {
            zod zodVar = b4e.a;
            f5f.i(zodVar, "CameraUpdateFactory is not initialized");
            Parcel R = zodVar.R();
            iud.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = zodVar.Q(R, 9);
            mq5 T = hy7.T(Q.readStrongBinder());
            Q.recycle();
            return new x55(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            t8d.j(e2);
            return null;
        }
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        return false;
    }

    @Override
    public final fp5 onCreateCircleOptions() {
        ?? obj = new Object();
        ?? obj2 = new Object();
        obj2.a = null;
        obj2.b = 0.0d;
        obj2.c = 10.0f;
        obj2.d = -16777216;
        obj2.e = 0;
        obj2.f = 0.0f;
        obj2.h = true;
        obj2.n = false;
        obj2.r = null;
        obj.a = obj2;
        return obj;
    }

    @Override
    public final hp5 onCreateLatLngBoundsBuilder() {
        w64 w64Var = new w64((byte) 9);
        e56 e56Var = new e56((byte) 0);
        e56Var.b = Double.POSITIVE_INFINITY;
        e56Var.c = Double.NEGATIVE_INFINITY;
        e56Var.d = Double.NaN;
        e56Var.e = Double.NaN;
        w64Var.b = e56Var;
        return w64Var;
    }

    @Override
    public final jp5 onCreateMapView(Context context) {
        ao2 ao2Var = new ao2((byte) 6, false);
        ao2Var.b = new f6a(ao2Var, context);
        return ao2Var;
    }

    @Override
    public final kp5 onCreateMarkerOptions() {
        fj4 fj4Var = new fj4((byte) 8, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        fj4Var.b = obj;
        return fj4Var;
    }

    @Override
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                ih6.i(gp9.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
                return;
            }
            int remaining = shortBuffer.remaining() / i3;
            int ceil = ((int) Math.ceil((i2 / i) * remaining)) - remaining;
            float f2 = remaining;
            float f3 = f2 / f2;
            float f4 = ceil;
            float f5 = f4 / f4;
            while (remaining > 0 && ceil > 0) {
                if (f3 >= f5) {
                    shortBuffer2.put(shortBuffer.get());
                    if (i3 == 2) {
                        shortBuffer2.put(shortBuffer.get());
                    }
                    remaining--;
                    f3 = remaining / f2;
                } else {
                    shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                    if (i3 == 2) {
                        shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                    }
                    ceil--;
                    f5 = ceil / f4;
                }
            }
            return;
        }
        ih6.i("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final Object zza() {
        dk6 dk6Var = avf.n;
        dk6 dk6Var2 = se1.l;
        f5f.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        f5f.h(se1Var);
        f5f.e("Must be called from the main thread.");
        return se1Var.e.a;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void C0(td2 td2Var) {
    }

    @Override
    public final void F(td2 td2Var) {
    }

    @Override
    public final void H1(td2 td2Var) {
    }

    @Override
    public final void I1(td2 td2Var) {
    }

    @Override
    public final void K0(td2 td2Var) {
    }

    @Override
    public final void N1(td2 td2Var) {
    }

    @Override
    public final void O(td2 td2Var) {
    }

    @Override
    public final void P0(td2 td2Var) {
    }

    @Override
    public final void Q(td2 td2Var) {
    }

    @Override
    public final void S(ca7 ca7Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void X0(td2 td2Var) {
    }

    @Override
    public final void b1(td2 td2Var) {
    }

    @Override
    public final void c0(ca7 ca7Var) {
    }

    @Override
    public final void d1(td2 td2Var) {
    }

    @Override
    public final void e2(td2 td2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void i0(td2 td2Var) {
    }

    @Override
    public final void k(td2 td2Var) {
    }

    @Override
    public final void k1(td2 td2Var) {
    }

    @Override
    public final void m2(td2 td2Var) {
    }

    @Override
    public final void q1(z97 z97Var) {
    }

    @Override
    public final void y1(td2 td2Var) {
    }

    @Override
    public final void z(td2 td2Var) {
    }

    @Override
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void g0(td2 td2Var, int i) {
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override
    public final void s0(td2 td2Var, long j) {
    }

    @Override
    public final void u1(td2 td2Var, int i) {
    }

    @Override
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void a2(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override
    public final void u(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void p0(td2 td2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void G(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
