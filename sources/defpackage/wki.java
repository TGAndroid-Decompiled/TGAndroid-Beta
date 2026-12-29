package defpackage;

import android.graphics.RectF;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaDrmException;
import android.text.style.CharacterStyle;
import android.util.Base64;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
public final class wki implements qs2, sia, g1f, mm1, an0, SuccessContinuation, n94, k55, wu6, zb4, id2, o4a, r18 {
    public static wki I;
    public static wki b;
    public final byte a;
    public static final wki c = new wki((byte) 1);
    public static final wki d = new wki((byte) 2);
    public static final wki e = new wki((byte) 3);
    public static final wki f = new wki((byte) 4);
    public static final wki h = new wki((byte) 5);
    public static final wki n = new wki((byte) 6);
    public static final wki r = new wki((byte) 7);
    public static final wki s = new wki((byte) 8);
    public static final wki w = new wki((byte) 9);
    public static final wki x = new wki((byte) 10);
    public static final wki y = new wki((byte) 11);
    public static final wki H = new wki((byte) 12);

    public wki(byte b2) {
        this.a = b2;
    }

    public static synchronized void A2() {
        synchronized (wki.class) {
            if (b == null) {
                b = new wki((byte) 0);
            }
        }
    }

    public static String i1() {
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

    public static String z2(yo5 yo5Var) {
        String str = yo5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) yo5Var.a().get("alt");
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

    @Override
    public final void A0(pm1 pm1Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override
    public final e B() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final l94 B0(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean C0(long j) {
        return false;
    }

    @Override
    public final void D(pm1 pm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final void E0(pb2 pb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        byte b2 = this.a;
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final void G(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final int I0() {
        return 1;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void K0(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean L0(pm1 pm1Var, float f2, float f3) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void M(pm1 pm1Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final boolean N0() {
        return false;
    }

    @Override
    public final int N1() {
        return 0;
    }

    @Override
    public final int O0() {
        return 0;
    }

    @Override
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final float R0() {
        return -1.0f;
    }

    @Override
    public final go8 R1() {
        return null;
    }

    @Override
    public final boolean T1(long j) {
        return false;
    }

    @Override
    public final b9a U() {
        return new pe0(-9223372036854775807L);
    }

    @Override
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override
    public final void V(long j) {
        byte b2 = this.a;
    }

    @Override
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean X0(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override
    public final void Z(o2c o2cVar) {
        byte b2 = this.a;
    }

    @Override
    public final e0f Z0(int i, int i2) {
        return new fs3();
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override
    public final long a() {
        byte b2 = this.a;
        return 0L;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final Object apply(Object obj) {
        u9i u9iVar = (u9i) obj;
        try {
            int i = u9iVar.i();
            byte[] bArr = new byte[i];
            bki bkiVar = new bki(i, bArr);
            nmi a = kmi.c.a(u9i.class);
            ovf ovfVar = bkiVar.a;
            if (ovfVar == null) {
                ovfVar = new ovf(bkiVar);
            }
            a.d(u9iVar, ovfVar);
            if (i - bkiVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            cze.g(zt6.o("Serializing ", u9iVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override
    public final long b() {
        byte b2 = this.a;
        return 0L;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final MediaCodecInfo d(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override
    public final Map e(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object f() {
        return new nr7(true);
    }

    @Override
    public final byte[] f0(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final m94 g() {
        throw new IllegalStateException();
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final void h(Object obj, i7f i7fVar) {
        c05 a;
        Map a2 = ((nr7) obj).a();
        hu8 n2 = ju8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((eu8) entry.getKey()).a;
            if (value instanceof Boolean) {
                mu8 v = ou8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((ou8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                mu8 v2 = ou8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((ou8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                mu8 v3 = ou8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((ou8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                mu8 v4 = ou8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((ou8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                mu8 v5 = ou8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((ou8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                mu8 v6 = ou8.v();
                v6.c();
                ((ou8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                mu8 v7 = ou8.v();
                ku8 o = lu8.o();
                o.c();
                ((lu8) o.b).l((Set) value);
                v7.c();
                ((ou8) v7.b).D((lu8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                mu8 v8 = ou8.v();
                byte[] bArr = (byte[]) value;
                h71 h2 = h71.h(0, bArr.length, bArr);
                v8.c();
                ((ou8) v8.b).x(h2);
                a = v8.a();
            } else {
                rfe.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((ju8) n2.b).m().put(str, (ou8) a);
        }
        ju8 ju8Var = (ju8) n2.a();
        int a3 = ju8Var.a(null);
        Logger logger = sm2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        sm2 sm2Var = new sm2(i7fVar, a3);
        ju8Var.b(sm2Var);
        if (sm2Var.d > 0) {
            sm2Var.j();
        }
    }

    @Override
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override
    public final long i(td3 td3Var) {
        return -1L;
    }

    @Override
    public final void i0(pm1 pm1Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void k(pm1 pm1Var) {
        byte b2 = this.a;
    }

    @Override
    public final int k0() {
        return 0;
    }

    @Override
    public final zje k2() {
        return null;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final void m(pm1 pm1Var, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    @Override
    public final Object n0(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            ju8 o = ju8.o(fileInputStream);
            nr7 nr7Var = new nr7(false);
            fu8[] fu8VarArr = (fu8[]) Arrays.copyOf(new fu8[0], 0);
            nr7Var.b();
            if (fu8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    ou8 ou8Var = (ou8) entry.getValue();
                    str.getClass();
                    ou8Var.getClass();
                    int u = ou8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = gu8.a[nu8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            nr7Var.d(new eu8(str), Boolean.valueOf(ou8Var.l()));
                            break;
                        case 2:
                            nr7Var.d(new eu8(str), Float.valueOf(ou8Var.p()));
                            break;
                        case 3:
                            nr7Var.d(new eu8(str), Double.valueOf(ou8Var.o()));
                            break;
                        case 4:
                            nr7Var.d(new eu8(str), Integer.valueOf(ou8Var.q()));
                            break;
                        case 5:
                            nr7Var.d(new eu8(str), Long.valueOf(ou8Var.r()));
                            break;
                        case 6:
                            eu8 eu8Var = new eu8(str);
                            String s2 = ou8Var.s();
                            s2.getClass();
                            nr7Var.d(eu8Var, s2);
                            break;
                        case 7:
                            eu8 eu8Var2 = new eu8(str);
                            py5 n2 = ou8Var.t().n();
                            n2.getClass();
                            nr7Var.d(eu8Var2, nn2.m(n2));
                            break;
                        case 8:
                            eu8 eu8Var3 = new eu8(str);
                            h71 m = ou8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = qy5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            nr7Var.d(eu8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new nr7(new LinkedHashMap(nr7Var.a()), true);
            }
            fu8 fu8Var = fu8VarArr[0];
            throw null;
        } catch (ez5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final void o(pm1 pm1Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final int o0() {
        return MediaCodecList.getCodecCount();
    }

    @Override
    public final boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override
    public final void p0(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override
    public final void q(pm1 pm1Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                Object i = vn2Var.i(new sa9(g7f.class, Executor.class));
                i.getClass();
                return new w84((Executor) i);
            case 2:
            default:
                return new jtg((izg) vn2Var.b(izg.class), (x84) vn2Var.b(x84.class));
            case 3:
                return new jzg((do7) vn2Var.b(do7.class));
        }
    }

    @Override
    public final void t0(pm1 pm1Var) {
        byte b2 = this.a;
    }

    @Override
    public final Task then(Object obj) {
        Void r1 = (Void) obj;
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final int v1() {
        return 0;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final qw4 x(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override
    public final byte[] y() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override
    public final void C() {
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void z0() {
    }

    private final void l1(pm1 pm1Var) {
    }

    private final void n2(pm1 pm1Var) {
    }

    private final void o2(pm1 pm1Var) {
    }

    private final void p2(o2c o2cVar) {
    }

    private final void q1(pm1 pm1Var) {
    }

    private final void q2(o2c o2cVar) {
    }

    private final void r1(pm1 pm1Var) {
    }

    private final void r2(long j) {
    }

    private final void s2(long j) {
    }

    private final void v2(pm1 pm1Var) {
    }

    private final void w1(pm1 pm1Var) {
    }

    private final void w2(pm1 pm1Var) {
    }

    private final void x2(pm1 pm1Var) {
    }

    private final void y2(pm1 pm1Var) {
    }

    @Override
    public final void A(pd2 pd2Var) {
    }

    @Override
    public final void D1(pd2 pd2Var) {
    }

    @Override
    public final void F(pd2 pd2Var) {
    }

    @Override
    public final void H0(pd2 pd2Var) {
    }

    @Override
    public final void I(n55 n55Var) {
    }

    @Override
    public final void M0(long j) {
    }

    @Override
    public final void O(pd2 pd2Var) {
    }

    @Override
    public final void P1(pd2 pd2Var) {
    }

    @Override
    public final void Q(pd2 pd2Var) {
    }

    @Override
    public final void Q1(pd2 pd2Var) {
    }

    @Override
    public final void S(dc7 dc7Var) {
    }

    @Override
    public final void S0(pd2 pd2Var) {
    }

    @Override
    public final void T(byte[] bArr) {
    }

    @Override
    public final void V1(pd2 pd2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void Y0(pd2 pd2Var) {
    }

    @Override
    public final void c0(dc7 dc7Var) {
    }

    @Override
    public final void c1(pd2 pd2Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void e1(pd2 pd2Var) {
    }

    @Override
    public final void e2(pd2 pd2Var) {
    }

    @Override
    public final void f1(pd2 pd2Var) {
    }

    @Override
    public final void g0(pd2 pd2Var) {
    }

    @Override
    public final void h1(b9a b9aVar) {
    }

    @Override
    public final void k1(pd2 pd2Var) {
    }

    @Override
    public final void l2(pd2 pd2Var) {
    }

    @Override
    public final void p(pd2 pd2Var) {
    }

    @Override
    public final void s(kq6 kq6Var) {
    }

    @Override
    public final void t1(zb7 zb7Var) {
    }

    private final void H1(pm1 pm1Var, String str) {
    }

    private final void I1(pm1 pm1Var, String str) {
    }

    private final void a2(pm1 pm1Var, int i) {
    }

    private final void c2(pm1 pm1Var, int i) {
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override
    public final void J0(byte[] bArr, mq8 mq8Var) {
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void S1(String str, String str2) {
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override
    public final void x1(pd2 pd2Var, int i) {
    }

    private final void C1(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    private final void F1(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    private final void j2(pm1 pm1Var, int i, int i2) {
    }

    private final void m2(pm1 pm1Var, int i, int i2) {
    }

    private final void t2(pb2 pb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    private final void u2(pb2 pb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void b2(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    @Override
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    private final void L1(pm1 pm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void U1(pm1 pm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void H(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
