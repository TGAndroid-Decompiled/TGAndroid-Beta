package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class wu extends l0d {
    public final o C0;

    public wu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final x0d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            x0d x0dVar = mVar.F;
            if (x0dVar != null) {
                x0dVar.a();
                x0d x0dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = x0dVar2.j;
                if (tL_webPage != null) {
                    z0d.o(tL_webPage);
                    x0dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            mw0 webView = mVar.getWebView();
            x0d x0dVar3 = mVar.F;
            if (webView == null) {
                if (x0dVar3 != null) {
                    x0dVar3.a();
                    x0d x0dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = x0dVar4.j;
                    if (tL_webPage2 != null) {
                        z0d.o(tL_webPage2);
                        x0dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (x0dVar3 != null && (x0dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                x0d x0dVar5 = mVar.F;
                if (x0dVar5 != null) {
                    x0dVar5.a();
                    x0d x0dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = x0dVar6.j;
                    if (tL_webPage3 != null) {
                        z0d.o(tL_webPage3);
                        x0dVar6.j = null;
                    }
                    mVar.F = null;
                }
                x0d x0dVar7 = new x0d(mVar.M.Y);
                mVar.F = x0dVar7;
                mw0 webView2 = mVar.getWebView();
                if (!x0dVar7.b) {
                    x0dVar7.b = true;
                    x0dVar7.d = webView2.getUrl();
                    x0dVar7.e = webView2.getProgress();
                    x0dVar7.f = webView2.b;
                    x0dVar7.l = z0d.e(webView2, new w0d(x0dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = x0dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    x0dVar7.k = ConnectionsManager.getInstance(x0dVar7.a).sendRequest(tL_messages_getWebPage, new qs9(x0dVar7, (byte) 27));
                }
                return mVar.F;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = co2.f(this.b0, this.x, this.E);
        ge0 ge0Var = this.N;
        ge0Var.a(f2);
        ge0Var.b(co2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        fb fbVar = oVar.j0;
        if (fbVar != null) {
            fbVar.setOpenProgress(f);
        }
        sx sxVar = oVar.L;
        if (sxVar != null) {
            sxVar.u();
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
            wc wcVar = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = rha.m0;
                if (i != i2) {
                    this.d0 = i2;
                    wcVar.setHint(nd6.a0(null, null, 2131754344, ty9.a().a));
                }
            }
            wcVar.setVisibility(0);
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
            ofFloat.addUpdateListener(new w1c(this, (byte) 23));
            this.x0.addListener(new b4a((byte) 18, this, z));
            this.x0.setInterpolator(r53.h);
            this.x0.setDuration(360L);
            this.x0.start();
            hm.r(new e0d(this, (byte) 0));
            e0d e0dVar = new e0d(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            hm.d3(e0dVar, j);
        }
        fb fbVar = this.C0.j0;
        if (fbVar != null) {
            fbVar.setOpened(z);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
