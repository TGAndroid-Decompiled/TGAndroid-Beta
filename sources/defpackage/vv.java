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
public final class vv extends ujd {
    public final o F0;

    public vv(o oVar, Activity activity) {
        super(activity);
        this.F0 = oVar;
    }

    @Override
    public final hkd getInstantViewLoader() {
        m mVar = this.F0.y0[0];
        if (!mVar.e()) {
            hkd hkdVar = mVar.I;
            if (hkdVar != null) {
                hkdVar.a();
                hkd hkdVar2 = mVar.I;
                TLRPC.TL_webPage tL_webPage = hkdVar2.j;
                if (tL_webPage != null) {
                    jkd.o(tL_webPage);
                    hkdVar2.j = null;
                }
                mVar.I = null;
                return null;
            }
        } else {
            gy0 webView = mVar.getWebView();
            hkd hkdVar3 = mVar.I;
            if (webView == null) {
                if (hkdVar3 != null) {
                    hkdVar3.a();
                    hkd hkdVar4 = mVar.I;
                    TLRPC.TL_webPage tL_webPage2 = hkdVar4.j;
                    if (tL_webPage2 != null) {
                        jkd.o(tL_webPage2);
                        hkdVar4.j = null;
                    }
                    mVar.I = null;
                }
            } else if (hkdVar3 != null && (hkdVar3.f != mVar.getWebView().b || mVar.I.e != mVar.getWebView().getProgress())) {
                mVar.I.d(mVar.getWebView());
                return mVar.I;
            } else if (mVar.I != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.I.d)) {
                return mVar.I;
            } else {
                hkd hkdVar5 = mVar.I;
                if (hkdVar5 != null) {
                    hkdVar5.a();
                    hkd hkdVar6 = mVar.I;
                    TLRPC.TL_webPage tL_webPage3 = hkdVar6.j;
                    if (tL_webPage3 != null) {
                        jkd.o(tL_webPage3);
                        hkdVar6.j = null;
                    }
                    mVar.I = null;
                }
                hkd hkdVar7 = new hkd(mVar.P.b0);
                mVar.I = hkdVar7;
                gy0 webView2 = mVar.getWebView();
                if (!hkdVar7.b) {
                    hkdVar7.b = true;
                    hkdVar7.d = webView2.getUrl();
                    hkdVar7.e = webView2.getProgress();
                    hkdVar7.f = webView2.b;
                    hkdVar7.l = jkd.e(webView2, new gkd(hkdVar7, (byte) 0));
                    TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
                    tLMethod_messages_getWebPage.url = hkdVar7.d;
                    tLMethod_messages_getWebPage.hash = 0;
                    hkdVar7.k = ConnectionsManager.getInstance(hkdVar7.a).sendRequest(tLMethod_messages_getWebPage, new aja(hkdVar7, (byte) 27));
                }
                return mVar.I;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = mr2.f(this.e0, this.x, this.H);
        ag0 ag0Var = this.Q;
        ag0Var.a(f2);
        ag0Var.b(mr2.f(this.e0, this.x, this.H));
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
                int i2 = xwa.k0;
                if (i != i2) {
                    this.g0 = i2;
                    adVar.setHint(uo6.a0(null, null, 2131754344, hda.a().a));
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
            ofFloat.addUpdateListener(new oed(this, (byte) 7));
            this.A0.addListener(new kta((byte) 16, this, z));
            this.A0.setInterpolator(k93.h);
            this.A0.setDuration(360L);
            this.A0.start();
            cn.r(new ojd(this, (byte) 0));
            ojd ojdVar = new ojd(this, (byte) 0);
            if (this.d0) {
                j = 100;
            } else {
                j = 0;
            }
            cn.h3(ojdVar, j);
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
