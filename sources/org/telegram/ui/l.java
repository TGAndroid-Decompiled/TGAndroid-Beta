package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class l extends zw0 {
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
                fx fxVar = mVar.e;
                zw zwVar = new zw(mVar.getContext());
                mVar.r = zwVar;
                fxVar.addView(zwVar, x2f.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 12));
                bm.W3(mVar.r, mVar.n, 1.0f, true, false);
            }
            zw zwVar2 = mVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = zwVar2.e;
            zwVar2.d.setText(fi6.M0(2131742379, null));
            String r = zw0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = fi6.a0(null, null, 2131742380, Uri.parse(r).getAuthority());
            } else {
                M0 = fi6.M0(2131742382, null);
            }
            textView.setText(oy3.m(bm.V2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            zwVar2.f.setText(str);
            zw zwVar3 = mVar.r;
            int i = vxb.yl;
            if (bm.B(vxb.v0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            zwVar3.b(z2, false);
            xyb.h(i, null, mVar.r);
        }
        zw zwVar4 = mVar.r;
        mVar.n = z;
        bm.W3(zwVar4, z, 1.0f, true, false);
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
            tu tuVar = oVar.i0;
            if (!tuVar.a0 && !tuVar.U) {
                ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!oVar.G() && oVar.e0.size() <= 1) {
                        oVar.i0.setBackButtonCached(false);
                        oVar.i0.Q.a();
                    } else {
                        pe0 pe0Var = oVar.i0.N;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        pe0Var.c(true, f);
                        tu tuVar2 = oVar.i0;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        tuVar2.setBackButtonCached(z3);
                        oVar.i0.Q.a();
                    }
                    oVar.i0.setHasForward(mVar.w);
                    tu tuVar3 = oVar.i0;
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    tuVar3.setIsTonsite(z4);
                    tu tuVar4 = oVar.i0;
                    m mVar3 = oVar.v0[0];
                    if (mVar3 == null || !mVar3.c()) {
                        z5 = false;
                    }
                    tuVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(uw0 uw0Var) {
        this.U0.e.setWebView(uw0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        j8d j8dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (j8dVar = mVar.F) != null && j8dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}
