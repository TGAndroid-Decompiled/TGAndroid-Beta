package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class l extends ow0 {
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
                uw uwVar = mVar.e;
                ow owVar = new ow(mVar.getContext());
                mVar.r = owVar;
                uwVar.addView(owVar, tye.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 11));
                ol.U3(mVar.r, mVar.n, 1.0f, true, false);
            }
            ow owVar2 = mVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = owVar2.e;
            owVar2.d.setText(pf6.M0(2131742466, null));
            String r = ow0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = pf6.a0(null, null, 2131742467, Uri.parse(r).getAuthority());
            } else {
                M0 = pf6.M0(2131742469, null);
            }
            textView.setText(sx3.m(ol.T2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            owVar2.f.setText(str);
            ow owVar3 = mVar.r;
            int i = xtb.Gl;
            if (ol.B(xtb.w0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            owVar3.b(z2, false);
            vub.h(i, null, mVar.r);
        }
        ow owVar4 = mVar.r;
        mVar.n = z;
        ol.U3(owVar4, z, 1.0f, true, false);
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
            iu iuVar = oVar.i0;
            if (!iuVar.a0 && !iuVar.U) {
                ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!oVar.G() && oVar.e0.size() <= 1) {
                        oVar.i0.setBackButtonCached(false);
                        oVar.i0.Q.a();
                    } else {
                        de0 de0Var = oVar.i0.N;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        de0Var.c(true, f);
                        iu iuVar2 = oVar.i0;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        iuVar2.setBackButtonCached(z3);
                        oVar.i0.Q.a();
                    }
                    oVar.i0.setHasForward(mVar.w);
                    iu iuVar3 = oVar.i0;
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    iuVar3.setIsTonsite(z4);
                    iu iuVar4 = oVar.i0;
                    m mVar3 = oVar.v0[0];
                    if (mVar3 == null || !mVar3.c()) {
                        z5 = false;
                    }
                    iuVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(kw0 kw0Var) {
        this.U0.e.setWebView(kw0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        h4d h4dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (h4dVar = mVar.F) != null && h4dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}
