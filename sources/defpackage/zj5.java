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
public class zj5 implements nz2, rg9, hd8, qac, dm0, s40, opc, kd2, l40, f43, ef6 {
    public static zj5 F;
    public final byte a;
    public static final zj5 b = new zj5((byte) 1);
    public static final zj5 c = new zj5((byte) 2);
    public static final zj5 d = new zj5((byte) 3);
    public static final zj5 e = new zj5((byte) 4);
    public static final zj5 f = new zj5((byte) 5);
    public static final zj5 h = new zj5((byte) 6);
    public static final zj5 n = new zj5((byte) 7);
    public static final zj5 r = new zj5((byte) 8);
    public static final zj5 s = new zj5((byte) 9);
    public static final zj5 w = new zj5((byte) 10);
    public static final zj5 x = new zj5((byte) 11);
    public static final zj5 y = new zj5((byte) 12);
    public static final zj5 E = new zj5((byte) 13);

    public zj5(byte b2) {
        this.a = b2;
    }

    @Override
    public final boolean C1(um umVar) {
        return false;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final int D1() {
        return 0;
    }

    @Override
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final float E0() {
        return -1.0f;
    }

    @Override
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public final xk8 I1() {
        return null;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override
    public final int O(qd2 qd2Var) {
        return 0;
    }

    @Override
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override
    public final pw1 R() {
        return null;
    }

    @Override
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(qd2 qd2Var) {
        return null;
    }

    @Override
    public final void a() {
        synchronized (jqd.a) {
            Object obj = jqd.b;
            synchronized (obj) {
                if (jqd.c) {
                    return;
                }
                long b2 = jqd.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    jqd.d = b2;
                    jqd.c = true;
                }
            }
        }
    }

    @Override
    public final int a2() {
        return 0;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        zi6 zi6Var = fsd.H;
        ((ckd) ((ouf) obj).k()).Z();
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
    public final boolean b0() {
        return false;
    }

    public final void d(u54 u54Var) {
        u54Var.a(r6f.class, gle.a);
        u54Var.a(gef.class, kwe.a);
        u54Var.a(u6f.class, lle.a);
        u54Var.a(h7f.class, vle.a);
        u54Var.a(z6f.class, rle.a);
        u54Var.a(rfa.class, ame.a);
        u54Var.a(z1f.class, ahe.a);
        u54Var.a(t1f.class, uge.a);
        u54Var.a(n4f.class, uje.a);
        u54Var.a(snd.class, nue.a);
        u54Var.a(q1f.class, oge.a);
        u54Var.a(l1f.class, ige.a);
        u54Var.a(t8f.class, poe.a);
        u54Var.a(fgf.class, hie.a);
        u54Var.a(v3f.class, uie.a);
        u54Var.a(e3f.class, bie.a);
        u54Var.a(y8f.class, uoe.a);
        u54Var.a(kdf.class, zte.a);
        u54Var.a(odf.class, fue.a);
        u54Var.a(ycf.class, tte.a);
        u54Var.a(wkb.class, jne.a);
        u54Var.a(dgf.class, jbe.a);
        u54Var.a(e8f.class, pne.a);
        u54Var.a(d9f.class, ape.a);
        u54Var.a(naf.class, eqe.a);
        u54Var.a(daf.class, ype.a);
        u54Var.a(s9f.class, rpe.a);
        u54Var.a(ebf.class, cre.a);
        u54Var.a(hbf.class, ire.a);
        u54Var.a(obf.class, ure.a);
        u54Var.a(kbf.class, ore.a);
        u54Var.a(v7f.class, ene.a);
        u54Var.a(rbf.class, zre.a);
        u54Var.a(ubf.class, dse.a);
        u54Var.a(xbf.class, hse.a);
        u54Var.a(ccf.class, nse.a);
        u54Var.a(ucf.class, lte.a);
        u54Var.a(rcf.class, qte.a);
        u54Var.a(akc.class, iqe.a);
        u54Var.a(o5f.class, yke.a);
        u54Var.a(uaf.class, qqe.a);
        u54Var.a(qaf.class, mqe.a);
        u54Var.a(yaf.class, vqe.a);
        u54Var.a(qdf.class, jue.a);
        u54Var.a(qef.class, dxe.a);
        u54Var.a(xye.class, ade.a);
        u54Var.a(pye.class, lce.a);
        u54Var.a(lye.class, ece.a);
        u54Var.a(tye.class, rce.a);
        u54Var.a(eze.class, lde.a);
        u54Var.a(cze.class, fde.a);
        u54Var.a(ize.class, rde.a);
        u54Var.a(lze.class, wde.a);
        u54Var.a(f0f.class, dfe.a);
        u54Var.a(n0f.class, ife.a);
        u54Var.a(q0f.class, mfe.a);
        u54Var.a(e5e.class, oae.a);
        u54Var.a(k5e.class, zae.a);
        u54Var.a(on2.class, tae.a);
        u54Var.a(x4f.class, mke.a);
        u54Var.a(f2f.class, hhe.a);
        u54Var.a(ezd.class, u5e.a);
        u54Var.a(v9.class, b6e.a);
        u54Var.a(v2f.class, rhe.a);
        u54Var.a(ozd.class, t6e.a);
        u54Var.a(aw5.class, z6e.a);
        u54Var.a(q1e.class, a8e.a);
        u54Var.a(i1e.class, g8e.a);
        u54Var.a(zzd.class, f7e.a);
        u54Var.a(uzd.class, m7e.a);
        u54Var.a(r2e.class, l8e.a);
        u54Var.a(f2e.class, p8e.a);
        u54Var.a(e3e.class, u8e.a);
        u54Var.a(y2e.class, y8e.a);
        u54Var.a(z4e.class, hae.a);
        u54Var.a(t4e.class, lae.a);
        u54Var.a(o3e.class, d9e.a);
        u54Var.a(k3e.class, i9e.a);
        u54Var.a(z3e.class, n9e.a);
        u54Var.a(v3e.class, r9e.a);
        u54Var.a(iff.class, mve.a);
        u54Var.a(sef.class, mhe.a);
        u54Var.a(bff.class, wme.a);
        u54Var.a(zef.class, rme.a);
        u54Var.a(uef.class, pie.a);
        u54Var.a(fff.class, fve.a);
        u54Var.a(zde.class, cve.a);
        u54Var.a(mff.class, sve.a);
        u54Var.a(xef.class, ake.a);
        u54Var.a(uff.class, mxe.a);
        u54Var.a(rff.class, rxe.a);
        u54Var.a(off.class, jxe.a);
        u54Var.a(vdf.class, wve.a);
        u54Var.a(r4f.class, gke.a);
        u54Var.a(t5f.class, cle.a);
        u54Var.a(fye.class, pbe.a);
        u54Var.a(z3f.class, nje.a);
        u54Var.a(k5f.class, rke.a);
        u54Var.a(z2f.class, whe.a);
        u54Var.a(r7f.class, lme.a);
        u54Var.a(l7f.class, gme.a);
        u54Var.a(vyd.class, q5e.a);
        u54Var.a(jef.class, qwe.a);
        u54Var.a(oef.class, zwe.a);
        u54Var.a(lef.class, vwe.a);
        u54Var.a(aye.class, cbe.a);
        u54Var.a(f1f.class, bge.a);
        u54Var.a(b1f.class, xfe.a);
        u54Var.a(v0f.class, tfe.a);
        u54Var.a(h8f.class, vne.a);
        u54Var.a(p8f.class, loe.a);
        u54Var.a(dqb.class, boe.a);
        u54Var.a(d1e.class, r7e.a);
        u54Var.a(x0e.class, v7e.a);
        u54Var.a(fcf.class, sse.a);
        u54Var.a(qcf.class, hte.a);
        u54Var.a(jcf.class, xse.a);
        u54Var.a(ncf.class, cte.a);
        u54Var.a(m4e.class, w9e.a);
        u54Var.a(g4e.class, aae.a);
        u54Var.a(aef.class, fwe.a);
        u54Var.a(xdf.class, awe.a);
    }

    public lpc e(Class cls, g43 g43Var) {
        switch (this.a) {
            case 21:
                g43Var.getClass();
                return h(cls);
            default:
                g43Var.getClass();
                return h(cls);
        }
    }

    @Override
    public final Object e0(kl9 kl9Var) {
        return Integer.valueOf(((pfe) kl9Var).b);
    }

    @Override
    public final boolean f() {
        return true;
    }

    public lpc h(Class cls) {
        switch (this.a) {
            case 21:
                return new jf6();
            default:
                return ize.a(cls);
        }
    }

    @Override
    public final boolean h2(int i) {
        return false;
    }

    @Override
    public final lpc i(ek2 ek2Var, g43 g43Var) {
        switch (this.a) {
            case 21:
                return pvb.a(this, ek2Var, g43Var);
            default:
                g43Var.getClass();
                Class a = ek2Var.a();
                a.getClass();
                return e(a, g43Var);
        }
    }

    @Override
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        return false;
    }

    @Override
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override
    public final utb k2() {
        return null;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    @Override
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(qd2 qd2Var, int i) {
        return false;
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            s40.o.r(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            s40.m.r(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            eg6.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    @Override
    public final void w0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void c2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void j2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void A(qd2 qd2Var) {
    }

    @Override
    public final void B0(qd2 qd2Var) {
    }

    @Override
    public final void F1(qd2 qd2Var) {
    }

    @Override
    public final void G(qd2 qd2Var) {
    }

    @Override
    public final void H1(qd2 qd2Var) {
    }

    @Override
    public final void J0(qd2 qd2Var) {
    }

    @Override
    public final void M1(qd2 qd2Var) {
    }

    @Override
    public final void N(qd2 qd2Var) {
    }

    @Override
    public final void O0(qd2 qd2Var) {
    }

    @Override
    public final void P(qd2 qd2Var) {
    }

    @Override
    public final void S(k97 k97Var) {
    }

    @Override
    public final void W0(qd2 qd2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void a1(qd2 qd2Var) {
    }

    @Override
    public final void c0(k97 k97Var) {
    }

    @Override
    public final void c1(qd2 qd2Var) {
    }

    @Override
    public final void d2(qd2 qd2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void i0(qd2 qd2Var) {
    }

    @Override
    public final void j1(qd2 qd2Var) {
    }

    @Override
    public final void k(qd2 qd2Var) {
    }

    @Override
    public final void l2(qd2 qd2Var) {
    }

    @Override
    public final void p1(h97 h97Var) {
    }

    @Override
    public final void x1(qd2 qd2Var) {
    }

    @Override
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override
    public final void t1(qd2 qd2Var, int i) {
    }

    @Override
    public final void z0(qd2 qd2Var, boolean z) {
    }

    @Override
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(qd2 qd2Var, float f2, float f3) {
    }

    @Override
    public final void Z1(qd2 qd2Var, float f2, float f3) {
    }

    @Override
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void i1(qd2 qd2Var, float f2, float f3) {
    }

    @Override
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override
    public final void u(qd2 qd2Var, float f2, float f3) {
    }

    @Override
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override
    public final int z1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void V(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void p0(qd2 qd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(qd2 qd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
