package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class vv extends eld {
    public final o F0;

    public vv(o oVar, Activity activity) {
        super(activity);
        this.F0 = oVar;
    }

    @Override
    public final qld getInstantViewLoader() {
        m mVar = this.F0.y0[0];
        if (!mVar.e()) {
            qld qldVar = mVar.I;
            if (qldVar != null) {
                qldVar.a();
                qld qldVar2 = mVar.I;
                TLRPC.TL_webPage tL_webPage = qldVar2.j;
                if (tL_webPage != null) {
                    sld.o(tL_webPage);
                    qldVar2.j = null;
                }
                mVar.I = null;
                return null;
            }
        } else {
            hy0 webView = mVar.getWebView();
            qld qldVar3 = mVar.I;
            if (webView == null) {
                if (qldVar3 != null) {
                    qldVar3.a();
                    qld qldVar4 = mVar.I;
                    TLRPC.TL_webPage tL_webPage2 = qldVar4.j;
                    if (tL_webPage2 != null) {
                        sld.o(tL_webPage2);
                        qldVar4.j = null;
                    }
                    mVar.I = null;
                }
            } else if (qldVar3 != null && (qldVar3.f != mVar.getWebView().b || mVar.I.e != mVar.getWebView().getProgress())) {
                mVar.I.d(mVar.getWebView());
                return mVar.I;
            } else if (mVar.I != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.I.d)) {
                return mVar.I;
            } else {
                qld qldVar5 = mVar.I;
                if (qldVar5 != null) {
                    qldVar5.a();
                    qld qldVar6 = mVar.I;
                    TLRPC.TL_webPage tL_webPage3 = qldVar6.j;
                    if (tL_webPage3 != null) {
                        sld.o(tL_webPage3);
                        qldVar6.j = null;
                    }
                    mVar.I = null;
                }
                qld qldVar7 = new qld(mVar.P.b0);
                mVar.I = qldVar7;
                hy0 webView2 = mVar.getWebView();
                if (!qldVar7.b) {
                    qldVar7.b = true;
                    qldVar7.d = webView2.getUrl();
                    qldVar7.e = webView2.getProgress();
                    qldVar7.f = webView2.b;
                    qldVar7.l = sld.e(webView2, new pld(qldVar7, (byte) 0));
                    TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
                    tLMethod_messages_getWebPage.url = qldVar7.d;
                    tLMethod_messages_getWebPage.hash = 0;
                    qldVar7.k = ConnectionsManager.getInstance(qldVar7.a).sendRequest(tLMethod_messages_getWebPage, new aka(qldVar7, (byte) 28));
                }
                return mVar.I;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = or2.f(this.e0, this.x, this.H);
        ag0 ag0Var = this.Q;
        ag0Var.a(f2);
        ag0Var.b(or2.f(this.e0, this.x, this.H));
        this.P.invalidate();
        o oVar = this.F0;
        ib ibVar = oVar.m0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        sy syVar = oVar.O;
        if (syVar != null) {
            syVar.u();
        }
    }

    public final void k(boolean z) {
        float f;
        long j;
        if (this.d0 != z) {
            ValueAnimator valueAnimator = this.A0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            ad adVar = this.f0;
            if (z) {
                int i = this.g0;
                int i2 = yxa.k0;
                if (i != i2) {
                    this.g0 = i2;
                    adVar.setHint(xo6.a0(null, null, 2131754344, hea.a().a));
                }
            }
            adVar.setVisibility(0);
            float f2 = 0.0f;
            if (!this.y0 && !z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.Q.c(true, f);
            float f3 = this.e0;
            if (z) {
                f2 = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new zgd(this, (byte) 6));
            this.A0.addListener(new kua((byte) 16, this, z));
            this.A0.setInterpolator(m93.h);
            this.A0.setDuration(360L);
            this.A0.start();
            cn.r(new xkd(this, (byte) 0));
            xkd xkdVar = new xkd(this, (byte) 0);
            if (this.d0) {
                j = 100;
            } else {
                j = 0;
            }
            cn.h3(xkdVar, j);
        }
        ib ibVar = this.F0.m0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
