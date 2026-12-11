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
                ex exVar = mVar.e;
                yw ywVar = new yw(mVar.getContext());
                mVar.r = ywVar;
                exVar.addView(ywVar, b1f.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 12));
                am.W3(mVar.r, mVar.n, 1.0f, true, false);
            }
            yw ywVar2 = mVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = ywVar2.e;
            ywVar2.d.setText(jh6.M0(2131742399, null));
            String r = zw0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = jh6.a0(null, null, 2131742400, Uri.parse(r).getAuthority());
            } else {
                M0 = jh6.M0(2131742402, null);
            }
            textView.setText(ay3.m(am.V2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            ywVar2.f.setText(str);
            yw ywVar3 = mVar.r;
            int i = jwb.El;
            if (am.B(jwb.x0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            ywVar3.b(z2, false);
            hxb.h(i, null, mVar.r);
        }
        yw ywVar4 = mVar.r;
        mVar.n = z;
        am.W3(ywVar4, z, 1.0f, true, false);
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
            su suVar = oVar.i0;
            if (!suVar.a0 && !suVar.U) {
                ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!oVar.G() && oVar.e0.size() <= 1) {
                        oVar.i0.setBackButtonCached(false);
                        oVar.i0.Q.a();
                    } else {
                        oe0 oe0Var = oVar.i0.N;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        oe0Var.c(true, f);
                        su suVar2 = oVar.i0;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        suVar2.setBackButtonCached(z3);
                        oVar.i0.Q.a();
                    }
                    oVar.i0.setHasForward(mVar.w);
                    su suVar3 = oVar.i0;
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    suVar3.setIsTonsite(z4);
                    su suVar4 = oVar.i0;
                    m mVar3 = oVar.v0[0];
                    if (mVar3 == null || !mVar3.c()) {
                        z5 = false;
                    }
                    suVar4.setIsLocal(z5);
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
        n6d n6dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (n6dVar = mVar.F) != null && n6dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}
