package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class l extends nx0 {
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
                hx hxVar = mVar.e;
                bx bxVar = new bx(mVar.getContext());
                mVar.r = bxVar;
                hxVar.addView(bxVar, zdf.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new j1(mVar, (byte) 12));
                cm.W3(mVar.r, mVar.n, 1.0f, true, false);
            }
            bx bxVar2 = mVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = bxVar2.e;
            bxVar2.d.setText(on6.M0(2131742341, null));
            String r = nx0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = on6.a0(null, null, 2131742342, Uri.parse(r).getAuthority());
            } else {
                M0 = on6.M0(2131742344, null);
            }
            textView.setText(m14.m(cm.V2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            bxVar2.f.setText(str);
            bx bxVar3 = mVar.r;
            int i = j6c.yl;
            if (cm.B(j6c.v0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            bxVar3.b(z2, false);
            m7c.h(i, null, mVar.r);
        }
        bx bxVar4 = mVar.r;
        mVar.n = z;
        cm.W3(bxVar4, z, 1.0f, true, false);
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
            vu vuVar = oVar.l0;
            if (!vuVar.d0 && !vuVar.a0) {
                ArticleViewer$WindowView articleViewer$WindowView = oVar.j0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!oVar.G() && oVar.h0.size() <= 1) {
                        oVar.l0.setBackButtonCached(false);
                        oVar.l0.T.a();
                    } else {
                        af0 af0Var = oVar.l0.Q;
                        if (!mVar.s && oVar.h0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        af0Var.c(true, f);
                        vu vuVar2 = oVar.l0;
                        if (!mVar.s && oVar.h0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        vuVar2.setBackButtonCached(z3);
                        oVar.l0.T.a();
                    }
                    oVar.l0.setHasForward(mVar.w);
                    vu vuVar3 = oVar.l0;
                    m mVar2 = oVar.y0[0];
                    if (mVar2 != null && mVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    vuVar3.setIsTonsite(z4);
                    vu vuVar4 = oVar.l0;
                    m mVar3 = oVar.y0[0];
                    if (mVar3 == null || !mVar3.c()) {
                        z5 = false;
                    }
                    vuVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(ix0 ix0Var) {
        this.X0.e.setWebView(ix0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        djd djdVar;
        m mVar = this.X0;
        o oVar = mVar.P;
        if (oVar.l0 != null && mVar == oVar.y0[0] && (djdVar = mVar.I) != null && djdVar.b() == null) {
            mVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}
