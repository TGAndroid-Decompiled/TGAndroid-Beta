package defpackage;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ThemeActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;
public final class ztb implements Vector.TLDeserializer, zva, vd, aqc, n8, rh9, g66, qya, qh9, ftb, ql9, u45, l6a, Continuation, sjb, ku5, NativeLifecycleLock.NativeDisposer, l18, OnCompleteListener, e5d, jdd {
    public final byte a;
    public final Object b;

    public ztb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean M1(int i) {
        return true;
    }

    @Override
    public final kp6 N0() {
        return null;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        int i;
        int i2;
        View fragmentView;
        qq6 qq6Var = (qq6) ((bwc) this.b);
        hx5 J0 = bm.J0(bhdVar, false);
        int i3 = J0.a;
        qq6Var.Q = i3;
        int i4 = J0.c;
        qq6Var.R = i4;
        qq6Var.P = J0.d;
        boolean a = qq6Var.H.a();
        if (a) {
            i = bm.M(44.0f);
        } else {
            i = 0;
        }
        qq6Var.H.setPadding(0, 0, 0, qq6Var.P);
        int M = bm.M(72.0f) + qq6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qq6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            qq6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = qq6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) qq6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            qq6Var.c.setLayoutParams(marginLayoutParams2);
        }
        qq6Var.I.setPadding(i3, 0, i4, qq6Var.P);
        if (a) {
            bhdVar = bhdVar.a.m(0, 0, 0, qq6Var.P);
        }
        qq6Var.l0();
        qq6Var.j0();
        SparseArray sparseArray = qq6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            zvc zvcVar = (zvc) sparseArray.valueAt(i5);
            if (zvcVar != null && (fragmentView = zvcVar.a.getFragmentView()) != null) {
                cvc.b(fragmentView, bhdVar);
            }
        }
        return bhd.b;
    }

    @Override
    public final void a(String str) {
        ahc ahcVar = (ahc) this.b;
        ahcVar.V1 = str;
        ahcVar.a2.O(true);
    }

    @Override
    public final void b() {
        ((m6c) this.b).e();
    }

    @Override
    public final void c(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
                ((f5d) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, fp2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((io) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        lambda$readParams$0 = ((TLRPC.TL_stickerSet_layer143) this.b).lambda$readParams$0(inputSerializedData, i, z);
        return lambda$readParams$0;
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final boolean e(int i, View view) {
        ((cac) this.b).K.e(i, view);
        return true;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        wmc wmcVar = (wmc) this.b;
        ykc G = wmcVar.S1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                TL_stars.StarGift starGift = savedStarGift.gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    o6b o6bVar = new o6b(wmcVar.getContext(), wmcVar.a, wmcVar.O1, wmcVar.H0, null);
                    o6bVar.M2 = wmcVar.Q1.b.contains(savedStarGift);
                    o6bVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                    o6bVar.show();
                }
            }
        }
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return bwa.j(recyclerView);
    }

    @Override
    public final long get() {
        ctc ctcVar = ((dl8) this.b).a.G2;
        if (ctcVar != null) {
            return ctcVar.S();
        }
        return 0L;
    }

    @Override
    public final RecyclerView h(View view) {
        ((ebb) this.b).getClass();
        return ((cbb) view).a;
    }

    @Override
    public final int i() {
        return p0c.u0(p0c.U6, ((dpc) this.b).H0);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((x5c) this.b).a0((ykc) obj, (View) obj2);
    }

    @Override
    public final void k(WebView webView, oy oyVar, Uri uri, boolean z, d26 d26Var) {
        d26 d26Var2;
        bdd bddVar = (bdd) this.b;
        if (webView == bddVar.o && z && uri != null && bddVar.f.equals(uri.toString()) && bddVar.j(webView)) {
            boolean z2 = oyVar.b;
            if (!z2) {
                oyVar.a(0);
                String str = (String) oyVar.c;
                if (!bddVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (bddVar.a) {
                        if (!bddVar.u && bddVar.r && bddVar.p == d26Var) {
                            if (str.length() - 14 > 1398112) {
                                bddVar.h();
                                return;
                            } else {
                                bddVar.k.execute(new c5d(bddVar, str, (byte) 21));
                                return;
                            }
                        }
                        return;
                    }
                }
                bddVar.i(str, d26Var);
            } else if (z2) {
                synchronized (bddVar.a) {
                    if (!bddVar.u && (d26Var2 = bddVar.p) != null && d26Var2 == d26Var) {
                        oyVar.a(1);
                        byte[] bArr = (byte[]) oyVar.d;
                        Objects.requireNonNull(bArr);
                        bddVar.k.execute(new c5d(bddVar, bArr, (byte) 22));
                    }
                }
            }
        }
    }

    @Override
    public final void l(int i) {
        cqc cqcVar = ((ykc) this.b).D;
        if (cqcVar != null) {
            cqcVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final kp6 m1() {
        return null;
    }

    @Override
    public final Object n() {
        w2a w2aVar = (w2a) ((kb0) this.b).i;
        SQLiteDatabase a = w2aVar.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + w2aVar.b.d()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void onComplete(Task task) {
        rwd.b((Intent) this.b);
    }

    @Override
    public final void q(int i) {
        npc npcVar = (npc) this.b;
        if (npcVar.h == null && !npcVar.f.e()) {
            npcVar.w.f.e(false, true);
        }
        npcVar.f();
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        nu9.d(recyclerView);
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void u(de deVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                ThemeActivity themeActivity = ((z0c) obj).a;
                if (bm.S1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean F0 = themeActivity.F0(i2);
                if (themeActivity.E0(17, true)) {
                    F0 = true;
                }
                if (F0) {
                    themeActivity.a.h(ThemeActivity.m0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.c0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    o0c P0 = p0c.P0("Blue");
                    o0c B0 = p0c.B0();
                    SparseArray sparseArray = P0.b0;
                    byte b2 = p0c.n;
                    n0c n0cVar = (n0c) sparseArray.get(b2);
                    if (n0cVar != null) {
                        j0c j0cVar = new j0c();
                        j0cVar.c = "d";
                        j0cVar.a = "Blue_99_wp.jpg";
                        j0cVar.b = "Blue_99_wp.jpg";
                        n0cVar.y = j0cVar;
                        P0.v(j0cVar);
                    }
                    if (P0 != B0) {
                        P0.u(b2);
                        p0c.x1(P0, true, false, true, false, false);
                        themeActivity.c.J1(P0, null);
                        themeActivity.c.E0(0);
                        return;
                    } else if (P0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        p0c.J1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.v0);
                        return;
                    } else {
                        p0c.s1(true);
                        return;
                    }
                }
                return;
            case 3:
                k3c k3cVar = ((o2c) obj).a;
                o0c o0cVar = k3cVar.g0;
                p0c.i0(o0cVar, k3cVar.w, true);
                p0c.o();
                p0c.r1(false, false);
                xw7.e().k(279, o0cVar, Boolean.valueOf(k3cVar.h0), null, -1);
                k3cVar.finishFragment();
                return;
            case 9:
                ((jkc) obj).a.F0(true);
                return;
            default:
                ((h7d) obj).d0();
                return;
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        wtc wtcVar;
        int i;
        int i2;
        double d;
        double d2;
        int i3;
        int i4;
        int ceil;
        double ceil2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                xtc xtcVar = (xtc) obj;
                ImageReceiver imageReceiver2 = xtcVar.R;
                if (z) {
                    if (xtcVar.O != null || xtcVar.e0 != null) {
                        int M = bm.M(150.0f);
                        ym8 ym8Var = xtcVar.O;
                        if (ym8Var != null) {
                            ArrayList arrayList = ym8Var.w;
                            int indexOf = arrayList.indexOf(ym8Var.b((int) xtcVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = ym8Var.getVideoDuration() / 1000;
                                    z4 = true;
                                    if (videoDuration <= 100) {
                                        ceil2 = Math.ceil(videoDuration);
                                    } else if (videoDuration <= 250) {
                                        ceil2 = Math.ceil(videoDuration / 2.0f);
                                    } else if (videoDuration <= 500) {
                                        ceil2 = Math.ceil(videoDuration / 4.0f);
                                    } else if (videoDuration <= 1000) {
                                        ceil2 = Math.ceil(videoDuration / 5.0f);
                                    } else {
                                        ceil2 = Math.ceil(videoDuration / 10.0f);
                                    }
                                    i4 = Math.min(25, (((int) ceil2) - ((arrayList.size() - 1) * 25)) + 1);
                                } else {
                                    z4 = true;
                                    i4 = 25;
                                }
                            } else {
                                z4 = true;
                                i4 = 0;
                            }
                            float p = imageReceiver2.p() / Math.min(i4, 5);
                            float n = imageReceiver2.n() / ((int) Math.ceil(i4 / 5.0f));
                            ym8 ym8Var2 = xtcVar.O;
                            int i5 = (int) xtcVar.P;
                            int videoDuration2 = ym8Var2.getVideoDuration() / 1000;
                            if (videoDuration2 <= 100) {
                                ceil = ((int) Math.ceil(i5)) % 25;
                            } else if (videoDuration2 <= 250) {
                                ceil = ((int) Math.ceil(i5 / 2.0f)) % 25;
                            } else if (videoDuration2 <= 500) {
                                ceil = ((int) Math.ceil(i5 / 4.0f)) % 25;
                            } else if (videoDuration2 <= 1000) {
                                ceil = ((int) Math.ceil(i5 / 5.0f)) % 25;
                            } else {
                                ceil = ((int) Math.ceil(i5 / 10.0f)) % 25;
                            }
                            int min = Math.min(ceil, i4 - 1);
                            xtcVar.S = (int) ((min % 5) * p);
                            xtcVar.T = (int) ((min / 5) * n);
                            i = (int) p;
                            xtcVar.U = i;
                            i2 = (int) n;
                            xtcVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < xtcVar.e0.size()) {
                                    wtcVar = (wtc) xtcVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = wtcVar.a;
                                    }
                                    if (i6 == xtcVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((wtc) xtcVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = xtcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    wtcVar = null;
                                }
                            }
                            if (wtcVar != null) {
                                xtcVar.S = wtcVar.b;
                                xtcVar.T = wtcVar.c;
                                i = xtcVar.c0;
                                xtcVar.U = i;
                                i2 = xtcVar.d0;
                                xtcVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        xtcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = xtcVar.getLayoutParams();
                        if (xtcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            xtcVar.setVisibility(0);
                            xtcVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((w6d) obj).d0.h0();
                return;
        }
    }

    @Override
    public final void x(long j, m88 m88Var) {
        w9e.b(j, m88Var, ((kaa) this.b).c);
    }

    @Override
    public final void p() {
    }

    private final void t(ImageReceiver imageReceiver) {
    }

    private final void y(ImageReceiver imageReceiver) {
    }

    @Override
    public final void k2(ArrayList arrayList) {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void m(int i, Drawable drawable) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
