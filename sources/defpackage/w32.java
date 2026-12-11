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
public final class w32 extends p22 implements nu7 {
    public final xx0 J;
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
    public final wx0 U;
    public final xta V;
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

    public w32(b32 b32Var, ewb ewbVar, Context context) {
        super(b32Var, ewbVar, context);
        this.h0 = new m32(this, (byte) 2);
        this.k0 = new Paint();
        this.m0 = -1;
        xta a = this.d.h2.D().a(0, 2131231250);
        this.V = a;
        a.setVisibility(8);
        a.e(2131296502, 2131232082, jh6.M0(2131752887, null));
        c8 e = a.e(2131296508, 2131232370, jh6.M0(2131752872, null));
        this.W = e;
        e.setVisibility(8);
        a.e(2131296506, 2131232352, jh6.M0(2131752886, null));
        c8 e2 = a.e(2131296492, 2131232193, jh6.M0(2131754383, null));
        this.a0 = e2;
        e2.setVisibility(8);
        a.e(2131296512, 2131231843, jh6.M0(2131752869, null));
        a.e(2131296507, 2131232343, jh6.M0(2131752885, null));
        a.e(2131296497, 2131232118, jh6.M0(2131752890, null));
        xx0 xx0Var = new xx0(this, context, ewbVar, jwb.w0(jwb.h5, this.c), (byte) 1);
        this.J = xx0Var;
        wx0 wx0Var = new wx0((byte) 1, context, this);
        this.U = wx0Var;
        wx0Var.addView(xx0Var, b1f.c(-1.0f, -1));
        wx0Var.setScrollListener(new m32(this, (byte) 3));
        wx0Var.setScrollEndListener(new m32(this, (byte) 4));
        wx0Var.setDelegate(new n32(this));
        wx0Var.setIsKeyboardVisible(new n32(this));
        addView(wx0Var, b1f.c(-1.0f, -1));
        q32 q32Var = new q32(context, ewbVar);
        this.T = q32Var;
        addView(q32Var, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        xx0Var.setWebViewProgressListener(new cx(this, (byte) 5));
        ru7.e().b(this, ru7.s4);
    }

    private int getCaptureColor() {
        if (this.d0) {
            return this.e0;
        }
        return jwb.w0(jwb.h5, this.c);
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
            xx0 xx0Var = this.J;
            if (xx0Var.U) {
                xx0Var.f();
                this.S = true;
            }
        }
    }

