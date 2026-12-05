package defpackage;

import android.media.MediaDrmException;
import android.text.Editable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.TLRPC;
public final class yrf implements mfa, ks2, hle, b40, yy2, e84, k39, q22, e19, zlb, vnc {
    public static yrf b;
    public final byte a;
    public static final yrf c = new yrf((byte) 1);
    public static final yrf d = new yrf((byte) 2);
    public static final fga e = new fga(null, null, null, null, null);
    public static final yrf f = new yrf((byte) 3);
    public static final yrf h = new yrf((byte) 4);
    public static final yrf n = new yrf((byte) 5);
    public static final yrf r = new yrf((byte) 6);
    public static final yrf s = new yrf((byte) 7);
    public static final yrf w = new yrf((byte) 8);
    public static final yrf x = new yrf((byte) 9);
    public static final yrf y = new yrf((byte) 10);
    public static final yrf E = new yrf((byte) 11);
    public static final yrf F = new yrf((byte) 12);

    public yrf(byte b2) {
        this.a = b2;
    }

    public static gc6 H(yf9 yf9Var) {
        ps5 listIterator = yf9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((nx6) listIterator.next()).b == null) {
                return tve.b(new UnsupportedOperationException());
            }
        }
        return tve.c(yf9Var);
    }

    public static synchronized void T() {
        synchronized (yrf.class) {
            if (b == null) {
                b = new yrf((byte) 0);
            }
        }
    }

    @Override
    public final int I(mr4 mr4Var) {
        return 1;
    }

    @Override
    public final void L() {
        byte b2 = this.a;
    }

    public final java.lang.Object Q(java.util.List r6, defpackage.q93 r7, defpackage.xy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yrf.Q(java.util.List, q93, xy2):java.lang.Object");
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 3:
                return new o36((bje) rn2Var.a(bje.class), (r74) rn2Var.a(r74.class));
            default:
                return new Object();
        }
    }

    @Override
    public final void a(String str) {
        if (e21.a) {
            ef4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final void b0() {
        byte b2 = this.a;
    }

    @Override
    public final Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final d84 d() {
        throw new IllegalStateException();
    }

    @Override
    public final Object e() {
        return e;
    }

    @Override
    public final void e0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final pu4 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object mo4get() {
        return fzb.a;
    }

    @Override
    public final byte[] h() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final boolean i(mr4 mr4Var) {
        return false;
    }

    @Override
    public final void j(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void m(Object obj, egc egcVar) {
        byte[] bytes = w06.d.b(fga.Companion.serializer(), (fga) obj).getBytes(ll1.a);
        bytes.getClass();
        egcVar.a.write(bytes);
    }

    @Override
    public final byte[] n(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void o(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    @Override
    public final void p(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void p0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final Object q(FileInputStream fileInputStream) {
        try {
            w06 w06Var = w06.d;
            String str = new String(j3e.b(fileInputStream), ll1.a);
            yrf yrfVar = w06Var.b;
            return (fga) w06Var.a(fga.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final c84 r(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final void s(String str, Throwable th) {
        ef4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final int t() {
        return 1;
    }

    @Override
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean v(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final bmb w(mr4 mr4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final boolean x() {
        byte b2 = this.a;
        return false;
    }

    public final void y(q54 q54Var) {
        q54Var.a(oif.class, mte.a);
        q54Var.a(xpf.class, cbf.a);
        q54Var.a(rif.class, pte.a);
        q54Var.a(yif.class, bue.a);
        q54Var.a(tif.class, vte.a);
        q54Var.a(wif.class, fue.a);
        q54Var.a(sef.class, gme.a);
        q54Var.a(pef.class, bme.a);
        q54Var.a(ygf.class, kre.a);
        q54Var.a(vof.class, u8f.a);
        q54Var.a(nef.class, vle.a);
        q54Var.a(lef.class, qle.a);
        q54Var.a(ilf.class, i1f.a);
        q54Var.a(brf.class, aqe.a);
        q54Var.a(ngf.class, mqe.a);
        q54Var.a(fgf.class, upe.a);
        q54Var.a(jlf.class, n1f.a);
        q54Var.a(sof.class, g8f.a);
        q54Var.a(tof.class, l8f.a);
        q54Var.a(qof.class, d8f.a);
        q54Var.a(hjf.class, sve.a);
        q54Var.a(zqf.class, she.a);
        q54Var.a(ijf.class, wve.a);
        q54Var.a(wlf.class, b3f.a);
        q54Var.a(lmf.class, l3f.a);
        q54Var.a(zlf.class, i3f.a);
        q54Var.a(ylf.class, f3f.a);
        q54Var.a(ymf.class, l5f.a);
        q54Var.a(anf.class, q5f.a);
        q54Var.a(dnf.class, x5f.a);
        q54Var.a(bnf.class, s5f.a);
        q54Var.a(gjf.class, ove.a);
        q54Var.a(enf.class, d6f.a);
        q54Var.a(gnf.class, f6f.a);
        q54Var.a(hnf.class, j6f.a);
        q54Var.a(jnf.class, o6f.a);
        q54Var.a(pnf.class, a7f.a);
        q54Var.a(nnf.class, e7f.a);
        q54Var.a(xmf.class, k4f.a);
        q54Var.a(fhf.class, jse.a);
        q54Var.a(umf.class, u4f.a);
        q54Var.a(smf.class, o4f.a);
        q54Var.a(vmf.class, h5f.a);
        q54Var.a(uof.class, p8f.a);
        q54Var.a(gqf.class, xbf.a);
        q54Var.a(ldf.class, ije.a);
        q54Var.a(fdf.class, lie.a);
        q54Var.a(qcf.class, die.a);
        q54Var.a(jdf.class, qie.a);
        q54Var.a(qdf.class, vje.a);
        q54Var.a(ndf.class, pje.a);
        q54Var.a(sdf.class, bke.a);
        q54Var.a(vdf.class, hke.a);
        q54Var.a(xdf.class, mke.a);
        q54Var.a(zdf.class, tke.a);
        q54Var.a(bef.class, xke.a);
        q54Var.a(v6e.class, wge.a);
        q54Var.a(i7e.class, ihe.a);
        q54Var.a(b7e.class, dhe.a);
        q54Var.a(bhf.class, zre.a);
        q54Var.a(uef.class, mme.a);
        q54Var.a(kxd.class, r7e.a);
        q54Var.a(exd.class, w7e.a);
        q54Var.a(agf.class, voe.a);
        q54Var.a(txd.class, c8e.a);
        q54Var.a(pxd.class, h8e.a);
        q54Var.a(u0e.class, hae.a);
        q54Var.a(wzd.class, kae.a);
        q54Var.a(eyd.class, l8e.a);
        q54Var.a(yxd.class, q8e.a);
        q54Var.a(x1e.class, lbe.a);
        q54Var.a(u1e.class, ace.a);
        q54Var.a(u2e.class, wce.a);
        q54Var.a(n2e.class, bde.a);
        q54Var.a(p6e.class, kge.a);
        q54Var.a(x5e.class, qge.a);
        q54Var.a(g3e.class, hde.a);
        q54Var.a(a3e.class, nde.a);
        q54Var.a(r3e.class, sde.a);
        q54Var.a(k3e.class, zee.a);
        q54Var.a(rqf.class, d9f.a);
        q54Var.a(iqf.class, rme.a);
        q54Var.a(nqf.class, ive.a);
        q54Var.a(mqf.class, bve.a);
        q54Var.a(kqf.class, eqe.a);
        q54Var.a(qqf.class, b9f.a);
        q54Var.a(oqf.class, z8f.a);
        q54Var.a(sqf.class, o9f.a);
        q54Var.a(lqf.class, qre.a);
        q54Var.a(yqf.class, ecf.a);
        q54Var.a(wqf.class, icf.a);
        q54Var.a(uqf.class, acf.a);
        q54Var.a(xof.class, t9f.a);
        q54Var.a(ydf.class, vre.a);
        q54Var.a(hhf.class, ose.a);
        q54Var.a(pcf.class, xhe.a);
        q54Var.a(ogf.class, rqe.a);
        q54Var.a(dhf.class, dse.a);
        q54Var.a(cgf.class, npe.a);
        q54Var.a(yef.class, ene.a);
        q54Var.a(aff.class, kne.a);
        q54Var.a(wef.class, zme.a);
        q54Var.a(dff.class, qne.a);
        q54Var.a(djf.class, yue.a);
        q54Var.a(bjf.class, jue.a);
        q54Var.a(ywd.class, n7e.a);
        q54Var.a(bqf.class, mbf.a);
        q54Var.a(eqf.class, sbf.a);
        q54Var.a(cqf.class, pbf.a);
        q54Var.a(mcf.class, nhe.a);
        q54Var.a(jef.class, mle.a);
        q54Var.a(gef.class, gle.a);
        q54Var.a(eef.class, ble.a);
        q54Var.a(dlf.class, s0f.a);
        q54Var.a(glf.class, c1f.a);
        q54Var.a(flf.class, y0f.a);
        q54Var.a(rzd.class, w9e.a);
        q54Var.a(lzd.class, dae.a);
        q54Var.a(llf.class, q1f.a);
        q54Var.a(plf.class, g2f.a);
        q54Var.a(mlf.class, w1f.a);
        q54Var.a(olf.class, c2f.a);
        q54Var.a(e1e.class, pae.a);
        q54Var.a(a1e.class, vae.a);
        q54Var.a(dpf.class, laf.a);
        q54Var.a(cpf.class, iaf.a);
        q54Var.a(ypf.class, fbf.a);
        q54Var.a(zpf.class, jbf.a);
        q54Var.a(mmf.class, s3f.a);
        q54Var.a(rmf.class, g4f.a);
        q54Var.a(omf.class, w3f.a);
        q54Var.a(pmf.class, a4f.a);
        q54Var.a(sgf.class, ere.a);
        q54Var.a(g2e.class, hce.a);
        q54Var.a(b2e.class, nce.a);
        q54Var.a(qgf.class, yqe.a);
        q54Var.a(hgf.class, iqe.a);
        q54Var.a(rlf.class, l2f.a);
        q54Var.a(vlf.class, w2f.a);
        q54Var.a(tlf.class, s2f.a);
        q54Var.a(q1e.class, yae.a);
        q54Var.a(m1e.class, fbe.a);
        q54Var.a(okf.class, mye.a);
        q54Var.a(qkf.class, qye.a);
        q54Var.a(rkf.class, uye.a);
        q54Var.a(v9.class, e9e.a);
        q54Var.a(ryd.class, j9e.a);
        q54Var.a(zjf.class, xxe.a);
        q54Var.a(akf.class, cye.a);
        q54Var.a(nkf.class, iye.a);
        q54Var.a(myd.class, u8e.a);
        q54Var.a(hyd.class, z8e.a);
        q54Var.a(tkf.class, zye.a);
        q54Var.a(ukf.class, bze.a);
        q54Var.a(wkf.class, fze.a);
        q54Var.a(xkf.class, ize.a);
        q54Var.a(gzd.class, n9e.a);
        q54Var.a(bzd.class, s9e.a);
        q54Var.a(zof.class, z9f.a);
        q54Var.a(yof.class, baf.a);
        q54Var.a(jhf.class, tse.a);
        q54Var.a(ohf.class, dte.a);
        q54Var.a(lhf.class, yse.a);
        q54Var.a(qhf.class, hte.a);
        q54Var.a(qnf.class, i7f.a);
        q54Var.a(snf.class, n7f.a);
        q54Var.a(p4e.class, pfe.a);
        q54Var.a(i4e.class, tfe.a);
        q54Var.a(epf.class, paf.a);
        q54Var.a(knf.class, r6f.a);
        q54Var.a(mnf.class, w6f.a);
        q54Var.a(c4e.class, efe.a);
        q54Var.a(v3e.class, ife.a);
        q54Var.a(apf.class, eaf.a);
        q54Var.a(xjf.class, gwe.a);
        q54Var.a(wjf.class, sxe.a);
        q54Var.a(rjf.class, gxe.a);
        q54Var.a(qjf.class, axe.a);
        q54Var.a(tjf.class, jxe.a);
        q54Var.a(ujf.class, oxe.a);
        q54Var.a(pjf.class, wwe.a);
        q54Var.a(kjf.class, bwe.a);
        q54Var.a(njf.class, swe.a);
        q54Var.a(mjf.class, nwe.a);
        q54Var.a(alf.class, k0f.a);
        q54Var.a(mff.class, koe.a);
        q54Var.a(zkf.class, c0f.a);
        q54Var.a(clf.class, n0f.a);
        q54Var.a(jff.class, goe.a);
        q54Var.a(pff.class, poe.a);
        q54Var.a(wof.class, q9f.a);
        q54Var.a(unf.class, r7f.a);
        q54Var.a(kpf.class, zaf.a);
        q54Var.a(iof.class, a8f.a);
        q54Var.a(fof.class, u7f.a);
        q54Var.a(hpf.class, taf.a);
        q54Var.a(q5e.class, xfe.a);
        q54Var.a(g5e.class, ege.a);
        q54Var.a(ipf.class, vaf.a);
        q54Var.a(hff.class, wne.a);
    }

    public final java.lang.Object z(defpackage.vl4 r8, defpackage.xy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yrf.z(vl4, xy2):java.lang.Object");
    }

    @Override
    public final boolean z0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final rne zzb(Class cls) {
        if (afe.class.isAssignableFrom(cls)) {
            try {
                return (rne) afe.h(cls.asSubclass(afe.class)).d(3);
            } catch (Exception e2) {
                ucc.g("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        zf6.i("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return afe.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void O() {
    }

    private final void P() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void D() {
    }

    @Override
    public final void onFirstFrameRendered() {
    }

    @Override
    public final void release() {
    }

    private final void F(TLRPC.User user) {
    }

    private final void G(TLRPC.User user) {
    }

    private final void M(Object obj) {
    }

    private final void N(Object obj) {
    }

    @Override
    public final void b(ync yncVar) {
    }

    @Override
    public final void k(byte[] bArr) {
    }

    @Override
    public final void l(ghd ghdVar) {
    }

    @Override
    public final void f(int i, Serializable serializable) {
    }

    @Override
    public final void u(byte[] bArr, vm8 vm8Var) {
    }

    private final void R(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void S(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void A(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
