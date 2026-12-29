package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class j extends hx0 {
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
                rx rxVar = kVar.e;
                lx lxVar = new lx(kVar.getContext());
                kVar.r = lxVar;
                rxVar.addView(lxVar, euh.c(-1.0f, -1));
                kVar.r.h.setOnClickListener(new j1(kVar, (byte) 13));
                nm.Y3(kVar.r, kVar.n, 1.0f, true, false);
            }
            lx lxVar2 = kVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = lxVar2.e;
            lxVar2.d.setText(fj6.M0(2131742233, null));
            String r = hx0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = fj6.a0(null, null, 2131742234, Uri.parse(r).getAuthority());
            } else {
                M0 = fj6.M0(2131742236, null);
            }
            textView.setText(oz3.m(nm.X2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            lxVar2.f.setText(str);
            lx lxVar3 = kVar.r;
            int i = yle.yl;
            if (nm.B(yle.v0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            lxVar3.b(z2, false);
            ane.h(i, null, kVar.r);
        }
        lx lxVar4 = kVar.r;
        kVar.n = z;
        nm.Y3(lxVar4, z, 1.0f, true, false);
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
            fv fvVar = lVar.l0;
            if (!fvVar.d0 && !fvVar.a0) {
                ArticleViewer$WindowView articleViewer$WindowView = lVar.j0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!lVar.G() && lVar.h0.size() <= 1) {
                        lVar.l0.setBackButtonCached(false);
                        lVar.l0.T.a();
                    } else {
                        ff0 ff0Var = lVar.l0.Q;
                        if (!kVar.s && lVar.h0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        ff0Var.c(true, f);
                        fv fvVar2 = lVar.l0;
                        if (!kVar.s && lVar.h0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        fvVar2.setBackButtonCached(z3);
                        lVar.l0.T.a();
                    }
                    lVar.l0.setHasForward(kVar.w);
                    fv fvVar3 = lVar.l0;
                    k kVar2 = lVar.y0[0];
                    if (kVar2 != null && kVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    fvVar3.setIsTonsite(z4);
                    fv fvVar4 = lVar.l0;
                    k kVar3 = lVar.y0[0];
                    if (kVar3 == null || !kVar3.c()) {
                        z5 = false;
                    }
                    fvVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(dx0 dx0Var) {
        this.X0.e.setWebView(dx0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        dzf dzfVar;
        k kVar = this.X0;
        l lVar = kVar.P;
        if (lVar.l0 != null && kVar == lVar.y0[0] && (dzfVar = kVar.I) != null && dzfVar.b() == null) {
            kVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}
