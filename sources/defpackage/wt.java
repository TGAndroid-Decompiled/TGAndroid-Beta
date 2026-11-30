package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class wt extends a0d {
    public final o C0;

    public wt(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final m0d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            m0d m0dVar = mVar.F;
            if (m0dVar != null) {
                m0dVar.a();
                m0d m0dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = m0dVar2.j;
                if (tL_webPage != null) {
                    o0d.o(tL_webPage);
                    m0dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            nv0 webView = mVar.getWebView();
            m0d m0dVar3 = mVar.F;
            if (webView == null) {
                if (m0dVar3 != null) {
                    m0dVar3.a();
                    m0d m0dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = m0dVar4.j;
                    if (tL_webPage2 != null) {
                        o0d.o(tL_webPage2);
                        m0dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (m0dVar3 != null && (m0dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                m0d m0dVar5 = mVar.F;
                if (m0dVar5 != null) {
                    m0dVar5.a();
                    m0d m0dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = m0dVar6.j;
                    if (tL_webPage3 != null) {
                        o0d.o(tL_webPage3);
                        m0dVar6.j = null;
                    }
                    mVar.F = null;
                }
                m0d m0dVar7 = new m0d(mVar.M.Y);
                mVar.F = m0dVar7;
                nv0 webView2 = mVar.getWebView();
                if (!m0dVar7.b) {
                    m0dVar7.b = true;
                    m0dVar7.d = webView2.getUrl();
                    m0dVar7.e = webView2.getProgress();
                    m0dVar7.f = webView2.b;
                    m0dVar7.l = o0d.e(webView2, new l0d(m0dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = m0dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    m0dVar7.k = ConnectionsManager.getInstance(m0dVar7.a).sendRequest(tL_messages_getWebPage, new is9(m0dVar7, (byte) 27));
                }
                return mVar.F;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = en2.f(this.b0, this.x, this.E);
        gd0 gd0Var = this.N;
        gd0Var.a(f2);
        gd0Var.b(en2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        eb ebVar = oVar.j0;
        if (ebVar != null) {
            ebVar.setOpenProgress(f);
        }
        sw swVar = oVar.L;
        if (swVar != null) {
            swVar.t();
        }
    }

    public final void k(boolean z) {
        float f;
        long j;
        if (this.a0 != z) {
            ValueAnimator valueAnimator = this.x0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            xs0 xs0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = kha.m0;
                if (i != i2) {
                    this.d0 = i2;
                    xs0Var.setHint(sc6.a0(null, null, 2131754344, ly9.a().a));
                }
            }
            xs0Var.setVisibility(0);
            float f2 = 0.0f;
            if (!this.v0 && !z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.N.c(true, f);
            float f3 = this.b0;
            if (z) {
                f2 = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new h2c(this, (byte) 21));
            this.x0.addListener(new t3a((byte) 18, this, z));
            this.x0.setInterpolator(t43.h);
            this.x0.setDuration(360L);
            this.x0.start();
            gl.r(new uzc(this, (byte) 0));
            uzc uzcVar = new uzc(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            gl.e3(uzcVar, j);
        }
        eb ebVar = this.C0.j0;
        if (ebVar != null) {
            ebVar.setOpened(z);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
