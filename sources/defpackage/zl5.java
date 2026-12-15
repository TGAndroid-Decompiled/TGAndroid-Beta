package defpackage;

import android.graphics.RectF;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public class zl5 implements c03, ri9, if8, edc, jm0, y40, zrc, sd2, r40, w43, gh6 {
    public static zl5 F;
    public final byte a;
    public static final zl5 b = new zl5((byte) 1);
    public static final zl5 c = new zl5((byte) 2);
    public static final zl5 d = new zl5((byte) 3);
    public static final zl5 e = new zl5((byte) 4);
    public static final zl5 f = new zl5((byte) 5);
    public static final zl5 h = new zl5((byte) 6);
    public static final zl5 n = new zl5((byte) 7);
    public static final zl5 r = new zl5((byte) 8);
    public static final zl5 s = new zl5((byte) 9);
    public static final zl5 w = new zl5((byte) 10);
    public static final zl5 x = new zl5((byte) 11);
    public static final zl5 y = new zl5((byte) 12);
    public static final zl5 E = new zl5((byte) 13);

    public zl5(byte b2) {
        this.a = b2;
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final boolean A1(ab7 ab7Var) {
        return ds1.a(ab7Var);
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final gwb B2() {
        return null;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final int I0() {
        return 0;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        return 0;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean M1() {
        return false;
    }

    @Override
    public final boolean N0(long j) {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override
    public final void U(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final xm8 Y1() {
        return null;
    }

    @Override
    public final void a() {
        synchronized (xsd.a) {
            Object obj = xsd.b;
            synchronized (obj) {
                if (xsd.c) {
                    return;
                }
                long b2 = xsd.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    xsd.d = b2;
                    xsd.c = true;
                }
            }
        }
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        bl6 bl6Var = sud.H;
        ((qmd) ((bxf) obj).k()).Z();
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
    public final boolean b2(long j) {
        return false;
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    public final void d(m64 m64Var) {
        m64Var.a(f9f.class, une.a);
        m64Var.a(tgf.class, yye.a);
        m64Var.a(i9f.class, zne.a);
        m64Var.a(mha.class, joe.a);
        m64Var.a(n9f.class, foe.a);
        m64Var.a(s9f.class, ooe.a);
        m64Var.a(n4f.class, oje.a);
        m64Var.a(h4f.class, ije.a);
        m64Var.a(b7f.class, ime.a);
        m64Var.a(igf.class, bxe.a);
        m64Var.a(nr6.class, cje.a);
        m64Var.a(z3f.class, wie.a);
        m64Var.a(hbf.class, dre.a);
        m64Var.a(sif.class, vke.a);
        m64Var.a(j6f.class, ile.a);
        m64Var.a(s5f.class, pke.a);
        m64Var.a(mbf.class, ire.a);
        m64Var.a(xff.class, nwe.a);
        m64Var.a(bgf.class, twe.a);
        m64Var.a(lff.class, hwe.a);
        m64Var.a(naf.class, xpe.a);
        m64Var.a(qif.class, xde.a);
        m64Var.a(saf.class, dqe.a);
        m64Var.a(rbf.class, ore.a);
        m64Var.a(adf.class, sse.a);
        m64Var.a(rcf.class, mse.a);
        m64Var.a(gcf.class, fse.a);
        m64Var.a(kmc.class, qte.a);
        m64Var.a(udf.class, wte.a);
        m64Var.a(bef.class, iue.a);
        m64Var.a(xdf.class, cue.a);
        m64Var.a(jaf.class, spe.a);
        m64Var.a(eef.class, nue.a);
        m64Var.a(hef.class, rue.a);
        m64Var.a(kef.class, vue.a);
        m64Var.a(pef.class, bve.a);
        m64Var.a(hff.class, zve.a);
        m64Var.a(eff.class, ewe.a);
        m64Var.a(odf.class, wse.a);
        m64Var.a(c8f.class, mne.a);
        m64Var.a(hdf.class, ete.a);
        m64Var.a(ddf.class, ate.a);
        m64Var.a(ldf.class, jte.a);
        m64Var.a(dgf.class, xwe.a);
        m64Var.a(dhf.class, rze.a);
        m64Var.a(l1f.class, ofe.a);
        m64Var.a(d1f.class, zee.a);
        m64Var.a(z0f.class, see.a);
        m64Var.a(h1f.class, ffe.a);
        m64Var.a(s1f.class, zfe.a);
        m64Var.a(q1f.class, tfe.a);
        m64Var.a(w1f.class, fge.a);
        m64Var.a(z1f.class, kge.a);
        m64Var.a(t2f.class, rhe.a);
        m64Var.a(b3f.class, whe.a);
        m64Var.a(e3f.class, aie.a);
        m64Var.a(s7e.class, cde.a);
        m64Var.a(fo2.class, nde.a);
        m64Var.a(v7e.class, hde.a);
        m64Var.a(l7f.class, ane.a);
        m64Var.a(t4f.class, vje.a);
        m64Var.a(t1e.class, i8e.a);
        m64Var.a(w9.class, p8e.a);
        m64Var.a(j5f.class, fke.a);
        m64Var.a(d2e.class, h9e.a);
        m64Var.a(ay5.class, n9e.a);
        m64Var.a(e4e.class, oae.a);
        m64Var.a(w3e.class, uae.a);
        m64Var.a(o2e.class, t9e.a);
        m64Var.a(j2e.class, aae.a);
        m64Var.a(f5e.class, zae.a);
        m64Var.a(t4e.class, dbe.a);
        m64Var.a(s5e.class, ibe.a);
        m64Var.a(m5e.class, mbe.a);
        m64Var.a(n7e.class, vce.a);
        m64Var.a(h7e.class, zce.a);
        m64Var.a(c6e.class, rbe.a);
        m64Var.a(y5e.class, wbe.a);
        m64Var.a(n6e.class, bce.a);
        m64Var.a(j6e.class, fce.a);
        m64Var.a(vhf.class, aye.a);
        m64Var.a(fhf.class, ake.a);
        m64Var.a(ohf.class, kpe.a);
        m64Var.a(mhf.class, fpe.a);
        m64Var.a(hhf.class, dle.a);
        m64Var.a(nge.class, txe.a);
        m64Var.a(rhf.class, qxe.a);
        m64Var.a(zhf.class, gye.a);
        m64Var.a(khf.class, ome.a);
        m64Var.a(hif.class, a0f.a);
        m64Var.a(eif.class, f0f.a);
        m64Var.a(bif.class, xze.a);
        m64Var.a(jgf.class, kye.a);
        m64Var.a(f7f.class, ume.a);
        m64Var.a(h8f.class, qne.a);
        m64Var.a(t0f.class, dee.a);
        m64Var.a(n6f.class, bme.a);
        m64Var.a(y7f.class, fne.a);
        m64Var.a(n5f.class, kke.a);
        m64Var.a(faf.class, zoe.a);
        m64Var.a(z9f.class, uoe.a);
        m64Var.a(j1e.class, e8e.a);
        m64Var.a(wgf.class, eze.a);
        m64Var.a(bhf.class, nze.a);
        m64Var.a(ygf.class, jze.a);
        m64Var.a(o0f.class, qde.a);
        m64Var.a(t3f.class, pie.a);
        m64Var.a(p3f.class, lie.a);
        m64Var.a(j3f.class, hie.a);
        m64Var.a(vaf.class, jqe.a);
        m64Var.a(dbf.class, zqe.a);
        m64Var.a(zaf.class, pqe.a);
        m64Var.a(r3e.class, fae.a);
        m64Var.a(l3e.class, jae.a);
        m64Var.a(sef.class, gve.a);
        m64Var.a(dff.class, vve.a);
        m64Var.a(wef.class, lve.a);
        m64Var.a(aff.class, qve.a);
        m64Var.a(a7e.class, kce.a);
        m64Var.a(u6e.class, oce.a);
        m64Var.a(ngf.class, tye.a);
        m64Var.a(kgf.class, oye.a);
    }

    public wrc e(Class cls, x43 x43Var) {
        switch (this.a) {
            case 21:
                x43Var.getClass();
                return g(cls);
            default:
                x43Var.getClass();
                return g(cls);
        }
    }

    @Override
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override
    public final wrc f(uk2 uk2Var, x43 x43Var) {
        switch (this.a) {
            case 21:
                return j4c.a(this, uk2Var, x43Var);
            default:
                x43Var.getClass();
                Class a = uk2Var.a();
                a.getClass();
                return e(a, x43Var);
        }
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(ab7 ab7Var) {
        return true;
    }

    public wrc g(Class cls) {
        switch (this.a) {
            case 21:
                return new lh6();
            default:
                return d2f.a(cls);
        }
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final int g1() {
        return 0;
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            y40.o.h(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            y40.m.h(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            gi6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final int h1() {
        return 0;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final Object w(dn9 dn9Var) {
        return Integer.valueOf(((die) dn9Var).b);
    }

    @Override
    public final boolean w2(int i) {
        return false;
    }

    @Override
    public final String x(long j) {
        return null;
    }

    @Override
    public final boolean y2(yd2 yd2Var, ab7 ab7Var) {
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void Q1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void s2() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void z2() {
    }

    @Override
    public final void E(yd2 yd2Var) {
    }

    @Override
    public final void E1(xa7 xa7Var) {
    }

    @Override
    public final void E2(yd2 yd2Var) {
    }

    @Override
    public final void K(yd2 yd2Var) {
    }

    @Override
    public final void L1(yd2 yd2Var) {
    }

    @Override
    public final void R0(yd2 yd2Var) {
    }

    @Override
    public final void W1(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void X1(yd2 yd2Var) {
    }

    @Override
    public final void Z(yd2 yd2Var) {
    }

    @Override
    public final void a1(yd2 yd2Var) {
    }

    @Override
    public final void b0(ab7 ab7Var) {
    }

    @Override
    public final void d2(yd2 yd2Var) {
    }

    @Override
    public final void e0(int i) {
    }

    @Override
    public final void f1(yd2 yd2Var) {
    }

    @Override
    public final void l0(ab7 ab7Var) {
    }

    @Override
    public final void n0(String str) {
    }

    @Override
    public final void n1(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r(yd2 yd2Var) {
    }

    @Override
    public final void s1(yd2 yd2Var) {
    }

    @Override
    public final void t0(yd2 yd2Var) {
    }

    @Override
    public final void t2(yd2 yd2Var) {
    }

    @Override
    public final void y1(yd2 yd2Var) {
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void a2(String str, String str2) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void c2(yd2 yd2Var, hc8 hc8Var) {
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void B(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void b1(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final int d1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void q2(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w1(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void I1(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
