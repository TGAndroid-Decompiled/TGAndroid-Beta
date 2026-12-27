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
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class yhg implements cr9, jn8, b7e, r13, z50, of4, IMapsProvider, kde, pf2, aoe, g60 {
    public static final yhg a = new Object();
    public static final yhg b = new Object();
    public static final yhg c = new Object();
    public static final yhg d = new Object();
    public static final yhg e = new Object();
    public static final yhg f = new Object();
    public static final yhg h = new Object();
    public static final yhg n = new Object();
    public static final yhg r = new Object();
    public static final yhg s = new Object();
    public static final yhg w = new Object();
    public static final yhg x = new Object();
    public static final yhg y = new Object();

    public static in6 d(hn6 hn6Var, re reVar) {
        IOException iOException = (IOException) reVar.c;
        if (iOException instanceof pu5) {
            int i = ((pu5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!hn6Var.e) {
                    if (hn6Var.a(1)) {
                        return new in6(1, 300000L);
                    }
                    if (hn6Var.a(2)) {
                        return new in6(2, 60000L);
                    }
                    return null;
                } else if (hn6Var.a(2)) {
                    return new in6(2, 60000L);
                } else {
                    if (hn6Var.a(1)) {
                        return new in6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long f(re reVar) {
        for (Throwable th = (IOException) reVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof we8) && !(th instanceof FileNotFoundException) && !(th instanceof mu5) && !(th instanceof rn6)) {
                if ((th instanceof hc3) && ((hc3) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((reVar.b - 1) * 1000, 5000);
    }

    public static short l(short s2, short s3) {
        int i;
        int i2 = s2 + 32768;
        int i3 = s3 + 32768;
        int i4 = 65535;
        if (i2 >= 32768 && i3 >= 32768) {
            i = (((i2 + i3) << 1) - ((i2 * i3) / 32768)) - 65535;
        } else {
            i = (i2 * i3) / 32768;
        }
        if (i != 65536) {
            i4 = i;
        }
        return (short) (i4 - 32768);
    }

    @Override
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override
    public final z5e E0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void F0(aha ahaVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void G(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                po6.j(ayb.i(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        po6.j("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final yu8 K1() {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void S() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override
    public final by1 T() {
        return null;
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override
    public final Object a(qv9 qv9Var) {
        return Integer.valueOf(((ieg) qv9Var).b);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        lr6 lr6Var = yqf.H;
        ((zif) ((eth) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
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
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    public final void c(ia4 ia4Var) {
        ia4Var.c(j5h.class, yjg.a);
        ia4Var.c(xch.class, cvg.a);
        ia4Var.c(m5h.class, dkg.a);
        ia4Var.c(a6h.class, nkg.a);
        ia4Var.c(r5h.class, jkg.a);
        ia4Var.c(w5h.class, skg.a);
        ia4Var.c(ny6.class, tfg.a);
        ia4Var.c(m0h.class, nfg.a);
        ia4Var.c(f3h.class, mig.a);
        ia4Var.c(lch.class, ftg.a);
        ia4Var.c(j0h.class, hfg.a);
        ia4Var.c(d0h.class, bfg.a);
        ia4Var.c(l7h.class, hng.a);
        ia4Var.c(scg.class, ahg.a);
        ia4Var.c(n2h.class, nhg.a);
        ia4Var.c(w1h.class, ugg.a);
        ia4Var.c(q7h.class, mng.a);
        ia4Var.c(ach.class, rsg.a);
        ia4Var.c(ech.class, xsg.a);
        ia4Var.c(obh.class, lsg.a);
        ia4Var.c(q6h.class, bmg.a);
        ia4Var.c(ueh.class, cag.a);
        ia4Var.c(w6h.class, hmg.a);
        ia4Var.c(v7h.class, sng.a);
        ia4Var.c(d9h.class, wog.a);
        ia4Var.c(u8h.class, qog.a);
        ia4Var.c(k8h.class, jog.a);
        ia4Var.c(v9h.class, upg.a);
        ia4Var.c(y9h.class, aqg.a);
        ia4Var.c(fah.class, mqg.a);
        ia4Var.c(bah.class, gqg.a);
        ia4Var.c(n6h.class, wlg.a);
        ia4Var.c(iah.class, rqg.a);
        ia4Var.c(lah.class, vqg.a);
        ia4Var.c(oah.class, zqg.a);
        ia4Var.c(sah.class, frg.a);
        ia4Var.c(kbh.class, dsg.a);
        ia4Var.c(hbh.class, isg.a);
        ia4Var.c(r9h.class, apg.a);
        ia4Var.c(g4h.class, qjg.a);
        ia4Var.c(k9h.class, ipg.a);
        ia4Var.c(g9h.class, epg.a);
        ia4Var.c(o9h.class, npg.a);
        ia4Var.c(gch.class, btg.a);
        ia4Var.c(gdh.class, vvg.a);
        ia4Var.c(pxg.class, tbg.a);
        ia4Var.c(hxg.class, ebg.a);
        ia4Var.c(dxg.class, xag.a);
        ia4Var.c(lxg.class, kbg.a);
        ia4Var.c(wxg.class, ecg.a);
        ia4Var.c(uxg.class, ybg.a);
        ia4Var.c(ayg.class, kcg.a);
        ia4Var.c(dyg.class, pcg.a);
        ia4Var.c(xyg.class, wdg.a);
        ia4Var.c(fzg.class, beg.a);
        ia4Var.c(izg.class, feg.a);
        ia4Var.c(x3g.class, h9g.a);
        ia4Var.c(e4g.class, s9g.a);
        ia4Var.c(a4g.class, m9g.a);
        ia4Var.c(p3h.class, ejg.a);
        ia4Var.c(x0h.class, agg.a);
        ia4Var.c(w9.class, o4g.a);
        ia4Var.c(wxf.class, v4g.a);
        ia4Var.c(n1h.class, kgg.a);
        ia4Var.c(kyf.class, n5g.a);
        ia4Var.c(fyf.class, t5g.a);
        ia4Var.c(j0g.class, t6g.a);
        ia4Var.c(b0g.class, z6g.a);
        ia4Var.c(uyf.class, z5g.a);
        ia4Var.c(pyf.class, g6g.a);
        ia4Var.c(k1g.class, e7g.a);
        ia4Var.c(y0g.class, i7g.a);
        ia4Var.c(x1g.class, n7g.a);
        ia4Var.c(r1g.class, r7g.a);
        ia4Var.c(s3g.class, a9g.a);
        ia4Var.c(m3g.class, e9g.a);
        ia4Var.c(h2g.class, w7g.a);
        ia4Var.c(d2g.class, b8g.a);
        ia4Var.c(s2g.class, g8g.a);
        ia4Var.c(o2g.class, k8g.a);
        ia4Var.c(zdh.class, eug.a);
        ia4Var.c(idh.class, fgg.a);
        ia4Var.c(rdh.class, olg.a);
        ia4Var.c(pdh.class, jlg.a);
        ia4Var.c(kdh.class, ihg.a);
        ia4Var.c(wdh.class, xtg.a);
        ia4Var.c(udh.class, utg.a);
        ia4Var.c(deh.class, kug.a);
        ia4Var.c(ndh.class, sig.a);
        ia4Var.c(leh.class, ewg.a);
        ia4Var.c(ieh.class, jwg.a);
        ia4Var.c(feh.class, bwg.a);
        ia4Var.c(mch.class, oug.a);
        ia4Var.c(j3h.class, yig.a);
        ia4Var.c(l4h.class, ujg.a);
        ia4Var.c(xwg.class, iag.a);
        ia4Var.c(r2h.class, fig.a);
        ia4Var.c(c4h.class, jjg.a);
        ia4Var.c(r1h.class, pgg.a);
        ia4Var.c(j6h.class, dlg.a);
        ia4Var.c(e6h.class, ykg.a);
        ia4Var.c(qxf.class, k4g.a);
        ia4Var.c(adh.class, ivg.a);
        ia4Var.c(fdh.class, rvg.a);
        ia4Var.c(cdh.class, nvg.a);
        ia4Var.c(swg.class, v9g.a);
        ia4Var.c(xzg.class, ueg.a);
        ia4Var.c(tzg.class, qeg.a);
        ia4Var.c(nzg.class, meg.a);
        ia4Var.c(z6h.class, nmg.a);
        ia4Var.c(xwb.class, dng.a);
        ia4Var.c(d7h.class, tmg.a);
        ia4Var.c(xzf.class, k6g.a);
        ia4Var.c(rzf.class, o6g.a);
        ia4Var.c(vah.class, krg.a);
        ia4Var.c(gbh.class, zrg.a);
        ia4Var.c(zah.class, prg.a);
        ia4Var.c(dbh.class, urg.a);
        ia4Var.c(f3g.class, p8g.a);
        ia4Var.c(z2g.class, t8g.a);
        ia4Var.c(rch.class, xug.a);
        ia4Var.c(och.class, sug.a);
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final int e(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748838;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(l(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override
    public final boolean i() {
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
        synchronized (my6.class) {
            my6.a(context);
        }
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override
    public final int k(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        return false;
    }

    @Override
    public final rpd l2() {
        return null;
    }

    @Override
    public final yv5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    cxg.a(openRawResource);
                    cxg.a(byteArrayOutputStream);
                    dy6 dy6Var = new dy6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = dy6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    public final java.lang.Object m(java.util.List r6, defpackage.oc3 r7, defpackage.q13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yhg.m(java.util.List, oc3, q13):java.lang.Object");
    }

    @Override
    public final uv5 newCameraUpdateLatLng(cw5 cw5Var) {
        LatLng latLng = new LatLng(cw5Var.a, cw5Var.b);
        try {
            inf infVar = z2g.a;
            g4h.i(infVar, "CameraUpdateFactory is not initialized");
            Parcel R = infVar.R();
            qsf.b(R, latLng);
            Parcel Q = infVar.Q(R, 8);
            cx5 T = v68.T(Q.readStrongBinder());
            Q.recycle();
            return new ic5(new mm0(T, (byte) 1));
        } catch (RemoteException e2) {
            yaf.j(e2);
            return null;
        }
    }

    @Override
    public final uv5 newCameraUpdateLatLngBounds(wv5 wv5Var, int i) {
        LatLngBounds latLngBounds = ((jc5) wv5Var).a;
        try {
            inf infVar = z2g.a;
            g4h.i(infVar, "CameraUpdateFactory is not initialized");
            Parcel R = infVar.R();
            qsf.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = infVar.Q(R, 10);
            cx5 T = v68.T(Q.readStrongBinder());
            Q.recycle();
            return new ic5(new mm0(T, (byte) 1));
        } catch (RemoteException e2) {
            yaf.j(e2);
            return null;
        }
    }

    @Override
    public final uv5 newCameraUpdateLatLngZoom(cw5 cw5Var, float f2) {
        LatLng latLng = new LatLng(cw5Var.a, cw5Var.b);
        try {
            inf infVar = z2g.a;
            g4h.i(infVar, "CameraUpdateFactory is not initialized");
            Parcel R = infVar.R();
            qsf.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = infVar.Q(R, 9);
            cx5 T = v68.T(Q.readStrongBinder());
            Q.recycle();
            return new ic5(new mm0(T, (byte) 1));
        } catch (RemoteException e2) {
            yaf.j(e2);
            return null;
        }
    }

    @Override
    public final xne o(Class cls, x63 x63Var) {
        x63Var.getClass();
        return new mba();
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final vv5 onCreateCircleOptions() {
        bl3 bl3Var = new bl3((byte) 9, false);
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
        bl3Var.b = obj;
        return bl3Var;
    }

    @Override
    public final xv5 onCreateLatLngBoundsBuilder() {
        zo4 zo4Var = new zo4((byte) 6, false);
        lc6 lc6Var = new lc6((byte) 0);
        lc6Var.b = Double.POSITIVE_INFINITY;
        lc6Var.c = Double.NEGATIVE_INFINITY;
        lc6Var.d = Double.NaN;
        lc6Var.e = Double.NaN;
        zo4Var.b = lc6Var;
        return zo4Var;
    }

    @Override
    public final zv5 onCreateMapView(Context context) {
        jq2 jq2Var = new jq2((byte) 8, false);
        jq2Var.b = new pga(jq2Var, context);
        return jq2Var;
    }

    @Override
    public final aw5 onCreateMarkerOptions() {
        hk3 hk3Var = new hk3((byte) 13, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        hk3Var.b = obj;
        return hk3Var;
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final xne s(sm2 sm2Var, x63 x63Var) {
        return ayb.a(this, sm2Var, x63Var);
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void S0() {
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
    public final void q0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void B(wf2 wf2Var) {
    }

    @Override
    public final void D0(wf2 wf2Var) {
    }

    @Override
    public final void F(wf2 wf2Var) {
    }

    @Override
    public final void H1(wf2 wf2Var) {
    }

    @Override
    public final void J1(wf2 wf2Var) {
    }

    @Override
    public final void L0(wf2 wf2Var) {
    }

    @Override
    public final void P(wf2 wf2Var) {
    }

    @Override
    public final void P1(wf2 wf2Var) {
    }

    @Override
    public final void Q0(wf2 wf2Var) {
    }

    @Override
    public final void R(wf2 wf2Var) {
    }

    @Override
    public final void T0(wf2 wf2Var) {
    }

    @Override
    public final void U(vh7 vh7Var) {
    }

    @Override
    public final void W0(wf2 wf2Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void Z0(wf2 wf2Var) {
    }

    @Override
    public final void e0(vh7 vh7Var) {
    }

    @Override
    public final void e2(wf2 wf2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g1(wf2 wf2Var) {
    }

    @Override
    public final void i0(wf2 wf2Var) {
    }

    @Override
    public final void m1(sh7 sh7Var) {
    }

    @Override
    public final void m2(wf2 wf2Var) {
    }

    @Override
    public final void n(wf2 wf2Var) {
    }

    @Override
    public final void w1(wf2 wf2Var) {
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void c2(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void f1(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void p0(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
