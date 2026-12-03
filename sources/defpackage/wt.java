package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class wt implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public wt(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }

    @Override
    public final void run() {
        int i;
        Context context;
        boolean z;
        int i2;
        int i3;
        int M;
        boolean z2;
        int i4;
        byte b = this.a;
        stb stbVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                fx fxVar = (fx) obj;
                if (fxVar != null) {
                    fxVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new cw1(x07.k(j, "user_id")));
                    return;
                }
                return;
            case 1:
                f40 f40Var = (f40) ((k30) obj).c;
                if (j == f40Var.o && (i = f40Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    f40Var.w = false;
                    f40Var.s(3);
                    f40Var.i.removeCallbacks(f40Var.D);
                    f40Var.h.b("recording started: retainedDurationMs=" + f40.r(f40Var.p));
                    return;
                }
                return;
            case 2:
                String str = hic.a;
                ec3 ec3Var = ((p84) ((m40) ((bj2) obj).c)).a.s;
                ck U = ec3Var.U();
                ec3Var.V(U, 1010, new dc3(U, j));
                return;
            case 3:
                ((qv0) obj).presentFragment(cw1.ga(j));
                return;
            case 4:
                ((c01) obj).a(j);
                return;
            case 5:
                y71 y71Var = (y71) obj;
                y71Var.getClass();
                u31 Q = c41.b0(y71Var).Q(2131624052, 36, qf6.a0(null, null, 2131752618, pl.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((oz1) obj).presentFragment(cw1.ga(j));
                return;
            case 7:
                q52 q52Var = (q52) obj;
                x22 x22Var = q52Var.d;
                if (!q52Var.W && q52Var.W0 && q52Var.isShown()) {
                    g22 g22Var = x22Var.y2;
                    e eVar = x22Var.k1;
                    if ((g22Var.R() <= pl.M(20.0f) || q52Var.M0 || q52Var.V0) && SystemClock.uptimeMillis() < j) {
                        q52Var.postDelayed(q52Var.Z0, 32L);
                        return;
                    }
                    q52Var.Z0 = null;
                    stb stbVar2 = q52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = q52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, context);
                        String M0 = qf6.M0(2131742839, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        o52 o52Var = new o52(q52Var, context);
                        o52Var.setTextSize(1, 18.0f);
                        uub.X(o52Var, wtb.j5, stbVar2);
                        uub.D(o52Var, wtb.t5, stbVar2);
                        o52Var.setHint(qf6.M0(2131742803, null));
                        o52Var.setText(q52Var.E0);
                        o52Var.setSelection(o52Var.length());
                        o52Var.setInputType(147457);
                        o52Var.setMaxLines(5);
                        o52Var.setImeOptions(6);
                        uub.F(o52Var, wtb.k6, wtb.l6, wtb.p7, stbVar2);
                        o52Var.setBackground(null);
                        o52Var.setPadding(0, pl.M(10.0f), pl.M(48.0f), pl.M(10.0f));
                        ji2 ji2Var = new ji2(1, stbVar2, context);
                        int i6 = wtb.i6;
                        fg0 f0 = wtb.f0(wtb.v0(i6, stbVar2), 7, pl.M(12.0f));
                        qub M2 = uub.M(i6);
                        ji2Var.setBackground(f0);
                        uub.j(ji2Var, f0, null, M2, stbVar2);
                        String M02 = qf6.M0(2131742710, null);
                        if (q52Var.F0 && q52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ji2Var.e(M02, "", z, false, false);
                        ji2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ji2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (qf6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        ji2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (qf6.a0) {
                            i3 = pl.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = pl.M(12.0f);
                        if (qf6.a0) {
                            M = 0;
                        } else {
                            M = pl.M(4.0f);
                        }
                        ji2Var.setPadding(i3, M3, M, pl.M(12.0f));
                        if (q52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ji2Var.setEnabled(z2);
                        ji2Var.setOnClickListener(new yd(ji2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(o52Var, sye.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(ji2Var, sye.t(-1, -2, 83, 8, 0, 8, 0));
                        qdVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        qdVar.a = pl.M(292.0f);
                        alertDialog$Builder.g(qf6.M0(2131752562, null), new l32((byte) 6));
                        alertDialog$Builder.j(qf6.M0(2131754479, null), new qe(q52Var, o52Var, ji2Var, (byte) 22));
                        q52Var.e1 = qdVar;
                        qdVar.k0 = false;
                        qdVar.setOnShowListener(new qg(o52Var, (byte) 3));
                        qdVar.setOnDismissListener(new o1(q52Var, (byte) 15));
                        qdVar.create();
                        Window window = qdVar.getWindow();
                        int i7 = x22Var.g0;
                        int i8 = x22Var.h0;
                        wy wyVar = x22Var.T;
                        int max = (i8 - wyVar.c) - Math.max(wyVar.g, wyVar.e);
                        if (window != null && i7 > 0 && max > 0) {
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            View decorView = window.getDecorView();
                            int i9 = attributes.width;
                            if (i9 > 0) {
                                i4 = 1073741824;
                            } else {
                                i9 = i7;
                                i4 = Integer.MIN_VALUE;
                            }
                            decorView.measure(View.MeasureSpec.makeMeasureSpec(i9, i4), View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            attributes.gravity = 49;
                            attributes.y = Math.max(0, (max - decorView.getMeasuredHeight()) / 2);
                            window.setAttributes(attributes);
                        }
                        qdVar.show();
                        View c = qdVar.c(-1);
                        if ((c instanceof TextView) && !TextUtils.isEmpty(q52Var.E0)) {
                            o52Var.addTextChangedListener(new p52(o52Var, (TextView) c));
                            return;
                        }
                        return;
                    }
                    return;
                }
                q52Var.Z0 = null;
                return;
            case 8:
                k92 k92Var = (k92) obj;
                rj.I(k92Var.d.k1.getParentActivity(), j, new ls9(k92Var, (byte) 20), k92Var.c);
                return;
            case 9:
                pl.e3(new yb2((pu0) obj, s9f.b(s9f.c(j)), (byte) 13));
                return;
            case 10:
                oq2 oq2Var = (oq2) obj;
                ah7.s1(oq2Var.a).Z2(this.b, oq2Var.k1, true, false, new cq2(oq2Var, (byte) 1));
                return;
            case 11:
                wq2 wq2Var = (wq2) obj;
                wq2Var.i = null;
                wq2Var.g.l(j);
                wq2Var.l++;
                wq2Var.a();
                vq2 vq2Var = wq2Var.h;
                if (vq2Var != null) {
                    vq2Var.U();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((oi3) obj).s.g0(j, false);
                return;
            case 14:
                sl3 sl3Var = (sl3) obj;
                sl3Var.U4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(oj7.a(j, 0L));
                sl3Var.E2.r(sl3Var, arrayList, null, false, sl3Var.L2, sl3Var.M2, sl3Var.N2, null);
                return;
            case 15:
                s2a s2aVar = (s2a) obj;
                s2aVar.getClass();
                try {
                    pj7.a0(s2aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 16:
                ((fd5) obj).Z0(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((ca6) obj).presentFragment(cw1.ga(j));
                return;
            case 19:
                kh6 kh6Var = (kh6) obj;
                ArrayList arrayList2 = kh6Var.b;
                bm6 bm6Var = kh6Var.a;
                jh6 jh6Var = (jh6) bm6Var.f(j);
                bm6Var.l(j);
                if (jh6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = kh6Var.getMessagesController().j1(jh6Var.a);
                    tL_messages_editMessage.id = jh6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    kh6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ch6(kh6Var, (byte) 1));
                    arrayList2.remove(jh6Var);
                    kh6Var.l(jh6Var, 1);
                    pl.e3(new fh6(kh6Var, jh6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        kh6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                cw1 cw1Var = ((qq1) obj).f;
                cw1Var.M5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == cw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                cw1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((ky7) obj).a(Long.valueOf(j));
                return;
            case 22:
                tx7.b.add(Long.valueOf(j));
                tx7.j(j, 60000L);
                ((vh7) obj).run();
                u31 Q2 = tx7.h().Q(2131623990, 36, qf6.M0(2131749500, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                ob8 ob8Var = ((ha8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                ob8Var.c0(z3);
                return;
            case 24:
                pl.f3((ya8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                ti8 ti8Var = (ti8) obj;
                ti8Var.getClass();
                ti8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                pl.f3(new pi8(ti8Var, (byte) 1), 100L);
                return;
            case 26:
                wj8 wj8Var = (wj8) obj;
                ow4 ow4Var = bk8.b;
                if (wj8Var != null) {
                    ow4Var.put(Long.valueOf(j), wj8Var);
                }
                if (ow4Var.get(Long.valueOf(j)) == null) {
                    bk8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                ArrayList arrayList3 = (ArrayList) bk8.d.remove(Long.valueOf(j));
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i5 < size) {
                        Object obj2 = arrayList3.get(i5);
                        i5++;
                        ((Runnable) obj2).run();
                    }
                    return;
                }
                return;
            case 27:
                so8 so8Var = (so8) obj;
                Activity v0 = pl.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            stbVar = S2.getResourceProvider();
                        }
                    }
                    new v4b(v0, stbVar, this.b, 15, "", new po8(so8Var, (byte) 0), 0L).show();
                    return;
                }
                stbVar = new x73();
                new v4b(v0, stbVar, this.b, 15, "", new po8(so8Var, (byte) 0), 0L).show();
                return;
            case 28:
                hm9 hm9Var = (hm9) obj;
                rj.I(hm9Var.getParentActivity(), j, new yt8(hm9Var, (byte) 8), hm9Var.getResourceProvider());
                return;
            default:
                e8a e8aVar = (e8a) obj;
                HashSet hashSet = e8aVar.V1;
                hashSet.remove(Long.valueOf(j));
                e8aVar.P1.b(true, hashSet, new z7a(e8aVar, (byte) 4), null);
                e8aVar.d1(true, false);
                return;
        }
    }

    public wt(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
