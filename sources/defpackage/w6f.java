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
public final class w6f implements cr2, m23, ac9, p5c, e7e, mi5, az8, IMapsProvider, rbc, yb2, hkc, p30 {
    public static w6f G;
    public static w6f b;
    public final byte a;
    public static final w6f c = new w6f((byte) 1);
    public static final w6f d = new w6f((byte) 2);
    public static final w6f e = new w6f((byte) 3);
    public static final w6f f = new w6f((byte) 4);
    public static final w6f h = new w6f((byte) 5);
    public static final w6f n = new w6f((byte) 6);
    public static final w6f r = new w6f((byte) 7);
    public static final w6f s = new w6f((byte) 8);
    public static final w6f w = new w6f((byte) 9);
    public static final w6f x = new w6f((byte) 10);
    public static final w6f y = new w6f((byte) 11);
    public static final w6f E = new w6f((byte) 12);
    public static final w6f F = new w6f((byte) 13);

    public w6f(byte b2) {
        this.a = b2;
    }

    public static void n(n3d n3dVar, boolean z) {
        String str;
        sr0 sr0Var;
        vo9 vo9Var;
        e3d g = h3d.g(n3dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(n3dVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        ck9.s(str, sb);
        if (z && g != null && (vo9Var = g.y) != null) {
            if (vo9Var.f0 && vo9Var.Y != null) {
                vo9Var.r0();
                vo9Var.q0();
            }
        } else if (z && g != null && (sr0Var = g.p) != null && sr0Var.G) {
            sr0Var.i();
            sr0Var.e();
        }
    }

    public static synchronized void p() {
        synchronized (w6f.class) {
            if (b == null) {
                b = new w6f((byte) 0);
            }
        }
    }

    @Override
    public final boolean A1(gm gmVar) {
        return false;
    }

    @Override
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final fg8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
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
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(ec2 ec2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final f08 a(ii5 ii5Var, ei5 ei5Var) {
        return new li5(ii5Var, ei5Var);
    }

    @Override
    public final CharacterStyle a0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        mf6 mf6Var = omd.H;
        ned nedVar = (ned) ((yof) obj).k();
        nedVar.W(nedVar.R(), 19);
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
    public final Object b0(jm2 jm2Var) {
        switch (this.a) {
            case 1:
                Object g = jm2Var.g(new q29(od0.class, Executor.class));
                g.getClass();
                return new y54((Executor) g);
            default:
                return new x0e((rh7) jm2Var.a(rh7.class));
        }
    }

    @Override
    public final f08 c() {
        return new li5(ii5.o, null);
    }

    @Override
    public final boolean c0() {
        return false;
    }

    public final void e(v34 v34Var) {
        v34Var.a(vpe.class, z1e.a);
        v34Var.a(p0f.class, pee.a);
        v34Var.a(wpe.class, d2e.a);
        v34Var.a(oqe.class, o2e.a);
        v34Var.a(cqe.class, n2e.a);
        v34Var.a(kqe.class, x2e.a);
        v34Var.a(ale.class, wxd.a);
        v34Var.a(xke.class, sxd.a);
        v34Var.a(xme.class, yzd.a);
        v34Var.a(gze.class, ece.a);
        v34Var.a(wke.class, mxd.a);
        v34Var.a(oke.class, gxd.a);
        v34Var.a(gse.class, t4e.a);
        v34Var.a(n3f.class, gzd.a);
        v34Var.a(eme.class, szd.a);
        v34Var.a(yle.class, bzd.a);
        v34Var.a(hse.class, b5e.a);
        v34Var.a(tye.class, pbe.a);
        v34Var.a(uye.class, ube.a);
        v34Var.a(oye.class, ibe.a);
        v34Var.a(fre.class, z3e.a);
        v34Var.a(i3f.class, htd.a);
        v34Var.a(nre.class, e4e.a);
        v34Var.a(pse.class, g5e.a);
        v34Var.a(dte.class, r5e.a);
        v34Var.a(vse.class, p5e.a);
        v34Var.a(use.class, h5e.a);
        v34Var.a(zve.class, i7e.a);
        v34Var.a(awe.class, n7e.a);
        v34Var.a(owe.class, z7e.a);
        v34Var.a(jwe.class, t7e.a);
        v34Var.a(ere.class, v3e.a);
        v34Var.a(pwe.class, e8e.a);
        v34Var.a(zwe.class, l9e.a);
        v34Var.a(exe.class, q9e.a);
        v34Var.a(fxe.class, aae.a);
        v34Var.a(fye.class, wae.a);
        v34Var.a(eye.class, cbe.a);
        v34Var.a(vve.class, x5e.a);
        v34Var.a(aoe.class, n1e.a);
        v34Var.a(vue.class, t6e.a);
        v34Var.a(ste.class, m6e.a);
        v34Var.a(lve.class, z6e.a);
        v34Var.a(bze.class, zbe.a);
        v34Var.a(b1f.class, lfe.a);
        v34Var.a(nhe.class, iud.a);
        v34Var.a(ahe.class, xtd.a);
        v34Var.a(uge.class, std.a);
        v34Var.a(fhe.class, dud.a);
        v34Var.a(yhe.class, lvd.a);
        v34Var.a(she.class, fvd.a);
        v34Var.a(eie.class, pvd.a);
        v34Var.a(pie.class, xvd.a);
        v34Var.a(uie.class, cwd.a);
        v34Var.a(yie.class, hwd.a);
        v34Var.a(ije.class, nwd.a);
        v34Var.a(yld.class, rsd.a);
        v34Var.a(kmd.class, zsd.a);
        v34Var.a(dmd.class, xsd.a);
        v34Var.a(hne.class, b1e.a);
        v34Var.a(fle.class, dyd.a);
        v34Var.a(uhd.class, tmd.a);
        v34Var.a(mhd.class, ymd.a);
        v34Var.a(mle.class, oyd.a);
        v34Var.a(fid.class, dnd.a);
        v34Var.a(aid.class, ind.a);
        v34Var.a(yjd.class, mpd.a);
        v34Var.a(qjd.class, spd.a);
        v34Var.a(oid.class, mnd.a);
        v34Var.a(jid.class, snd.a);
        v34Var.a(hkd.class, wpd.a);
        v34Var.a(bkd.class, bqd.a);
        v34Var.a(okd.class, kqd.a);
        v34Var.a(mkd.class, oqd.a);
        v34Var.a(vld.class, fsd.a);
        v34Var.a(sld.class, lsd.a);
        v34Var.a(zkd.class, uqd.a);
        v34Var.a(tkd.class, crd.a);
        v34Var.a(gld.class, krd.a);
        v34Var.a(dld.class, qrd.a);
        v34Var.a(n2f.class, xce.a);
        v34Var.a(j1f.class, hyd.a);
        v34Var.a(z1f.class, q3e.a);
        v34Var.a(v1f.class, l3e.a);
        v34Var.a(m1f.class, lzd.a);
        v34Var.a(i2f.class, pce.a);
        v34Var.a(b2f.class, jce.a);
        v34Var.a(o2f.class, cde.a);
        v34Var.a(n1f.class, c0e.a);
        v34Var.a(z2f.class, ufe.a);
        v34Var.a(y2f.class, age.a);
        v34Var.a(u2f.class, tfe.a);
        v34Var.a(hze.class, wde.a);
        v34Var.a(cne.class, j0e.a);
        v34Var.a(ioe.class, u1e.a);
        v34Var.a(pge.class, ntd.a);
        v34Var.a(jme.class, xzd.a);
        v34Var.a(mne.class, h1e.a);
        v34Var.a(sle.class, uyd.a);
        v34Var.a(yqe.class, g3e.a);
        v34Var.a(pqe.class, c3e.a);
        v34Var.a(ghd.class, qmd.a);
        v34Var.a(q0f.class, vee.a);
        v34Var.a(a1f.class, hfe.a);
        v34Var.a(x0f.class, afe.a);
        v34Var.a(jge.class, dtd.a);
        v34Var.a(ike.class, zwd.a);
        v34Var.a(bke.class, twd.a);
        v34Var.a(jje.class, swd.a);
        v34Var.a(sre.class, i4e.a);
        v34Var.a(bse.class, p4e.a);
        v34Var.a(tre.class, o4e.a);
        v34Var.a(mjd.class, zod.a);
        v34Var.a(hjd.class, fpd.a);
        v34Var.a(oxe.class, bae.a);
        v34Var.a(zxe.class, qae.a);
        v34Var.a(sxe.class, fae.a);
        v34Var.a(txe.class, pae.a);
        v34Var.a(old.class, wrd.a);
        v34Var.a(jld.class, csd.a);
        v34Var.a(c0f.class, jee.a);
        v34Var.a(yze.class, dee.a);
    }

    @Override
    public final ekc g(Class cls, n23 n23Var) {
        n23Var.getClass();
        return new aw9();
    }

    @Override
    public final Object mo24get() {
        return new lf5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748942;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (yl6.class) {
            yl6.a(context);
        }
    }

    @Override
    public final ekc j(si2 si2Var, n23 n23Var) {
        return mqb.a(this, si2Var, n23Var);
    }

    @Override
    public final boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        return false;
    }

    public final w1f k(ip4 ip4Var) {
        String str = ip4Var.t;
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
                    return new qr((byte) 0);
                case 1:
                    return new pm5();
                case 2:
                    return new um5(null);
                case 3:
                    return new qr((byte) 1);
                case 4:
                    return new pra();
            }
        }
        kr5.i(b00.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(ec2 ec2Var, int i) {
        return false;
    }

    @Override
    public final rob l2() {
        return null;
    }

    @Override
    public final vk5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    ure.a(openRawResource);
                    ure.a(byteArrayOutputStream);
                    pl6 pl6Var = new pl6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = pl6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException(a2f.d("Failed to read resource ", i, ": ", e2.toString()));
        }
    }

