package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class l extends pw0 {
    public final m U0;

    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.U0 = mVar;
    }

    @Override
    public final void B(boolean z, String str) {
        String str2;
        String M0;
        boolean z2;
        m mVar = this.U0;
        if (z) {
            if (mVar.r == null) {
                vw vwVar = mVar.e;
                pw pwVar = new pw(mVar.getContext());
                mVar.r = pwVar;
                vwVar.addView(pwVar, j0f.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 11));
                pl.V3(mVar.r, mVar.n, 1.0f, true, false);
            }
            pw pwVar2 = mVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = pwVar2.e;
            pwVar2.d.setText(ag6.M0(2131742421, null));
            String r = pw0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = ag6.a0(null, null, 2131742422, Uri.parse(r).getAuthority());
            } else {
                M0 = ag6.M0(2131742424, null);
            }
            textView.setText(ux3.m(pl.U2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            pwVar2.f.setText(str);
            pw pwVar3 = mVar.r;
            int i = lvb.Gl;
            if (pl.B(lvb.w0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            pwVar3.b(z2, false);
            jwb.h(i, null, mVar.r);
        }
        pw pwVar4 = mVar.r;
        mVar.n = z;
        pl.V3(pwVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override
    public final void F() {
        this.U0.M.g0(true);
    }

    @Override
    public final void G(boolean z, boolean z2) {
        float f;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        m mVar = this.U0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.M;
        oVar.g0(true);
        if (mVar == oVar.v0[0]) {
            ju juVar = oVar.i0;
            if (!juVar.a0 && !juVar.U) {
                ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!oVar.G() && oVar.e0.size() <= 1) {
                        oVar.i0.setBackButtonCached(false);
                        oVar.i0.Q.a();
                    } else {
                        ee0 ee0Var = oVar.i0.N;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        ee0Var.c(true, f);
                        ju juVar2 = oVar.i0;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        juVar2.setBackButtonCached(z3);
                        oVar.i0.Q.a();
                    }
                    oVar.i0.setHasForward(mVar.w);
                    ju juVar3 = oVar.i0;
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    juVar3.setIsTonsite(z4);
                    ju juVar4 = oVar.i0;
                    m mVar3 = oVar.v0[0];
                    if (mVar3 == null || !mVar3.c()) {
                        z5 = false;
                    }
                    juVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(lw0 lw0Var) {
        this.U0.e.setWebView(lw0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        w5d w5dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (w5dVar = mVar.F) != null && w5dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}
