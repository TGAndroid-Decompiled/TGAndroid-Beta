package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import android.webkit.WebView;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
public class xr5 implements h23, zld, kv2, qze, v50, n81, lv2, wia, zn0, y8b, i60, c73, uz6 {
    public static final xr5 a = new Object();
    public static final String[] b = new String[0];
    public static final xr5 c = new Object();
    public static final xr5 d = new Object();
    public static final xr5 e = new Object();
    public static final xr5 f = new Object();
    public static final xr5 h = new Object();
    public static final xr5 n = new Object();
    public static final xr5 r = new Object();
    public static final xr5 s = new Object();
    public static final xr5 w = new Object();
    public static final xr5 x = new Object();
    public static final xr5 y = new Object();

    public static MediaCodec g(fr frVar) {
        String str = ((zz6) frVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override
    public final int A1() {
        return 0;
    }

    @Override
    public final int E0() {
        return 0;
    }

    @Override
    public final String[] I() {
        return b;
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            to6.k("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final void a(String str) {
        if (e41.a) {
            rk4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final vz6 b(fr frVar) {
        int i;
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = g(frVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) frVar.d;
            if (surface == null && ((zz6) frVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i = 8;
            } else {
                i = 0;
            }
            mediaCodec.configure((MediaFormat) frVar.b, surface, (MediaCrypto) frVar.e, i);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new xzb(mediaCodec, (pv6) frVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    public final void c(ma4 ma4Var) {
        ma4Var.c(wwf.class, u7f.a);
        ma4Var.c(e4g.class, kpf.a);
        ma4Var.c(zwf.class, x7f.a);
        ma4Var.c(fxf.class, j8f.a);
        ma4Var.c(bxf.class, d8f.a);
        ma4Var.c(gsf.class, n8f.a);
        ma4Var.c(zsf.class, p0f.a);
        ma4Var.c(wsf.class, k0f.a);
        ma4Var.c(fvf.class, s5f.a);
        ma4Var.c(c3g.class, cnf.a);
        ma4Var.c(usf.class, e0f.a);
        ma4Var.c(ssf.class, zze.a);
        ma4Var.c(pzf.class, pff.a);
        ma4Var.c(i5g.class, i4f.a);
        ma4Var.c(uuf.class, u4f.a);
        ma4Var.c(muf.class, c4f.a);
        ma4Var.c(qzf.class, vff.a);
        ma4Var.c(z2g.class, pmf.a);
        ma4Var.c(a3g.class, tmf.a);
        ma4Var.c(x2g.class, lmf.a);
        ma4Var.c(oxf.class, aaf.a);
        ma4Var.c(g5g.class, bwe.a);
        ma4Var.c(pxf.class, eaf.a);
        ma4Var.c(d0g.class, ihf.a);
        ma4Var.c(s0g.class, shf.a);
        ma4Var.c(g0g.class, phf.a);
        ma4Var.c(f0g.class, mhf.a);
        ma4Var.c(f1g.class, sjf.a);
        ma4Var.c(h1g.class, xjf.a);
        ma4Var.c(k1g.class, ekf.a);
        ma4Var.c(i1g.class, zjf.a);
        ma4Var.c(nxf.class, w9f.a);
        ma4Var.c(l1g.class, kkf.a);
        ma4Var.c(n1g.class, mkf.a);
        ma4Var.c(o1g.class, qkf.a);
        ma4Var.c(q1g.class, vkf.a);
        ma4Var.c(w1g.class, ilf.a);
        ma4Var.c(u1g.class, mlf.a);
        ma4Var.c(e1g.class, rif.a);
        ma4Var.c(nvf.class, r6f.a);
        ma4Var.c(b1g.class, bjf.a);
        ma4Var.c(z0g.class, vif.a);
        ma4Var.c(c1g.class, ojf.a);
        ma4Var.c(b3g.class, xmf.a);
        ma4Var.c(n4g.class, eqf.a);
        ma4Var.c(srf.class, rxe.a);
        ma4Var.c(mrf.class, uwe.a);
        ma4Var.c(xqf.class, mwe.a);
        ma4Var.c(qrf.class, zwe.a);
        ma4Var.c(yrf.class, eye.a);
        ma4Var.c(urf.class, yxe.a);
        ma4Var.c(asf.class, kye.a);
        ma4Var.c(dsf.class, qye.a);
        ma4Var.c(fsf.class, vye.a);
        ma4Var.c(hsf.class, cze.a);
        ma4Var.c(jsf.class, gze.a);
        ma4Var.c(fle.class, fve.a);
        ma4Var.c(iq2.class, rve.a);
        ma4Var.c(lle.class, mve.a);
        ma4Var.c(jvf.class, h6f.a);
        ma4Var.c(btf.class, v0f.a);
        ma4Var.c(ube.class, ame.a);
        ma4Var.c(obe.class, fme.a);
        ma4Var.c(huf.class, e3f.a);
        ma4Var.c(dce.class, lme.a);
        ma4Var.c(zbe.class, qme.a);
        ma4Var.c(dfe.class, qoe.a);
        ma4Var.c(gee.class, toe.a);
        ma4Var.c(oce.class, ume.a);
        ma4Var.c(ice.class, zme.a);
        ma4Var.c(gge.class, upe.a);
        ma4Var.c(dge.class, jqe.a);
        ma4Var.c(dhe.class, fre.a);
        ma4Var.c(wge.class, kre.a);
        ma4Var.c(zke.class, tue.a);
        ma4Var.c(hke.class, zue.a);
        ma4Var.c(phe.class, qre.a);
        ma4Var.c(jhe.class, wre.a);
        ma4Var.c(aie.class, bse.a);
        ma4Var.c(the.class, ite.a);
        ma4Var.c(y4g.class, knf.a);
        ma4Var.c(p4g.class, a1f.a);
        ma4Var.c(u4g.class, q9f.a);
        ma4Var.c(t4g.class, j9f.a);
        ma4Var.c(r4g.class, m4f.a);
        ma4Var.c(x4g.class, inf.a);
        ma4Var.c(v4g.class, gnf.a);
        ma4Var.c(z4g.class, vnf.a);
        ma4Var.c(s4g.class, y5f.a);
        ma4Var.c(f5g.class, lqf.a);
        ma4Var.c(d5g.class, pqf.a);
        ma4Var.c(b5g.class, hqf.a);
        ma4Var.c(e3g.class, aof.a);
        ma4Var.c(hvf.class, d6f.a);
        ma4Var.c(pvf.class, w6f.a);
        ma4Var.c(wqf.class, gwe.a);
        ma4Var.c(vuf.class, z4f.a);
        ma4Var.c(lvf.class, l6f.a);
        ma4Var.c(juf.class, v3f.a);
        ma4Var.c(gtf.class, n1f.a);
        ma4Var.c(itf.class, t1f.a);
        ma4Var.c(dtf.class, i1f.a);
        ma4Var.c(ltf.class, z1f.a);
        ma4Var.c(kxf.class, g9f.a);
        ma4Var.c(ixf.class, r8f.a);
        ma4Var.c(ibe.class, wle.a);
        ma4Var.c(i4g.class, upf.a);
        ma4Var.c(l4g.class, zpf.a);
        ma4Var.c(j4g.class, wpf.a);
        ma4Var.c(tqf.class, wve.a);
        ma4Var.c(qsf.class, vze.a);
        ma4Var.c(nsf.class, pze.a);
        ma4Var.c(msf.class, kze.a);
        ma4Var.c(kzf.class, zef.a);
        ma4Var.c(nzf.class, jff.a);
        ma4Var.c(mzf.class, fff.a);
        ma4Var.c(bee.class, foe.a);
        ma4Var.c(k46.class, moe.a);
        ma4Var.c(szf.class, yff.a);
        ma4Var.c(wzf.class, ngf.a);
        ma4Var.c(tzf.class, dgf.a);
        ma4Var.c(vzf.class, jgf.a);
        ma4Var.c(nfe.class, yoe.a);
        ma4Var.c(jfe.class, epe.a);
        ma4Var.c(k3g.class, sof.a);
        ma4Var.c(j3g.class, pof.a);
        ma4Var.c(f4g.class, npf.a);
        ma4Var.c(g4g.class, rpf.a);
        ma4Var.c(t0g.class, zhf.a);
        ma4Var.c(y0g.class, nif.a);
        ma4Var.c(v0g.class, dif.a);
        ma4Var.c(w0g.class, hif.a);
        ma4Var.c(zuf.class, m5f.a);
        ma4Var.c(pge.class, qqe.a);
        ma4Var.c(kge.class, wqe.a);
        ma4Var.c(xuf.class, g5f.a);
        ma4Var.c(ouf.class, q4f.a);
        ma4Var.c(yzf.class, sgf.a);
        ma4Var.c(c0g.class, dhf.a);
        ma4Var.c(a0g.class, zgf.a);
        ma4Var.c(zfe.class, hpe.a);
        ma4Var.c(vfe.class, ope.a);
        ma4Var.c(vyf.class, tcf.a);
        ma4Var.c(xyf.class, xcf.a);
        ma4Var.c(yyf.class, bdf.a);
        ma4Var.c(ide.class, nne.a);
        ma4Var.c(cde.class, sne.a);
        ma4Var.c(gyf.class, ecf.a);
        ma4Var.c(hyf.class, jcf.a);
        ma4Var.c(uyf.class, pcf.a);
        ma4Var.c(wce.class, dne.a);
        ma4Var.c(rce.class, ine.a);
        ma4Var.c(azf.class, gdf.a);
        ma4Var.c(bzf.class, idf.a);
        ma4Var.c(dzf.class, mdf.a);
        ma4Var.c(ezf.class, pdf.a);
        ma4Var.c(rde.class, wne.a);
        ma4Var.c(y9.class, boe.a);
        ma4Var.c(g3g.class, gof.a);
        ma4Var.c(f3g.class, iof.a);
        ma4Var.c(rvf.class, b7f.a);
        ma4Var.c(wvf.class, l7f.a);
        ma4Var.c(tvf.class, g7f.a);
        ma4Var.c(yvf.class, p7f.a);
        ma4Var.c(x1g.class, qlf.a);
        ma4Var.c(z1g.class, vlf.a);
        ma4Var.c(yie.class, yte.a);
        ma4Var.c(rie.class, cue.a);
        ma4Var.c(l3g.class, wof.a);
        ma4Var.c(r1g.class, ykf.a);
        ma4Var.c(t1g.class, dlf.a);
        ma4Var.c(lie.class, nte.a);
        ma4Var.c(eie.class, rte.a);
        ma4Var.c(h3g.class, lof.a);
        ma4Var.c(eyf.class, oaf.a);
        ma4Var.c(dyf.class, zbf.a);
        ma4Var.c(yxf.class, nbf.a);
        ma4Var.c(xxf.class, hbf.a);
        ma4Var.c(ayf.class, qbf.a);
        ma4Var.c(byf.class, vbf.a);
        ma4Var.c(wxf.class, dbf.a);
        ma4Var.c(rxf.class, jaf.a);
        ma4Var.c(uxf.class, zaf.a);
        ma4Var.c(txf.class, uaf.a);
        ma4Var.c(hzf.class, ref.a);
        ma4Var.c(utf.class, t2f.a);
        ma4Var.c(gzf.class, jef.a);
        ma4Var.c(jzf.class, uef.a);
        ma4Var.c(rtf.class, p2f.a);
        ma4Var.c(wtf.class, y2f.a);
        ma4Var.c(d3g.class, xnf.a);
        ma4Var.c(b2g.class, ylf.a);
        ma4Var.c(r3g.class, hpf.a);
        ma4Var.c(p2g.class, imf.a);
        ma4Var.c(m2g.class, cmf.a);
        ma4Var.c(o3g.class, apf.a);
        ma4Var.c(ake.class, gue.a);
        ma4Var.c(qje.class, nue.a);
        ma4Var.c(p3g.class, dpf.a);
        ma4Var.c(ptf.class, f2f.a);
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final List d(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (wu2 wu2Var : componentRegistrar.getComponents()) {
            String str = wu2Var.a;
            if (str != null) {
                jb2 jb2Var = new jb2(str, wu2Var, (byte) 9);
                Set set = wu2Var.b;
                Set set2 = wu2Var.c;
                byte b2 = wu2Var.d;
                boolean z = wu2Var.e;
                wu2Var = new wu2(str, set, set2, b2, z ? 1 : 0, jb2Var, wu2Var.g);
            }
            arrayList.add(wu2Var);
        }
        return arrayList;
    }

    @Override
    public final byte[] e(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override
    public final void f(String str, Throwable th) {
        rk4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final StackTraceElement[] h(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override
    public final int i() {
        return 0;
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override
    public final int j0() {
        return 0;
    }

    public boolean k(CharSequence charSequence) {
        return false;
    }

    @Override
    public final float k1() {
        return 0.0f;
    }

    @Override
    public final int l1() {
        return 0;
    }

    @Override
    public final Object w(pq2 pq2Var) {
        return new hc6((kxe) pq2Var.a(kxe.class), (qc4) pq2Var.a(qc4.class));
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final a2f zzb(Class cls) {
        if (jte.class.isAssignableFrom(cls)) {
            try {
                return (a2f) jte.h(cls.asSubclass(jte.class)).d(3);
            } catch (Exception e2) {
                qac.h("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        to6.k("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return jte.class.isAssignableFrom(cls);
    }
}
