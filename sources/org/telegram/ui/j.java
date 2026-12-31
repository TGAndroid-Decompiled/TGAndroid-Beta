package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class j extends ww0 {
    public final k X0;

    public j(k kVar, Context context, int i) {
        super(i, null, context, false);
        this.X0 = kVar;
    }

    @Override
    public final void B(boolean z, String str) {
        String str2;
        String M0;
        boolean z2;
        k kVar = this.X0;
        if (z) {
            if (kVar.r == null) {
                nx nxVar = kVar.e;
                hx hxVar = new hx(kVar.getContext());
                kVar.r = hxVar;
                nxVar.addView(hxVar, g2i.c(-1.0f, -1));
                kVar.r.h.setOnClickListener(new j1(kVar, (byte) 13));
                pm.Y3(kVar.r, kVar.n, 1.0f, true, false);
            }
            hx hxVar2 = kVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = hxVar2.e;
            hxVar2.d.setText(rf6.M0(2131742231, null));
            String r = ww0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = rf6.a0(null, null, 2131742232, Uri.parse(r).getAuthority());
            } else {
                M0 = rf6.M0(2131742234, null);
            }
            textView.setText(wx3.m(pm.X2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            hxVar2.f.setText(str);
            hx hxVar3 = kVar.r;
            int i = ave.yl;
            if (pm.B(ave.v0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            hxVar3.b(z2, false);
            bwe.h(i, null, kVar.r);
        }
        hx hxVar4 = kVar.r;
        kVar.n = z;
        pm.Y3(hxVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override
    public final void F() {
        this.X0.P.g0(true);
    }

    @Override
    public final void G(boolean z, boolean z2) {
        float f;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        k kVar = this.X0;
        kVar.s = !z;
        kVar.w = !z2;
        l lVar = kVar.P;
        lVar.g0(true);
        if (kVar == lVar.y0[0]) {
            gv gvVar = lVar.l0;
            if (!gvVar.d0 && !gvVar.a0) {
                ArticleViewer$WindowView articleViewer$WindowView = lVar.j0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!lVar.G() && lVar.h0.size() <= 1) {
                        lVar.l0.setBackButtonCached(false);
                        lVar.l0.T.a();
                    } else {
                        ze0 ze0Var = lVar.l0.Q;
                        if (!kVar.s && lVar.h0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        ze0Var.c(true, f);
                        gv gvVar2 = lVar.l0;
                        if (!kVar.s && lVar.h0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        gvVar2.setBackButtonCached(z3);
                        lVar.l0.T.a();
                    }
                    lVar.l0.setHasForward(kVar.w);
                    gv gvVar3 = lVar.l0;
                    k kVar2 = lVar.y0[0];
                    if (kVar2 != null && kVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    gvVar3.setIsTonsite(z4);
                    gv gvVar4 = lVar.l0;
                    k kVar3 = lVar.y0[0];
                    if (kVar3 == null || !kVar3.c()) {
                        z5 = false;
                    }
                    gvVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(sw0 sw0Var) {
        this.X0.e.setWebView(sw0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        v6g v6gVar;
        k kVar = this.X0;
        l lVar = kVar.P;
        if (lVar.l0 != null && kVar == lVar.y0[0] && (v6gVar = kVar.I) != null && v6gVar.b() == null) {
            kVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}
