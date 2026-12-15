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
public class xl5 implements c03, oi9, ff8, xcc, jm0, y40, rrc, sd2, r40, w43, eh6 {
    public static xl5 F;
    public final byte a;
    public static final xl5 b = new xl5((byte) 1);
    public static final xl5 c = new xl5((byte) 2);
    public static final xl5 d = new xl5((byte) 3);
    public static final xl5 e = new xl5((byte) 4);
    public static final xl5 f = new xl5((byte) 5);
    public static final xl5 h = new xl5((byte) 6);
    public static final xl5 n = new xl5((byte) 7);
    public static final xl5 r = new xl5((byte) 8);
    public static final xl5 s = new xl5((byte) 9);
    public static final xl5 w = new xl5((byte) 10);
    public static final xl5 x = new xl5((byte) 11);
    public static final xl5 y = new xl5((byte) 12);
    public static final xl5 E = new xl5((byte) 13);

    public xl5(byte b2) {
        this.a = b2;
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final boolean A1(xa7 xa7Var) {
        return ds1.a(xa7Var);
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final zvb B2() {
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
    public final um8 Y1() {
        return null;
    }

    @Override
    public final void a() {
        synchronized (nsd.a) {
            Object obj = nsd.b;
            synchronized (obj) {
                if (nsd.c) {
                    return;
                }
                long b2 = nsd.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    nsd.d = b2;
                    nsd.c = true;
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
        zk6 zk6Var = iud.H;
        ((hmd) ((rwf) obj).k()).Z();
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

    public final void d(k64 k64Var) {
        k64Var.a(v8f.class, kne.a);
        k64Var.a(jgf.class, oye.a);
        k64Var.a(y8f.class, pne.a);
        k64Var.a(jha.class, zne.a);
        k64Var.a(d9f.class, vne.a);
        k64Var.a(i9f.class, eoe.a);
        k64Var.a(d4f.class, eje.a);
        k64Var.a(x3f.class, yie.a);
        k64Var.a(r6f.class, yle.a);
        k64Var.a(yff.class, rwe.a);
        k64Var.a(lr6.class, sie.a);
        k64Var.a(p3f.class, mie.a);
        k64Var.a(xaf.class, tqe.a);
        k64Var.a(iif.class, lke.a);
        k64Var.a(z5f.class, yke.a);
        k64Var.a(i5f.class, fke.a);
        k64Var.a(cbf.class, yqe.a);
        k64Var.a(nff.class, dwe.a);
        k64Var.a(rff.class, jwe.a);
        k64Var.a(bff.class, xve.a);
        k64Var.a(daf.class, npe.a);
        k64Var.a(gif.class, nde.a);
        k64Var.a(iaf.class, tpe.a);
        k64Var.a(hbf.class, ere.a);
        k64Var.a(qcf.class, ise.a);
        k64Var.a(hcf.class, cse.a);
        k64Var.a(wbf.class, vre.a);
        k64Var.a(dmc.class, gte.a);
        k64Var.a(kdf.class, mte.a);
        k64Var.a(rdf.class, yte.a);
        k64Var.a(ndf.class, ste.a);
        k64Var.a(z9f.class, ipe.a);
        k64Var.a(udf.class, due.a);
        k64Var.a(xdf.class, hue.a);
        k64Var.a(aef.class, lue.a);
        k64Var.a(fef.class, rue.a);
        k64Var.a(xef.class, pve.a);
        k64Var.a(uef.class, uve.a);
        k64Var.a(edf.class, mse.a);
        k64Var.a(s7f.class, cne.a);
        k64Var.a(xcf.class, use.a);
        k64Var.a(tcf.class, qse.a);
        k64Var.a(bdf.class, zse.a);
        k64Var.a(tff.class, nwe.a);
        k64Var.a(tgf.class, hze.a);
        k64Var.a(b1f.class, efe.a);
        k64Var.a(t0f.class, pee.a);
        k64Var.a(p0f.class, iee.a);
        k64Var.a(x0f.class, vee.a);
        k64Var.a(i1f.class, pfe.a);
        k64Var.a(g1f.class, jfe.a);
        k64Var.a(m1f.class, vfe.a);
        k64Var.a(p1f.class, age.a);
        k64Var.a(j2f.class, hhe.a);
        k64Var.a(r2f.class, mhe.a);
        k64Var.a(u2f.class, qhe.a);
        k64Var.a(i7e.class, sce.a);
        k64Var.a(fo2.class, dde.a);
        k64Var.a(l7e.class, xce.a);
        k64Var.a(b7f.class, qme.a);
        k64Var.a(j4f.class, lje.a);
        k64Var.a(j1e.class, y7e.a);
        k64Var.a(w9.class, f8e.a);
        k64Var.a(z4f.class, vje.a);
        k64Var.a(t1e.class, x8e.a);
        k64Var.a(yx5.class, d9e.a);
        k64Var.a(u3e.class, eae.a);
        k64Var.a(m3e.class, kae.a);
        k64Var.a(e2e.class, j9e.a);
        k64Var.a(z1e.class, q9e.a);
        k64Var.a(v4e.class, pae.a);
        k64Var.a(j4e.class, tae.a);
        k64Var.a(i5e.class, yae.a);
        k64Var.a(c5e.class, cbe.a);
        k64Var.a(d7e.class, lce.a);
        k64Var.a(x6e.class, pce.a);
        k64Var.a(s5e.class, hbe.a);
        k64Var.a(o5e.class, mbe.a);
        k64Var.a(d6e.class, rbe.a);
        k64Var.a(z5e.class, vbe.a);
        k64Var.a(lhf.class, qxe.a);
        k64Var.a(vgf.class, qje.a);
        k64Var.a(ehf.class, ape.a);
        k64Var.a(chf.class, voe.a);
        k64Var.a(xgf.class, tke.a);
        k64Var.a(dge.class, jxe.a);
        k64Var.a(hhf.class, gxe.a);
        k64Var.a(phf.class, wxe.a);
        k64Var.a(ahf.class, eme.a);
        k64Var.a(xhf.class, qze.a);
        k64Var.a(uhf.class, vze.a);
        k64Var.a(rhf.class, nze.a);
        k64Var.a(zff.class, aye.a);
        k64Var.a(v6f.class, kme.a);
        k64Var.a(x7f.class, gne.a);
        k64Var.a(j0f.class, tde.a);
        k64Var.a(d6f.class, rle.a);
        k64Var.a(o7f.class, vme.a);
        k64Var.a(d5f.class, ake.a);
        k64Var.a(v9f.class, poe.a);
        k64Var.a(p9f.class, koe.a);
        k64Var.a(z0e.class, u7e.a);
        k64Var.a(mgf.class, uye.a);
        k64Var.a(rgf.class, dze.a);
        k64Var.a(ogf.class, zye.a);
        k64Var.a(e0f.class, gde.a);
        k64Var.a(j3f.class, fie.a);
        k64Var.a(f3f.class, bie.a);
        k64Var.a(z2f.class, xhe.a);
        k64Var.a(laf.class, zpe.a);
        k64Var.a(taf.class, pqe.a);
        k64Var.a(paf.class, fqe.a);
        k64Var.a(h3e.class, v9e.a);
        k64Var.a(b3e.class, z9e.a);
        k64Var.a(ief.class, wue.a);
        k64Var.a(tef.class, lve.a);
        k64Var.a(mef.class, bve.a);
        k64Var.a(qef.class, gve.a);
        k64Var.a(q6e.class, ace.a);
        k64Var.a(k6e.class, ece.a);
        k64Var.a(dgf.class, jye.a);
        k64Var.a(agf.class, eye.a);
    }

    public orc e(Class cls, x43 x43Var) {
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
    public final orc f(uk2 uk2Var, x43 x43Var) {
        switch (this.a) {
            case 21:
                return c4c.a(this, uk2Var, x43Var);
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
    public final boolean f2(xa7 xa7Var) {
        return true;
    }

    public orc g(Class cls) {
        switch (this.a) {
            case 21:
                return new jh6();
            default:
                return t1f.a(cls);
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
            ei6.j("Illegal use of PassThroughAudioResampler");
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
    public final Object w(an9 an9Var) {
        return Integer.valueOf(((the) an9Var).b);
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
    public final boolean y2(yd2 yd2Var, xa7 xa7Var) {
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
    public final void E1(ua7 ua7Var) {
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
    public final void b0(xa7 xa7Var) {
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
    public final void l0(xa7 xa7Var) {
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
    public final void c2(yd2 yd2Var, ec8 ec8Var) {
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
    public final void I1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
