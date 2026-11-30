package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class wt extends r1d {
    public final o C0;

    public wt(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final e2d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            e2d e2dVar = mVar.F;
            if (e2dVar != null) {
                e2dVar.a();
                e2d e2dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = e2dVar2.j;
                if (tL_webPage != null) {
                    g2d.o(tL_webPage);
                    e2dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            nv0 webView = mVar.getWebView();
            e2d e2dVar3 = mVar.F;
            if (webView == null) {
                if (e2dVar3 != null) {
                    e2dVar3.a();
                    e2d e2dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = e2dVar4.j;
                    if (tL_webPage2 != null) {
                        g2d.o(tL_webPage2);
                        e2dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (e2dVar3 != null && (e2dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                e2d e2dVar5 = mVar.F;
                if (e2dVar5 != null) {
                    e2dVar5.a();
                    e2d e2dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = e2dVar6.j;
                    if (tL_webPage3 != null) {
                        g2d.o(tL_webPage3);
                        e2dVar6.j = null;
                    }
                    mVar.F = null;
                }
                e2d e2dVar7 = new e2d(mVar.M.Y);
                mVar.F = e2dVar7;
                nv0 webView2 = mVar.getWebView();
                if (!e2dVar7.b) {
                    e2dVar7.b = true;
                    e2dVar7.d = webView2.getUrl();
                    e2dVar7.e = webView2.getProgress();
                    e2dVar7.f = webView2.b;
                    e2dVar7.l = g2d.e(webView2, new d2d(e2dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = e2dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    e2dVar7.k = ConnectionsManager.getInstance(e2dVar7.a).sendRequest(tL_messages_getWebPage, new pt9(e2dVar7, (byte) 27));
                }
                return mVar.F;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = fn2.f(this.b0, this.x, this.E);
        gd0 gd0Var = this.N;
        gd0Var.a(f2);
        gd0Var.b(fn2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        fb fbVar = oVar.j0;
        if (fbVar != null) {
            fbVar.setOpenProgress(f);
        }
        sw swVar = oVar.L;
        if (swVar != null) {
            swVar.u();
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
                int i2 = qia.m0;
                if (i != i2) {
                    this.d0 = i2;
                    xs0Var.setHint(xd6.a0(null, null, 2131754344, sz9.a().a));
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
            ofFloat.addUpdateListener(new o3c(this, (byte) 21));
            this.x0.addListener(new a5a((byte) 18, this, z));
            this.x0.setInterpolator(v43.h);
            this.x0.setDuration(360L);
            this.x0.start();
            hl.r(new k1d(this, (byte) 0));
            k1d k1dVar = new k1d(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            hl.e3(k1dVar, j);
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
