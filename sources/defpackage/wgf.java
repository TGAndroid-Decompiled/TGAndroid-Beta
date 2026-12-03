package defpackage;

import android.graphics.RectF;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.style.CharacterStyle;
import android.util.Base64;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
public final class wgf implements ks2, nta, w8c, l61, ls2, x6a, lha, n40, f93, uq6, ha4, gd2, zz9, jw7, cm1 {
    public static wgf F;
    public static wgf b;
    public final byte a;
    public static final wgf c = new wgf((byte) 1);
    public static final wgf d = new wgf((byte) 2);
    public static final wgf e = new wgf((byte) 3);
    public static final wgf f = new wgf((byte) 4);
    public static final wgf h = new wgf((byte) 5);
    public static final wgf n = new wgf((byte) 6);
    public static final wgf r = new wgf((byte) 7);
    public static final wgf s = new wgf((byte) 8);
    public static final wgf w = new wgf((byte) 9);
    public static final wgf x = new wgf((byte) 10);
    public static final wgf y = new wgf((byte) 11);
    public static final wgf E = new wgf((byte) 12);

    public wgf(byte b2) {
        this.a = b2;
    }

    public static String B0(fm5 fm5Var) {
        String str = fm5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) fm5Var.a().get("alt");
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

    public static synchronized void D0() {
        synchronized (wgf.class) {
            if (b == null) {
                b = new wgf((byte) 0);
            }
        }
    }