    @Override
    public final rk5 newCameraUpdateLatLng(zk5 zk5Var) {
        LatLng latLng = new LatLng(zk5Var.a, zk5Var.b);
        try {
            xid xidVar = uxd.a;
            vye.i(xidVar, "CameraUpdateFactory is not initialized");
            Parcel R = xidVar.R();
            god.b(R, latLng);
            Parcel Q = xidVar.Q(R, 8);
            zl5 T = ws7.T(Q.readStrongBinder());
            Q.recycle();
            return new r15(new t05(T));
        } catch (RemoteException e2) {
            m6d.i(e2);
            return null;
        }
    }

    @Override
    public final rk5 newCameraUpdateLatLngBounds(tk5 tk5Var, int i) {
        LatLngBounds latLngBounds = ((s15) tk5Var).a;
        try {
            xid xidVar = uxd.a;
            vye.i(xidVar, "CameraUpdateFactory is not initialized");
            Parcel R = xidVar.R();
            god.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = xidVar.Q(R, 10);
            zl5 T = ws7.T(Q.readStrongBinder());
            Q.recycle();
            return new r15(new t05(T));
        } catch (RemoteException e2) {
            m6d.i(e2);
            return null;
        }
    }

    @Override
    public final rk5 newCameraUpdateLatLngZoom(zk5 zk5Var, float f2) {
        LatLng latLng = new LatLng(zk5Var.a, zk5Var.b);
        try {
            xid xidVar = uxd.a;
            vye.i(xidVar, "CameraUpdateFactory is not initialized");
            Parcel R = xidVar.R();
            god.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = xidVar.Q(R, 9);
            zl5 T = ws7.T(Q.readStrongBinder());
            Q.recycle();
            return new r15(new t05(T));
        } catch (RemoteException e2) {
            m6d.i(e2);
            return null;
        }
    }

