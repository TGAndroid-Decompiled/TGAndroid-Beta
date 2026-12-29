package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class yji implements qs2, rxa, OnFailureListener, g1f, ia7, kk0, an0, l55, dpb, fv3, g93, iu6, id2, z4g, e79, v88, jl2 {
    public static yji b;
    public final byte a;
    public static final yji c = new yji((byte) 1);
    public static final yji d = new yji((byte) 2);
    public static final yji e = new yji((byte) 3);
    public static final yji f = new yji((byte) 4);
    public static final yji h = new yji((byte) 5);
    public static final yji n = new yji((byte) 6);
    public static final yji r = new yji((byte) 7);
    public static final yji s = new yji((byte) 8);
    public static final yji w = new yji((byte) 9);
    public static final yji x = new yji((byte) 10);
    public static final yji y = new yji((byte) 11);
    public static final yji H = new yji((byte) 12);

    public yji(byte b2) {
        this.a = b2;
    }

    public static void M3(JsonReader jsonReader, dv5 dv5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                bcb bcbVar = null;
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
                                    throw u88.c("The HOST string is present but empty");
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
                        bcbVar = new bcb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (bcbVar != null) {
                            dv5Var.c(new acb(str, str2, bcbVar));
                            z = true;
                        } else {
                            throw u88.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw u88.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw u88.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw u88.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void N3(JsonReader jsonReader, dv5 dv5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    dv5Var.c(nextString);
                } else {
                    throw u88.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw u88.c("The PATHWAY-PRIORITY array is present but empty");
    }

    @Override
    public final void A(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean C0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final void D1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final boolean E1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(pd2 pd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void J1() {
        byte b2 = this.a;
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K1(nn nnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final ol0 L0(String str, ah0 ah0Var, EnumMap enumMap) {
        y74 y74Var;
        int i;
        if (!str.isEmpty()) {
            if (ah0Var == ah0.d) {
                o64 o64Var = o64.a;
                if (enumMap.containsKey(o64Var)) {
                    y74Var = y74.valueOf(enumMap.get(o64Var).toString());
                } else {
                    y74Var = y74.L;
                }
                o64 o64Var2 = o64.c;
                if (enumMap.containsKey(o64Var2)) {
                    i = Integer.parseInt(enumMap.get(o64Var2).toString());
                    if (i < 0) {
                        ej6.j(mob.j(i, "Negative margin is not allowed: "));
                        return null;
                    }
                } else {
                    i = 4;
                }
                m01 m01Var = (m01) r64.b(str, y74Var, enumMap).f;
                if (m01Var != null) {
                    if (i >= 0) {
                        int i2 = m01Var.b;
                        int i3 = m01Var.c;
                        long j = i << 1;
                        long j2 = i2 + j;
                        long j3 = i3 + j;
                        if (j2 <= 2147483647L && j3 <= 2147483647L) {
                            int i4 = (int) j2;
                            int i5 = (int) j3;
                            int max = Math.max(0, i4);
                            int max2 = Math.max(0, i5);
                            int min = Math.min(max / i4, max2 / i5);
                            int i6 = (max - (i2 * min)) / 2;
                            int i7 = (max2 - (i3 * min)) / 2;
                            ol0 ol0Var = new ol0(max, max2);
                            int i8 = 0;
                            while (i8 < i3) {
                                int i9 = i6;
                                int i10 = 0;
                                while (i10 < i2) {
                                    if (m01Var.d(i10, i8) == 1) {
                                        ol0Var.e(i9, i7, min, min);
                                    }
                                    i10++;
                                    i9 += min;
                                }
                                i8++;
                                i7 += min;
                            }
                            return ol0Var;
                        }
                        ej6.j(mob.j(i, "Quiet zone too large: "));
                        return null;
                    }
                    ej6.j(mob.j(i, "Negative quiet zone is not allowed: "));
                    return null;
                }
                rfe.a();
                return null;
            }
            ej6.i(ah0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        ej6.j("Found empty contents");
        return null;
    }

    @Override
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final int N1() {
        return 0;
    }

    @Override
    public final void O(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int O0() {
        return 0;
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int P(pd2 pd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void P1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final void Q1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final hw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final float R0() {
        return -1.0f;
    }

    @Override
    public final go8 R1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void S(dc7 dc7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean T1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void V1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void W(int i) {
        byte b2 = this.a;
    }

    @Override
    public final String W0(pd2 pd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Y0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean a0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final zu3 b(cv3 cv3Var, et4 et4Var) {
        if (et4Var.x == null) {
            return null;
        }
        return new a84(new yu3(6001, new Exception()));
    }

    @Override
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void b1() {
        byte b2 = this.a;
    }

    @Override
    public final void b2(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean c() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c0(dc7 dc7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void c1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final i93 createDataSource() {
        return new qh0(false);
    }

    @Override
    public final ev3 d(cv3 cv3Var, et4 et4Var) {
        return ev3.t;
    }

    @Override
    public final void d0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final void e0(pd2 pd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void e1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void e2(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final long f() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final void f1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void g0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean g2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object mo6get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(ww8.a, new oc0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(ww8.c, new oc0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(d4a.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(ww8.b, new oc0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= ww8.values().length) {
                            return new nc0(obj, hashMap);
                        }
                        rfe.b("Not all priorities have been configured");
                        return null;
                    }
                    i3g.j("Null flags");
                    return null;
                }
                i3g.j("Null flags");
                return null;
            }
            i3g.j("Null flags");
            return null;
        }
        i3g.j("Null flags");
        return null;
    }

    @Override
    public final boolean h(et4 et4Var) {
        String str = et4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean h0(pd2 pd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long i() {
        throw new NoSuchElementException();
    }

    @Override
    public final void i2() {
        byte b2 = this.a;
    }

    @Override
    public final boolean j() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void j1(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final long k() {
        throw new NoSuchElementException();
    }

    @Override
    public final int k0() {
        return 0;
    }

    @Override
    public final void k1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final zje k2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void l2(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final fpb m(et4 et4Var) {
        String str = et4Var.t;
        List list = et4Var.w;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return new us2(list);
                case 1:
                    return new zia((byte) 14);
                case 2:
                    return new be3((byte) 25);
                case 3:
                    return new uk9((byte) 16);
                case 4:
                    return new j6f(list);
                case 5:
                    return new vza(list);
                case 6:
                    return new dof(list);
                case 7:
                    return new sob();
                case '\b':
                    return new k5f();
            }
        }
        ej6.j(h50.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void n() {
        byte b2 = this.a;
    }

    @Override
    public final boolean n1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final boolean o1(dc7 dc7Var) {
        byte b2 = this.a;
        return oq1.a(dc7Var);
    }

    @Override
    public final void onFailure(Exception exc) {
        r75 r75Var = io7.e;
        if (Log.isLoggable(r75Var.a, 6)) {
            String str = r75Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object q(Uri uri, m93 m93Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(m93Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? yu5Var = new yu5(4);
                ?? yu5Var2 = new yu5(4);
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
                        N3(jsonReader, yu5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        M3(jsonReader, yu5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                gj9 g = yu5Var.g();
                if (!g.isEmpty()) {
                    ccb ccbVar = new ccb(i, j, uri2, g, yu5Var2.g());
                    jsonReader.close();
                    return ccbVar;
                }
                throw u88.c("PATHWAY-PRIORITY field is missing");
            }
            throw u88.c("Steering manifest JSON should be an object at root");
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
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                Object i = vn2Var.i(new sa9(pm0.class, Executor.class));
                i.getClass();
                return new w84((Executor) i);
            default:
                ArrayList arrayList = new ArrayList(vn2Var.K(aag.class));
                ryh.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, b27.e);
                return new bch((Context) vn2Var.b(Context.class), (aag) arrayList.get(0));
        }
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void r0(pd2 pd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void s0() {
        byte b2 = this.a;
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void t() {
        byte b2 = this.a;
    }

    @Override
    public final void t1(zb7 zb7Var) {
        byte b2 = this.a;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
        byte b2 = this.a;
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
        byte b2 = this.a;
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final int v(et4 et4Var) {
        if (et4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int v1() {
        return 0;
    }

    @Override
    public final String w(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void w0(pd2 pd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final int x(et4 et4Var) {
        String str = et4Var.t;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                case 1:
                case 2:
                    return 2;
                case 3:
                    return 1;
                case 4:
                    return 2;
                case 5:
                    return 1;
                case 6:
                    return 2;
                case 7:
                case '\b':
                    return 1;
            }
        }
        ej6.j(h50.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final boolean x0(pd2 pd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1(pd2 pd2Var, int i) {
        byte b2 = this.a;
    }

    public final void y(t64 t64Var) {
        t64Var.a(ash.class, h2h.a);
        t64Var.a(k2i.class, ngh.a);
        t64Var.a(ish.class, l2h.a);
        t64Var.a(mth.class, u2h.a);
        t64Var.a(xsh.class, q2h.a);
        t64Var.a(fth.class, b3h.a);
        t64Var.a(bnh.class, gxg.a);
        t64Var.a(xmh.class, axg.a);
        t64Var.a(bqh.class, a1h.a);
        t64Var.a(h1i.class, teh.a);
        t64Var.a(rmh.class, twg.a);
        t64Var.a(lmh.class, pwg.a);
        t64Var.a(ws6.class, u5h.a);
        t64Var.a(a5i.class, tzg.a);
        t64Var.a(nph.class, l0h.a);
        t64Var.a(xoh.class, nzg.a);
        t64Var.a(hvh.class, z5h.a);
        t64Var.a(w0i.class, eeh.a);
        t64Var.a(y0i.class, keh.a);
        t64Var.a(q0i.class, zdh.a);
        t64Var.a(duh.class, d4h.a);
        t64Var.a(w4i.class, qsg.a);
        t64Var.a(juh.class, j4h.a);
        t64Var.a(rwh.class, r8h.a);
        t64Var.a(fxh.class, i9h.a);
        t64Var.a(cxh.class, c9h.a);
        t64Var.a(wwh.class, v8h.a);
        t64Var.a(azh.class, jbh.a);
        t64Var.a(ezh.class, obh.a);
        t64Var.a(lzh.class, nch.a);
        t64Var.a(izh.class, gch.a);
        t64Var.a(xth.class, w3h.a);
        t64Var.a(qzh.class, tch.a);
        t64Var.a(vzh.class, zch.a);
        t64Var.a(zzh.class, fdh.a);
        t64Var.a(d0i.class, kdh.a);
        t64Var.a(m0i.class, rdh.a);
        t64Var.a(i0i.class, vdh.a);
        t64Var.a(xyh.class, lah.a);
        t64Var.a(hrh.class, x1h.a);
        t64Var.a(qyh.class, vah.a);
        t64Var.a(kyh.class, qah.a);
        t64Var.a(ryh.class, bbh.a);
        t64Var.a(c1i.class, oeh.a);
        t64Var.a(e3i.class, jih.a);
        t64Var.a(mkh.class, kug.a);
        t64Var.a(akh.class, ytg.a);
        t64Var.a(ujh.class, stg.a);
        t64Var.a(gkh.class, cug.a);
        t64Var.a(vkh.class, tug.a);
        t64Var.a(rkh.class, pug.a);
        t64Var.a(zkh.class, wug.a);
        t64Var.a(flh.class, zug.a);
        t64Var.a(klh.class, fvg.a);
        t64Var.a(plh.class, lvg.a);
        t64Var.a(ulh.class, svg.a);
        t64Var.a(kkg.class, wrg.a);
        t64Var.a(wkg.class, gsg.a);
        t64Var.a(pkg.class, bsg.a);
        t64Var.a(xqh.class, o1h.a);
        t64Var.a(fnh.class, nxg.a);
        t64Var.a(cfg.class, glg.a);
        t64Var.a(zeg.class, llg.a);
        t64Var.a(ooh.class, pyg.a);
        t64Var.a(ufg.class, qlg.a);
        t64Var.a(kfg.class, vlg.a);
        t64Var.a(chg.class, zng.a);
        t64Var.a(xgg.class, fog.a);
        t64Var.a(igg.class, zlg.a);
        t64Var.a(agg.class, fmg.a);
        t64Var.a(sig.class, hpg.a);
        t64Var.a(mig.class, ppg.a);
        t64Var.a(kjg.class, jqg.a);
        t64Var.a(ejg.class, pqg.a);
        t64Var.a(hkg.class, mrg.a);
        t64Var.a(ekg.class, qrg.a);
        t64Var.a(rjg.class, sqg.a);
        t64Var.a(ojg.class, yqg.a);
        t64Var.a(akg.class, erg.a);
        t64Var.a(vjg.class, hrg.a);
        t64Var.a(f4i.class, jfh.a);
        t64Var.a(h3i.class, txg.a);
        t64Var.a(v3i.class, t3h.a);
        t64Var.a(r3i.class, n3h.a);
        t64Var.a(pge.class, zzg.a);
        t64Var.a(b4i.class, dfh.a);
        t64Var.a(y3i.class, zeh.a);
        t64Var.a(i4i.class, ofh.a);
        t64Var.a(o3i.class, f1h.a);
        t64Var.a(t4i.class, wih.a);
        t64Var.a(r4i.class, ajh.a);
        t64Var.a(l4i.class, qih.a);
        t64Var.a(l1i.class, wfh.a);
        t64Var.a(sqh.class, j1h.a);
        t64Var.a(lrh.class, c2h.a);
        t64Var.a(njh.class, usg.a);
        t64Var.a(rph.class, p0h.a);
        t64Var.a(drh.class, s1h.a);
        t64Var.a(soh.class, wyg.a);
        t64Var.a(xnh.class, byg.a);
        t64Var.a(eoh.class, fyg.a);
        t64Var.a(unh.class, yxg.a);
        t64Var.a(koh.class, lyg.a);
        t64Var.a(tth.class, i3h.a);
        t64Var.a(nth.class, f3h.a);
        t64Var.a(veg.class, dlg.a);
        t64Var.a(v2i.class, hhh.a);
        t64Var.a(b3i.class, shh.a);
        t64Var.a(y2i.class, mhh.a);
        t64Var.a(ijh.class, ksg.a);
        t64Var.a(imh.class, iwg.a);
        t64Var.a(dmh.class, ewg.a);
        t64Var.a(zlh.class, yvg.a);
        t64Var.a(muh.class, y4h.a);
        t64Var.a(yuh.class, l5h.a);
        t64Var.a(suh.class, f5h.a);
        t64Var.a(tgg.class, mng.a);
        t64Var.a(ogg.class, sng.a);
        t64Var.a(nvh.class, f6h.a);
        t64Var.a(bwh.class, x7h.a);
        t64Var.a(rvh.class, l6h.a);
        t64Var.a(wvh.class, q6h.a);
        t64Var.a(zhg.class, jog.a);
        t64Var.a(uhg.class, oog.a);
        t64Var.a(u1i.class, hgh.a);
        t64Var.a(q1i.class, bgh.a);
        t64Var.a(q2i.class, tgh.a);
        t64Var.a(t2i.class, dhh.a);
        t64Var.a(jxh.class, o9h.a);
        t64Var.a(gyh.class, gah.a);
        t64Var.a(pxh.class, u9h.a);
        t64Var.a(cyh.class, bah.a);
        t64Var.a(zig.class, xpg.a);
        t64Var.a(xig.class, dqg.a);
        t64Var.a(vph.class, u0h.a);
        t64Var.a(cph.class, g0h.a);
        t64Var.a(dwh.class, c8h.a);
        t64Var.a(nwh.class, n8h.a);
        t64Var.a(hwh.class, g8h.a);
        t64Var.a(jig.class, xog.a);
        t64Var.a(dig.class, bpg.a);
    }

    @Override
    public final int y0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void z(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean z0(p97 p97Var) {
        return false;
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        byte b2 = this.a;
        f21.u(pd2Var.getContext(), str);
    }

    private final void G3() {
    }

    private final void H3() {
    }

    private final void I() {
    }

    private final void K3() {
    }

    private final void L3() {
    }

    private final void M() {
    }

    private final void Q3() {
    }

    private final void R3() {
    }

    private final void U2() {
    }

    private final void V2() {
    }

    private final void f0() {
    }

    private final void i0() {
    }

    private final void u2() {
    }

    private final void v2() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void s() {
    }

    private final void A0(pd2 pd2Var) {
    }

    private final void E2(pd2 pd2Var) {
    }

    private final void F1(pd2 pd2Var) {
    }

    private final void F2(pd2 pd2Var) {
    }

    private final void H1(pd2 pd2Var) {
    }

    private final void I3(int i) {
    }

    private final void J0(pd2 pd2Var) {
    }

    private final void J3(int i) {
    }

    private final void K0(pd2 pd2Var) {
    }

    private final void K2(pd2 pd2Var) {
    }

    private final void L2(pd2 pd2Var) {
    }

    private final void M0(zb7 zb7Var) {
    }

    private final void M2(pd2 pd2Var) {
    }

    private final void N0(zb7 zb7Var) {
    }

    private final void N2(pd2 pd2Var) {
    }

    private final void O2(pd2 pd2Var) {
    }

    private final void O3(dc7 dc7Var) {
    }

    private final void P2(pd2 pd2Var) {
    }

    private final void P3(dc7 dc7Var) {
    }

    private final void S2(pd2 pd2Var) {
    }

    private final void T(pd2 pd2Var) {
    }

    private final void T2(pd2 pd2Var) {
    }

    private final void U(pd2 pd2Var) {
    }

    private final void V(pd2 pd2Var) {
    }

    private final void X0(pd2 pd2Var) {
    }

    private final void Z(pd2 pd2Var) {
    }

    private final void Z0(pd2 pd2Var) {
    }

    private final void c3(String str) {
    }

    private final void d3(String str) {
    }

    private final void i3(pd2 pd2Var) {
    }

    private final void j3(pd2 pd2Var) {
    }

    private final void m0(pd2 pd2Var) {
    }

    private final void m2(pd2 pd2Var) {
    }

    private final void m3(pd2 pd2Var) {
    }

    private final void n0(pd2 pd2Var) {
    }

    private final void n2(pd2 pd2Var) {
    }

    private final void n3(pd2 pd2Var) {
    }

    private final void o2(pd2 pd2Var) {
    }

    private final void o3(dc7 dc7Var) {
    }

    private final void p2(pd2 pd2Var) {
    }

    private final void p3(dc7 dc7Var) {
    }

    private final void q1(pd2 pd2Var) {
    }

    private final void q3(pd2 pd2Var) {
    }

    private final void r1(pd2 pd2Var) {
    }

    private final void r3(pd2 pd2Var) {
    }

    private final void t0(pd2 pd2Var) {
    }

    private final void u3(pd2 pd2Var) {
    }

    private final void v3(pd2 pd2Var) {
    }

    @Override
    public final long g(long j) {
        return j;
    }

    private final void A3(pd2 pd2Var, boolean z) {
    }

    private final void C1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void C3(pd2 pd2Var, boolean z) {
    }

    private final void D(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void G(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H2(String str, String str2) {
    }

    private final void U1(pd2 pd2Var, int i) {
    }

    private final void a2(pd2 pd2Var, int i) {
    }

    private final void c2(pd2 pd2Var, whc whcVar) {
    }

    private final void e3(pd2 pd2Var, long j) {
    }

    private final void f3(pd2 pd2Var, long j) {
    }

    private final void h1(pd2 pd2Var, es0 es0Var) {
    }

    private final void i1(pd2 pd2Var, es0 es0Var) {
    }

    private final void j2(pd2 pd2Var, whc whcVar) {
    }

    private final void o0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s2(pd2 pd2Var, int i) {
    }

    private final void s3(pd2 pd2Var, f18 f18Var) {
    }

    private final void t2(pd2 pd2Var, int i) {
    }

    private final void t3(pd2 pd2Var, f18 f18Var) {
    }

    private final void w1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void w3(pd2 pd2Var, boolean z) {
    }

    private final void y3(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void e(p97 p97Var, boolean z) {
    }

    @Override
    public final void l1(n55 n55Var, long j) {
    }

    @Override
    public final void o(Looper looper, mq8 mq8Var) {
    }

    private final void B(pd2 pd2Var, float f2, float f3) {
    }

    private final void B3(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void C(pd2 pd2Var, float f2, float f3) {
    }

    private final void D3(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void F0(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    private final void I0(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    private final void I1(pd2 pd2Var, int i, int i2) {
    }

    private final void I2(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void L1(pd2 pd2Var, int i, int i2) {
    }

    private final void Q2(pd2 pd2Var, float f2, float f3) {
    }

    private final void R2(pd2 pd2Var, float f2, float f3) {
    }

    private final void W2(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X2(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void k3(pd2 pd2Var, float f2, float f3) {
    }

    private final void l3(pd2 pd2Var, float f2, float f3) {
    }

    private final void w2(pd2 pd2Var, float f2, float f3) {
    }

    private final void x2(pd2 pd2Var, float f2, float f3) {
    }

    private final void x3(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void z3(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void Y2(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    private final void Z2(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    private final void a3(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    private final void b3(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    private final void q2(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    private final void r2(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    private final void y2(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void B0(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    private final void E0(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    private final void E3(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void F3(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
