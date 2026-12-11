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
public final class wff implements ss2, OnFailureListener, ebc, f87, h31, y4a, q40, na4, bs6, nd2, jcd, u49, s58, nl2 {
    public static wff b;
    public final byte a;
    public static final wff c = new wff((byte) 1);
    public static final wff d = new wff((byte) 2);
    public static final wff e = new wff((byte) 3);
    public static final wff f = new wff((byte) 4);
    public static final wff h = new wff((byte) 5);
    public static final wff n = new wff((byte) 6);
    public static final wff r = new wff((byte) 7);
    public static final wff s = new wff((byte) 8);
    public static final wff w = new wff((byte) 9);
    public static final wff x = new wff((byte) 10);
    public static final wff y = new wff((byte) 11);
    public static final wff E = new wff((byte) 12);

    public wff(Context context) {
        this.a = (byte) 29;
    }

    public static void G3(JsonReader jsonReader, yt5 yt5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                oab oabVar = null;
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
                                    throw r58.c("The HOST string is present but empty");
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
                        oabVar = new oab(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (oabVar != null) {
                            yt5Var.c(new nab(str, str2, oabVar));
                            z = true;
                        } else {
                            throw r58.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw r58.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw r58.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw r58.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void H3(JsonReader jsonReader, yt5 yt5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    yt5Var.c(nextString);
                } else {
                    throw r58.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw r58.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void M3() {
        synchronized (wff.class) {
            if (b == null) {
                b = new wff((byte) 0);
            }
        }
    }

    public static byte[] l3(bu5 bu5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(bu5Var.size());
        Iterator<E> it = bu5Var.iterator();
        while (it.hasNext()) {
            t63 t63Var = (t63) it.next();
            Bundle a = t63Var.a();
            Bitmap bitmap = t63Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                g5f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(t63.x, byteArrayOutputStream.toByteArray());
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

    public static bg6 u3(ag6 ag6Var, pd pdVar) {
        IOException iOException = (IOException) pdVar.c;
        if (iOException instanceof zn5) {
            int i = ((zn5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!ag6Var.e) {
                    if (ag6Var.a(1)) {
                        return new bg6(1, 300000L);
                    }
                    if (ag6Var.a(2)) {
                        return new bg6(2, 60000L);
                    }
                    return null;
                } else if (ag6Var.a(2)) {
                    return new bg6(2, 60000L);
                } else {
                    if (ag6Var.a(1)) {
                        return new bg6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long w3(pd pdVar) {
        for (Throwable th = (IOException) pdVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof r58) && !(th instanceof FileNotFoundException) && !(th instanceof wn5) && !(th instanceof kg6)) {
                if ((th instanceof r93) && ((r93) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((pdVar.b - 1) * 1000, 5000);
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
    public final void A0(td2 td2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int A1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final void B() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void C0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void C1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean D1(an anVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void G(td2 td2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H(i31 i31Var, s21 s21Var, t21 t21Var, cx cxVar) {
        zxa zxaVar = new zxa(i31Var, i31.IN_OUT_OFFSET_Y, i31Var.getHeight());
        zxaVar.m.a(0.8f);
        zxaVar.m.b(400.0f);
        zxaVar.a(new qx0(t21Var, (byte) 2));
        zxaVar.b(new f31(cxVar, i31Var, (byte) 0));
        zxaVar.h();
        s21Var.run();
    }

    @Override
    public final void H1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final ul8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean K(m77 m77Var) {
        return false;
    }

    @Override
    public final void K0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean L1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void M1(td2 td2Var, cb8 cb8Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(td2 td2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String O0(td2 td2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void P0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0(q6a q6aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final qw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void S(ca7 ca7Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void T0() {
        byte b2 = this.a;
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void X0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final void a2(td2 td2Var, float f2, float f3) {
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
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void b1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final long c() {
        throw new NoSuchElementException();
    }

    @Override
    public final void c0(ca7 ca7Var) {
        byte b2 = this.a;
    }

    @Override
    public final long d() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new i89(d96.class, Executor.class));
                f2.getClass();
                return new x74((Executor) f2);
            default:
                ArrayList arrayList = new ArrayList(ao2Var.G(jhd.class));
                f5f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, uz6.e);
                return new sje((Context) ao2Var.a(Context.class), (jhd) arrayList.get(0));
        }
    }

    @Override
    public final void d1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final void e2(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void f0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void g() {
        byte b2 = this.a;
    }

    @Override
    public final void g0(td2 td2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final Object mo8get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(ju8.a, new ub0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(ju8.c, new ub0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(s1a.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(ju8.b, new ub0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= ju8.values().length) {
                            return new tb0(obj, hashMap);
                        }
                        xpb.d("Not all priorities have been configured");
                        return null;
                    }
                    t8d.i("Null flags");
                    return null;
                }
                t8d.i("Null flags");
                return null;
            }
            t8d.i("Null flags");
            return null;
        }
        t8d.i("Null flags");
        return null;
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void i(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        i31Var.setInOutOffset(i31Var.getMeasuredHeight());
        p62Var.accept(Float.valueOf(i31Var.getTranslationY()));
        zxa zxaVar = new zxa((Object) i31Var, i31.IN_OUT_OFFSET_Y, 0.0f);
        zxaVar.m.a(0.8f);
        zxaVar.m.b(400.0f);
        zxaVar.a(new g31(i31Var, ct0Var, (byte) 0));
        zxaVar.b(new f31(p62Var, i31Var, (byte) 1));
        zxaVar.h();
        s21Var.run();
    }

    @Override
    public final void i0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    public final void j(w54 w54Var) {
        w54Var.a(sze.class, y9e.a);
        w54Var.a(caf.class, foe.a);
        w54Var.a(a0f.class, cae.a);
        w54Var.a(e1f.class, lae.a);
        w54Var.a(p0f.class, hae.a);
        w54Var.a(x0f.class, sae.a);
        w54Var.a(tue.class, x4e.a);
        w54Var.a(pue.class, r4e.a);
        w54Var.a(txe.class, r8e.a);
        w54Var.a(z8f.class, kme.a);
        w54Var.a(jue.class, k4e.a);
        w54Var.a(due.class, g4e.a);
        w54Var.a(t2f.class, lde.a);
        w54Var.a(tcf.class, k7e.a);
        w54Var.a(fxe.class, c8e.a);
        w54Var.a(pwe.class, e7e.a);
        w54Var.a(z2f.class, qde.a);
        w54Var.a(o8f.class, vle.a);
        w54Var.a(r8f.class, bme.a);
        w54Var.a(j8f.class, qle.a);
        w54Var.a(v1f.class, ube.a);
        w54Var.a(pcf.class, f0e.a);
        w54Var.a(rq6.class, ace.a);
        w54Var.a(j4f.class, ige.a);
        w54Var.a(x4f.class, zge.a);
        w54Var.a(u4f.class, tge.a);
        w54Var.a(o4f.class, mge.a);
        w54Var.a(t6f.class, aje.a);
        w54Var.a(x6f.class, fje.a);
        w54Var.a(e7f.class, eke.a);
        w54Var.a(b7f.class, xje.a);
        w54Var.a(p1f.class, nbe.a);
        w54Var.a(j7f.class, kke.a);
        w54Var.a(o7f.class, qke.a);
        w54Var.a(ega.class, wke.a);
        w54Var.a(v7f.class, ble.a);
        w54Var.a(f8f.class, ile.a);
        w54Var.a(b8f.class, mle.a);
        w54Var.a(q6f.class, cie.a);
        w54Var.a(zye.class, o9e.a);
        w54Var.a(j6f.class, mie.a);
        w54Var.a(d6f.class, hie.a);
        w54Var.a(k6f.class, sie.a);
        w54Var.a(v8f.class, fme.a);
        w54Var.a(xaf.class, bqe.a);
        w54Var.a(ese.class, b2e.a);
        w54Var.a(sre.class, o1e.a);
        w54Var.a(mre.class, i1e.a);
        w54Var.a(yre.class, t1e.a);
        w54Var.a(nse.class, k2e.a);
        w54Var.a(jse.class, g2e.a);
        w54Var.a(rse.class, n2e.a);
        w54Var.a(xse.class, q2e.a);
        w54Var.a(cte.class, w2e.a);
        w54Var.a(hte.class, c3e.a);
        w54Var.a(mte.class, j3e.a);
        w54Var.a(csd.class, mzd.a);
        w54Var.a(osd.class, vzd.a);
        w54Var.a(hsd.class, pzd.a);
        w54Var.a(pye.class, f9e.a);
        w54Var.a(xue.class, e5e.a);
        w54Var.a(rmd.class, xsd.a);
        w54Var.a(omd.class, ctd.a);
        w54Var.a(gwe.class, f6e.a);
        w54Var.a(jnd.class, gtd.a);
        w54Var.a(zmd.class, ltd.a);
        w54Var.a(rod.class, pvd.a);
        w54Var.a(mod.class, vvd.a);
        w54Var.a(xnd.class, ptd.a);
        w54Var.a(pnd.class, vtd.a);
        w54Var.a(kqd.class, xwd.a);
        w54Var.a(eqd.class, fxd.a);
        w54Var.a(crd.class, zxd.a);
        w54Var.a(wqd.class, fyd.a);
        w54Var.a(zrd.class, czd.a);
        w54Var.a(wrd.class, gzd.a);
        w54Var.a(jrd.class, iyd.a);
        w54Var.a(grd.class, oyd.a);
        w54Var.a(srd.class, uyd.a);
        w54Var.a(nrd.class, xyd.a);
        w54Var.a(ybf.class, bne.a);
        w54Var.a(abf.class, k5e.a);
        w54Var.a(kkc.class, kbe.a);
        w54Var.a(lbf.class, ebe.a);
        w54Var.a(ebf.class, q7e.a);
        w54Var.a(ubf.class, vme.a);
        w54Var.a(rbf.class, qme.a);
        w54Var.a(bcf.class, gne.a);
        w54Var.a(ibf.class, w8e.a);
        w54Var.a(mcf.class, oqe.a);
        w54Var.a(kcf.class, sqe.a);
        w54Var.a(ecf.class, iqe.a);
        w54Var.a(d9f.class, one.a);
        w54Var.a(kye.class, a9e.a);
        w54Var.a(dze.class, t9e.a);
        w54Var.a(fre.class, k0e.a);
        w54Var.a(jxe.class, g8e.a);
        w54Var.a(vye.class, j9e.a);
        w54Var.a(kwe.class, m6e.a);
        w54Var.a(pve.class, s5e.a);
        w54Var.a(wve.class, v5e.a);
        w54Var.a(mve.class, p5e.a);
        w54Var.a(cwe.class, b6e.a);
        w54Var.a(l1f.class, zae.a);
        w54Var.a(f1f.class, wae.a);
        w54Var.a(kmd.class, usd.a);
        w54Var.a(naf.class, zoe.a);
        w54Var.a(uaf.class, kpe.a);
        w54Var.a(qaf.class, epe.a);
        w54Var.a(are.class, zzd.a);
        w54Var.a(aue.class, z3e.a);
        w54Var.a(vte.class, v3e.a);
        w54Var.a(rte.class, p3e.a);
        w54Var.a(d2f.class, pce.a);
        w54Var.a(p2f.class, cde.a);
        w54Var.a(j2f.class, wce.a);
        w54Var.a(iod.class, cvd.a);
        w54Var.a(dod.class, ivd.a);
        w54Var.a(f3f.class, wde.a);
        w54Var.a(t3f.class, ofe.a);
        w54Var.a(j3f.class, cee.a);
        w54Var.a(o3f.class, hee.a);
        w54Var.a(ppd.class, zvd.a);
        w54Var.a(kpd.class, ewd.a);
        w54Var.a(n9f.class, zne.a);
        w54Var.a(i9f.class, tne.a);
        w54Var.a(iaf.class, loe.a);
        w54Var.a(laf.class, voe.a);
        w54Var.a(b5f.class, fhe.a);
        w54Var.a(y5f.class, xhe.a);
        w54Var.a(h5f.class, lhe.a);
        w54Var.a(u5f.class, she.a);
        w54Var.a(rqd.class, nxd.a);
        w54Var.a(pqd.class, txd.a);
        w54Var.a(nxe.class, l8e.a);
        w54Var.a(uwe.class, x7e.a);
        w54Var.a(v3f.class, tfe.a);
        w54Var.a(f4f.class, ege.a);
        w54Var.a(z3f.class, xfe.a);
        w54Var.a(bqd.class, nwd.a);
        w54Var.a(tpd.class, rwd.a);
    }

    @Override
    public final boolean j0(td2 td2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void j1(td2 td2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void k1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final mub l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final bl0 m(String str, jg0 jg0Var, EnumMap enumMap) {
        a74 a74Var;
        int i;
        if (!str.isEmpty()) {
            if (jg0Var == jg0.d) {
                s54 s54Var = s54.a;
                if (enumMap.containsKey(s54Var)) {
                    a74Var = a74.valueOf(enumMap.get(s54Var).toString());
                } else {
                    a74Var = a74.L;
                }
                s54 s54Var2 = s54.c;
                if (enumMap.containsKey(s54Var2)) {
                    i = Integer.parseInt(enumMap.get(s54Var2).toString());
                } else {
                    i = 4;
                }
                cl0 cl0Var = (cl0) u54.b(str, a74Var, enumMap).f;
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
                xpb.b();
                return null;
            }
            ih6.h(jg0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        ih6.i("Found empty contents");
        return null;
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void m2(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        byte b2 = this.a;
        return kq1.a(ca7Var);
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final dac o0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void onFailure(Exception exc) {
        f33 f33Var = em7.e;
        if (Log.isLoggable(f33Var.a, 6)) {
            String str = f33Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p0(td2 td2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q0() {
        byte b2 = this.a;
    }

    @Override
    public final void q1(z97 z97Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void s0(td2 td2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void u(td2 td2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean u0(td2 td2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void u1(td2 td2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final int v0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final Object w(Uri uri, s93 s93Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(s93Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? tt5Var = new tt5(4);
                ?? tt5Var2 = new tt5(4);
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
                        H3(jsonReader, tt5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        G3(jsonReader, tt5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                dh9 f2 = tt5Var.f();
                if (!f2.isEmpty()) {
                    pab pabVar = new pab(i, j, uri2, f2, tt5Var2.f());
                    jsonReader.close();
                    return pabVar;
                }
                throw r58.c("PATHWAY-PRIORITY field is missing");
            }
            throw r58.c("Steering manifest JSON should be an object at root");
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
    public final void w0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(x3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(td2Var.getContext(), str);
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void y1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    public wff(byte b2) {
        this.a = b2;
    }

    private final void A3() {
    }

    private final void B3() {
    }

    private final void E3() {
    }

    private final void F3() {
    }

    private final void J2() {
    }

    private final void K2() {
    }

    private final void K3() {
    }

    private final void L3() {
    }

    private final void W() {
    }

    private final void a0() {
    }

    private final void b2() {
    }

    private final void c2() {
    }

    private final void v() {
    }

    private final void x() {
    }

    @Override
    public final void finish() {
    }

    private final void A(td2 td2Var) {
    }

    private final void A2(td2 td2Var) {
    }

    private final void B2(td2 td2Var) {
    }

    private final void C(td2 td2Var) {
    }

    private final void C2(td2 td2Var) {
    }

    private final void C3(int i) {
    }

    private final void D2(td2 td2Var) {
    }

    private final void D3(int i) {
    }

    private final void E2(td2 td2Var) {
    }

    private final void F1(td2 td2Var) {
    }

    private final void H0(td2 td2Var) {
    }

    private final void H2(td2 td2Var) {
    }

    private final void I(td2 td2Var) {
    }

    private final void I2(td2 td2Var) {
    }

    private final void I3(ca7 ca7Var) {
    }

    private final void J0(td2 td2Var) {
    }

    private final void J3(ca7 ca7Var) {
    }

    private final void L0(z97 z97Var) {
    }

    private final void M0(z97 z97Var) {
    }

    private final void O1(td2 td2Var) {
    }

    private final void P1(td2 td2Var) {
    }

    private final void Q1(td2 td2Var) {
    }

    private final void R0(td2 td2Var) {
    }

    private final void R2(String str) {
    }

    private final void S2(String str) {
    }

    private final void U(td2 td2Var) {
    }

    private final void U0(td2 td2Var) {
    }

    private final void X2(td2 td2Var) {
    }

    private final void Y2(td2 td2Var) {
    }

    private final void Z0(td2 td2Var) {
    }

    private final void a1(td2 td2Var) {
    }

    private final void b3(td2 td2Var) {
    }

    private final void c3(td2 td2Var) {
    }

    private final void d3(ca7 ca7Var) {
    }

    private final void e0(td2 td2Var) {
    }

    private final void e3(ca7 ca7Var) {
    }

    private final void f3(td2 td2Var) {
    }

    private final void g1(td2 td2Var) {
    }

    private final void g3(td2 td2Var) {
    }

    private final void h0(td2 td2Var) {
    }

    private final void h1(td2 td2Var) {
    }

    private final void j3(td2 td2Var) {
    }

    private final void k3(td2 td2Var) {
    }

    private final void t2(td2 td2Var) {
    }

    private final void u2(td2 td2Var) {
    }

    private final void y0(td2 td2Var) {
    }

    private final void z0(td2 td2Var) {
    }

    private final void z2(td2 td2Var) {
    }

    @Override
    public final void h(float f2) {
    }

    @Override
    public final void p(xh3 xh3Var) {
    }

    private final void E1(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void T2(td2 td2Var, long j) {
    }

    private final void U2(td2 td2Var, long j) {
    }

    private final void V0(td2 td2Var, rr0 rr0Var) {
    }

    private final void W0(td2 td2Var, rr0 rr0Var) {
    }

    private final void Y1(td2 td2Var, int i) {
    }

    private final void Z1(td2 td2Var, int i) {
    }

    private final void c1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void e1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void h3(td2 td2Var, cb8 cb8Var) {
    }

    private final void i3(td2 td2Var, cb8 cb8Var) {
    }

    private final void l0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void m3(td2 td2Var, boolean z) {
    }

    private final void o3(td2 td2Var, boolean z) {
    }

    private final void q3(td2 td2Var, boolean z) {
    }

    private final void r(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r1(td2 td2Var, int i) {
    }

    private final void s(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s1(td2 td2Var, int i) {
    }

    private final void s3(td2 td2Var, boolean z) {
    }

    private final void t0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void t1(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void v2(String str, String str2) {
    }

    private final void w2(String str, String str2) {
    }

    @Override
    public final void e(m77 m77Var, boolean z) {
    }

    private final void E0(td2 td2Var, TLObject tLObject, boolean z) {
    }

    private final void F0(td2 td2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(td2 td2Var, float f2, float f3) {
    }

    private final void G2(td2 td2Var, float f2, float f3) {
    }

    private final void L2(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Z2(td2 td2Var, float f2, float f3) {
    }

    private final void a3(td2 td2Var, float f2, float f3) {
    }

    private final void f2(td2 td2Var, float f2, float f3) {
    }

    private final void g2(td2 td2Var, float f2, float f3) {
    }

    private final void i1(td2 td2Var, int i, int i2) {
    }

    private final void l(td2 td2Var, float f2, float f3) {
    }

    private final void l1(td2 td2Var, int i, int i2) {
    }

    private final void n3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void o(td2 td2Var, float f2, float f3) {
    }

    private final void p3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void r3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void t3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void x2(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void y2(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P2(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void S1(td2 td2Var, float f2, float f3, boolean z) {
    }

    private final void X1(td2 td2Var, float f2, float f3, boolean z) {
    }

    private final void n2(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void o2(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void V2(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void p2(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void q2(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void r2(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    private final void s2(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    private final void B0(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void D0(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void y3(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void z3(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
