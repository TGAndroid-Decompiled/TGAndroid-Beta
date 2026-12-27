package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLRPC;
public final class wph implements ev2, y6b, OnFailureListener, b7e, ag7, el0, n42, z50, ie9, xb9, syb, nme {
    public static wph b;
    public final byte a;
    public static final wph c = new wph((byte) 1);
    public static final wph d = new wph((byte) 2);
    public static final wph e = new wph((byte) 3);
    public static final wph f = new wph((byte) 4);
    public static final wph h = new wph((byte) 5);
    public static final wph n = new wph((byte) 6);
    public static final wph r = new wph((byte) 7);
    public static final wph s = new wph((byte) 8);
    public static final wph w = new wph((byte) 9);
    public static final wph x = new wph((byte) 10);
    public static final wph y = new wph((byte) 11);
    public static final wph H = new wph((byte) 12);

    public wph() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static xk6 p(tq9 tq9Var) {
        vv4 listIterator = tq9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((l67) listIterator.next()).b == null) {
                return kvg.b(new UnsupportedOperationException());
            }
        }
        return kvg.c(tq9Var);
    }

    @Override
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean C0(hf7 hf7Var) {
        return false;
    }

    @Override
    public final void E0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N() {
        byte b2 = this.a;
    }

    @Override
    public final int V0(cx4 cx4Var) {
        return 1;
    }

    @Override
    public final uyb Y(cx4 cx4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    public final void f(ia4 ia4Var) {
        ia4Var.c(zxg.class, f8g.a);
        ia4Var.c(j8h.class, mmg.a);
        ia4Var.c(hyg.class, j8g.a);
        ia4Var.c(lzg.class, s8g.a);
        ia4Var.c(wyg.class, o8g.a);
        ia4Var.c(ezg.class, z8g.a);
        ia4Var.c(atg.class, e3g.a);
        ia4Var.c(wsg.class, y2g.a);
        ia4Var.c(awg.class, y6g.a);
        ia4Var.c(h7h.class, rkg.a);
        ia4Var.c(qsg.class, r2g.a);
        ia4Var.c(ksg.class, n2g.a);
        ia4Var.c(a1h.class, sbg.a);
        ia4Var.c(yah.class, s5g.a);
        ia4Var.c(mvg.class, j6g.a);
        ia4Var.c(wug.class, m5g.a);
        ia4Var.c(g1h.class, xbg.a);
        ia4Var.c(v6h.class, ckg.a);
        ia4Var.c(y6h.class, ikg.a);
        ia4Var.c(vqa.class, xjg.a);
        ia4Var.c(c0h.class, bag.a);
        ia4Var.c(uah.class, oyf.a);
        ia4Var.c(i0h.class, hag.a);
        ia4Var.c(q2h.class, peg.a);
        ia4Var.c(e3h.class, gfg.a);
        ia4Var.c(b3h.class, afg.a);
        ia4Var.c(v2h.class, teg.a);
        ia4Var.c(a5h.class, hhg.a);
        ia4Var.c(e5h.class, mhg.a);
        ia4Var.c(l5h.class, lig.a);
        ia4Var.c(i5h.class, eig.a);
        ia4Var.c(wzg.class, u9g.a);
        ia4Var.c(q5h.class, rig.a);
        ia4Var.c(v5h.class, xig.a);
        ia4Var.c(z5h.class, djg.a);
        ia4Var.c(d6h.class, ijg.a);
        ia4Var.c(m6h.class, pjg.a);
        ia4Var.c(i6h.class, tjg.a);
        ia4Var.c(x4h.class, jgg.a);
        ia4Var.c(gxg.class, v7g.a);
        ia4Var.c(q4h.class, tgg.a);
        ia4Var.c(k4h.class, ogg.a);
        ia4Var.c(r4h.class, zgg.a);
        ia4Var.c(c7h.class, mkg.a);
        ia4Var.c(c9h.class, iog.a);
        ia4Var.c(lqg.class, i0g.a);
        ia4Var.c(zpg.class, wzf.a);
        ia4Var.c(tpg.class, qzf.a);
        ia4Var.c(fqg.class, a0g.a);
        ia4Var.c(uqg.class, r0g.a);
        ia4Var.c(qqg.class, n0g.a);
        ia4Var.c(yqg.class, u0g.a);
        ia4Var.c(erg.class, x0g.a);
        ia4Var.c(jrg.class, d1g.a);
        ia4Var.c(org.class, j1g.a);
        ia4Var.c(trg.class, q1g.a);
        ia4Var.c(jqf.class, vxf.a);
        ia4Var.c(vqf.class, eyf.a);
        ia4Var.c(oqf.class, ayf.a);
        ia4Var.c(wwg.class, m7g.a);
        ia4Var.c(etg.class, l3g.a);
        ia4Var.c(alf.class, erf.a);
        ia4Var.c(xkf.class, jrf.a);
        ia4Var.c(nug.class, n4g.a);
        ia4Var.c(slf.class, orf.a);
        ia4Var.c(ilf.class, trf.a);
        ia4Var.c(anf.class, xtf.a);
        ia4Var.c(vmf.class, duf.a);
        ia4Var.c(gmf.class, xrf.a);
        ia4Var.c(ylf.class, dsf.a);
        ia4Var.c(sof.class, gvf.a);
        ia4Var.c(kof.class, ovf.a);
        ia4Var.c(kpf.class, iwf.a);
        ia4Var.c(epf.class, owf.a);
        ia4Var.c(gqf.class, lxf.a);
        ia4Var.c(dqf.class, pxf.a);
        ia4Var.c(rpf.class, rwf.a);
        ia4Var.c(opf.class, xwf.a);
        ia4Var.c(zpf.class, dxf.a);
        ia4Var.c(upf.class, gxf.a);
        ia4Var.c(eah.class, ilg.a);
        ia4Var.c(f9h.class, r3g.a);
        ia4Var.c(u9h.class, r9g.a);
        ia4Var.c(q9h.class, l9g.a);
        ia4Var.c(j9h.class, y5g.a);
        ia4Var.c(aah.class, clg.a);
        ia4Var.c(x9h.class, xkg.a);
        ia4Var.c(hah.class, nlg.a);
        ia4Var.c(n9h.class, d7g.a);
        ia4Var.c(dhe.class, vog.a);
        ia4Var.c(qah.class, zog.a);
        ia4Var.c(kah.class, pog.a);
        ia4Var.c(k7h.class, vlg.a);
        ia4Var.c(rwg.class, h7g.a);
        ia4Var.c(kxg.class, a8g.a);
        ia4Var.c(mpg.class, tyf.a);
        ia4Var.c(qvg.class, n6g.a);
        ia4Var.c(cxg.class, q7g.a);
        ia4Var.c(rug.class, u4g.a);
        ia4Var.c(wtg.class, z3g.a);
        ia4Var.c(dug.class, d4g.a);
        ia4Var.c(ttg.class, w3g.a);
        ia4Var.c(jug.class, j4g.a);
        ia4Var.c(szg.class, g9g.a);
        ia4Var.c(mzg.class, d9g.a);
        ia4Var.c(ukf.class, brf.a);
        ia4Var.c(t8h.class, gng.a);
        ia4Var.c(z8h.class, rng.a);
        ia4Var.c(w8h.class, lng.a);
        ia4Var.c(hpg.class, jyf.a);
        ia4Var.c(hsg.class, g2g.a);
        ia4Var.c(csg.class, c2g.a);
        ia4Var.c(yrg.class, w1g.a);
        ia4Var.c(l0h.class, wag.a);
        ia4Var.c(w0h.class, jbg.a);
        ia4Var.c(r0h.class, dbg.a);
        ia4Var.c(rmf.class, ktf.a);
        ia4Var.c(mmf.class, qtf.a);
        ia4Var.c(m1h.class, dcg.a);
        ia4Var.c(a2h.class, vdg.a);
        ia4Var.c(q1h.class, jcg.a);
        ia4Var.c(v1h.class, ocg.a);
        ia4Var.c(xnf.class, huf.a);
        ia4Var.c(snf.class, nuf.a);
        ia4Var.c(u7h.class, gmg.a);
        ia4Var.c(p7h.class, amg.a);
        ia4Var.c(bmd.class, smg.a);
        ia4Var.c(r8h.class, cng.a);
        ia4Var.c(i3h.class, mfg.a);
        ia4Var.c(f4h.class, egg.a);
        ia4Var.c(o3h.class, sfg.a);
        ia4Var.c(b4h.class, zfg.a);
        ia4Var.c(zof.class, wvf.a);
        ia4Var.c(xof.class, cwf.a);
        ia4Var.c(uvg.class, s6g.a);
        ia4Var.c(bvg.class, f6g.a);
        ia4Var.c(c2h.class, aeg.a);
        ia4Var.c(m2h.class, leg.a);
        ia4Var.c(g2h.class, eeg.a);
        ia4Var.c(hof.class, wuf.a);
        ia4Var.c(bof.class, avf.a);
    }

    public final java.lang.Object g(defpackage.hr4 r8, defpackage.q13 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wph.g(hr4, q13):java.lang.Object");
    }

    @Override
    public final Object mo11get() {
        return rvd.a;
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        z50 z50Var;
        if (i == 6) {
            z50Var = z50.l;
        } else if (i > i2) {
            z50Var = z50.i;
        } else if (i < i2) {
            z50Var = z50.j;
        } else {
            z50Var = z50.k;
        }
        z50Var.h(shortBuffer, i, shortBuffer2, i2);
    }

    @Override
    public final int k(int i, int i2, int i3) {
        z50 z50Var;
        if (i2 == 6) {
            z50Var = z50.l;
        } else if (i2 > i3) {
            z50Var = z50.i;
        } else if (i2 < i3) {
            z50Var = z50.j;
        } else {
            z50Var = z50.k;
        }
        return z50Var.k(i, i2, i3);
    }

    @Override
    public final void m0() {
        byte b2 = this.a;
    }

    @Override
    public final void onFailure(Exception exc) {
        j5 j5Var = gu7.e;
        if (Log.isLoggable(j5Var.a, 6)) {
            String str = j5Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void s(o1 o1Var) {
        byte b2 = this.a;
        o1Var.run();
    }

    @Override
    public final boolean t(cx4 cx4Var) {
        return false;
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
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 1:
                Object g = jq2Var.g(new yh9(ln0.class, Executor.class));
                g.getClass();
                return new kc4((Executor) g);
            default:
                ArrayList arrayList = new ArrayList(jq2Var.G(yff.class));
                g4h.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, r77.e);
                return new zhg((Context) jq2Var.a(Context.class), (yff) arrayList.get(0));
        }
    }

    @Override
    public final void z0(Object obj) {
        byte b2 = this.a;
    }

    public wph(byte b2) {
        this.a = b2;
    }

    private final void A() {
    }

    private final void B() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void u() {
    }

    private final void z() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void l0() {
    }

    @Override
    public final void onFirstFrameRendered() {
    }

    @Override
    public final void u0() {
    }

    private final void m(TLRPC.User user) {
    }

    private final void n(TLRPC.User user) {
    }

    private final void o(TLRPC.User user) {
    }

    private final void v(Object obj) {
    }

    private final void w(Object obj) {
    }

    private final void y(Object obj) {
    }

    @Override
    public final void b(rme rmeVar) {
    }

    @Override
    public final long c(long j) {
        return j;
    }

    @Override
    public final void t0(pme pmeVar) {
    }

    @Override
    public final void a(int i, Serializable serializable) {
    }

    @Override
    public final void e(hf7 hf7Var, boolean z) {
    }

    private final void C(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void E(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void i(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void j(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void l(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
