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
        hvb hvbVar = null;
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
                    S.presentFragment(new bw1(wx6.k(j, "user_id")));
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
                String str = wjc.a;
                dc3 dc3Var = ((o84) ((m40) ((aj2) obj).c)).a.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1010, new cc3(U, j));
                return;
            case 3:
                ((qv0) obj).presentFragment(bw1.ga(j));
                return;
            case 4:
                ((c01) obj).a(j);
                return;
            case 5:
                y71 y71Var = (y71) obj;
                y71Var.getClass();
                u31 Q = c41.b0(y71Var).Q(2131624052, 36, ag6.a0(null, null, 2131752618, pl.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((nz1) obj).presentFragment(bw1.ga(j));
                return;
            case 7:
                p52 p52Var = (p52) obj;
                w22 w22Var = p52Var.d;
                if (!p52Var.W && p52Var.W0 && p52Var.isShown()) {
                    f22 f22Var = w22Var.y2;
                    e eVar = w22Var.k1;
                    if ((f22Var.R() <= pl.M(20.0f) || p52Var.M0 || p52Var.V0) && SystemClock.uptimeMillis() < j) {
                        p52Var.postDelayed(p52Var.Z0, 32L);
                        return;
                    }
                    p52Var.Z0 = null;
                    hvb hvbVar2 = p52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = p52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, context);
                        String M0 = ag6.M0(2131742797, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        n52 n52Var = new n52(p52Var, context);
                        n52Var.setTextSize(1, 18.0f);
                        jwb.X(n52Var, lvb.j5, hvbVar2);
                        jwb.D(n52Var, lvb.t5, hvbVar2);
                        n52Var.setHint(ag6.M0(2131742761, null));
                        n52Var.setText(p52Var.E0);
                        n52Var.setSelection(n52Var.length());
                        n52Var.setInputType(147457);
                        n52Var.setMaxLines(5);
                        n52Var.setImeOptions(6);
                        jwb.F(n52Var, lvb.k6, lvb.l6, lvb.p7, hvbVar2);
                        n52Var.setBackground(null);
                        n52Var.setPadding(0, pl.M(10.0f), pl.M(48.0f), pl.M(10.0f));
                        ii2 ii2Var = new ii2(1, hvbVar2, context);
                        int i6 = lvb.i6;
                        fg0 f0 = lvb.f0(lvb.v0(i6, hvbVar2), 7, pl.M(12.0f));
                        fwb M2 = jwb.M(i6);
                        ii2Var.setBackground(f0);
                        jwb.j(ii2Var, f0, null, M2, hvbVar2);
                        String M02 = ag6.M0(2131742668, null);
                        if (p52Var.F0 && p52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ii2Var.e(M02, "", z, false, false);
                        ii2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ii2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (ag6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        ii2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (ag6.a0) {
                            i3 = pl.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = pl.M(12.0f);
                        if (ag6.a0) {
                            M = 0;
                        } else {
                            M = pl.M(4.0f);
                        }
                        ii2Var.setPadding(i3, M3, M, pl.M(12.0f));
                        if (p52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ii2Var.setEnabled(z2);
                        ii2Var.setOnClickListener(new yd(ii2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(n52Var, j0f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(ii2Var, j0f.t(-1, -2, 83, 8, 0, 8, 0));
                        qdVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        qdVar.a = pl.M(292.0f);
                        alertDialog$Builder.g(ag6.M0(2131752562, null), new k32((byte) 6));
                        alertDialog$Builder.j(ag6.M0(2131754479, null), new qe(p52Var, n52Var, ii2Var, (byte) 22));
                        p52Var.e1 = qdVar;
                        qdVar.k0 = false;
                        qdVar.setOnShowListener(new qg(n52Var, (byte) 3));
                        qdVar.setOnDismissListener(new o1(p52Var, (byte) 15));
                        qdVar.create();
                        Window window = qdVar.getWindow();
                        int i7 = w22Var.g0;
                        int i8 = w22Var.h0;
                        wy wyVar = w22Var.T;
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
                        if ((c instanceof TextView) && !TextUtils.isEmpty(p52Var.E0)) {
                            n52Var.addTextChangedListener(new o52(n52Var, (TextView) c));
                            return;
                        }
                        return;
                    }
                    return;
                }
                p52Var.Z0 = null;
                return;
            case 8:
                j92 j92Var = (j92) obj;
                rj.I(j92Var.d.k1.getParentActivity(), j, new qt9(j92Var, (byte) 20), j92Var.c);
                return;
            case 9:
                pl.e3(new xb2((pu0) obj, kbf.b(kbf.c(j)), (byte) 13));
                return;
            case 10:
                oq2 oq2Var = (oq2) obj;
                kh7.s1(oq2Var.a).Z2(this.b, oq2Var.k1, true, false, new cq2(oq2Var, (byte) 1));
                return;
            case 11:
                wq2 wq2Var = (wq2) obj;
                wq2Var.i = null;
                wq2Var.g.l(j);
                wq2Var.l++;
                wq2Var.a();
                vq2 vq2Var = wq2Var.h;
                if (vq2Var != null) {
                    vq2Var.S();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((ni3) obj).s.g0(j, false);
                return;
            case 14:
                rl3 rl3Var = (rl3) obj;
                rl3Var.U4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(zj7.a(j, 0L));
                rl3Var.E2.r(rl3Var, arrayList, null, false, rl3Var.L2, rl3Var.M2, rl3Var.N2, null);
                return;
            case 15:
                z3a z3aVar = (z3a) obj;
                z3aVar.getClass();
                try {
                    ak7.a0(z3aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 16:
                ((nd5) obj).Z0(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((ma6) obj).presentFragment(bw1.ga(j));
                return;
            case 19:
                uh6 uh6Var = (uh6) obj;
                ArrayList arrayList2 = uh6Var.b;
                lm6 lm6Var = uh6Var.a;
                th6 th6Var = (th6) lm6Var.f(j);
                lm6Var.l(j);
                if (th6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = uh6Var.getMessagesController().j1(th6Var.a);
                    tL_messages_editMessage.id = th6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    uh6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new mh6(uh6Var, (byte) 1));
                    arrayList2.remove(th6Var);
                    uh6Var.l(th6Var, 1);
                    pl.e3(new ph6(uh6Var, th6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        uh6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                bw1 bw1Var = ((pq1) obj).f;
                bw1Var.M5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == bw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bw1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((pr7) obj).a(Long.valueOf(j));
                return;
            case 22:
                cz7.b.add(Long.valueOf(j));
                cz7.j(j, 60000L);
                ((wh7) obj).run();
                u31 Q2 = cz7.h().Q(2131623990, 36, ag6.M0(2131749500, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                wc8 wc8Var = ((qb8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                wc8Var.c0(z3);
                return;
            case 24:
                pl.f3((ic8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                bk8 bk8Var = (bk8) obj;
                bk8Var.getClass();
                bk8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                pl.f3(new xj8(bk8Var, (byte) 1), 100L);
                return;
            case 26:
                dl8 dl8Var = (dl8) obj;
                xw4 xw4Var = il8.b;
                if (dl8Var != null) {
                    xw4Var.put(Long.valueOf(j), dl8Var);
                }
                if (xw4Var.get(Long.valueOf(j)) == null) {
                    il8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                ArrayList arrayList3 = (ArrayList) il8.d.remove(Long.valueOf(j));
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
                bq8 bq8Var = (bq8) obj;
                Activity v0 = pl.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            hvbVar = S2.getResourceProvider();
                        }
                    }
                    new h6b(v0, hvbVar, this.b, 15, "", new yp8(bq8Var, (byte) 0), 0L).show();
                    return;
                }
                hvbVar = new w73();
                new h6b(v0, hvbVar, this.b, 15, "", new yp8(bq8Var, (byte) 0), 0L).show();
                return;
            case 28:
                nn9 nn9Var = (nn9) obj;
                rj.I(nn9Var.getParentActivity(), j, new vp8(nn9Var, (byte) 9), nn9Var.getResourceProvider());
                return;
            default:
                l9a l9aVar = (l9a) obj;
                HashSet hashSet = l9aVar.V1;
                hashSet.remove(Long.valueOf(j));
                l9aVar.P1.b(true, hashSet, new g9a(l9aVar, (byte) 4), null);
                l9aVar.d1(true, false);
                return;
        }
    }

    public wt(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
