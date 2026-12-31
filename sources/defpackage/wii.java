package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.Trace;
import android.text.Editable;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import org.telegram.messenger.IMapsProvider;
import org.xml.sax.Attributes;
public final class wii implements ar2, l23, fe9, q9f, ddh, r25, vy1, q25, ofa, m50, y94, IMapsProvider, re4, nq6 {
    public static wii b;
    public final byte a;
    public static final wii c = new wii((byte) 1);
    public static final wii d = new wii((byte) 2);
    public static final wii e = new wii((byte) 3);
    public static final wii f = new wii((byte) 4);
    public static final wii h = new wii((byte) 5);
    public static final wii n = new wii((byte) 6);
    public static final wii r = new wii((byte) 7);
    public static final wii s = new wii((byte) 8);
    public static final wii w = new wii((byte) 9);
    public static final wii x = new wii((byte) 10);
    public static final wii y = new wii((byte) 11);
    public static final wii H = new wii((byte) 12);
    public static final wii I = new wii((byte) 13);

    public wii() {
        this.a = (byte) 25;
        new TreeMap(String.CASE_INSENSITIVE_ORDER).clear();
    }

    public static MediaCodec f(sq sqVar) {
        String str = ((sq6) sqVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    public static xea h(hsi hsiVar) {
        return new xea(System.currentTimeMillis() + 3600000, new d50(8), new g20(true, false, false), 10.0d, 1.2d, 60);
    }

    public static ox2 m(Editable editable, int i) {
        Object[] objArr = (ox2[]) editable.getSpans(0, editable.length(), ox2.class);
        if (objArr.length != 0) {
            for (int length = objArr.length; length > 0; length--) {
                int i2 = length - 1;
                if (editable.getSpanFlags(objArr[i2]) == 17) {
                    ox2 ox2Var = objArr[i2];
                    if (ox2Var.a == i) {
                        return ox2Var;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static boolean o(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = nx2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new pn(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), pn.class);
                if (spans.length != 0) {
                    int length = spans.length;
                    while (true) {
                        if (length <= 0) {
                            break;
                        }
                        int i = length - 1;
                        if (editable.getSpanFlags(spans[i]) == 17) {
                            obj = spans[i];
                            break;
                        }
                        length--;
                    }
                }
                Object obj2 = (pn) obj;
                if (obj2 != null) {
                    int spanStart = editable.getSpanStart(obj2);
                    editable.removeSpan(obj2);
                    if (spanStart != editable.length()) {
                        editable.setSpan(obj2, spanStart, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
            }
            return false;
        } else if (str.equals("spoiler")) {
            if (z) {
                editable.setSpan(new ox2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object m = m(editable, 0);
            if (m != null) {
                int spanStart2 = editable.getSpanStart(m);
                editable.removeSpan(m);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(m, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else if (str.equals("pre")) {
            if (z) {
                String a2 = nx2.a("language", attributes);
                if (a2 == null) {
                    a2 = nx2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = nx2.a("lng", attributes);
                }
                editable.setSpan(new ox2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object m2 = m(editable, 1);
            if (m2 != null) {
                int spanStart3 = editable.getSpanStart(m2);
                editable.removeSpan(m2);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(m2, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else {
            int i2 = 3;
            if (str.equals("blockquote")) {
                if (z) {
                    String a3 = nx2.a("class", attributes);
                    if (nx2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                        z2 = true;
                    }
                    if (!z2) {
                        i2 = 2;
                    }
                    editable.setSpan(new ox2(i2), editable.length(), editable.length(), 17);
                    return true;
                }
                ox2[] ox2VarArr = (ox2[]) editable.getSpans(0, editable.length(), ox2.class);
                for (int length2 = ox2VarArr.length - 1; length2 >= 0; length2--) {
                    ox2 ox2Var = ox2VarArr[length2];
                    if (editable.getSpanFlags(ox2Var) == 17 && ((b2 = ox2Var.a) == 2 || b2 == 3)) {
                        obj = ox2Var;
                        break;
                    }
                }
                if (obj != null) {
                    int spanStart4 = editable.getSpanStart(obj);
                    editable.removeSpan(obj);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(obj, spanStart4, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
                return false;
            }
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new ox2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object m3 = m(editable, 3);
                if (m3 != null) {
                    int spanStart5 = editable.getSpanStart(m3);
                    editable.removeSpan(m3);
                    if (spanStart5 != editable.length()) {
                        editable.setSpan(m3, spanStart5, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public static synchronized void p() {
        synchronized (wii.class) {
            if (b == null) {
                b = new wii((byte) 0);
            }
        }
    }

    @Override
    public final m8f D1(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final khd L() {
        return null;
    }

    @Override
    public final boolean M0() {
        return false;
    }

    @Override
    public final void O0() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void S1(a3a a3aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final nu1 X() {
        return null;
    }

    @Override
    public final oq6 a(sq sqVar) {
        int i;
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = f(sqVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) sqVar.d;
            if (surface == null && ((sq6) sqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i = 8;
            } else {
                i = 0;
            }
            mediaCodec.configure((MediaFormat) sqVar.b, surface, (MediaCrypto) sqVar.e, i);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new wjb(mediaCodec, (hm6) sqVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ii6 ii6Var = psg.H;
        pkg pkgVar = (pkg) ((qui) obj).k();
        pkgVar.W(pkgVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final String c() {
        return null;
    }

    @Override
    public final xea d(hsi hsiVar, JSONObject jSONObject) {
        return h(hsiVar);
    }

    public final void e(v44 v44Var) {
        v44Var.a(qvh.class, y7h.a);
        v44Var.a(j6i.class, mkh.a);
        v44Var.a(rvh.class, c8h.a);
        v44Var.a(jwh.class, n8h.a);
        v44Var.a(xvh.class, m8h.a);
        v44Var.a(fwh.class, w8h.a);
        v44Var.a(vqh.class, v3h.a);
        v44Var.a(sqh.class, r3h.a);
        v44Var.a(ssh.class, y5h.a);
        v44Var.a(b5i.class, dih.a);
        v44Var.a(rqh.class, l3h.a);
        v44Var.a(jqh.class, f3h.a);
        v44Var.a(byh.class, sah.a);
        v44Var.a(i9i.class, g5h.a);
        v44Var.a(zrh.class, s5h.a);
        v44Var.a(trh.class, a5h.a);
        v44Var.a(cyh.class, abh.a);
        v44Var.a(o4i.class, ohh.a);
        v44Var.a(p4i.class, thh.a);
        v44Var.a(j4i.class, hhh.a);
        v44Var.a(axh.class, y9h.a);
        v44Var.a(d9i.class, jzg.a);
        v44Var.a(ixh.class, dah.a);
        v44Var.a(kyh.class, fbh.a);
        v44Var.a(yyh.class, qbh.a);
        v44Var.a(qyh.class, obh.a);
        v44Var.a(pyh.class, gbh.a);
        v44Var.a(v1i.class, hdh.a);
        v44Var.a(w1i.class, mdh.a);
        v44Var.a(k2i.class, ydh.a);
        v44Var.a(f2i.class, sdh.a);
        v44Var.a(zwh.class, u9h.a);
        v44Var.a(l2i.class, deh.a);
        v44Var.a(v2i.class, kfh.a);
        v44Var.a(a3i.class, pfh.a);
        v44Var.a(b3i.class, zfh.a);
        v44Var.a(a4i.class, vgh.a);
        v44Var.a(z3i.class, bhh.a);
        v44Var.a(q1i.class, wbh.a);
        v44Var.a(vth.class, m7h.a);
        v44Var.a(q0i.class, sch.a);
        v44Var.a(nzh.class, lch.a);
        v44Var.a(g1i.class, ych.a);
        v44Var.a(w4i.class, yhh.a);
        v44Var.a(v6i.class, ilh.a);
        v44Var.a(knh.class, h0h.a);
        v44Var.a(xmh.class, xzg.a);
        v44Var.a(rmh.class, uzg.a);
        v44Var.a(cnh.class, d0h.a);
        v44Var.a(am2.class, l1h.a);
        v44Var.a(pnh.class, f1h.a);
        v44Var.a(aoh.class, p1h.a);
        v44Var.a(loh.class, x1h.a);
        v44Var.a(qoh.class, c2h.a);
        v44Var.a(uoh.class, g2h.a);
        v44Var.a(eph.class, m2h.a);
        v44Var.a(zrg.class, ryg.a);
        v44Var.a(lsg.class, zyg.a);
        v44Var.a(esg.class, xyg.a);
        v44Var.a(cth.class, a7h.a);
        v44Var.a(arh.class, c4h.a);
        v44Var.a(wng.class, usg.a);
        v44Var.a(ong.class, zsg.a);
        v44Var.a(hrh.class, n4h.a);
        v44Var.a(hog.class, etg.a);
        v44Var.a(cog.class, jtg.a);
        v44Var.a(ypg.class, nvg.a);
        v44Var.a(spg.class, tvg.a);
        v44Var.a(qog.class, ntg.a);
        v44Var.a(log.class, ttg.a);
        v44Var.a(hqg.class, xvg.a);
        v44Var.a(bqg.class, cwg.a);
        v44Var.a(pqg.class, lwg.a);
        v44Var.a(nqg.class, pwg.a);
        v44Var.a(wrg.class, fyg.a);
        v44Var.a(trg.class, lyg.a);
        v44Var.a(arg.class, vwg.a);
        v44Var.a(uqg.class, cxg.a);
        v44Var.a(hrg.class, kxg.a);
        v44Var.a(erg.class, qxg.a);
        v44Var.a(i8i.class, wih.a);
        v44Var.a(d7i.class, g4h.a);
        v44Var.a(u7i.class, p9h.a);
        v44Var.a(q7i.class, k9h.a);
        v44Var.a(h7i.class, l5h.a);
        v44Var.a(d8i.class, oih.a);
        v44Var.a(v7i.class, iih.a);
        v44Var.a(j8i.class, bjh.a);
        v44Var.a(i7i.class, c6h.a);
        v44Var.a(v8i.class, rlh.a);
        v44Var.a(u8i.class, xlh.a);
        v44Var.a(q8i.class, qlh.a);
        v44Var.a(c5i.class, tjh.a);
        v44Var.a(xsh.class, j6h.a);
        v44Var.a(duh.class, t7h.a);
        v44Var.a(mmh.class, ozg.a);
        v44Var.a(esh.class, x5h.a);
        v44Var.a(hth.class, g7h.a);
        v44Var.a(nrh.class, t4h.a);
        v44Var.a(twh.class, f9h.a);
        v44Var.a(kwh.class, b9h.a);
        v44Var.a(ing.class, rsg.a);
        v44Var.a(k6i.class, skh.a);
        v44Var.a(u6i.class, elh.a);
        v44Var.a(r6i.class, xkh.a);
        v44Var.a(gmh.class, dzg.a);
        v44Var.a(dqh.class, y2h.a);
        v44Var.a(wph.class, s2h.a);
        v44Var.a(fph.class, r2h.a);
        v44Var.a(nxh.class, hah.a);
        v44Var.a(wxh.class, oah.a);
        v44Var.a(oxh.class, nah.a);
        v44Var.a(npg.class, avg.a);
        v44Var.a(ipg.class, gvg.a);
        v44Var.a(bp6.class, agh.a);
        v44Var.a(u3i.class, pgh.a);
        v44Var.a(n3i.class, egh.a);
        v44Var.a(o3i.class, ogh.a);
        v44Var.a(prg.class, wxg.a);
        v44Var.a(krg.class, cyg.a);
        v44Var.a(x5i.class, gkh.a);
        v44Var.a(t5i.class, akh.a);
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final void g(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i >= i2) {
            if (i3 != 1 && i3 != 2) {
                qf6.j(loa.k(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
                return;
            }
            int remaining = shortBuffer.remaining() / i3;
            int ceil = (int) Math.ceil((i2 / i) * remaining);
            int i4 = remaining - ceil;
            float f2 = ceil;
            float f3 = f2 / f2;
            float f4 = i4;
            float f5 = f4 / f4;
            while (ceil > 0 && i4 > 0) {
                if (f3 >= f5) {
                    shortBuffer2.put(shortBuffer.get());
                    if (i3 == 2) {
                        shortBuffer2.put(shortBuffer.get());
                    }
                    ceil--;
                    f3 = ceil / f2;
                } else {
                    shortBuffer.position(shortBuffer.position() + i3);
                    i4--;
                    f5 = i4 / f4;
                }
            }
            return;
        }
        qf6.j("Illegal use of DownsampleAudioResampler");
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
    public final void initializeMaps(Context context) {
        synchronized (ap6.class) {
            ap6.a(context);
        }
    }

    public final java.lang.Object l(java.io.FileOutputStream r10, defpackage.hx2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wii.l(java.io.FileOutputStream, hx2):java.lang.Object");
    }

    @Override
    public final fn5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    wzh.a(openRawResource);
                    wzh.a(byteArrayOutputStream);
                    to6 to6Var = new to6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = to6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final bn5 newCameraUpdateLatLng(jn5 jn5Var) {
        LatLng latLng = new LatLng(jn5Var.a, jn5Var.b);
        try {
            zog zogVar = u5h.a;
            z6i.i(zogVar, "CameraUpdateFactory is not initialized");
            Parcel R = zogVar.R();
            hug.b(R, latLng);
            Parcel Q = zogVar.Q(R, 8);
            jo5 T = nw7.T(Q.readStrongBinder());
            Q.recycle();
            return new m55(new dig(T));
        } catch (RemoteException e2) {
            scg.j(e2);
            return null;
        }
    }

    @Override
    public final bn5 newCameraUpdateLatLngBounds(dn5 dn5Var, int i) {
        LatLngBounds latLngBounds = ((n55) dn5Var).a;
        try {
            zog zogVar = u5h.a;
            z6i.i(zogVar, "CameraUpdateFactory is not initialized");
            Parcel R = zogVar.R();
            hug.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = zogVar.Q(R, 10);
            jo5 T = nw7.T(Q.readStrongBinder());
            Q.recycle();
            return new m55(new dig(T));
        } catch (RemoteException e2) {
            scg.j(e2);
            return null;
        }
    }

    @Override
    public final bn5 newCameraUpdateLatLngZoom(jn5 jn5Var, float f2) {
        LatLng latLng = new LatLng(jn5Var.a, jn5Var.b);
        try {
            zog zogVar = u5h.a;
            z6i.i(zogVar, "CameraUpdateFactory is not initialized");
            Parcel R = zogVar.R();
            hug.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = zogVar.Q(R, 9);
            jo5 T = nw7.T(Q.readStrongBinder());
            Q.recycle();
            return new m55(new dig(T));
        } catch (RemoteException e2) {
            scg.j(e2);
            return null;
        }
    }

    @Override
    public final cn5 onCreateCircleOptions() {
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
    public final en5 onCreateLatLngBoundsBuilder() {
        ej4 ej4Var = new ej4((byte) 6);
        f36 f36Var = new f36((byte) 0);
        f36Var.b = Double.POSITIVE_INFINITY;
        f36Var.c = Double.NEGATIVE_INFINITY;
        f36Var.d = Double.NaN;
        f36Var.e = Double.NaN;
        ej4Var.b = f36Var;
        return ej4Var;
    }

    @Override
    public final gn5 onCreateMapView(Context context) {
        hm2 hm2Var = new hm2((byte) 9, false);
        hm2Var.b = new o2a(hm2Var, context);
        return hm2Var;
    }

    @Override
    public final hn5 onCreateMarkerOptions() {
        lh3 lh3Var = new lh3((byte) 10, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        lh3Var.b = obj;
        return lh3Var;
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        switch (this.a) {
            case 1:
                Object l = hm2Var.l(new k59(a76.class, Executor.class));
                l.getClass();
                return new v64((Executor) l);
            default:
                return new w6h((xj7) hm2Var.b(xj7.class));
        }
    }

    @Override
    public final int q0() {
        return 0;
    }

    @Override
    public final int r() {
        return 0;
    }

    @Override
    public final e0d r0() {
        return null;
    }

    @Override
    public final boolean s0(long j) {
        return false;
    }

    @Override
    public final bnc t() {
        return null;
    }

    @Override
    public final boolean v0() {
        return false;
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final Object zza() {
        ii6 ii6Var = rui.n;
        ii6 ii6Var2 = ke1.l;
        z6i.e("Must be called from the main thread.");
        ke1 ke1Var = ke1.n;
        z6i.h(ke1Var);
        z6i.e("Must be called from the main thread.");
        return ke1Var.e.a;
    }

    public wii(byte b2) {
        this.a = b2;
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void D() {
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void P0() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void e1() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void f1() {
    }

    @Override
    public final void g1() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void l0() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void z0() {
    }

    @Override
    public final void E(t25 t25Var) {
    }

    @Override
    public final void L0(CharSequence charSequence) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void X0(int i) {
    }

    @Override
    public final void a1(boolean z) {
    }

    @Override
    public final void m0(int i) {
    }

    @Override
    public final void v(float f2) {
    }

    @Override
    public final void z(boolean z) {
    }

    @Override
    public final void F(t25 t25Var, long j) {
    }

    @Override
    public final void N(float f2, int i) {
    }

    @Override
    public final void H0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void K(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void c1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
