package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class l extends hy0 {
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
                gy gyVar = mVar.e;
                zx zxVar = new zx(mVar.getContext());
                mVar.r = zxVar;
                gyVar.addView(zxVar, tzg.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new j1(mVar, (byte) 13));
                an.Y3(mVar.r, mVar.n, 1.0f, true, false);
            }
            zx zxVar2 = mVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = zxVar2.e;
            zxVar2.d.setText(qo6.M0(2131742268, null));
            String r = hy0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = qo6.a0(null, null, 2131742269, Uri.parse(r).getAuthority());
            } else {
                M0 = qo6.M0(2131742271, null);
            }
            textView.setText(p24.m(an.X2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            zxVar2.f.setText(str);
            zx zxVar3 = mVar.r;
            int i = ord.yl;
            if (an.B(ord.v0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            zxVar3.b(z2, false);
            qsd.h(i, null, mVar.r);
        }
        zx zxVar4 = mVar.r;
        mVar.n = z;
        an.Y3(zxVar4, z, 1.0f, true, false);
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
            tv tvVar = oVar.l0;
            if (!tvVar.d0 && !tvVar.a0) {
                ArticleViewer$WindowView articleViewer$WindowView = oVar.j0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!oVar.G() && oVar.h0.size() <= 1) {
                        oVar.l0.setBackButtonCached(false);
                        oVar.l0.T.a();
                    } else {
                        yf0 yf0Var = oVar.l0.Q;
                        if (!mVar.s && oVar.h0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        yf0Var.c(true, f);
                        tv tvVar2 = oVar.l0;
                        if (!mVar.s && oVar.h0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        tvVar2.setBackButtonCached(z3);
                        oVar.l0.T.a();
                    }
                    oVar.l0.setHasForward(mVar.w);
                    tv tvVar3 = oVar.l0;
                    m mVar2 = oVar.y0[0];
                    if (mVar2 != null && mVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    tvVar3.setIsTonsite(z4);
                    tv tvVar4 = oVar.l0;
                    m mVar3 = oVar.y0[0];
                    if (mVar3 == null || !mVar3.c()) {
                        z5 = false;
                    }
                    tvVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(cy0 cy0Var) {
        this.X0.e.setWebView(cy0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        x4f x4fVar;
        m mVar = this.X0;
        o oVar = mVar.P;
        if (oVar.l0 != null && mVar == oVar.y0[0] && (x4fVar = mVar.I) != null && x4fVar.b() == null) {
            mVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}