    public static String x0() {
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

    public static uga z0(qaf qafVar) {
        return new uga(System.currentTimeMillis() + 3600000, new e40(8), new i10(true, false, false), 10.0d, 1.2d, 60);
    }

    @Override
    public final boolean A1(pm pmVar) {
        return false;
    }

    @Override
    public final k4a D() {
        return new od0(-9223372036854775807L);
    }

    @Override
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final ij8 J1() {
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
    public final String M0(md2 md2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(md2 md2Var) {
        return 0;
    }

    @Override
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override
    public final boolean R1(u87 u87Var) {
        return true;
    }

    @Override
    public final lw1 S() {
        return null;
    }

    @Override
    public final int V() {
        return MediaCodecList.getCodecCount();
    }

    @Override
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(md2 md2Var) {
        return false;
    }

    @Override
    public final Object X(sn2 sn2Var) {
        switch (this.a) {
            case 1:
                Object j = sn2Var.j(new t59(ml0.class, Executor.class));
                j.getClass();
                return new r74((Executor) j);
            case 2:
            default:
                return new tyd((s4e) sn2Var.b(s4e.class), (s74) sn2Var.b(s74.class));
            case 3:
                return new t4e((pk7) sn2Var.b(pk7.class));
        }
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final CharacterStyle a0(md2 md2Var) {
        return null;
    }

    @Override
    public final Object apply(Object obj) {
        gff gffVar = (gff) obj;
        try {
            int i = gffVar.i();
            byte[] bArr = new byte[i];
            opf opfVar = new opf(i, bArr);
            asf a = xrf.c.a(gff.class);
            gxd gxdVar = opfVar.a;
            gxd gxdVar2 = gxdVar;
            if (gxdVar == null) {
                ?? obj2 = new Object();
                Charset charset = lqf.a;
                obj2.a = opfVar;
                opfVar.a = obj2;
                gxdVar2 = obj2;
            }
            a.g(gffVar, gxdVar2);
            if (i - opfVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            rkc.f(en4.x("Serializing ", gffVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final long c() {
        return 0L;
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final h93 createDataSource() {
        return new qg0(false);
    }

    @Override
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override
    public final v7c e0(int i, int i2) {
        return new rq3();
    }

    @Override
    public final List f(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (wr2 wr2Var : componentRegistrar.getComponents()) {
            String str = wr2Var.a;
            if (str != null) {
                f92 f92Var = new f92(str, wr2Var, (byte) 9);
                Set set = wr2Var.b;
                Set set2 = wr2Var.c;
                byte b2 = wr2Var.d;
                boolean z = wr2Var.e;
                wr2Var = new wr2(str, set, set2, b2, z ? 1 : 0, f92Var, wr2Var.g);
            }
            arrayList.add(wr2Var);
        }
        return arrayList;
    }

    @Override
    public final boolean g() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean i0(fm1 fm1Var, float f2, float f3) {
        return false;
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
    public final byte[] j(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override
    public final boolean j1(u87 u87Var) {
        return dq1.a(u87Var);
    }

    @Override
    public final boolean j2(md2 md2Var, u87 u87Var) {
        return false;
    }

    @Override
    public final boolean k0(md2 md2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(md2 md2Var, int i) {
        return false;
    }

    @Override
    public final asb l2() {
        return null;
    }

    @Override
    public final long o(cd3 cd3Var) {
        return -1L;
    }

    @Override
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i >= i2) {
            if (i3 != 1 && i3 != 2) {
                pf6.i(ep9.j(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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
        pf6.i("Illegal use of DownsampleAudioResampler");
    }

    @Override
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final boolean t(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override
    public final uga t0(qaf qafVar, JSONObject jSONObject) {
        return z0(qafVar);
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
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(md2Var.getContext(), str);
    }

    @Override
    public final boolean v0() {
        return false;
    }

    @Override
    public final e w() {
        return null;
    }

    @Override
    public final boolean w0(md2 md2Var) {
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
    public final void B() {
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
    public final void h() {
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
    public final void A(md2 md2Var) {
    }

    @Override
    public final void C0(md2 md2Var) {
    }

    @Override
    public final void G(md2 md2Var) {
    }

    @Override
    public final void G1(md2 md2Var) {
    }

    @Override
    public final void I(long j) {
    }

    @Override
    public final void I1(md2 md2Var) {
    }

    @Override
    public final void J(fm1 fm1Var) {
    }

    @Override
    public final void J0(md2 md2Var) {
    }

    @Override
    public final void N0(md2 md2Var) {
    }

    @Override
    public final void N1(md2 md2Var) {
    }

    @Override
    public final void O(md2 md2Var) {
    }

    @Override
    public final void Q(md2 md2Var) {
    }

    @Override
    public final void T(u87 u87Var) {
    }

    @Override
    public final void T0(md2 md2Var) {
    }

    @Override
    public final void X0(md2 md2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(md2 md2Var) {
    }

    @Override
    public final void b0(fm1 fm1Var) {
    }

    @Override
    public final void d0(u87 u87Var) {
    }

    @Override
    public final void e2(md2 md2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(md2 md2Var) {
    }

    @Override
    public final void i(fm1 fm1Var) {
    }

    @Override
    public final void j0(md2 md2Var) {
    }

    @Override
    public final void l(md2 md2Var) {
    }

    @Override
    public final void m0(k4a k4aVar) {
    }

    @Override
    public final void m2(md2 md2Var) {
    }

    @Override
    public final void n(fm1 fm1Var) {
    }

    @Override
    public final void n1(r87 r87Var) {
    }

    @Override
    public final void p0(long j) {
    }

    @Override
    public final void v1(md2 md2Var) {
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override
    public final void A0(md2 md2Var, boolean z) {
    }

    @Override
    public final void C(fm1 fm1Var, int i) {
    }

    @Override
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(md2 md2Var, r88 r88Var) {
    }

    @Override
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(md2 md2Var, int i) {
    }

    @Override
    public final void k(fm1 fm1Var, String str) {
    }

    @Override
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(md2 md2Var, boolean z) {
    }

    @Override
    public final void q1(md2 md2Var, int i) {
    }

    @Override
    public final void u0(md2 md2Var, long j) {
    }

    @Override
    public final void y1(md2 md2Var, gr0 gr0Var) {
    }

    @Override
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void f0(fm1 fm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void f1(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void h2(md2 md2Var, boolean z, boolean z2) {
    }

    @Override
    public final void m(fm1 fm1Var, int i, int i2) {
    }

    @Override
    public final void n0(md2 md2Var, int i, int i2) {
    }

    @Override
    public final void q(fm1 fm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void r1(md2 md2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void W(md2 md2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(md2 md2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(md2 md2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void y(fm1 fm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