    public final boolean o(ip4 ip4Var) {
        String str = ip4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final sk5 onCreateCircleOptions() {
        e44 e44Var = new e44((byte) 6);
        ?? obj = new Object();
        obj.a = null;
        obj.b = 0.0d;
        obj.c = 10.0f;
        obj.d = -16777216;
        obj.e = 0;
        obj.f = 0.0f;
        obj.h = true;
        obj.n = false;
        obj.r = null;
        e44Var.b = obj;
        return e44Var;
    }

    @Override
    public final uk5 onCreateLatLngBoundsBuilder() {
        hk4 hk4Var = new hk4((byte) 5);
        r06 r06Var = new r06((byte) 0);
        r06Var.b = Double.POSITIVE_INFINITY;
        r06Var.c = Double.NEGATIVE_INFINITY;
        r06Var.d = Double.NaN;
        r06Var.e = Double.NaN;
        hk4Var.b = r06Var;
        return hk4Var;
    }

    @Override
    public final wk5 onCreateMapView(Context context) {
        jm2 jm2Var = new jm2((byte) 6, false);
        jm2Var.b = new st(jm2Var, context);
        return jm2Var;
    }

    @Override
    public final xk5 onCreateMarkerOptions() {
        ui4 ui4Var = new ui4((byte) 5, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        ui4Var.b = obj;
        return ui4Var;
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                kr5.i(ck9.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        kr5.i("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    @Override
    public final boolean w0(ec2 ec2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final Object zza() {
        mf6 mf6Var = zof.n;
        mf6 mf6Var2 = kd1.l;
        vye.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        vye.h(kd1Var);
        vye.e("Must be called from the main thread.");
        return kd1Var.e.a;
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(ec2 ec2Var) {
    }

    @Override
    public final void C0(ec2 ec2Var) {
    }

    @Override
    public final void G(ec2 ec2Var) {
    }

    @Override
    public final void G1(ec2 ec2Var) {
    }

    @Override
    public final void I1(ec2 ec2Var) {
    }

    @Override
    public final void J0(ec2 ec2Var) {
    }

    @Override
    public final void N0(ec2 ec2Var) {
    }

    @Override
    public final void N1(ec2 ec2Var) {
    }

    @Override
    public final void O(ec2 ec2Var) {
    }

    @Override
    public final void Q(ec2 ec2Var) {
    }

    @Override
    public final void T(y57 y57Var) {
    }

    @Override
    public final void U0(ec2 ec2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(ec2 ec2Var) {
    }

    @Override
    public final void a1(ec2 ec2Var) {
    }

    @Override
    public final void d0(y57 y57Var) {
    }

    @Override
    public final void e2(ec2 ec2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(ec2 ec2Var) {
    }

    @Override
    public final void j0(ec2 ec2Var) {
    }

    @Override
    public final void l(ec2 ec2Var) {
    }

    @Override
    public final void m2(ec2 ec2Var) {
    }

    @Override
    public final void n1(v57 v57Var) {
    }

    @Override
    public final void v1(ec2 ec2Var) {
    }

    @Override
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void q1(ec2 ec2Var, int i) {
    }

    @Override
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    @Override
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void f1(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void W(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(ec2 ec2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(ec2 ec2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
