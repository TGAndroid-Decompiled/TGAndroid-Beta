package defpackage;

import android.graphics.RectF;
import android.location.Location;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Looper;
import android.os.Parcel;
import android.text.style.CharacterStyle;
import android.util.Base64;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
public final class wuf implements mv2, ir9, xnc, r95, ao0, s95, yyb, ly3, v07, vf4, xf2, tca, v78, co1 {
    public static wuf J;
    public static wuf b;
    public final byte a;
    public static final wuf c = new wuf((byte) 1);
    public static final wuf d = new wuf((byte) 2);
    public static final wuf e = new wuf((byte) 3);
    public static final wuf f = new wuf((byte) 4);
    public static final wuf h = new wuf((byte) 5);
    public static final wuf n = new wuf((byte) 6);
    public static final wuf r = new wuf((byte) 7);
    public static final wuf s = new wuf((byte) 8);
    public static final wuf w = new wuf((byte) 9);
    public static final wuf x = new wuf((byte) 10);
    public static final wuf y = new wuf((byte) 11);
    public static final wuf H = new wuf((byte) 12);
    public static final wuf I = new wuf((byte) 13);

    public wuf(byte b2) {
        this.a = b2;
    }

    public static String L1(uu5 uu5Var) {
        String str = uu5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) uu5Var.a().get("alt");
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

    public static synchronized void N1() {
        synchronized (wuf.class) {
            if (b == null) {
                b = new wuf((byte) 0);
            }
        }
    }

