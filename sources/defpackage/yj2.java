package defpackage;

import android.graphics.RectF;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Build;
import android.os.IInterface;
import android.os.Parcel;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.JsonReader;
import android.util.JsonToken;
import android.view.ViewGroup;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
public final class yj2 implements lca, ar2, q9f, ac2, m12, f50, xw2, zq6, y94, qy9, l48 {
    public final byte a;
    public static final yj2 b = new yj2((byte) 1);
    public static final yj2 c = new yj2((byte) 2);
    public static final yj2 d = new yj2((byte) 3);
    public static final dda e = new dda(null, null, null, null, null);
    public static final yj2 f = new yj2((byte) 5);
    public static final yj2 h = new yj2((byte) 6);
    public static final yj2 n = new yj2((byte) 7);
    public static final yj2 r = new yj2((byte) 8);
    public static final yj2 s = new yj2((byte) 9);
    public static final yj2 w = new yj2((byte) 10);
    public static final yj2 x = new yj2((byte) 11);
    public static final yj2 y = new yj2((byte) 12);
    public static final yj2 H = new yj2((byte) 13);

    public yj2() {
        this.a = (byte) 19;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static String C() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | 112);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static void H5(JsonReader jsonReader, tr5 tr5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                b5b b5bVar = null;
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
                                    throw k48.c("The HOST string is present but empty");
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
                        b5bVar = new b5b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (b5bVar != null) {
                            tr5Var.c(new a5b(str, str2, b5bVar));
                            z = true;
                        } else {
                            throw k48.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw k48.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw k48.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw k48.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void I5(JsonReader jsonReader, tr5 tr5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    tr5Var.c(nextString);
                } else {
                    throw k48.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw k48.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static String J5(ul5 ul5Var) {
        String str = ul5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) ul5Var.a().get("alt");
            if (str2 != null && str2.length() != 0) {
                return str2;
            }
            return "￼";
        } else if ("iframe".equals(str)) {
            return " ";
        } else {
            return null;
        }
    }

    public static void Q5(e1h e1hVar, jb6 jb6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        sa4[] sa4VarArr;
        IInterface ycgVar;
        IInterface ycgVar2;
        synchronized (e1hVar.G) {
            tzg tzgVar = (tzg) e1hVar.G.remove(jb6Var);
            if (tzgVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            sa4 sa4Var = null;
            tzgVar.b.k().b = null;
            if (z) {
                g0i g0iVar = e1hVar.B;
                if (g0iVar == null) {
                    sa4VarArr = null;
                } else {
                    sa4VarArr = g0iVar.b;
                }
                if (sa4VarArr != null) {
                    int length = sa4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        sa4 sa4Var2 = sa4VarArr[i];
                        if ("location_updates_with_callback".equals(sa4Var2.a)) {
                            sa4Var = sa4Var2;
                            break;
                        }
                        i++;
                    }
                    if (sa4Var != null && sa4Var.b() >= 1) {
                        hgi hgiVar = (hgi) e1hVar.k();
                        pxg pxgVar = new pxg(Boolean.TRUE, taskCompletionSource);
                        Parcel R = hgiVar.R();
                        int i2 = gug.a;
                        R.writeInt(1);
                        int r2 = o8i.r(R, 20293);
                        o8i.q(R, 1, 4);
                        R.writeInt(2);
                        o8i.f(R, 3, tzgVar);
                        o8i.s(R, r2);
                        gug.c(R, pxgVar);
                        hgiVar.V(R, 89);
                    }
                }
                hgi hgiVar2 = (hgi) e1hVar.k();
                byg bygVar = new byg(taskCompletionSource);
                int i3 = tzg.c;
                IInterface queryLocalInterface = tzgVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof goi) {
                    ycgVar = (goi) queryLocalInterface;
                } else {
                    ycgVar = new ycg(tzgVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = bygVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof p5i) {
                    ycgVar2 = (p5i) queryLocalInterface2;
                } else {
                    ycgVar2 = new ycg(bygVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = hgiVar2.R();
                int i4 = gug.a;
                R2.writeInt(1);
                int r3 = o8i.r(R2, 20293);
                o8i.q(R2, 1, 4);
                R2.writeInt(2);
                o8i.f(R2, 5, ycgVar.asBinder());
                o8i.f(R2, 6, ycgVar2.asBinder());
                o8i.s(R2, r3);
                hgiVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final void A(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final boolean B0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void D(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean D0() {
        return false;
    }

    @Override
    public final m8f D1(int i, int i2) {
        return new pq3();
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void E1() {
        byte b2 = this.a;
    }

    @Override
    public final void F0(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F1(pn pnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        f50 f50Var;
        if (i == 6) {
            f50Var = f50.l;
        } else if (i > i2) {
            f50Var = f50.i;
        } else if (i < i2) {
            f50Var = f50.j;
        } else {
            f50Var = f50.k;
        }
        f50Var.G0(shortBuffer, i, shortBuffer2, i2);
    }

    @Override
    public final boolean G1() {
        return false;
    }

    @Override
    public final boolean H() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean H0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void J1(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K1(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final mj8 L1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int M() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void M1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void N(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N0(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean N1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void P(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void P0(hc2 hc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void P1(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final fv1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void S(z77 z77Var) {
        byte b2 = this.a;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void U0(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String V0(boolean z) {
        return null;
    }

    @Override
    public final boolean V1(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void W(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void W0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean X() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X0(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void X1(hc2 hc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Y0(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Y1() {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void Z0(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Z1() {
        byte b2 = this.a;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean a0(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(hc2 hc2Var) {
        byte b2 = this.a;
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
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Boolean b2(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean c() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean c1() {
        return false;
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final MediaCodecInfo d(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override
    public final void d0(z77 z77Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d1(hc2 hc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean d2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final void e0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void e1(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean e2() {
        return true;
    }

    @Override
    public final hgc f() {
        return null;
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final wx5 f1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final Object g() {
        return e;
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void h(Object obj, nff nffVar) {
        byte[] bytes = c06.d.b(dda.Companion.serializer(), (dda) obj).getBytes(hl1.a);
        bytes.getClass();
        nffVar.a.write(bytes);
    }

    @Override
    public final boolean h0() {
        return true;
    }

    @Override
    public final boolean h1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void i0(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean i1(z77 z77Var) {
        byte b2 = this.a;
        return vp1.a(z77Var);
    }

    @Override
    public final void i2() {
        byte b2 = this.a;
    }

    @Override
    public final boolean j(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final bte j2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final Object k(Uri uri, x73 x73Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(x73Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? pr5Var = new pr5(4);
                ?? pr5Var2 = new pr5(4);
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
                        I5(jsonReader, pr5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        H5(jsonReader, pr5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                wd9 g = pr5Var.g();
                if (!g.isEmpty()) {
                    c5b c5bVar = new c5b(i, j, uri2, g, pr5Var2.g());
                    jsonReader.close();
                    return c5bVar;
                }
                throw k48.c("PATHWAY-PRIORITY field is missing");
            }
            throw k48.c("Steering manifest JSON should be an object at root");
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
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void k2(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final Object l0(FileInputStream fileInputStream) {
        try {
            c06 c06Var = c06.d;
            String str = new String(n5h.b(fileInputStream), hl1.a);
            ojh ojhVar = c06Var.b;
            return (dda) c06Var.a(dda.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void m() {
        byte b2 = this.a;
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final toc n() {
        return null;
    }

    @Override
    public final void n1(w77 w77Var) {
        byte b2 = this.a;
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        switch (this.a) {
            case 5:
                return new dm7(hm2Var.M(cm7.class));
            default:
                return new cm7(hm2Var.d(x0h.class));
        }
    }

    @Override
    public final boolean p1() {
        return false;
    }

    @Override
    public final void q(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean r() {
        return true;
    }

    @Override
    public final void r0(hc2 hc2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void s() {
        byte b2 = this.a;
    }

    @Override
    public final void s0() {
        byte b2 = this.a;
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        byte b2 = this.a;
        j4h.u(hc2Var.getContext(), str);
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
        byte b2 = this.a;
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean v(int i) {
        return false;
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final int v1(int i, int i2, int i3) {
        f50 f50Var;
        if (i2 == 6) {
            f50Var = f50.l;
        } else if (i2 > i3) {
            f50Var = f50.i;
        } else if (i2 < i3) {
            f50Var = f50.j;
        } else {
            f50Var = f50.k;
        }
        return f50Var.v1(i, i2, i3);
    }

    @Override
    public final void w(hc2 hc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void w1(hc2 hc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void x(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final int x0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean x1(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override
    public final z77 y0() {
        return null;
    }

    @Override
    public final boolean y1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final int z1() {
        return MediaCodecList.getCodecCount();
    }

    public yj2(byte b2) {
        this.a = b2;
    }

    private final void A2() {
    }

    private final void A5() {
    }

    private final void E5() {
    }

    private final void F5() {
    }

    private final void G3() {
    }

    private final void G5() {
    }

    private final void H3() {
    }

    private final void I3() {
    }

    private final void N5() {
    }

    private final void O5() {
    }

    private final void P5() {
    }

    private final void p2() {
    }

    private final void q2() {
    }

    private final void r2() {
    }

    private final void t4() {
    }

    private final void u4() {
    }

    private final void v4() {
    }

    private final void y2() {
    }

    private final void y5() {
    }

    private final void z2() {
    }

    private final void z5() {
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void n0() {
    }

    private final void B2(hc2 hc2Var) {
    }

    private final void B5(int i) {
    }

    private final void C2(hc2 hc2Var) {
    }

    private final void C5(int i) {
    }

    private final void D2(hc2 hc2Var) {
    }

    private final void D5(int i) {
    }

    private final void F4(String str) {
    }

    private final void G4(String str) {
    }

    private final void H2(hc2 hc2Var) {
    }

    private final void H4(String str) {
    }

    private final void I2(hc2 hc2Var) {
    }

    private final void J2(hc2 hc2Var) {
    }

    private final void K5(z77 z77Var) {
    }

    private final void L5(z77 z77Var) {
    }

    private final void M5(z77 z77Var) {
    }

    private final void O4(hc2 hc2Var) {
    }

    private final void P4(hc2 hc2Var) {
    }

    private final void Q2(hc2 hc2Var) {
    }

    private final void Q4(hc2 hc2Var) {
    }

    private final void R2(hc2 hc2Var) {
    }

    private final void S2(hc2 hc2Var) {
    }

    private final void T2(w77 w77Var) {
    }

    private final void U2(w77 w77Var) {
    }

    private final void U4(hc2 hc2Var) {
    }

    private final void V2(w77 w77Var) {
    }

    private final void V3(hc2 hc2Var) {
    }

    private final void V4(hc2 hc2Var) {
    }

    private final void W2(hc2 hc2Var) {
    }

    private final void W3(hc2 hc2Var) {
    }

    private final void W4(hc2 hc2Var) {
    }

    private final void X2(hc2 hc2Var) {
    }

    private final void X3(hc2 hc2Var) {
    }

    private final void X4(z77 z77Var) {
    }

    private final void Y2(hc2 hc2Var) {
    }

    private final void Y4(z77 z77Var) {
    }

    private final void Z4(z77 z77Var) {
    }

    private final void a5(hc2 hc2Var) {
    }

    private final void b5(hc2 hc2Var) {
    }

    private final void c3(hc2 hc2Var) {
    }

    private final void c5(hc2 hc2Var) {
    }

    private final void d3(hc2 hc2Var) {
    }

    private final void e3(hc2 hc2Var) {
    }

    private final void e4(hc2 hc2Var) {
    }

    private final void f4(hc2 hc2Var) {
    }

    private final void g4(hc2 hc2Var) {
    }

    private final void g5(hc2 hc2Var) {
    }

    private final void h4(hc2 hc2Var) {
    }

    private final void h5(hc2 hc2Var) {
    }

    private final void i3(hc2 hc2Var) {
    }

    private final void i4(hc2 hc2Var) {
    }

    private final void i5(hc2 hc2Var) {
    }

    private final void j3(hc2 hc2Var) {
    }

    private final void j4(hc2 hc2Var) {
    }

    private final void k3(hc2 hc2Var) {
    }

    private final void k4(hc2 hc2Var) {
    }

    private final void l4(hc2 hc2Var) {
    }

    private final void m4(hc2 hc2Var) {
    }

    private final void q4(hc2 hc2Var) {
    }

    private final void r4(hc2 hc2Var) {
    }

    private final void s2(hc2 hc2Var) {
    }

    private final void s4(hc2 hc2Var) {
    }

    private final void t2(hc2 hc2Var) {
    }

    private final void u2(hc2 hc2Var) {
    }

    private final void u3(hc2 hc2Var) {
    }

    private final void v2(hc2 hc2Var) {
    }

    private final void v3(hc2 hc2Var) {
    }

    private final void w2(hc2 hc2Var) {
    }

    private final void w3(hc2 hc2Var) {
    }

    private final void x2(hc2 hc2Var) {
    }

    private final void x3(hc2 hc2Var) {
    }

    private final void y3(hc2 hc2Var) {
    }

    private final void z3(hc2 hc2Var) {
    }

    @Override
    public final void C0(TLRPC.Document document) {
    }

    @Override
    public final void E(String str) {
    }

    @Override
    public final void F(TLRPC.Document document) {
    }

    @Override
    public final void I0(Object obj) {
    }

    @Override
    public final void L(TLRPC.Document document) {
    }

    @Override
    public final void S1(a3a a3aVar) {
    }

    @Override
    public final void T0(TLRPC.Document document) {
    }

    @Override
    public final void V(s8d s8dVar) {
    }

    @Override
    public final void W1(String str) {
    }

    @Override
    public final void b1(TLRPC.Document document) {
    }

    @Override
    public final void g0(TLRPC.Document document) {
    }

    @Override
    public final void k1(bba bbaVar) {
    }

    @Override
    public final void t0(String str) {
    }

    private final void D3(hc2 hc2Var, int i) {
    }

    private final void E2(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void E3(hc2 hc2Var, int i) {
    }

    private final void F2(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void F3(hc2 hc2Var, int i) {
    }

    private final void G2(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void I4(hc2 hc2Var, long j) {
    }

    private final void J4(hc2 hc2Var, long j) {
    }

    private final void K4(hc2 hc2Var, long j) {
    }

    private final void Y3(String str, String str2) {
    }

    private final void Z2(hc2 hc2Var, wr0 wr0Var) {
    }

    private final void Z3(String str, String str2) {
    }

    private final void a3(hc2 hc2Var, wr0 wr0Var) {
    }

    private final void a4(String str, String str2) {
    }

    private final void b3(hc2 hc2Var, wr0 wr0Var) {
    }

    private final void d5(hc2 hc2Var, xw7 xw7Var) {
    }

    private final void e5(hc2 hc2Var, xw7 xw7Var) {
    }

    private final void f3(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void f5(hc2 hc2Var, xw7 xw7Var) {
    }

    private final void g3(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void h3(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void j5(hc2 hc2Var, boolean z) {
    }

    private final void l5(hc2 hc2Var, boolean z) {
    }

    private final void m2(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void n2(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void n5(hc2 hc2Var, boolean z) {
    }

    private final void o2(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void o3(hc2 hc2Var, int i) {
    }

    private final void p3(hc2 hc2Var, int i) {
    }

    private final void p5(hc2 hc2Var, boolean z) {
    }

    private final void q3(hc2 hc2Var, int i) {
    }

    private final void r3(hc2 hc2Var, gfc gfcVar) {
    }

    private final void r5(hc2 hc2Var, boolean z) {
    }

    private final void s3(hc2 hc2Var, gfc gfcVar) {
    }

    private final void t3(hc2 hc2Var, gfc gfcVar) {
    }

    private final void t5(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void J0(rzc rzcVar, String str) {
    }

    @Override
    public final void o1(Object obj, Object obj2) {
    }

    @Override
    public final void z(q6c q6cVar, boolean z) {
    }

    private final void J3(hc2 hc2Var, float f2, float f3) {
    }

    private final void K3(hc2 hc2Var, float f2, float f3) {
    }

    private final void L3(hc2 hc2Var, float f2, float f3) {
    }

    private final void N2(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    private final void O2(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    private final void P2(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    private final void R4(hc2 hc2Var, float f2, float f3) {
    }

    private final void S4(hc2 hc2Var, float f2, float f3) {
    }

    private final void T4(hc2 hc2Var, float f2, float f3) {
    }

    private final void b4(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void c4(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void d4(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void f2(hc2 hc2Var, float f2, float f3) {
    }

    private final void h2(hc2 hc2Var, float f2, float f3) {
    }

    private final void k5(hc2 hc2Var, boolean z, boolean z2) {
    }

    private final void l2(hc2 hc2Var, float f2, float f3) {
    }

    private final void l3(hc2 hc2Var, int i, int i2) {
    }

    private final void m3(hc2 hc2Var, int i, int i2) {
    }

    private final void m5(hc2 hc2Var, boolean z, boolean z2) {
    }

    private final void n3(hc2 hc2Var, int i, int i2) {
    }

    private final void n4(hc2 hc2Var, float f2, float f3) {
    }

    private final void o4(hc2 hc2Var, float f2, float f3) {
    }

    private final void o5(hc2 hc2Var, boolean z, boolean z2) {
    }

    private final void p4(hc2 hc2Var, float f2, float f3) {
    }

    private final void q5(hc2 hc2Var, boolean z, boolean z2) {
    }

    private final void s5(hc2 hc2Var, boolean z, boolean z2) {
    }

    private final void u5(hc2 hc2Var, boolean z, boolean z2) {
    }

    private final void w4(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void x4(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void y4(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void B1(CharSequence charSequence, String str, mw1 mw1Var) {
    }

    private final void A3(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    private final void A4(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    private final void B3(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    private final void B4(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    private final void C3(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    private final void C4(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    private final void D4(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    private final void E4(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    private final void M3(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    private final void N3(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    private final void O3(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    private final void z4(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    @Override
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    private final void L4(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void M4(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void N4(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void P3(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    private final void Q3(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    private final void R3(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    private final void S3(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void T3(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void U3(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void o0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void K2(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    private final void L2(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    private final void M2(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void y(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void v5(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void w5(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void x5(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
