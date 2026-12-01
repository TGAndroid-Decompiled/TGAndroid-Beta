package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
public final class l extends cw0 {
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
                hw hwVar = mVar.e;
                bw bwVar = new bw(mVar.getContext());
                mVar.r = bwVar;
                hwVar.addView(bwVar, vxe.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 11));
                gl.U3(mVar.r, mVar.n, 1.0f, true, false);
            }
            bw bwVar2 = mVar.r;
            if (getWebView() != null) {
                str2 = getWebView().getUrl();
            } else {
                str2 = null;
            }
            TextView textView = bwVar2.e;
            bwVar2.d.setText(ue6.M0(2131742470, null));
            String r = cw0.r(str2);
            if (r != null && Uri.parse(r) != null && Uri.parse(r).getAuthority() != null) {
                M0 = ue6.a0(null, null, 2131742471, Uri.parse(r).getAuthority());
            } else {
                M0 = ue6.M0(2131742473, null);
            }
            textView.setText(yw3.m(gl.T2(M0), textView.getPaint().getFontMetricsInt(), false, null, 0));
            bwVar2.f.setText(str);
            bw bwVar3 = mVar.r;
            int i = etb.Gl;
            if (gl.B(etb.w0(null, i, false)) <= 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            bwVar3.b(z2, false);
            cub.h(i, null, mVar.r);
        }
        bw bwVar4 = mVar.r;
        mVar.n = z;
        gl.U3(bwVar4, z, 1.0f, true, false);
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
            vt vtVar = oVar.i0;
            if (!vtVar.a0 && !vtVar.U) {
                ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
                if (!articleViewer$WindowView.e && !articleViewer$WindowView.f) {
                    if (!oVar.G() && oVar.e0.size() <= 1) {
                        oVar.i0.setBackButtonCached(false);
                        oVar.i0.Q.a();
                    } else {
                        qd0 qd0Var = oVar.i0.N;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        qd0Var.c(true, f);
                        vt vtVar2 = oVar.i0;
                        if (!mVar.s && oVar.e0.size() <= 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        vtVar2.setBackButtonCached(z3);
                        oVar.i0.Q.a();
                    }
                    oVar.i0.setHasForward(mVar.w);
                    vt vtVar3 = oVar.i0;
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.d()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    vtVar3.setIsTonsite(z4);
                    vt vtVar4 = oVar.i0;
                    m mVar3 = oVar.v0[0];
                    if (mVar3 == null || !mVar3.c()) {
                        z5 = false;
                    }
                    vtVar4.setIsLocal(z5);
                }
            }
        }
    }

    @Override
    public final void H(yv0 yv0Var) {
        this.U0.e.setWebView(yv0Var);
    }

    @Override
    public final void S(String str, boolean z) {
        i3d i3dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (i3dVar = mVar.F) != null && i3dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}
