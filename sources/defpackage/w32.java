package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextPaint;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class w32 extends p22 implements ut7 {
    public final sx0 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public String R;
    public boolean S;
    public final q32 T;
    public final rx0 U;
    public final hta V;
    public final c8 W;
    public final c8 a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public final m32 h0;
    public boolean i0;
    public int j0;
    public final Paint k0;
    public boolean l0;
    public int m0;

    public w32(b32 b32Var, nvb nvbVar, Context context) {
        super(b32Var, nvbVar, context);
        this.h0 = new m32(this, (byte) 2);
        this.k0 = new Paint();
        this.m0 = -1;
        hta a = this.d.h2.D().a(0, 2131231250);
        this.V = a;
        a.setVisibility(8);
        a.e(2131296502, 2131232080, fg6.M0(2131752886, null));
        c8 e = a.e(2131296508, 2131232368, fg6.M0(2131752871, null));
        this.W = e;
        e.setVisibility(8);
        a.e(2131296506, 2131232350, fg6.M0(2131752885, null));
        c8 e2 = a.e(2131296492, 2131232191, fg6.M0(2131754383, null));
        this.a0 = e2;
        e2.setVisibility(8);
        a.e(2131296512, 2131231842, fg6.M0(2131752868, null));
        a.e(2131296507, 2131232341, fg6.M0(2131752884, null));
        a.e(2131296497, 2131232116, fg6.M0(2131752889, null));
        sx0 sx0Var = new sx0(this, context, nvbVar, svb.w0(svb.h5, this.c), (byte) 1);
        this.J = sx0Var;
        rx0 rx0Var = new rx0((byte) 1, context, this);
        this.U = rx0Var;
        rx0Var.addView(sx0Var, n0f.c(-1.0f, -1));
        rx0Var.setScrollListener(new m32(this, (byte) 3));
        rx0Var.setScrollEndListener(new m32(this, (byte) 4));
        rx0Var.setDelegate(new n32(this));
        rx0Var.setIsKeyboardVisible(new n32(this));
        addView(rx0Var, n0f.c(-1.0f, -1));
        q32 q32Var = new q32(context, nvbVar);
        this.T = q32Var;
        addView(q32Var, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        sx0Var.setWebViewProgressListener(new yw(this, (byte) 5));
        yt7.e().b(this, yt7.s4);
    }

    private int getCaptureColor() {
        if (this.d0) {
            return this.e0;
        }
        return svb.w0(svb.h5, this.c);
    }

    @Override
    public final void A(boolean z) {
        int i;
        if (this.g0) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.V.setVisibility(i);
    }

    @Override
    public final void B() {
        this.d.v(false, false);
    }

    @Override
    public final void C() {
        if (!this.g0) {
            this.c0 = false;
            sx0 sx0Var = this.J;
            if (sx0Var.U) {
                sx0Var.f();
                this.S = true;
            }
        }
    }

    @Override
    public final void H(boolean z) {
        if (z) {
            rx0 rx0Var = this.U;
            float topActionBarOffsetY = rx0Var.getTopActionBarOffsetY() + (-rx0Var.getOffsetY());
            if (rx0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                rx0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override
    public final void I(int i) {
        sx0 sx0Var = this.J;
        if (i == -1) {
            if (!sx0Var.A()) {
                c0();
                return;
            }
            return;
        }
        b32 b32Var = this.d;
        if (i == 2131296502) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.L);
            b32Var.k1.presentFragment(new gw1(bundle));
            b32Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == 2131296506) {
            if (sx0Var.getWebView() != null) {
                sx0Var.getWebView().animate().cancel();
                sx0Var.getWebView().animate().alpha(0.0f).start();
            }
            q32 q32Var = this.T;
            q32Var.setLoadProgress(0.0f);
            q32Var.setAlpha(1.0f);
            q32Var.setVisibility(0);
            sx0Var.setBotUser(qh7.s1(this.Q).X1(Long.valueOf(this.L)));
            sx0Var.p(this.Q, this.L);
            yt7.f(sx0Var.N).d(new fv0(sx0Var, (byte) 1));
        } else if (i == 2131296497) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = yw6.d0(this.Q).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.L) {
                    b32Var.E0(tL_attachMenuBot2, qh7.s1(this.Q).X1(Long.valueOf(this.L)));
                    return;
                }
            }
        } else if (i == 2131296508) {
            sx0Var.getClass();
            sx0Var.Q = System.currentTimeMillis();
            sx0Var.v("settings_button_pressed", null);
        } else if (i == 2131296492) {
            yw6.d0(this.Q).z0(this.L, yw6.f2 ? 1 : 0, null);
        } else if (i == 2131296512) {
            q11.u(getContext(), fg6.M0(2131752867, null));
        } else if (i == 2131296507) {
            oi9.z0(this.Q, getContext(), new h41(s21.a(getContext()), this.c), this.L);
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        rx0 rx0Var = this.U;
        rx0Var.e = b32Var.N0();
        if (b32Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        b32Var.J = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (rx0Var.getOffsetY() != f) {
            this.K = true;
            rx0Var.setOffsetY(f);
            this.K = false;
        }
    }

    @Override
    public final void T(p22 p22Var) {
        CharSequence r = ijc.r(qh7.s1(this.Q).X1(Long.valueOf(this.L)));
        int i = 0;
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ul.M(20.0f));
            r = yx3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.U.setSwipeOffsetY(0.0f);
        sx0 sx0Var = this.J;
        if (sx0Var.getWebView() != null) {
            sx0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.k1;
        if (eVar != null) {
            sx0Var.setParentActivity(eVar.getParentActivity());
        }
        if (!sx0Var.S) {
            i = 2131231275;
        }
        setHeaderBackIcon(i);
    }

    @Override
    public final void U() {
        if (this.J.O) {
            d0();
        }
        this.U.setSwipeOffsetAnimationDisallowed(false);
        ul.e3(new m32(this, (byte) 0));
    }

    @Override
    public final void V() {
        rx0 rx0Var = this.U;
        rx0Var.d(rx0Var.getTopActionBarOffsetY() + (-rx0Var.getOffsetY()));
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void b0(ar arVar) {
        int captureColor = getCaptureColor();
        arVar.a(captureColor >>> 16);
        arVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        String str;
        if (this.f0) {
            TLRPC.User X1 = qh7.s1(this.Q).X1(Long.valueOf(this.L));
            if (X1 != null) {
                str = nx2.m(0, X1.first_name, X1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = str;
            wdVar.U = fg6.M0(2131752891, null);
            alertDialog$Builder.j(fg6.M0(2131752890, null), new n32(this));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wdVar.show();
            qwb.X((TextView) wdVar.f(-1), svb.q7, this.c);
            return false;
        }
        this.d.dismiss();
        return true;
    }

    public final void d0() {
        if (!this.g0) {
            b32 b32Var = this.d;
            boolean z = b32Var.N;
            e eVar = b32Var.k1;
            if (!z) {
                if (b32Var.H1 == this || b32Var.I1 == this) {
                    if ((eVar instanceof gw1) && ((gw1) eVar).m1.J() > ul.M(20.0f)) {
                        ul.v1(eVar.getFragmentView());
                        ul.f3(new m32(this, (byte) 1), 250L);
                        return;
                    }
                    setFocusable(true);
                    b32Var.v(true, true);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.B1;
        sx0 sx0Var = this.J;
        if (i == i3) {
            if (this.N == ((Long) objArr[0]).longValue()) {
                sx0Var.f();
                this.S = true;
                this.d.dismiss();
            }
        } else if (i == yt7.s4) {
            sx0Var.n.b(svb.w0(svb.h5, this.c), 153);
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        rx0 rx0Var = this.U;
        if (rx0Var.getVisibility() == 0 && rx0Var.getAlpha() > 0.0f) {
            int captureColor = getCaptureColor();
            Paint paint = this.k0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (rx0Var.getAlpha() * Color.alpha(captureColor)));
            float x = rx0Var.getX();
            float y = rx0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + rx0Var.getWidth(), y + rx0Var.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        h(canvas2, rectF, this.T, false);
    }

    @Override
    public int getButtonsHideOffset() {
        return ul.M(12.0f) + ((int) this.U.getTopActionBarOffsetY());
    }

    @Override
    public int getCurrentItemTop() {
        rx0 rx0Var = this.U;
        return (int) (rx0Var.getOffsetY() + rx0Var.getSwipeOffsetY());
    }

    @Override
    public int getCustomActionBarBackground() {
        return this.j0;
    }

    public int getCustomActionBarColorKey() {
        return this.m0;
    }

    @Override
    public int getCustomBackground() {
        return this.e0;
    }

    @Override
    public int getFirstOffset() {
        return ul.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 2;
    }

    @Override
    public int getListTopPadding() {
        return (int) this.U.getOffsetY();
    }

    public String getStartCommand() {
        return this.R;
    }

    public uw0 getWebViewContainer() {
        return this.J;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.U);
        arrayList.add(this.T);
    }

    @Override
    public final int r() {
        return 1;
    }

    @Override
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        if (this.J.A()) {
            return true;
        }
        c0();
        return true;
    }

    public void setAllowSwipes(boolean z) {
        this.U.setAllowSwipes(z);
    }

    public void setCustomActionBarBackground(int i) {
        this.i0 = true;
        this.j0 = i;
    }

    public void setCustomActionBarColorKey(int i) {
        this.m0 = i;
    }

    public void setCustomActionBarColorsOverride(boolean z) {
        this.l0 = z;
    }

    public void setCustomBackground(int i) {
        this.e0 = i;
        this.d0 = true;
    }

    public void setDelegate(yv0 yv0Var) {
        this.J.setDelegate(yv0Var);
    }

    public void setMeasureOffsetY(int i) {
        this.b0 = i;
        this.U.requestLayout();
    }

    public void setNeedCloseConfirmation(boolean z) {
        this.f0 = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override
    public final void w() {
        yt7.f(this.Q).n(this, yt7.B1);
        yt7.e().n(this, yt7.s4);
        gta D = this.d.h2.D();
        hta htaVar = this.V;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = htaVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        D.removeView(htaVar);
        this.J.f();
        this.g0 = true;
        ul.r(this.h0);
    }

    @Override
    public final boolean z() {
        c0();
        return false;
    }
}
