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
public final class wuf implements vha, et2, foe, l40, sz2, c94, b69, v22, u39, wob, rqc {
    public static wuf b;
    public final byte a;
    public static final wuf c = new wuf((byte) 1);
    public static final wuf d = new wuf((byte) 2);
    public static final tia e = new tia(null, null, null, null, null);
    public static final wuf f = new wuf((byte) 3);
    public static final wuf h = new wuf((byte) 4);
    public static final wuf n = new wuf((byte) 5);
    public static final wuf r = new wuf((byte) 6);
    public static final wuf s = new wuf((byte) 7);
    public static final wuf w = new wuf((byte) 8);
    public static final wuf x = new wuf((byte) 9);
    public static final wuf y = new wuf((byte) 10);
    public static final wuf E = new wuf((byte) 11);
    public static final wuf F = new wuf((byte) 12);

    public wuf(byte b2) {
        this.a = b2;
    }

    public static qe6 I(li9 li9Var) {
        zu5 listIterator = li9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((nz6) listIterator.next()).b == null) {
                return rye.b(new UnsupportedOperationException());
            }
        }
        return rye.c(li9Var);
    }

    public static synchronized void S() {
        synchronized (wuf.class) {
            if (b == null) {
                b = new wuf((byte) 0);
            }
        }
    }

    @Override
    public final void A(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    public final java.lang.Object B(defpackage.sm4 r8, defpackage.rz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuf.B(sm4, rz2):java.lang.Object");
    }

    @Override
    public final void B0() {
        byte b2 = this.a;
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 3:
                return new x56((zle) mo2Var.a(zle.class), (p84) mo2Var.a(p84.class));
            default:
                return new Object();
        }
    }

    @Override
    public final void M0() {
        byte b2 = this.a;
    }

    public final java.lang.Object P(java.util.List r6, defpackage.ma3 r7, defpackage.rz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuf.P(java.util.List, ma3, rz2):java.lang.Object");
    }

    @Override
    public final void T0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean V() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final void a(String str) {
        if (o21.a) {
            cg4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object d() {
        return e;
    }

    @Override
    public final b94 e() {
        throw new IllegalStateException();
    }

    @Override
    public final pv4 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean g(is4 is4Var) {
        return false;
    }

    @Override
    public final Object mo22get() {
        return d2c.a;
    }

    @Override
    public final void h(Object obj, xic xicVar) {
        byte[] bytes = f36.d.b(tia.Companion.serializer(), (tia) obj).getBytes(wl1.a);
        bytes.getClass();
        xicVar.a.write(bytes);
    }

    @Override
    public final void i1(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] j() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            f36 f36Var = f36.d;
            String str = new String(g6e.b(fileInputStream), wl1.a);
            wuf wufVar = f36Var.b;
            return (tia) f36Var.a(tia.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void m(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void n(String str, Throwable th) {
        cg4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final yob p(is4 is4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final byte[] r(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void s(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final a94 u(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final int v() {
        return 1;
    }

    @Override
    public final boolean x(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final int y(is4 is4Var) {
        return 1;
    }

    public final void z(n64 n64Var) {
        n64Var.a(llf.class, jwe.a);
        n64Var.a(vsf.class, zdf.a);
        n64Var.a(olf.class, mwe.a);
        n64Var.a(vlf.class, ywe.a);
        n64Var.a(qlf.class, swe.a);
        n64Var.a(tlf.class, cxe.a);
        n64Var.a(phf.class, epe.a);
        n64Var.a(mhf.class, zoe.a);
        n64Var.a(vjf.class, hue.a);
        n64Var.a(trf.class, rbf.a);
        n64Var.a(khf.class, toe.a);
        n64Var.a(ihf.class, ooe.a);
        n64Var.a(fof.class, e4f.a);
        n64Var.a(ztf.class, xse.a);
        n64Var.a(kjf.class, jte.a);
        n64Var.a(cjf.class, rse.a);
        n64Var.a(gof.class, j4f.a);
        n64Var.a(qrf.class, ebf.a);
        n64Var.a(rrf.class, ibf.a);
        n64Var.a(orf.class, abf.a);
        n64Var.a(emf.class, pye.a);
        n64Var.a(xtf.class, pke.a);
        n64Var.a(fmf.class, tye.a);
        n64Var.a(tof.class, x5f.a);
        n64Var.a(ipf.class, h6f.a);
        n64Var.a(wof.class, e6f.a);
        n64Var.a(vof.class, b6f.a);
        n64Var.a(vpf.class, h8f.a);
        n64Var.a(xpf.class, m8f.a);
        n64Var.a(aqf.class, t8f.a);
        n64Var.a(ypf.class, o8f.a);
        n64Var.a(dmf.class, lye.a);
        n64Var.a(bqf.class, z8f.a);
        n64Var.a(dqf.class, b9f.a);
        n64Var.a(eqf.class, f9f.a);
        n64Var.a(gqf.class, k9f.a);
        n64Var.a(mqf.class, x9f.a);
        n64Var.a(kqf.class, aaf.a);
        n64Var.a(upf.class, g7f.a);
        n64Var.a(ckf.class, gve.a);
        n64Var.a(rpf.class, q7f.a);
        n64Var.a(ppf.class, k7f.a);
        n64Var.a(spf.class, d8f.a);
        n64Var.a(srf.class, mbf.a);
        n64Var.a(etf.class, uef.a);
        n64Var.a(igf.class, gme.a);
        n64Var.a(cgf.class, ile.a);
        n64Var.a(nff.class, ale.a);
        n64Var.a(ggf.class, nle.a);
        n64Var.a(kqd.class, tme.a);
        n64Var.a(kgf.class, nme.a);
        n64Var.a(pgf.class, zme.a);
        n64Var.a(sgf.class, fne.a);
        n64Var.a(ugf.class, kne.a);
        n64Var.a(wgf.class, rne.a);
        n64Var.a(ygf.class, vne.a);
        n64Var.a(s9e.class, tje.a);
        n64Var.a(fae.class, fke.a);
        n64Var.a(y9e.class, ake.a);
        n64Var.a(zjf.class, wue.a);
        n64Var.a(rhf.class, kpe.a);
        n64Var.a(h0e.class, oae.a);
        n64Var.a(b0e.class, tae.a);
        n64Var.a(xif.class, tre.a);
        n64Var.a(q0e.class, zae.a);
        n64Var.a(m0e.class, ebe.a);
        n64Var.a(q3e.class, ede.a);
        n64Var.a(t2e.class, hde.a);
        n64Var.a(b1e.class, ibe.a);
        n64Var.a(v0e.class, nbe.a);
        n64Var.a(u4e.class, iee.a);
        n64Var.a(r4e.class, xee.a);
        n64Var.a(r5e.class, tfe.a);
        n64Var.a(k5e.class, yfe.a);
        n64Var.a(m9e.class, hje.a);
        n64Var.a(u8e.class, nje.a);
        n64Var.a(d6e.class, ege.a);
        n64Var.a(x5e.class, kge.a);
        n64Var.a(o6e.class, pge.a);
        n64Var.a(h6e.class, whe.a);
        n64Var.a(ptf.class, acf.a);
        n64Var.a(gtf.class, ppe.a);
        n64Var.a(ltf.class, fye.a);
        n64Var.a(ktf.class, yxe.a);
        n64Var.a(itf.class, bte.a);
        n64Var.a(otf.class, ybf.a);
        n64Var.a(mtf.class, wbf.a);
        n64Var.a(qtf.class, lcf.a);
        n64Var.a(jtf.class, nue.a);
        n64Var.a(wtf.class, bff.a);
        n64Var.a(utf.class, fff.a);
        n64Var.a(stf.class, xef.a);
        n64Var.a(vrf.class, qcf.a);
        n64Var.a(xjf.class, sue.a);
        n64Var.a(ekf.class, lve.a);
        n64Var.a(mff.class, uke.a);
        n64Var.a(ljf.class, ote.a);
        n64Var.a(vgf.class, ave.a);
        n64Var.a(zif.class, kse.a);
        n64Var.a(whf.class, cqe.a);
        n64Var.a(xhf.class, iqe.a);
        n64Var.a(thf.class, xpe.a);
        n64Var.a(aif.class, oqe.a);
        n64Var.a(amf.class, vxe.a);
        n64Var.a(ylf.class, gxe.a);
        n64Var.a(vzd.class, kae.a);
        n64Var.a(zsf.class, jef.a);
        n64Var.a(ctf.class, pef.a);
        n64Var.a(atf.class, mef.a);
        n64Var.a(jff.class, kke.a);
        n64Var.a(ghf.class, koe.a);
        n64Var.a(dhf.class, eoe.a);
        n64Var.a(bhf.class, zne.a);
        n64Var.a(aof.class, o3f.a);
        n64Var.a(dof.class, y3f.a);
        n64Var.a(cof.class, u3f.a);
        n64Var.a(o2e.class, tce.a);
        n64Var.a(i2e.class, ade.a);
        n64Var.a(iof.class, m4f.a);
        n64Var.a(mof.class, c5f.a);
        n64Var.a(jof.class, s4f.a);
        n64Var.a(lof.class, y4f.a);
        n64Var.a(b4e.class, mde.a);
        n64Var.a(w3e.class, sde.a);
        n64Var.a(bsf.class, idf.a);
        n64Var.a(asf.class, fdf.a);
        n64Var.a(wsf.class, cef.a);
        n64Var.a(xsf.class, gef.a);
        n64Var.a(jpf.class, o6f.a);
        n64Var.a(opf.class, c7f.a);
        n64Var.a(lpf.class, s6f.a);
        n64Var.a(mpf.class, w6f.a);
        n64Var.a(pjf.class, bue.a);
        n64Var.a(d5e.class, efe.a);
        n64Var.a(y4e.class, kfe.a);
        n64Var.a(njf.class, vte.a);
        n64Var.a(ejf.class, fte.a);
        n64Var.a(oof.class, h5f.a);
        n64Var.a(sof.class, s5f.a);
        n64Var.a(qof.class, o5f.a);
        n64Var.a(n4e.class, vde.a);
        n64Var.a(j4e.class, cee.a);
        n64Var.a(lnf.class, i1f.a);
        n64Var.a(nnf.class, m1f.a);
        n64Var.a(onf.class, q1f.a);
        n64Var.a(y9.class, bce.a);
        n64Var.a(o1e.class, gce.a);
        n64Var.a(wmf.class, t0f.a);
        n64Var.a(xmf.class, y0f.a);
        n64Var.a(knf.class, e1f.a);
        n64Var.a(j1e.class, rbe.a);
        n64Var.a(e1e.class, wbe.a);
        n64Var.a(qnf.class, v1f.a);
        n64Var.a(rnf.class, x1f.a);
        n64Var.a(tnf.class, b2f.a);
        n64Var.a(unf.class, e2f.a);
        n64Var.a(d2e.class, kce.a);
        n64Var.a(y1e.class, pce.a);
        n64Var.a(xrf.class, wcf.a);
        n64Var.a(wrf.class, ycf.a);
        n64Var.a(gkf.class, qve.a);
        n64Var.a(lkf.class, awe.a);
        n64Var.a(ikf.class, vve.a);
        n64Var.a(nkf.class, ewe.a);
        n64Var.a(nqf.class, eaf.a);
        n64Var.a(pqf.class, kaf.a);
        n64Var.a(m7e.class, mie.a);
        n64Var.a(f7e.class, qie.a);
        n64Var.a(csf.class, mdf.a);
        n64Var.a(hqf.class, n9f.a);
        n64Var.a(jqf.class, s9f.a);
        n64Var.a(z6e.class, bie.a);
        n64Var.a(s6e.class, fie.a);
        n64Var.a(yrf.class, bdf.a);
        n64Var.a(umf.class, dze.a);
        n64Var.a(tmf.class, o0f.a);
        n64Var.a(omf.class, c0f.a);
        n64Var.a(nmf.class, wze.a);
        n64Var.a(qmf.class, f0f.a);
        n64Var.a(rmf.class, k0f.a);
        n64Var.a(mmf.class, sze.a);
        n64Var.a(hmf.class, yye.a);
        n64Var.a(kmf.class, oze.a);
        n64Var.a(jmf.class, jze.a);
        n64Var.a(xnf.class, g3f.a);
        n64Var.a(jif.class, ire.a);
        n64Var.a(wnf.class, y2f.a);
        n64Var.a(znf.class, j3f.a);
        n64Var.a(gif.class, ere.a);
        n64Var.a(mif.class, nre.a);
        n64Var.a(urf.class, ncf.a);
        n64Var.a(rqf.class, oaf.a);
        n64Var.a(isf.class, wdf.a);
        n64Var.a(grf.class, xaf.a);
        n64Var.a(drf.class, saf.a);
        n64Var.a(fsf.class, qdf.a);
        n64Var.a(n8e.class, uie.a);
        n64Var.a(d8e.class, bje.a);
        n64Var.a(gsf.class, tdf.a);
        n64Var.a(eif.class, uqe.a);
    }

    @Override
    public final pqe zzb(Class cls) {
        if (xhe.class.isAssignableFrom(cls)) {
            try {
                return (pqe) xhe.h(cls.asSubclass(xhe.class)).d(3);
            } catch (Exception e2) {
                rfc.h("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        ji6.j("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return xhe.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void N() {
    }

    private final void O() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void onFirstFrameRendered() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void t() {
    }

    private final void F(TLRPC.User user) {
    }

    private final void G(TLRPC.User user) {
    }

    private final void L(Object obj) {
    }

    private final void M(Object obj) {
    }

    @Override
    public final void b(uqc uqcVar) {
    }

    @Override
    public final void k(pd3 pd3Var) {
    }

    @Override
    public final void o(byte[] bArr) {
    }

    @Override
    public final void i(int i, Serializable serializable) {
    }

    @Override
    public final void w(byte[] bArr, fp8 fp8Var) {
    }

    private final void Q(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void R(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
