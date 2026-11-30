package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class l extends rv0 {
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
                iw iwVar = mVar.e;
                cw cwVar = new cw(mVar.getContext());
                mVar.r = cwVar;
                iwVar.addView(cwVar, rwe.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 11));
                hl.U3(mVar.r, mVar.n, 1.0f, true, false);
            }
            cw cwVar2 = mVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = cwVar2.e;
            cwVar2.d.setText(xd6.M0(2131742472, null));
            String r = rv0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = xd6.a0(null, null, 2131742473, Uri.parse(r).getAuthority());
            } else {
                M0 = xd6.M0(2131742475, null);
            }
            textView.setText(bw3.m(hl.T2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            cwVar2.f.setText(str);
            cw cwVar3 = mVar.r;
            int i = xrb.Gl;
            if (hl.B(xrb.w0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            cwVar3.b(z2, false);
            vsb.h(i, null, mVar.r);
        }
        cw cwVar4 = mVar.r;
        mVar.n = z;
        hl.U3(cwVar4, z, 1.0f, true, false);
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
            wt wtVar = oVar.i0;
            if (!wtVar.a0 && !wtVar.U) {
                ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!oVar.G() && oVar.e0.size() <= 1) {
                        oVar.i0.setBackButtonCached(false);
                        oVar.i0.Q.a();
                    } else {
                        gd0 gd0Var = oVar.i0.N;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        gd0Var.c(true, f);
                        wt wtVar2 = oVar.i0;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        wtVar2.setBackButtonCached(z3);
                        oVar.i0.Q.a();
                    }
                    oVar.i0.setHasForward(mVar.w);
                    wt wtVar3 = oVar.i0;
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    wtVar3.setIsTonsite(z4);
                    wt wtVar4 = oVar.i0;
                    m mVar3 = oVar.v0[0];
                    if (mVar3 == null || !mVar3.c()) {
                        z5 = false;
                    }
                    wtVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(nv0 nv0Var) {
        this.U0.e.setWebView(nv0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        e2d e2dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (e2dVar = mVar.F) != null && e2dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}