    @Override
    public final void H(boolean z) {
        if (z) {
            wx0 wx0Var = this.U;
            float topActionBarOffsetY = wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY());
            if (wx0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                wx0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override
    public final void J(int i) {
        xx0 xx0Var = this.J;
        if (i == -1) {
            if (!xx0Var.A()) {
                c0();
                return;
            }
            return;
        }
        b32 b32Var = this.d;
        if (i == 2131296502) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.L);
            b32Var.k1.presentFragment(new hw1(bundle));
            b32Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == 2131296506) {
            if (xx0Var.getWebView() != null) {
                xx0Var.getWebView().animate().cancel();
                xx0Var.getWebView().animate().alpha(0.0f).start();
            }
            q32 q32Var = this.T;
            q32Var.setLoadProgress(0.0f);
            q32Var.setAlpha(1.0f);
            q32Var.setVisibility(0);
            xx0Var.setBotUser(li7.s1(this.Q).X1(Long.valueOf(this.L)));
            xx0Var.p(this.Q, this.L);
            ru7.f(xx0Var.N).d(new kv0(xx0Var, (byte) 1));
        } else if (i == 2131296497) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = rx6.d0(this.Q).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.L) {
                    b32Var.E0(tL_attachMenuBot2, li7.s1(this.Q).X1(Long.valueOf(this.L)));
                    return;
                }
            }
        } else if (i == 2131296508) {
            xx0Var.getClass();
            xx0Var.Q = System.currentTimeMillis();
            xx0Var.v("settings_button_pressed", null);
        } else if (i == 2131296492) {
            rx6.d0(this.Q).z0(this.L, rx6.f2 ? 1 : 0, null);
        } else if (i == 2131296512) {
            v11.u(getContext(), jh6.M0(2131752868, null));
        } else if (i == 2131296507) {
            kj9.z0(this.Q, getContext(), new m41(x21.a(getContext()), this.c), this.L);
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        wx0 wx0Var = this.U;
        wx0Var.e = b32Var.N0();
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
        if (wx0Var.getOffsetY() != f) {
            this.K = true;
            wx0Var.setOffsetY(f);
            this.K = false;
        }
    }

    @Override
    public final void T(p22 p22Var) {
        CharSequence r = rjc.r(li7.s1(this.Q).X1(Long.valueOf(this.L)));
        int i = 0;
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(am.M(20.0f));
            r = ay3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.U.setSwipeOffsetY(0.0f);
        xx0 xx0Var = this.J;
        if (xx0Var.getWebView() != null) {
            xx0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.k1;
        if (eVar != null) {
            xx0Var.setParentActivity(eVar.getParentActivity());
        }
        if (!xx0Var.S) {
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
        am.f3(new m32(this, (byte) 0));
    }

    @Override
    public final void V() {
        wx0 wx0Var = this.U;
        wx0Var.d(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()));
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void b0(hr hrVar) {
        int captureColor = getCaptureColor();
        hrVar.a(captureColor >>> 16);
        hrVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        String str;
        if (this.f0) {
            TLRPC.User X1 = li7.s1(this.Q).X1(Long.valueOf(this.L));
            if (X1 != null) {
                str = px2.m(0, X1.first_name, X1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = str;
            ceVar.U = jh6.M0(2131752892, null);
            alertDialog$Builder.j(jh6.M0(2131752891, null), new n32(this));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            ceVar.show();
            hxb.X((TextView) ceVar.d(-1), jwb.q7, this.c);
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
                    if ((eVar instanceof hw1) && ((hw1) eVar).m1.J() > am.M(20.0f)) {
                        am.w1(eVar.getFragmentView());
                        am.g3(new m32(this, (byte) 1), 250L);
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
        int i3 = ru7.B1;
        xx0 xx0Var = this.J;
        if (i == i3) {
            if (this.N == ((Long) objArr[0]).longValue()) {
                xx0Var.f();
                this.S = true;
                this.d.dismiss();
            }
        } else if (i == ru7.s4) {
            xx0Var.n.b(jwb.w0(jwb.h5, this.c), 153);
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        wx0 wx0Var = this.U;
        if (wx0Var.getVisibility() == 0 && wx0Var.getAlpha() > 0.0f) {
            int captureColor = getCaptureColor();
            Paint paint = this.k0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (wx0Var.getAlpha() * Color.alpha(captureColor)));
            float x = wx0Var.getX();
            float y = wx0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + wx0Var.getWidth(), y + wx0Var.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        h(canvas2, rectF, this.T, false);
    }

    @Override
    public int getButtonsHideOffset() {
        return am.M(12.0f) + ((int) this.U.getTopActionBarOffsetY());
    }

    @Override
    public int getCurrentItemTop() {
        wx0 wx0Var = this.U;
        return (int) (wx0Var.getOffsetY() + wx0Var.getSwipeOffsetY());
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
        return am.M(56.0f) + getListTopPadding();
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

    public zw0 getWebViewContainer() {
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

    public void setDelegate(cw0 cw0Var) {
        this.J.setDelegate(cw0Var);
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
        ru7.f(this.Q).n(this, ru7.B1);
        ru7.e().n(this, ru7.s4);
        wta D = this.d.h2.D();
        xta xtaVar = this.V;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xtaVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        D.removeView(xtaVar);
        this.J.f();
        this.g0 = true;
        am.r(this.h0);
    }

    @Override
    public final boolean z() {
        c0();
        return false;
    }
}