    public static String k1() {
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

    @Override
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean B(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override
    public final int B1() {
        return 0;
    }

    @Override
    public final int E0(ix4 ix4Var) {
        if (ix4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final int F0() {
        return 0;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final cv8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void J() {
        byte b2 = this.a;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final boolean J1(long j) {
        return false;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final azb M(ix4 ix4Var) {
        String str = ix4Var.t;
        List list = ix4Var.w;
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
                    return new qv2(list);
                case 1:
                    return new qra((byte) 13);
                case 2:
                    return new up4((byte) 22);
                case 3:
                    return new s8b((byte) 9);
                case 4:
                    return new vsc(list);
                case 5:
                    return new j9b(list);
                case 6:
                    return new qad(list);
                case 7:
                    return new myb();
                case '\b':
                    return new vrc();
            }
        }
        wo6.j(y50.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override
    public final iy1 R() {
        return null;
    }

    @Override
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void U0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override
    public final int W0(ix4 ix4Var) {
        String str = ix4Var.t;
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
        wo6.j(y50.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override
    public final boolean Y0(fo1 fo1Var, float f2, float f3) {
        return false;
    }

    @Override
    public final void Z(u95 u95Var) {
        byte b2 = this.a;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        pg4[] pg4VarArr;
        ige igeVar = (ige) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        sc6 sc6Var = new sc6(Long.MAX_VALUE, 0, false, null, null);
        lff lffVar = igeVar.B;
        pg4 pg4Var = null;
        if (lffVar == null) {
            pg4VarArr = null;
        } else {
            pg4VarArr = lffVar.b;
        }
        if (pg4VarArr != null) {
            int length = pg4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                pg4 pg4Var2 = pg4VarArr[i];
                if ("get_last_location_with_request".equals(pg4Var2.a)) {
                    pg4Var = pg4Var2;
                    break;
                }
                i++;
            }
            if (pg4Var != null && pg4Var.b() >= 1) {
                mvf mvfVar = (mvf) igeVar.k();
                yce yceVar = new yce(taskCompletionSource, (byte) 0);
                Parcel R = mvfVar.R();
                int i2 = i9e.a;
                R.writeInt(1);
                sc6Var.writeToParcel(R, 0);
                i9e.c(R, yceVar);
                mvfVar.V(R, 82);
                return;
            }
        }
        mvf mvfVar2 = (mvf) igeVar.k();
        Parcel R2 = mvfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                mvfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) i9e.a(obtain, Location.CREATOR));
            } catch (RuntimeException e2) {
                obtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            R2.recycle();
            throw th;
        }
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
        return false;
    }

    @Override
    public final boolean b1() {
        return false;
    }

    @Override
    public final long c() {
        return 0L;
    }

    @Override
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override
    public final boolean e1() {
        return false;
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final iha f0() {
        return new kf0(-9223372036854775807L);
    }

    @Override
    public final boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        return false;
    }

    @Override
    public final fy3 g(iy3 iy3Var, ix4 ix4Var) {
        if (ix4Var.x == null) {
            return null;
        }
        return new vb4(new ey3(6001, new Exception()));
    }

    @Override
    public final boolean g1(eg2 eg2Var, int i) {
        return false;
    }

    @Override
    public final ky3 h(iy3 iy3Var, ix4 ix4Var) {
        return ky3.t;
    }

    @Override
    public final n6c h2() {
        return null;
    }

    @Override
    public final int i() {
        return 0;
    }

    @Override
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    public final pnf i1(ix4 ix4Var) {
        String str = ix4Var.t;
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
                    return new st((byte) 0);
                case 1:
                    return new cy5();
                case 2:
                    return new hy5(null);
                case 3:
                    return new st((byte) 1);
                case 4:
                    return new n8b();
            }
        }
        wo6.j(y50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final int k0() {
        return 0;
    }

    @Override
    public final float l1() {
        return 0.0f;
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int m1() {
        return 0;
    }

    @Override
    public final vmc n1(int i, int i2) {
        return new lv3();
    }

    @Override
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override
    public final boolean t(ix4 ix4Var) {
        switch (this.a) {
            case 2:
                String str = ix4Var.t;
                if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
                    return true;
                }
                return false;
            default:
                String str2 = ix4Var.t;
                if (Objects.equals(str2, "text/x-ssa") || Objects.equals(str2, "text/vtt") || Objects.equals(str2, "application/x-mp4-vtt") || Objects.equals(str2, "application/x-subrip") || Objects.equals(str2, "application/x-quicktime-tx3g") || Objects.equals(str2, "application/pgs") || Objects.equals(str2, "application/vobsub") || Objects.equals(str2, "application/dvbsubs") || Objects.equals(str2, "application/ttml+xml")) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean t1() {
        return false;
    }

    @Override
    public final long u(xg3 xg3Var) {
        return -1L;
    }

    @Override
    public final boolean v0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override
    public final Object w(rq2 rq2Var) {
        Object g = rq2Var.g(new ei9(ig0.class, Executor.class));
        g.getClass();
        return new rc4((Executor) g);
    }

    @Override
    public final int w0() {
        return MediaCodecList.getCodecCount();
    }

    @Override
    public final e x() {
        return null;
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final boolean y1(co coVar) {
        return false;
    }

    private final void F1() {
    }

    private final void K1() {
    }

    private final void v1() {
    }

    private final void w1() {
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void x1() {
    }

    private final void D1(u95 u95Var) {
    }

    private final void z1(u95 u95Var) {
    }

    @Override
    public final void A1(iha ihaVar) {
    }

    @Override
    public final void B0(fo1 fo1Var) {
    }

    @Override
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override
    public final void C0(eg2 eg2Var) {
    }

    @Override
    public final void E(eg2 eg2Var) {
    }

    @Override
    public final void E1(eg2 eg2Var) {
    }

    @Override
    public final void G1(eg2 eg2Var) {
    }

    @Override
    public final void L0(eg2 eg2Var) {
    }

    @Override
    public final void M1(eg2 eg2Var) {
    }

    @Override
    public final void O(eg2 eg2Var) {
    }

    @Override
    public final void P0(eg2 eg2Var) {
    }

    @Override
    public final void Q(eg2 eg2Var) {
    }

    @Override
    public final void S(fi7 fi7Var) {
    }

    @Override
    public final void S0(eg2 eg2Var) {
    }

    @Override
    public final void V0(eg2 eg2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(eg2 eg2Var) {
    }

    @Override
    public final void a1(long j) {
    }

    @Override
    public final void b2(eg2 eg2Var) {
    }

    @Override
    public final void c0(fi7 fi7Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void d1(eg2 eg2Var) {
    }

    @Override
    public final void g0(eg2 eg2Var) {
    }

    @Override
    public final void i2(eg2 eg2Var) {
    }

    @Override
    public final void j1(ci7 ci7Var) {
    }

    @Override
    public final void k(eg2 eg2Var) {
    }

    @Override
    public final void l(fo1 fo1Var) {
    }

    @Override
    public final void q0(long j) {
    }

    @Override
    public final void r(fo1 fo1Var) {
    }

    @Override
    public final void s1(eg2 eg2Var) {
    }

    @Override
    public final void u0(fo1 fo1Var) {
    }

    @Override
    public final void z(eg2 eg2Var) {
    }

    @Override
    public final void z0(fo1 fo1Var) {
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void H0(u95 u95Var, long j) {
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void I1(String str, String str2) {
    }

    @Override
    public final void L(fo1 fo1Var, int i) {
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override
    public final void h0(Looper looper, jx8 jx8Var) {
    }

    @Override
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void n(fo1 fo1Var, String str) {
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void D0(zd2 zd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void N0(fo1 fo1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void Z1(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void c1(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override
    public final void p(fo1 fo1Var, int i, int i2) {
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void n0(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void K(fo1 fo1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
