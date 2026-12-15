package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class yhf implements et2, OnFailureListener, edc, d97, h31, f6a, r40, db4, ys6, sd2, led, z59, w68, zl2 {
    public static yhf b;
    public final byte a;
    public static final yhf c = new yhf((byte) 1);
    public static final yhf d = new yhf((byte) 2);
    public static final yhf e = new yhf((byte) 3);
    public static final yhf f = new yhf((byte) 4);
    public static final yhf h = new yhf((byte) 5);
    public static final yhf n = new yhf((byte) 6);
    public static final yhf r = new yhf((byte) 7);
    public static final yhf s = new yhf((byte) 8);
    public static final yhf w = new yhf((byte) 9);
    public static final yhf x = new yhf((byte) 10);
    public static final yhf y = new yhf((byte) 11);
    public static final yhf E = new yhf((byte) 12);

    public yhf(Context context) {
        this.a = (byte) 29;
    }

    public static void G3(JsonReader jsonReader, vu5 vu5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                dcb dcbVar = null;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    if (nextName.equals("BASE-ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str = jsonReader.nextString();
                    } else if (nextName.equals("ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str2 = jsonReader.nextString();
                    } else if (nextName.equals("URI-REPLACEMENT") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                        jsonReader.beginObject();
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        String str3 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            if (nextName2.equals("HOST") && jsonReader.peek().equals(JsonToken.STRING)) {
                                str3 = jsonReader.nextString();
                                if (str3.isEmpty()) {
                                    throw v68.c("The HOST string is present but empty");
                                }
                            } else if (nextName2.equals("PARAMS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName3 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap.put(nextName3, jsonReader.nextString());
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-VARIANT-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap2.put(nextName4, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-RENDITION-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap3.put(nextName5, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        dcbVar = new dcb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (dcbVar != null) {
                            vu5Var.c(new ccb(str, str2, dcbVar));
                            z = true;
                        } else {
                            throw v68.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw v68.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw v68.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw v68.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void H3(JsonReader jsonReader, vu5 vu5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    vu5Var.c(nextString);
                } else {
                    throw v68.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw v68.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void M3() {
        synchronized (yhf.class) {
            if (b == null) {
                b = new yhf((byte) 0);
            }
        }
    }

    public static byte[] l3(yu5 yu5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(yu5Var.size());
        Iterator<E> it = yu5Var.iterator();
        while (it.hasNext()) {
            h73 h73Var = (h73) it.next();
            Bundle a = h73Var.a();
            Bitmap bitmap = h73Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                k7f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(h73.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(a);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static zg6 u3(yg6 yg6Var, qd qdVar) {
        IOException iOException = (IOException) qdVar.c;
        if (iOException instanceof wo5) {
            int i = ((wo5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!yg6Var.e) {
                    if (yg6Var.a(1)) {
                        return new zg6(1, 300000L);
                    }
                    if (yg6Var.a(2)) {
                        return new zg6(2, 60000L);
                    }
                    return null;
                } else if (yg6Var.a(2)) {
                    return new zg6(2, 60000L);
                } else {
                    if (yg6Var.a(1)) {
                        return new zg6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long w3(qd qdVar) {
        for (Throwable th = (IOException) qdVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof v68) && !(th instanceof FileNotFoundException) && !(th instanceof to5) && !(th instanceof ih6)) {
                if ((th instanceof fa3) && ((fa3) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((qdVar.b - 1) * 1000, 5000);
    }

    public static short x3(short s2, short s3) {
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
    public final boolean A1(ab7 ab7Var) {
        byte b2 = this.a;
        return ds1.a(ab7Var);
    }

    @Override
    public final void B(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final gwb B2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void C() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void D0() {
        byte b2 = this.a;
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void E(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E1(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object l = mo2Var.l(new m99(ba6.class, Executor.class));
                l.getClass();
                return new n84((Executor) l);
            default:
                ArrayList arrayList = new ArrayList(mo2Var.H(mjd.class));
                j7f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, s07.e);
                return new vle((Context) mo2Var.a(Context.class), (mjd) arrayList.get(0));
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean I(k87 k87Var) {
        return false;
    }

    @Override
    public final int I0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void I1(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final void K(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void L1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean N0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean P() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean R() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void R0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void U(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(x3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int W() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void W1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void X(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final xm8 Y1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Z(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final qw1 a0() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void b0(ab7 ab7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void b1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean b2(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long c() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void c2(yd2 yd2Var, hc8 hc8Var) {
        byte b2 = this.a;
    }

    @Override
    public final long d() {
        throw new NoSuchElementException();
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int d1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final void d2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void e0(int i) {
        byte b2 = this.a;
    }

    @Override
    public final String e1(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    public final void f(m64 m64Var) {
        m64Var.a(v1f.class, ace.a);
        m64Var.a(fcf.class, iqe.a);
        m64Var.a(d2f.class, ece.a);
        m64Var.a(h3f.class, nce.a);
        m64Var.a(s2f.class, jce.a);
        m64Var.a(a3f.class, uce.a);
        m64Var.a(wwe.class, z6e.a);
        m64Var.a(swe.class, t6e.a);
        m64Var.a(wze.class, tae.a);
        m64Var.a(cbf.class, noe.a);
        m64Var.a(mwe.class, m6e.a);
        m64Var.a(gwe.class, i6e.a);
        m64Var.a(w4f.class, nfe.a);
        m64Var.a(vef.class, m9e.a);
        m64Var.a(ize.class, eae.a);
        m64Var.a(sye.class, g9e.a);
        m64Var.a(c5f.class, sfe.a);
        m64Var.a(raf.class, yne.a);
        m64Var.a(uaf.class, eoe.a);
        m64Var.a(maf.class, tne.a);
        m64Var.a(y3f.class, wde.a);
        m64Var.a(ref.class, i2e.a);
        m64Var.a(e4f.class, cee.a);
        m64Var.a(m6f.class, kie.a);
        m64Var.a(a7f.class, bje.a);
        m64Var.a(x6f.class, vie.a);
        m64Var.a(r6f.class, oie.a);
        m64Var.a(w8f.class, cle.a);
        m64Var.a(a9f.class, hle.a);
        m64Var.a(h9f.class, hme.a);
        m64Var.a(e9f.class, ame.a);
        m64Var.a(s3f.class, pde.a);
        m64Var.a(m9f.class, nme.a);
        m64Var.a(r9f.class, tme.a);
        m64Var.a(v9f.class, zme.a);
        m64Var.a(y9f.class, ene.a);
        m64Var.a(iaf.class, lne.a);
        m64Var.a(eaf.class, pne.a);
        m64Var.a(t8f.class, eke.a);
        m64Var.a(c1f.class, qbe.a);
        m64Var.a(m8f.class, oke.a);
        m64Var.a(g8f.class, jke.a);
        m64Var.a(n8f.class, uke.a);
        m64Var.a(yaf.class, ioe.a);
        m64Var.a(zcf.class, ese.a);
        m64Var.a(hue.class, d4e.a);
        m64Var.a(vte.class, q3e.a);
        m64Var.a(pte.class, k3e.a);
        m64Var.a(bue.class, v3e.a);
        m64Var.a(que.class, m4e.a);
        m64Var.a(mue.class, i4e.a);
        m64Var.a(uue.class, p4e.a);
        m64Var.a(ave.class, s4e.a);
        m64Var.a(fve.class, y4e.a);
        m64Var.a(kve.class, e5e.a);
        m64Var.a(pve.class, l5e.a);
        m64Var.a(dud.class, p1e.a);
        m64Var.a(pud.class, y1e.a);
        m64Var.a(iud.class, s1e.a);
        m64Var.a(s0f.class, hbe.a);
        m64Var.a(axe.class, g7e.a);
        m64Var.a(tod.class, yud.a);
        m64Var.a(qod.class, dvd.a);
        m64Var.a(jye.class, h8e.a);
        m64Var.a(lpd.class, hvd.a);
        m64Var.a(bpd.class, mvd.a);
        m64Var.a(tqd.class, qxd.a);
        m64Var.a(oqd.class, wxd.a);
        m64Var.a(zpd.class, qvd.a);
        m64Var.a(rpd.class, wvd.a);
        m64Var.a(msd.class, zyd.a);
        m64Var.a(gsd.class, hzd.a);
        m64Var.a(etd.class, b0e.a);
        m64Var.a(ysd.class, h0e.a);
        m64Var.a(aud.class, e1e.a);
        m64Var.a(xtd.class, i1e.a);
        m64Var.a(ltd.class, k0e.a);
        m64Var.a(itd.class, q0e.a);
        m64Var.a(ttd.class, w0e.a);
        m64Var.a(otd.class, z0e.a);
        m64Var.a(aef.class, epe.a);
        m64Var.a(cdf.class, m7e.a);
        m64Var.a(rdf.class, mde.a);
        m64Var.a(ndf.class, gde.a);
        m64Var.a(gdf.class, s9e.a);
        m64Var.a(wdf.class, yoe.a);
        m64Var.a(tdf.class, toe.a);
        m64Var.a(def.class, jpe.a);
        m64Var.a(kdf.class, yae.a);
        m64Var.a(oef.class, rse.a);
        m64Var.a(mef.class, vse.a);
        m64Var.a(gef.class, lse.a);
        m64Var.a(gbf.class, rpe.a);
        m64Var.a(n0f.class, cbe.a);
        m64Var.a(g1f.class, vbe.a);
        m64Var.a(ite.class, n2e.a);
        m64Var.a(mze.class, iae.a);
        m64Var.a(y0f.class, lbe.a);
        m64Var.a(nye.class, o8e.a);
        m64Var.a(sxe.class, u7e.a);
        m64Var.a(zxe.class, y7e.a);
        m64Var.a(pxe.class, r7e.a);
        m64Var.a(fye.class, d8e.a);
        m64Var.a(o3f.class, bde.a);
        m64Var.a(i3f.class, yce.a);
        m64Var.a(mod.class, vud.a);
        m64Var.a(qcf.class, cre.a);
        m64Var.a(wcf.class, nre.a);
        m64Var.a(tcf.class, hre.a);
        m64Var.a(dte.class, c2e.a);
        m64Var.a(dwe.class, b6e.a);
        m64Var.a(yve.class, x5e.a);
        m64Var.a(uve.class, r5e.a);
        m64Var.a(g4f.class, ree.a);
        m64Var.a(s4f.class, efe.a);
        m64Var.a(m4f.class, yee.a);
        m64Var.a(kqd.class, dxd.a);
        m64Var.a(fqd.class, jxd.a);
        m64Var.a(i5f.class, yfe.a);
        m64Var.a(w5f.class, qhe.a);
        m64Var.a(m5f.class, ege.a);
        m64Var.a(r5f.class, jge.a);
        m64Var.a(rrd.class, byd.a);
        m64Var.a(mrd.class, gyd.a);
        m64Var.a(qbf.class, cqe.a);
        m64Var.a(lbf.class, wpe.a);
        m64Var.a(lcf.class, oqe.a);
        m64Var.a(ocf.class, yqe.a);
        m64Var.a(e7f.class, hje.a);
        m64Var.a(b8f.class, zje.a);
        m64Var.a(k7f.class, nje.a);
        m64Var.a(x7f.class, uje.a);
        m64Var.a(tsd.class, pzd.a);
        m64Var.a(rsd.class, vzd.a);
        m64Var.a(qze.class, nae.a);
        m64Var.a(xye.class, z9e.a);
        m64Var.a(y5f.class, vhe.a);
        m64Var.a(i6f.class, gie.a);
        m64Var.a(c6f.class, zhe.a);
        m64Var.a(dsd.class, pyd.a);
        m64Var.a(vrd.class, tyd.a);
    }

    @Override
    public final boolean f0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void f1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean f2(ab7 ab7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final Object mo22get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(mv8.a, new vb0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(mv8.c, new vb0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(b3a.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(mv8.b, new vb0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= mv8.values().length) {
                            return new ub0(obj, hashMap);
                        }
                        prb.b("Not all priorities have been configured");
                        return null;
                    }
                    xad.f("Null flags");
                    return null;
                }
                xad.f("Null flags");
                return null;
            }
            xad.f("Null flags");
            return null;
        }
        xad.f("Null flags");
        return null;
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final bl0 i(String str, kg0 kg0Var, EnumMap enumMap) {
        q74 q74Var;
        int i;
        if (!str.isEmpty()) {
            if (kg0Var == kg0.d) {
                i64 i64Var = i64.a;
                if (enumMap.containsKey(i64Var)) {
                    q74Var = q74.valueOf(enumMap.get(i64Var).toString());
                } else {
                    q74Var = q74.L;
                }
                i64 i64Var2 = i64.c;
                if (enumMap.containsKey(i64Var2)) {
                    i = Integer.parseInt(enumMap.get(i64Var2).toString());
                } else {
                    i = 4;
                }
                cl0 cl0Var = (cl0) k64.b(str, q74Var, enumMap).f;
                if (cl0Var != null) {
                    int i2 = cl0Var.b;
                    int i3 = cl0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    bl0 bl0Var = new bl0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (cl0Var.e(i11, i9) == 1) {
                                bl0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return bl0Var;
                }
                prb.a();
                return null;
            }
            gi6.i(kg0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        gi6.j("Found empty contents");
        return null;
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void l(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        i31Var.setInOutOffset(i31Var.getMeasuredHeight());
        p62Var.accept(Float.valueOf(i31Var.getTranslationY()));
        mza mzaVar = new mza((Object) i31Var, i31.IN_OUT_OFFSET_Y, 0.0f);
        mzaVar.m.a(0.8f);
        mzaVar.m.b(400.0f);
        mzaVar.a(new g31(i31Var, ct0Var, (byte) 0));
        mzaVar.b(new f31(p62Var, i31Var, (byte) 1));
        mzaVar.h();
        s21Var.run();
    }

    @Override
    public final void l0(ab7 ab7Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final dcc m0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void n0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        mza mzaVar = new mza(i31Var, i31.IN_OUT_OFFSET_Y, i31Var.getHeight());
        mzaVar.m.a(0.8f);
        mzaVar.m.b(400.0f);
        mzaVar.a(new qx0(t21Var, (byte) 2));
        mzaVar.b(new f31(dxVar, i31Var, (byte) 0));
        mzaVar.h();
        s21Var.run();
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void onFailure(Exception exc) {
        s33 s33Var = en7.e;
        if (Log.isLoggable(s33Var.a, 6)) {
            String str = s33Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q2(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void r(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object s(Uri uri, ga3 ga3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(ga3Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? qu5Var = new qu5(4);
                ?? qu5Var2 = new qu5(4);
                jsonReader.beginObject();
                Uri uri2 = null;
                int i = 1;
                long j = -9223372036854775807L;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    if (nextName.equals("VERSION") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                        i = jsonReader.nextInt();
                    } else if (nextName.equals("TTL") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                        j = jsonReader.nextInt() * 1000;
                    } else if (nextName.equals("RELOAD-URI") && jsonReader.peek().equals(JsonToken.STRING)) {
                        uri2 = Uri.parse(jsonReader.nextString());
                    } else if (nextName.equals("PATHWAY-PRIORITY") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        H3(jsonReader, qu5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        G3(jsonReader, qu5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                ii9 f2 = qu5Var.f();
                if (!f2.isEmpty()) {
                    ecb ecbVar = new ecb(i, j, uri2, f2, qu5Var2.f());
                    jsonReader.close();
                    return ecbVar;
                }
                throw v68.c("PATHWAY-PRIORITY field is missing");
            }
            throw v68.c("Steering manifest JSON should be an object at root");
        } catch (Throwable th) {
            try {
                jsonReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override
    public final void s1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void s2() {
        byte b2 = this.a;
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void t0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void t2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void u() {
        byte b2 = this.a;
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final void w0(x7a x7aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void w1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean w2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String x(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void y1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean y2(yd2 yd2Var, ab7 ab7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z2() {
        byte b2 = this.a;
    }

    public yhf(byte b2) {
        this.a = b2;
    }

    private final void A3() {
    }

    private final void B3() {
    }

    private final void C1() {
    }

    private final void E3() {
    }

    private final void F1() {
    }

    private final void F3() {
    }

    private final void J2() {
    }

    private final void K2() {
    }

    private final void K3() {
    }

    private final void L() {
    }

    private final void L3() {
    }

    private final void M() {
    }

    private final void p() {
    }

    private final void v() {
    }

    @Override
    public final void finish() {
    }

    private final void A(yd2 yd2Var) {
    }

    private final void A0(xa7 xa7Var) {
    }

    private final void A2(yd2 yd2Var) {
    }

    private final void B0(xa7 xa7Var) {
    }

    private final void C2(yd2 yd2Var) {
    }

    private final void C3(int i) {
    }

    private final void D2(yd2 yd2Var) {
    }

    private final void D3(int i) {
    }

    private final void E0(yd2 yd2Var) {
    }

    private final void F(yd2 yd2Var) {
    }

    private final void H2(yd2 yd2Var) {
    }

    private final void I2(yd2 yd2Var) {
    }

    private final void I3(ab7 ab7Var) {
    }

    private final void J0(yd2 yd2Var) {
    }

    private final void J3(ab7 ab7Var) {
    }

    private final void M0(yd2 yd2Var) {
    }

    private final void O(yd2 yd2Var) {
    }

    private final void O0(yd2 yd2Var) {
    }

    private final void R2(String str) {
    }

    private final void S(yd2 yd2Var) {
    }

    private final void S2(String str) {
    }

    private final void T0(yd2 yd2Var) {
    }

    private final void U0(yd2 yd2Var) {
    }

    private final void X2(yd2 yd2Var) {
    }

    private final void Y2(yd2 yd2Var) {
    }

    private final void b3(yd2 yd2Var) {
    }

    private final void c3(yd2 yd2Var) {
    }

    private final void d3(ab7 ab7Var) {
    }

    private final void e3(ab7 ab7Var) {
    }

    private final void f3(yd2 yd2Var) {
    }

    private final void g2(yd2 yd2Var) {
    }

    private final void g3(yd2 yd2Var) {
    }

    private final void h0(yd2 yd2Var) {
    }

    private final void i0(yd2 yd2Var) {
    }

    private final void i1(yd2 yd2Var) {
    }

    private final void j3(yd2 yd2Var) {
    }

    private final void k3(yd2 yd2Var) {
    }

    private final void l1(yd2 yd2Var) {
    }

    private final void l2(yd2 yd2Var) {
    }

    private final void m1(yd2 yd2Var) {
    }

    private final void q1(yd2 yd2Var) {
    }

    private final void r2(yd2 yd2Var) {
    }

    private final void s0(yd2 yd2Var) {
    }

    private final void v0(yd2 yd2Var) {
    }

    private final void v2(yd2 yd2Var) {
    }

    private final void x2(yd2 yd2Var) {
    }

    private final void y(yd2 yd2Var) {
    }

    private final void z(yd2 yd2Var) {
    }

    @Override
    public final void h(float f2) {
    }

    @Override
    public final void w(ki3 ki3Var) {
    }

    private final void K0(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void L0(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void P0(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void S0(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void T(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T2(yd2 yd2Var, long j) {
    }

    private final void U2(yd2 yd2Var, long j) {
    }

    private final void V(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Y0(yd2 yd2Var, int i) {
    }

    private final void c1(yd2 yd2Var, int i) {
    }

    private final void g1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void h1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void h3(yd2 yd2Var, hc8 hc8Var) {
    }

    private final void i3(yd2 yd2Var, hc8 hc8Var) {
    }

    private final void k(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void m2(String str, String str2) {
    }

    private final void m3(yd2 yd2Var, boolean z) {
    }

    private final void n(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void n2(String str, String str2) {
    }

    private final void o3(yd2 yd2Var, boolean z) {
    }

    private final void q3(yd2 yd2Var, boolean z) {
    }

    private final void s3(yd2 yd2Var, boolean z) {
    }

    private final void v1(yd2 yd2Var, int i) {
    }

    private final void x1(yd2 yd2Var, int i) {
    }

    @Override
    public final void e(k87 k87Var, boolean z) {
    }

    private final void F2(yd2 yd2Var, float f2, float f3) {
    }

    private final void G2(yd2 yd2Var, float f2, float f3) {
    }

    private final void K1(yd2 yd2Var, float f2, float f3) {
    }

    private final void L2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void O1(yd2 yd2Var, float f2, float f3) {
    }

    private final void V0(yd2 yd2Var, int i, int i2) {
    }

    private final void W0(yd2 yd2Var, int i, int i2) {
    }

    private final void Z2(yd2 yd2Var, float f2, float f3) {
    }

    private final void a3(yd2 yd2Var, float f2, float f3) {
    }

    private final void g(yd2 yd2Var, float f2, float f3) {
    }

    private final void j(yd2 yd2Var, float f2, float f3) {
    }

    private final void n3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void o2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void p2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void p3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void q0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void r0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void r3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void t3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void N2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P1(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void P2(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void R1(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void r1(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void u1(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void T1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void U1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void V2(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Z1(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void e2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void j0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void p0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void y3(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void z3(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
