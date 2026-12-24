package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class l extends my0 {
    public final m X0;

    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.X0 = mVar;
    }

    @Override
    public final void B(boolean z, String str) {
        String str2;
        String M0;
        boolean z2;
        m mVar = this.X0;
        if (z) {
            if (mVar.r == null) {
                iy iyVar = mVar.e;
                cy cyVar = new cy(mVar.getContext());
                mVar.r = cyVar;
                iyVar.addView(cyVar, mgf.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new j1(mVar, (byte) 13));
                cn.X3(mVar.r, mVar.n, 1.0f, true, false);
            }
            cy cyVar2 = mVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = cyVar2.e;
            cyVar2.d.setText(xo6.M0(2131742265, null));
            String r = my0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = xo6.a0(null, null, 2131742266, Uri.parse(r).getAuthority());
            } else {
                M0 = xo6.M0(2131742268, null);
            }
            textView.setText(u24.m(cn.W2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            cyVar2.f.setText(str);
            cy cyVar3 = mVar.r;
            int i = l8c.yl;
            if (cn.B(l8c.v0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            cyVar3.b(z2, false);
            n9c.h(i, null, mVar.r);
        }
        cy cyVar4 = mVar.r;
        mVar.n = z;
        cn.X3(cyVar4, z, 1.0f, true, false);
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
        m mVar = this.X0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.P;
        oVar.g0(true);
        if (mVar == oVar.y0[0]) {
            vv vvVar = oVar.l0;
            if (!vvVar.d0 && !vvVar.a0) {
                ArticleViewer$WindowView articleViewer$WindowView = oVar.j0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!oVar.G() && oVar.h0.size() <= 1) {
                        oVar.l0.setBackButtonCached(false);
                        oVar.l0.T.a();
                    } else {
                        ag0 ag0Var = oVar.l0.Q;
                        if (!mVar.s && oVar.h0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        ag0Var.c(true, f);
                        vv vvVar2 = oVar.l0;
                        if (!mVar.s && oVar.h0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        vvVar2.setBackButtonCached(z3);
                        oVar.l0.T.a();
                    }
                    oVar.l0.setHasForward(mVar.w);
                    vv vvVar3 = oVar.l0;
                    m mVar2 = oVar.y0[0];
                    if (mVar2 != null && mVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    vvVar3.setIsTonsite(z4);
                    vv vvVar4 = oVar.l0;
                    m mVar3 = oVar.y0[0];
                    if (mVar3 == null || !mVar3.c()) {
                        z5 = false;
                    }
                    vvVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(hy0 hy0Var) {
        this.X0.e.setWebView(hy0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        qld qldVar;
        m mVar = this.X0;
        o oVar = mVar.P;
        if (oVar.l0 != null && mVar == oVar.y0[0] && (qldVar = mVar.I) != null && qldVar.b() == null) {
            mVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}
