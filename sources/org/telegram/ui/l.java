package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class l extends uw0 {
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
                ax axVar = mVar.e;
                uw uwVar = new uw(mVar.getContext());
                mVar.r = uwVar;
                axVar.addView(uwVar, n0f.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 11));
                ul.V3(mVar.r, mVar.n, 1.0f, true, false);
            }
            uw uwVar2 = mVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = uwVar2.e;
            uwVar2.d.setText(fg6.M0(2131742422, null));
            String r = uw0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = fg6.a0(null, null, 2131742423, Uri.parse(r).getAuthority());
            } else {
                M0 = fg6.M0(2131742425, null);
            }
            textView.setText(yx3.m(ul.U2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            uwVar2.f.setText(str);
            uw uwVar3 = mVar.r;
            int i = svb.El;
            if (ul.B(svb.x0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            uwVar3.b(z2, false);
            qwb.h(i, null, mVar.r);
        }
        uw uwVar4 = mVar.r;
        mVar.n = z;
        ul.V3(uwVar4, z, 1.0f, true, false);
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
            ou ouVar = oVar.i0;
            if (!ouVar.a0 && !ouVar.U) {
                ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!oVar.G() && oVar.e0.size() <= 1) {
                        oVar.i0.setBackButtonCached(false);
                        oVar.i0.Q.a();
                    } else {
                        je0 je0Var = oVar.i0.N;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        je0Var.c(true, f);
                        ou ouVar2 = oVar.i0;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        ouVar2.setBackButtonCached(z3);
                        oVar.i0.Q.a();
                    }
                    oVar.i0.setHasForward(mVar.w);
                    ou ouVar3 = oVar.i0;
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ouVar3.setIsTonsite(z4);
                    ou ouVar4 = oVar.i0;
                    m mVar3 = oVar.v0[0];
                    if (mVar3 == null || !mVar3.c()) {
                        z5 = false;
                    }
                    ouVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(qw0 qw0Var) {
        this.U0.e.setWebView(qw0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        d6d d6dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (d6dVar = mVar.F) != null && d6dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}
