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
public final class w9f implements cr2, OnFailureListener, p5c, c47, z11, vz9, i30, p84, ln6, yb2, i6d, az8, f08, xj2 {
    public static w9f b;
    public final byte a;
    public static final w9f c = new w9f((byte) 1);
    public static final w9f d = new w9f((byte) 2);
    public static final w9f e = new w9f((byte) 3);
    public static final w9f f = new w9f((byte) 4);
    public static final w9f h = new w9f((byte) 5);
    public static final w9f n = new w9f((byte) 6);
    public static final w9f r = new w9f((byte) 7);
    public static final w9f s = new w9f((byte) 8);
    public static final w9f w = new w9f((byte) 9);
    public static final w9f x = new w9f((byte) 10);
    public static final w9f y = new w9f((byte) 11);
    public static final w9f E = new w9f((byte) 12);

    public w9f(Context context) {
        this.a = (byte) 29;
    }

    public static void I3(JsonReader jsonReader, lp5 lp5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                w4b w4bVar = null;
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
                                    throw e08.c("The HOST string is present but empty");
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
                        w4bVar = new w4b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (w4bVar != null) {
                            lp5Var.c(new v4b(str, str2, w4bVar));
                            z = true;
                        } else {
                            throw e08.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw e08.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw e08.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw e08.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void J3(JsonReader jsonReader, lp5 lp5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    lp5Var.c(nextString);
                } else {
                    throw e08.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw e08.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void O3() {
        synchronized (w9f.class) {
            if (b == null) {
                b = new w9f((byte) 0);
            }
        }
    }

    public static byte[] l3(op5 op5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(op5Var.size());
        Iterator<E> it = op5Var.iterator();
        while (it.hasNext()) {
            v43 v43Var = (v43) it.next();
            Bundle a = v43Var.a();
            Bitmap bitmap = v43Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                yye.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(v43.x, byteArrayOutputStream.toByteArray());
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

    public static lb6 u3(kb6 kb6Var, dd ddVar) {
        IOException iOException = (IOException) ddVar.c;
        if (iOException instanceof mj5) {
            int i = ((mj5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!kb6Var.e) {
                    if (kb6Var.a(1)) {
                        return new lb6(1, 300000L);
                    }
                    if (kb6Var.a(2)) {
                        return new lb6(2, 60000L);
                    }
                    return null;
                } else if (kb6Var.a(2)) {
                    return new lb6(2, 60000L);
                } else {
                    if (kb6Var.a(1)) {
                        return new lb6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long w3(dd ddVar) {
        for (Throwable th = (IOException) ddVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof e08) && !(th instanceof FileNotFoundException) && !(th instanceof jj5) && !(th instanceof ub6)) {
                if ((th instanceof t73) && ((t73) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((ddVar.b - 1) * 1000, 5000);
    }

    public static short z3(short s2, short s3) {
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
    public final void A(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A0(ec2 ec2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(gm gmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void C0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void D() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(ec2 ec2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final Object I(Uri uri, u73 u73Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(u73Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? gp5Var = new gp5(4);
                ?? gp5Var2 = new gp5(4);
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
                        J3(jsonReader, gp5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        I3(jsonReader, gp5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                rb9 f2 = gp5Var.f();
                if (!f2.isEmpty()) {
                    x4b x4bVar = new x4b(i, j, uri2, f2, gp5Var2.f());
                    jsonReader.close();
                    return x4bVar;
                }
                throw e08.c("PATHWAY-PRIORITY field is missing");
            }
            throw e08.c("Steering manifest JSON should be an object at root");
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
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final fg8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K0(ec2 ec2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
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
    public final String M0(ec2 ec2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void M1(ec2 ec2Var, q58 q58Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(ec2 ec2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean R1(y57 y57Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final lv1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(y57 y57Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(ec2 ec2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void Y0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final CharacterStyle a0(ec2 ec2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(ec2 ec2Var, float f2, float f3) {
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
    public final Object b0(jm2 jm2Var) {
        switch (this.a) {
            case 1:
                Object g = jm2Var.g(new q29(o46.class, Executor.class));
                g.getClass();
                return new y54((Executor) g);
            default:
                ArrayList arrayList = new ArrayList(jm2Var.G(ibd.class));
                vye.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, rv6.e);
                return new qde((Context) jm2Var.a(Context.class), (ibd) arrayList.get(0));
        }
    }

    @Override
    public final void c(a21 a21Var, k11 k11Var, fv0 fv0Var, d52 d52Var) {
        a21Var.setInOutOffset(a21Var.getMeasuredHeight());
        d52Var.accept(Float.valueOf(a21Var.getTranslationY()));
        hsa hsaVar = new hsa((Object) a21Var, a21.IN_OUT_OFFSET_Y, 0.0f);
        hsaVar.m.a(0.8f);
        hsaVar.m.b(400.0f);
        hsaVar.a(new y11(a21Var, fv0Var, (byte) 0));
        hsaVar.b(new x11(d52Var, a21Var, (byte) 1));
        hsaVar.h();
        k11Var.run();
    }

    @Override
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void d() {
        byte b2 = this.a;
    }

    @Override
    public final void d0(y57 y57Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final long e() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final o4c e0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e2(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(ec2 ec2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final long g() {
        throw new NoSuchElementException();
    }

    @Override
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final Object mo24get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(uo8.a, new ma0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(uo8.c, new ma0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(nw9.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(uo8.b, new ma0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= uo8.values().length) {
                            return new la0(obj, hashMap);
                        }
                        wtb.i("Not all priorities have been configured");
                        return null;
                    }
                    m6d.h("Null flags");
                    return null;
                }
                m6d.h("Null flags");
                return null;
            }
            m6d.h("Null flags");
            return null;
        }
        m6d.h("Null flags");
        return null;
    }

    @Override
    public final boolean h() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void h0(ec2 ec2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void i() {
        byte b2 = this.a;
    }

    @Override
    public final boolean i1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    public final void j(v34 v34Var) {
        v34Var.a(tte.class, w3e.a);
        v34Var.a(d4f.class, fie.a);
        v34Var.a(bue.class, a4e.a);
        v34Var.a(fve.class, j4e.a);
        v34Var.a(que.class, f4e.a);
        v34Var.a(yue.class, q4e.a);
        v34Var.a(uoe.class, vyd.a);
        v34Var.a(qoe.class, pyd.a);
        v34Var.a(ure.class, p2e.a);
        v34Var.a(a3f.class, kge.a);
        v34Var.a(koe.class, iyd.a);
        v34Var.a(eoe.class, eyd.a);
        v34Var.a(uwe.class, j7e.a);
        v34Var.a(t6f.class, i1e.a);
        v34Var.a(gre.class, a2e.a);
        v34Var.a(qqe.class, c1e.a);
        v34Var.a(axe.class, o7e.a);
        v34Var.a(p2f.class, vfe.a);
        v34Var.a(alb.class, bge.a);
        v34Var.a(j2f.class, qfe.a);
        v34Var.a(zl6.class, s5e.a);
        v34Var.a(p6f.class, eud.a);
        v34Var.a(bwe.class, y5e.a);
        v34Var.a(kye.class, gae.a);
        v34Var.a(yye.class, xae.a);
        v34Var.a(vye.class, rae.a);
        v34Var.a(pye.class, kae.a);
        v34Var.a(u0f.class, yce.a);
        v34Var.a(y0f.class, dde.a);
        v34Var.a(f1f.class, eee.a);
        v34Var.a(c1f.class, xde.a);
        v34Var.a(qve.class, l5e.a);
        v34Var.a(k1f.class, kee.a);
        v34Var.a(o1f.class, qee.a);
        v34Var.a(s1f.class, wee.a);
        v34Var.a(w1f.class, bfe.a);
        v34Var.a(vfb.class, ife.a);
        v34Var.a(c2f.class, mfe.a);
        v34Var.a(r0f.class, ace.a);
        v34Var.a(ate.class, m3e.a);
        v34Var.a(k0f.class, kce.a);
        v34Var.a(e0f.class, fce.a);
        v34Var.a(l0f.class, qce.a);
        v34Var.a(v2f.class, fge.a);
        v34Var.a(x4f.class, cke.a);
        v34Var.a(fme.class, yvd.a);
        v34Var.a(tle.class, mvd.a);
        v34Var.a(nle.class, gvd.a);
        v34Var.a(zle.class, qvd.a);
        v34Var.a(ome.class, iwd.a);
        v34Var.a(kme.class, dwd.a);
        v34Var.a(sme.class, lwd.a);
        v34Var.a(yme.class, owd.a);
        v34Var.a(dne.class, uwd.a);
        v34Var.a(ine.class, axd.a);
        v34Var.a(nne.class, hxd.a);
        v34Var.a(zld.class, itd.a);
        v34Var.a(lmd.class, ttd.a);
        v34Var.a(emd.class, otd.a);
        v34Var.a(qse.class, d3e.a);
        v34Var.a(yoe.class, czd.a);
        v34Var.a(pgd.class, umd.a);
        v34Var.a(mgd.class, zmd.a);
        v34Var.a(hqe.class, d0e.a);
        v34Var.a(hhd.class, end.a);
        v34Var.a(xgd.class, jnd.a);
        v34Var.a(pid.class, npd.a);
        v34Var.a(kid.class, tpd.a);
        v34Var.a(vhd.class, nnd.a);
        v34Var.a(nhd.class, tnd.a);
        v34Var.a(ikd.class, vqd.a);
        v34Var.a(ckd.class, drd.a);
        v34Var.a(ald.class, xrd.a);
        v34Var.a(ukd.class, dsd.a);
        v34Var.a(wld.class, atd.a);
        v34Var.a(tld.class, etd.a);
        v34Var.a(hld.class, gsd.a);
        v34Var.a(eld.class, msd.a);
        v34Var.a(pld.class, ssd.a);
        v34Var.a(kld.class, vsd.a);
        v34Var.a(y5f.class, bhe.a);
        v34Var.a(a5f.class, hzd.a);
        v34Var.a(o5f.class, i5e.a);
        v34Var.a(k5f.class, c5e.a);
        v34Var.a(e5f.class, o1e.a);
        v34Var.a(u5f.class, vge.a);
        v34Var.a(r5f.class, qge.a);
        v34Var.a(b6f.class, ghe.a);
        v34Var.a(h5f.class, u2e.a);
        v34Var.a(m6f.class, pke.a);
        v34Var.a(k6f.class, tke.a);
        v34Var.a(e6f.class, jke.a);
        v34Var.a(e3f.class, ohe.a);
        v34Var.a(lse.class, y2e.a);
        v34Var.a(ete.class, r3e.a);
        v34Var.a(gle.class, jud.a);
        v34Var.a(kre.class, e2e.a);
        v34Var.a(wse.class, h3e.a);
        v34Var.a(lqe.class, k0e.a);
        v34Var.a(qpe.class, pzd.a);
        v34Var.a(xpe.class, tzd.a);
        v34Var.a(npe.class, mzd.a);
        v34Var.a(dqe.class, zzd.a);
        v34Var.a(mve.class, x4e.a);
        v34Var.a(gve.class, u4e.a);
        v34Var.a(jgd.class, rmd.a);
        v34Var.a(o4f.class, zie.a);
        v34Var.a(u4f.class, kje.a);
        v34Var.a(r4f.class, eje.a);
        v34Var.a(ble.class, ytd.a);
        v34Var.a(boe.class, xxd.a);
        v34Var.a(wne.class, txd.a);
        v34Var.a(sne.class, nxd.a);
        v34Var.a(ewe.class, n6e.a);
        v34Var.a(qwe.class, a7e.a);
        v34Var.a(kwe.class, u6e.a);
        v34Var.a(gid.class, apd.a);
        v34Var.a(bid.class, gpd.a);
        v34Var.a(gxe.class, u7e.a);
        v34Var.a(uxe.class, m9e.a);
        v34Var.a(kxe.class, a8e.a);
        v34Var.a(pxe.class, f8e.a);
        v34Var.a(njd.class, xpd.a);
        v34Var.a(ijd.class, cqd.a);
        v34Var.a(o3f.class, zhe.a);
        v34Var.a(j3f.class, the.a);
        v34Var.a(j4f.class, lie.a);
        v34Var.a(m4f.class, vie.a);
        v34Var.a(cze.class, dbe.a);
        v34Var.a(zze.class, vbe.a);
        v34Var.a(ize.class, jbe.a);
        v34Var.a(vze.class, qbe.a);
        v34Var.a(pkd.class, lrd.a);
        v34Var.a(nkd.class, rrd.a);
        v34Var.a(ore.class, j2e.a);
        v34Var.a(vqe.class, v1e.a);
        v34Var.a(wxe.class, r9e.a);
        v34Var.a(gye.class, cae.a);
        v34Var.a(aye.class, v9e.a);
        v34Var.a(zjd.class, lqd.a);
        v34Var.a(rjd.class, pqd.a);
    }

    @Override
    public final void j0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(y57 y57Var) {
        byte b2 = this.a;
        return dp1.a(y57Var);
    }

    @Override
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k0(ec2 ec2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(ec2 ec2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final void l(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(ec2 ec2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final rob l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void m0(k1a k1aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void m2(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n0(ec2 ec2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(v57 v57Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final rj0 o(String str, bf0 bf0Var, EnumMap enumMap) {
        a54 a54Var;
        int i;
        if (!str.isEmpty()) {
            if (bf0Var == bf0.d) {
                r34 r34Var = r34.a;
                if (enumMap.containsKey(r34Var)) {
                    a54Var = a54.valueOf(enumMap.get(r34Var).toString());
                } else {
                    a54Var = a54.L;
                }
                r34 r34Var2 = r34.c;
                if (enumMap.containsKey(r34Var2)) {
                    i = Integer.parseInt(enumMap.get(r34Var2).toString());
                } else {
                    i = 4;
                }
                sj0 sj0Var = (sj0) t34.b(str, a54Var, enumMap).f;
                if (sj0Var != null) {
                    int i2 = sj0Var.b;
                    int i3 = sj0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    rj0 rj0Var = new rj0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (sj0Var.e(i11, i9) == 1) {
                                rj0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return rj0Var;
                }
                wtb.g();
                return null;
            }
            kr5.q(bf0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        kr5.i("Found empty contents");
        return null;
    }

    @Override
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void onFailure(Exception exc) {
        j5 j5Var = wh7.e;
        if (Log.isLoggable(j5Var.b, 6)) {
            String str = j5Var.c;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(z3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final void q(a21 a21Var, k11 k11Var, l11 l11Var, gw gwVar) {
        hsa hsaVar = new hsa(a21Var, a21.IN_OUT_OFFSET_Y, a21Var.getHeight());
        hsaVar.m.a(0.8f);
        hsaVar.m.b(400.0f);
        hsaVar.a(new iw0(l11Var, (byte) 2));
        hsaVar.b(new x11(gwVar, a21Var, (byte) 0));
        hsaVar.h();
        k11Var.run();
    }

    @Override
    public final void q0(ec2 ec2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(ec2 ec2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void r() {
        byte b2 = this.a;
    }

    @Override
    public final void r0() {
        byte b2 = this.a;
    }

    @Override
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int s1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void u0(ec2 ec2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        n01.u(ec2Var.getContext(), str);
    }

    @Override
    public final void v(ec2 ec2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void v1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final boolean w0(ec2 ec2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean z0(j37 j37Var) {
        return false;
    }

    @Override
    public final void z1() {
        byte b2 = this.a;
    }

    public w9f(byte b2) {
        this.a = b2;
    }

    private final void C3() {
    }

    private final void D3() {
    }

    private final void G3() {
    }

    private final void H3() {
    }

    private final void J2() {
    }

    private final void K2() {
    }

    private final void M3() {
    }

    private final void N3() {
    }

    private final void V() {
    }

    private final void X() {
    }

    private final void b2() {
    }

    private final void c2() {
    }

    private final void w() {
    }

    private final void x() {
    }

    private final void x3() {
    }

    private final void y3() {
    }

    @Override
    public final void finish() {
    }

    private final void A2(ec2 ec2Var) {
    }

    private final void B0(ec2 ec2Var) {
    }

    private final void B2(ec2 ec2Var) {
    }

    private final void C(ec2 ec2Var) {
    }

    private final void C2(ec2 ec2Var) {
    }

    private final void D2(ec2 ec2Var) {
    }

    private final void E2(ec2 ec2Var) {
    }

    private final void E3(int i) {
    }

    private final void F3(int i) {
    }

    private final void H1(ec2 ec2Var) {
    }

    private final void H2(ec2 ec2Var) {
    }

    private final void I2(ec2 ec2Var) {
    }

    private final void J(ec2 ec2Var) {
    }

    private final void K3(y57 y57Var) {
    }

    private final void L0(ec2 ec2Var) {
    }

    private final void L3(y57 y57Var) {
    }

    private final void O0(ec2 ec2Var) {
    }

    private final void O1(ec2 ec2Var) {
    }

    private final void P1(ec2 ec2Var) {
    }

    private final void Q1(ec2 ec2Var) {
    }

    private final void R(ec2 ec2Var) {
    }

    private final void R0(v57 v57Var) {
    }

    private final void R2(String str) {
    }

    private final void S0(v57 v57Var) {
    }

    private final void S2(String str) {
    }

    private final void T0(ec2 ec2Var) {
    }

    private final void W0(ec2 ec2Var) {
    }

    private final void X2(ec2 ec2Var) {
    }

    private final void Y2(ec2 ec2Var) {
    }

    private final void b1(ec2 ec2Var) {
    }

    private final void b3(ec2 ec2Var) {
    }

    private final void c3(ec2 ec2Var) {
    }

    private final void d1(ec2 ec2Var) {
    }

    private final void d3(y57 y57Var) {
    }

    private final void e3(y57 y57Var) {
    }

    private final void f0(ec2 ec2Var) {
    }

    private final void f3(ec2 ec2Var) {
    }

    private final void g3(ec2 ec2Var) {
    }

    private final void i0(ec2 ec2Var) {
    }

    private final void j3(ec2 ec2Var) {
    }

    private final void k3(ec2 ec2Var) {
    }

    private final void m1(ec2 ec2Var) {
    }

    private final void o1(ec2 ec2Var) {
    }

    private final void t2(ec2 ec2Var) {
    }

    private final void u2(ec2 ec2Var) {
    }

    private final void x0(ec2 ec2Var) {
    }

    private final void y(ec2 ec2Var) {
    }

    private final void z2(ec2 ec2Var) {
    }

    @Override
    public final void B(xf3 xf3Var) {
    }

    @Override
    public final void p(float f2) {
    }

    private final void B1(ec2 ec2Var, int i) {
    }

    private final void C1(ec2 ec2Var, int i) {
    }

    private final void D1(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void E1(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void T2(ec2 ec2Var, long j) {
    }

    private final void U2(ec2 ec2Var, long j) {
    }

    private final void X0(ec2 ec2Var, iq0 iq0Var) {
    }

    private final void Y1(ec2 ec2Var, int i) {
    }

    private final void Z0(ec2 ec2Var, iq0 iq0Var) {
    }

    private final void Z1(ec2 ec2Var, int i) {
    }

    private final void e1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void g1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void h3(ec2 ec2Var, q58 q58Var) {
    }

    private final void i3(ec2 ec2Var, q58 q58Var) {
    }

    private final void m3(ec2 ec2Var, boolean z) {
    }

    private final void o3(ec2 ec2Var, boolean z) {
    }

    private final void q3(ec2 ec2Var, boolean z) {
    }

    private final void s(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s3(ec2 ec2Var, boolean z) {
    }

    private final void t(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void t0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void v0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void v2(String str, String str2) {
    }

    private final void w2(String str, String str2) {
    }

    @Override
    public final void f(j37 j37Var, boolean z) {
    }

    private final void F0(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(ec2 ec2Var, float f2, float f3) {
    }

    private final void G2(ec2 ec2Var, float f2, float f3) {
    }

    private final void H0(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    private final void L2(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Z2(ec2 ec2Var, float f2, float f3) {
    }

    private final void a3(ec2 ec2Var, float f2, float f3) {
    }

    private final void f2(ec2 ec2Var, float f2, float f3) {
    }

    private final void g2(ec2 ec2Var, float f2, float f3) {
    }

    private final void k(ec2 ec2Var, float f2, float f3) {
    }

    private final void n(ec2 ec2Var, float f2, float f3) {
    }

    private final void n3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void p1(ec2 ec2Var, int i, int i2) {
    }

    private final void p3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void r3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void t3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void x1(ec2 ec2Var, int i, int i2) {
    }

    private final void x2(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void y2(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P2(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void S1(ec2 ec2Var, float f2, float f3, boolean z) {
    }

    private final void X1(ec2 ec2Var, float f2, float f3, boolean z) {
    }

    private final void n2(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void o2(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void V2(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void p2(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void q2(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void r2(ec2 ec2Var, int i, float f2, float f3, boolean z) {
    }

    private final void s2(ec2 ec2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D0(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void E0(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void A3(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B3(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
