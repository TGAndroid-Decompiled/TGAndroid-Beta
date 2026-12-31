package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Stack;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class wl1 extends bh0 implements ss7, yn5 {
    public final vl1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public d5f Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final qca c0;
    public final q99 d0;
    public final a61 e;
    public boolean e0;
    public final boolean f;
    public ul1 f0;
    public z77 g0;
    public View h;
    public z77 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public tl1 o0;
    public final wue p0;
    public float q0;
    public boolean r;
    public final Paint r0;
    public boolean s;
    public boolean s0;
    public View.OnClickListener t0;
    public int u0;
    public SpannableStringBuilder v0;
    public final int w;
    public boolean w0;
    public final rca x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public wl1(wue wueVar, Context context, boolean z) {
        super(context);
        this.e = new a61(this);
        this.w = zhf.w0;
        this.x = new rca(this);
        this.P = true;
        qca qcaVar = new qca(null);
        this.c0 = qcaVar;
        this.d0 = new q99(this, qcaVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new vl1(this);
        this.f = z;
        this.p0 = wueVar;
        qcaVar.b = wueVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return K(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static wl1 y(Context context, na2 na2Var, boolean z, wue wueVar) {
        switch (na2Var.ordinal()) {
            case 13:
                return new s82(wueVar, context, z);
            case 14:
                return new s82(wueVar, context, z);
            case 15:
                return new s82(wueVar, context, z);
            case 16:
                return new t82(wueVar, context, z);
            case 17:
                ?? t82Var = new t82(wueVar, context, z);
                t82Var.I0 = -1;
                return t82Var;
            case 18:
                return new t82(wueVar, context, z);
            case 19:
                return new id2(wueVar, context, z);
            case 20:
                return new jd2(wueVar, context, z);
            default:
                return new wl1(wueVar, context, z);
        }
    }

    public StaticLayout A(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void B(Canvas canvas, boolean z) {
        float f;
        Paint N;
        Paint paint;
        RectF L;
        if (this.f) {
            if (!U() || z) {
                if (!U() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        rca rcaVar = this.x;
        if (rcaVar.a(getWidth(), getMeasuredWidth() / 2) && (L = L(pm.M(4.0f))) != null) {
            rcaVar.c(L, pm.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        d0(0.0f, 0.0f);
        boolean z2 = this instanceof pr1;
        wue wueVar = this.p0;
        float f2 = 1.0f;
        if (z2 && !ave.h1(wueVar)) {
            f = 0.75f;
        } else {
            f = 1.0f;
        }
        if (z && (getAlpha() != 1.0f || z2)) {
            f2 = getAlpha() * f;
        } else if (z2) {
            f2 = f;
        }
        int i = this.l0;
        if (i >= 0) {
            int u0 = ave.u0(i, wueVar);
            Paint paint2 = this.m0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.m0 = paint2;
            }
            paint2.setColor(u0);
            this.m0.setAlpha(of4.e(f2, Color.alpha(u0)));
            N = this.m0;
        } else {
            N = N(f2, 1);
        }
        z77 z77Var = this.g0;
        if (z77Var == null || !z77Var.k2) {
            Paint paint3 = this.r0;
            int alpha = paint3.getAlpha();
            if (this.q0 > 0.0f && z) {
                paint3.setAlpha((int) (getAlpha() * alpha));
            }
            if (this.q0 > 0.0f) {
                paint = paint3;
            } else {
                paint = null;
            }
            rcaVar.b(canvas, N, paint);
            paint3.setAlpha(alpha);
        }
        D(canvas, N, z);
    }

    public void F(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        rca rcaVar = this.x;
        rcaVar.getClass();
        canvas.save();
        canvas.translate(rcaVar.g, rcaVar.f);
        pn.drawAnimatedEmojis(canvas, rcaVar.b, rcaVar.k, 0.0f, rcaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
        canvas.restore();
        E(canvas);
        canvas.restore();
        if (this.Q != null) {
            float f = this.S;
            float f2 = this.R;
            this.c0.c(getMeasuredWidth(), this.T, f, f2);
            this.Q.c(canvas, getWidth(), this.M, 0.0f, 1.0f, getAlpha(), this.P);
        }
    }

    public final void H(Canvas canvas, boolean z) {
        if (this.f) {
            if (!U() || z) {
                if (!U() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        J(canvas, z, false, null);
    }

    public final void J(Canvas canvas, boolean z, boolean z2, Integer num) {
        float f;
        Canvas canvas2;
        float f2 = 1.0f;
        if (z) {
            f = getAlpha();
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            d0(0.0f, 0.0f);
            z77 z77Var = this.g0;
            if (z77Var != null && z77Var.e6()) {
                q99 q99Var = this.d0;
                q99Var.getClass();
                q99Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                vl1 vl1Var = this.A0;
                if (vl1Var.b) {
                    f2 = vl1Var.c;
                }
                if (z2) {
                    q99Var.e(canvas2, f2);
                } else {
                    q99Var.d(canvas2, f2, num);
                }
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    public final ColorFilter K(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.z0 && (porterDuffColorFilter = this.y0) != null) {
            return porterDuffColorFilter;
        }
        this.z0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.y0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF L(int i) {
        return null;
    }

    public CharSequence M(z77 z77Var) {
        return null;
    }

    public final Paint N(float f, int i) {
        Paint paint;
        float f2;
        float f3;
        ul1 ul1Var = this.f0;
        if (ul1Var != null) {
            c27 c27Var = (c27) ul1Var;
            if (i == 1) {
                y28 y28Var = ((i77) c27Var.d).h;
                y28Var.A0 = true;
                rn0 rn0Var = (rn0) c27Var.c;
                boolean z = y28Var.G0;
                if (rn0Var.r != z) {
                    rn0Var.r = z;
                    if (rn0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (rn0Var.r) {
                            f2 = 0.97f;
                        } else {
                            f2 = 0.92f;
                        }
                        pm.p2(colorMatrix, f2);
                        if (rn0Var.r) {
                            f3 = 0.12f;
                        } else {
                            f3 = -0.06f;
                        }
                        pm.h(colorMatrix, f3);
                        rn0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        rn0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = rn0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.c0.b(f, i);
    }

    public final Paint P(String str) {
        TextPaint textPaint;
        ul1 ul1Var = this.f0;
        Paint paint = null;
        if (ul1Var != null) {
            c27 c27Var = (c27) ul1Var;
            if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
                textPaint = null;
            } else {
                textPaint = (TextPaint) c27Var.b;
            }
            if (textPaint != null) {
                return textPaint;
            }
        }
        wue wueVar = this.p0;
        if (wueVar != null) {
            paint = wueVar.c(str);
        }
        if (paint != null) {
            return paint;
        }
        return ave.W0(str);
    }

    public boolean R() {
        return false;
    }

    public final boolean U() {
        if (this.l0 < 0) {
            wue wueVar = this.p0;
            if (wueVar != null) {
                if (wueVar.g()) {
                    return true;
                }
                return false;
            } else if (ave.X.e()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void V() {
        View view = this.h;
        if (view != null) {
            view.invalidate();
        }
        if (this.w0 && getParent() != null) {
            View view2 = (View) getParent();
            if (view2.getParent() != null) {
                view2.invalidate();
                ((View) view2.getParent()).invalidate();
            }
        }
    }

    public final void W() {
        tl1 tl1Var = this.o0;
        if (tl1Var != null && tl1Var.i()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int X() {
        return -1;
    }

    public boolean Y(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void Z(CharacterStyle characterStyle) {
        if (this.o0 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.o0.n(this, this.g0.S1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.n;
                if (uRLSpan instanceof eff) {
                    TLObject tLObject = ((eff) uRLSpan).c;
                    if (tLObject instanceof fyb) {
                        xq4.m(this.o0.I(), -this.o0.a(), (fyb) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.n;
                if (uRLSpan2 instanceof eff) {
                    TLObject tLObject2 = ((eff) uRLSpan2).c;
                    if (tLObject2 instanceof kxb) {
                        this.o0.h0((kxb) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.o0.Q(this, this.g0.S1());
            } else if (url.startsWith("http")) {
                j4h.u(getContext(), url);
            } else {
                this.o0.g0(Long.parseLong(url));
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final void b0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.j0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = rf6.M0(2131748098, "MessageScheduledUntilOnline");
                } else {
                    u = rf6.a0("MessageScheduledOn", null, 2131748134, rf6.u(i, false));
                }
            } else {
                u = rf6.u(i, false);
            }
            this.j0 = i;
            CharSequence charSequence = this.k0;
            if (charSequence == null || !TextUtils.equals(u, charSequence)) {
                this.k0 = u;
                this.v0 = null;
                h0(z2);
            }
        }
    }

    public void c0(z77 z77Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        ygc ygcVar;
        wl1 wl1Var;
        StaticLayout staticLayout;
        if (z77Var != null) {
            if (this.g0 == z77Var && (((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), z77Var.v)) && ((this.b0 || z77Var.C == null) && !z && !z77Var.M1))) {
                return;
            }
            boolean z5 = n21.a;
            this.v0 = null;
            z77 z77Var2 = this.g0;
            boolean z6 = true;
            if (z77Var2 != null && z77Var2.m1 == z77Var.m1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                z77Var.o1 = z77Var2.o1;
            }
            this.g0 = z77Var;
            z77Var.M1 = false;
            if (z77Var.C != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.b0 = z3;
            this.y = 0;
            if (z2 || z77Var.H) {
                z77Var.H = false;
                fac facVar = z77Var.k;
                if (facVar != null && (ygcVar = facVar.reactions) != null && ygcVar.reactions_as_tags) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean e6 = z77Var.e6();
                wue wueVar = this.p0;
                q99 q99Var = this.d0;
                if (e6) {
                    q99Var.r(z77Var, z4, wueVar);
                } else {
                    q99Var.r(null, false, wueVar);
                }
            }
            if (z77Var.J0 != -1) {
                u8i.b(this, 0.02f, 1.2f);
                this.u0 = Math.max(pm.M(250.0f), wj5.a(z77Var.v, (TextPaint) P("paintChatActionText")));
                hx8 X0 = vg1.X0(z77Var.v);
                if (X0 != null) {
                    X0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.u0 = 0;
            }
            na2 na2Var = z77Var.U;
            na2 na2Var2 = na2.b;
            if (na2Var == na2Var2) {
                na2Var2 = na2.a(z77Var);
            }
            if (na2Var2 != getItemType()) {
                z6 = false;
            }
            this.i0 = z6;
            if (z6) {
                this.h0 = null;
            } else if (this.h0 != z77Var && this.o0 != null) {
                this.h0 = z77Var;
                post(new xi1(this, z77Var, (byte) 4));
            }
            t(z77Var, this.i0, z2);
            if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                this.O = pm.M(33.0f);
                d5f d5fVar = this.Q;
                if (d5fVar == null) {
                    wl1Var = this;
                    d5f d5fVar2 = new d5f(this.w, wl1Var, this.p0, this.c0, true);
                    wl1Var.Q = d5fVar2;
                    d5fVar2.t = new sl1(wl1Var, (byte) 0);
                    d5fVar = d5fVar2;
                } else {
                    wl1Var = this;
                }
                if (!d5fVar.e(wl1Var.g0)) {
                    wl1Var.Q.b();
                    wl1Var.Q = null;
                    wl1Var.O = 0;
                } else if (wl1Var.s0) {
                    wl1Var.Q.a();
                }
            } else {
                wl1Var = this;
                d5f d5fVar3 = wl1Var.Q;
                if (d5fVar3 != null) {
                    d5fVar3.b();
                    wl1Var.Q = null;
                }
                wl1Var.O = 0;
            }
            int paddingTop = wl1Var.getPaddingTop();
            int i = wl1Var.O;
            if (paddingTop != i) {
                wl1Var.setPadding(0, i, 0, 0);
            }
            xq4.b(z77Var);
            wl1Var.requestLayout();
        }
    }

    public final void d0(float f, float f2) {
        float f3 = this.S;
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + f3 + f, this.R + getPaddingTop() + f2);
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == ws7.r4) {
            invalidate();
        } else if (i == ws7.n1) {
            setSpoilersSuppressed(true);
        }
    }

    @Override
    public final boolean e() {
        return false;
    }

    public final void e0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(en2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
    }

    public final void f0(float f, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = 0.0f;
    }

    public boolean g0() {
        return false;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getBoundsLeft() {
        return (this.M / 2) + this.x.n;
    }

    @Override
    public int getBoundsRight() {
        return (this.M / 2) + this.x.o;
    }

    public int getCardExtraHeight() {
        return 0;
    }

    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public int getCurrentAccount() {
        return this.w;
    }

    public r77 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public tl1 getDelegate() {
        return this.o0;
    }

    @Override
    public float getDeltaBottom() {
        return 0.0f;
    }

    public float getDeltaLeft() {
        return 0.0f;
    }

    public float getDeltaRight() {
        return 0.0f;
    }

    public float getDeltaTop() {
        return 0.0f;
    }

    public na2 getItemType() {
        return na2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override
    public z77 getMessageObject() {
        return this.g0;
    }

    public ImageReceiver getPhotoImage() {
        return null;
    }

    public int getPillLeft() {
        return this.x.n;
    }

    public int getPillRight() {
        return this.x.o;
    }

    public q99 getReactionsLayout() {
        return this.d0;
    }

    public wue getResourcesProvider() {
        return this.p0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        rca rcaVar = this.x;
        return rcaVar.f + rcaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        z77 z77Var = this.g0;
        if (z77Var != null && z77Var.t2) {
            return (TextPaint) P("paintChatActionText2");
        }
        return (TextPaint) P("paintChatActionText");
    }

    public int getTextTopOffset() {
        return 0;
    }

    public int getTextWidth() {
        return this.x.c;
    }

    public int getTextY() {
        return this.x.f;
    }

    public vl1 getTransitionParams() {
        return this.A0;
    }

    public final void h0(boolean z) {
        if (getMeasuredWidth() != 0) {
            z(getMeasuredWidth(), this.k0);
            invalidate();
        }
        if (!this.a0) {
            if (z) {
                pm.h3(new sl1(this, (byte) 1));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        v();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        V();
        Runnable runnable = this.x0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(rqc rqcVar, boolean z, float f, float f2) {
        tl1 tl1Var = this.o0;
        if (tl1Var != null) {
            tl1Var.y(this, rqcVar, z, f, f2);
        }
    }

    @Override
    public final boolean o() {
        tl1 tl1Var = this.o0;
        if (tl1Var == null) {
            return false;
        }
        if (tl1Var.T0(this, this.V, this.W)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        boolean z;
        tl1 tl1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        if (this.f && (tl1Var = this.o0) != null && !tl1Var.i()) {
            z = true;
        } else {
            z = false;
        }
        rca rcaVar = this.x;
        rcaVar.k = pn.update(0, rcaVar.a, z, rcaVar.k, rcaVar.b);
        ws7.e().b(this, ws7.r4);
        q99 q99Var = this.d0;
        ArrayList arrayList = q99Var.s;
        q99Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((n99) arrayList.get(i)).a();
        }
        d5f d5fVar = this.Q;
        if (d5fVar != null) {
            d5fVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        rca rcaVar = this.x;
        pn.release(rcaVar.a, rcaVar.k);
        ws7.e().n(this, ws7.r4);
        this.A0.a = false;
        this.d0.p();
        d5f d5fVar = this.Q;
        if (d5fVar != null) {
            d5fVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        B(canvas, false);
        C(canvas);
        rca rcaVar = this.x;
        StaticLayout staticLayout = rcaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            v();
        }
        tl1 tl1Var = this.o0;
        if (tl1Var != null && !tl1Var.i()) {
            z = false;
        } else {
            z = true;
        }
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = rcaVar.h;
        if (rcaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(rcaVar.g, rcaVar.f);
            canvas.save();
            ssa.d(canvas, arrayList);
            rcaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                pn.drawAnimatedEmojis(canvas2, rcaVar.b, rcaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ssa ssaVar = (ssa) obj;
                ssaVar.h(rcaVar.b.getPaint().getColor());
                ssaVar.draw(canvas2);
            }
            canvas2.restore();
        }
        H(canvas2, false);
        vl1 vl1Var = this.A0;
        vl1Var.a = true;
        vl1Var.d.d0.q();
        canvas2.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        CharacterStyle[] characterStyleArr;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.e0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        z77 z77Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && z77Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.k0)) {
                charSequence = this.k0;
            } else {
                charSequence = z77Var.v;
            }
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
            for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
                int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
                spannableStringBuilder.removeSpan(characterStyle);
                spannableStringBuilder.setSpan(new q1(this, characterStyle, (byte) 3), spanStart, spanEnd, 33);
            }
            this.v0 = spannableStringBuilder;
        }
        if (Build.VERSION.SDK_INT < 24) {
            accessibilityNodeInfo.setContentDescription(spannableStringBuilder.toString());
        } else {
            accessibilityNodeInfo.setText(spannableStringBuilder);
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3;
        z77 z77Var = this.g0;
        rca rcaVar = this.x;
        if (z77Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(14.0f) + this.O + rcaVar.d);
            return;
        }
        a0();
        int max = Math.max(pm.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            v();
        }
        if (z77Var != null) {
            i3 = getCardExtraHeight();
        } else {
            i3 = 0;
        }
        int X = X();
        q99 q99Var = this.d0;
        if (X >= 0 && !q99Var.p) {
            int M = pm.M(8.0f) + q99Var.m;
            q99Var.n = M;
            X += M;
        }
        if (this.g0 != null && !q99Var.p) {
            int M2 = pm.M(8.0f) + q99Var.m;
            q99Var.n = M2;
            i3 += M2;
        }
        int i4 = this.O;
        if (X >= 0) {
            setMeasuredDimension(max, i4 + X);
        } else {
            setMeasuredDimension(max, pm.M(14.0f) + i4 + rcaVar.d + i3);
        }
        q99Var.c = (getMeasuredHeight() - getPaddingTop()) - q99Var.n;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        fac facVar;
        boolean z;
        int i;
        int i2;
        fac facVar2;
        z77 z77Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        rca rcaVar = this.x;
        boolean z2 = true;
        if (z77Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= rcaVar.n && f <= rcaVar.o) {
                        this.s = true;
                        return true;
                    }
                } else if (this.s) {
                    if (motionEvent.getAction() == 1) {
                        this.t0.onClick(this);
                        this.s = false;
                    } else if (motionEvent.getAction() == 3) {
                        this.s = false;
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        d5f d5fVar = this.Q;
        if ((d5fVar != null && d5fVar.d(motionEvent, false)) || Y(motionEvent, false) || this.d0.c(motionEvent) || Y(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (facVar2 = z77Var.k) != null && d0f.g(facVar2.action, udc.class, vdc.class, wdc.class)) {
                this.r = true;
                s();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                n();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < rcaVar.n || f > rcaVar.o) {
                        this.s = false;
                    }
                } else if (motionEvent.getAction() == 1) {
                    View.OnClickListener onClickListener = this.t0;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.s = false;
                } else if (motionEvent.getAction() == 3) {
                    this.s = false;
                }
            } else if (this.r) {
                int action = motionEvent.getAction();
                a61 a61Var = this.e;
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.r = false;
                            a61Var.c(false);
                        }
                    } else {
                        this.r = false;
                        z = true;
                    }
                } else {
                    this.r = false;
                    a61Var.c(false);
                    if (this.o0 != null && z77Var.C != null && (facVar = z77Var.k) != null && d0f.g(facVar.action, xdc.class, ydc.class, udc.class, vdc.class, wdc.class)) {
                        this.o0.Q(this, this.g0.S1());
                    }
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = rcaVar.b;
            int i3 = -1;
            if (staticLayout != null) {
                if (f >= rcaVar.e) {
                    float f2 = rcaVar.f;
                    if (y >= f2 && f <= i + rcaVar.c && y <= i2 + rcaVar.d) {
                        float f3 = f - rcaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = rcaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= rcaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i3 = rcaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i3 >= 0) {
                CharSequence charSequence = z77Var.v;
                if (charSequence instanceof Spannable) {
                    URLSpan[] uRLSpanArr = (URLSpan[]) ((Spannable) charSequence).getSpans(i3, i3, URLSpan.class);
                    if (uRLSpanArr.length == 0) {
                        this.n = null;
                    } else {
                        if (motionEvent.getAction() == 0) {
                            this.n = uRLSpanArr[0];
                        } else {
                            URLSpan uRLSpan = uRLSpanArr[0];
                            URLSpan uRLSpan2 = this.n;
                            if (uRLSpan == uRLSpan2) {
                                Z(uRLSpan2);
                            }
                        }
                        z = z2;
                    }
                    z2 = z;
                    z = z2;
                }
            }
            this.n = null;
        }
        if (!z) {
            return super.onTouchEvent(motionEvent);
        }
        return z;
    }

    public void setAlwaysVisibleToUser(boolean z) {
        this.e0 = z;
    }

    public void setCustomText(CharSequence charSequence) {
        this.k0 = charSequence;
        if (charSequence != null) {
            h0(false);
        }
    }

    public void setDelegate(tl1 tl1Var) {
        this.o0 = tl1Var;
    }

    public void setInvalidateColors(boolean z) {
        if (this.n0 == z) {
            return;
        }
        this.n0 = z;
        invalidate();
    }

    public void setInvalidateListener(Runnable runnable) {
        this.x0 = runnable;
    }

    public void setInvalidateWithParent(View view) {
        this.h = view;
    }

    public void setInvalidatesParent(boolean z) {
        this.w0 = z;
    }

    public void setMessageObject(z77 z77Var) {
        c0(z77Var, false);
    }

    public void setOnActionClickListener(View.OnClickListener onClickListener) {
        this.t0 = onClickListener;
    }

    public void setOverrideBackgroundColor(int i) {
        this.l0 = i;
    }

    public void setOverrideTextMaxWidth(int i) {
        this.u0 = i;
    }

    public void setPaintsOverride(ul1 ul1Var) {
        this.f0 = ul1Var;
    }

    public void setScrimReaction(Integer num) {
        this.d0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.P != z) {
            this.P = z;
            W();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        rca rcaVar = this.x;
        rcaVar.j = z;
        ArrayList arrayList = rcaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ssa) obj).invalidateSelf();
        }
    }

    public final void v() {
        CharSequence charSequence;
        fac facVar;
        gac gacVar;
        int i;
        mfc mfcVar;
        iqb O0;
        s8d s8dVar;
        String str;
        int i2;
        int i3;
        z77 z77Var = this.g0;
        SpannableStringBuilder spannableStringBuilder = "";
        if (z77Var != null) {
            charSequence = M(z77Var);
            if (charSequence == null) {
                boolean u3 = z77Var.u3();
                int i4 = this.w;
                if (u3) {
                    charSequence = z77Var.k.media.user_id != zhf.h(i4).e() ? h9b.e(new Object[0], 2131750796, true) : h9b.e(new Object[]{gg7.w1(i4).b2(Long.valueOf(z77.E0(z77Var.k))).first_name}, 2131750795, true);
                } else {
                    tl1 tl1Var = this.o0;
                    if (tl1Var != null && tl1Var.b() == 0 && z77.R4(z77Var)) {
                        fyb g = gg7.w1(i4).m4.g(-z77.E0(z77Var.k), z77.j2(i4, z77Var.k, true, false));
                        int i5 = xq4.a;
                        if (g != null) {
                            gac gacVar2 = z77Var.k.action;
                            if (gacVar2 instanceof zdc) {
                                charSequence = pm.L2(rf6.M0(2131743414, null), xq4.j(g, null, null), "%s");
                            } else if (gacVar2 instanceof aec) {
                                aec aecVar = (aec) gacVar2;
                                long d1 = z77Var.d1();
                                boolean D = nth.D(d1);
                                int i6 = z77Var.K1;
                                if (D) {
                                    s8dVar = gg7.w1(i6).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = gg7.w1(i6).O0(Long.valueOf(-d1));
                                    s8dVar = null;
                                }
                                if (s8dVar != null) {
                                    str = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                                } else if (O0 != null) {
                                    str = O0.title;
                                } else {
                                    str = null;
                                }
                                int i7 = aecVar.flags;
                                if ((i7 & 8) != 0) {
                                    if (aecVar.hidden) {
                                        i3 = 2131743432;
                                    } else {
                                        i3 = 2131743418;
                                    }
                                    charSequence = pm.L2(rf6.M0(i3, null), str, "%s");
                                } else if ((i7 & 4) != 0) {
                                    if (aecVar.closed) {
                                        i2 = 2131743415;
                                    } else {
                                        i2 = 2131743410;
                                    }
                                    charSequence = pm.L2(pm.L2(rf6.M0(i2, null), xq4.j(g, null, null), "%2$s"), str, "%1$s");
                                } else {
                                    int i8 = i7 & 1;
                                    int i9 = i7 & 2;
                                    if (i8 != 0) {
                                        if (i9 != 0) {
                                            ?? tLObject = new TLObject();
                                            tLObject.icon_emoji_id = aecVar.icon_emoji_id;
                                            tLObject.title = aecVar.title;
                                            charSequence = pm.L2(pm.L2(rf6.M0(2131743411, null), xq4.j(tLObject, null, null), "%2$s"), str, "%1$s");
                                        } else {
                                            charSequence = pm.L2(pm.L2(rf6.M0(2131743412, null), aecVar.title, "%2$s"), str, "%1$s");
                                        }
                                    } else if (i9 != 0) {
                                        ?? tLObject2 = new TLObject();
                                        tLObject2.icon_emoji_id = aecVar.icon_emoji_id;
                                        tLObject2.title = "";
                                        charSequence = pm.L2(pm.L2(rf6.M0(2131743413, null), xq4.j(tLObject2, null, null), "%2$s"), str, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                fac facVar2 = z77Var.k;
                if (facVar2 != null && (mfcVar = facVar2.media) != null && mfcVar.ttl_seconds != 0) {
                    if (mfcVar.photo != null) {
                        charSequence = rf6.M0(2131753900, null);
                    } else {
                        TLRPC.Document document = mfcVar.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty) && (!(mfcVar instanceof rfc) || document != null)) {
                            charSequence = pn.cloneSpans(z77Var.v);
                        } else if (mfcVar.voice) {
                            charSequence = rf6.M0(2131753882, null);
                        } else if (mfcVar.round) {
                            charSequence = rf6.M0(2131753893, null);
                        } else {
                            charSequence = rf6.M0(2131753885, null);
                        }
                    }
                } else {
                    charSequence = pn.cloneSpans(z77Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        z77 z77Var2 = this.g0;
        if (z77Var2 == null || !z77Var2.k2) {
            spannableStringBuilder = charSequence;
        }
        if (z77Var2 != null && (facVar = z77Var2.k) != null && (gacVar = facVar.action) != null) {
            if (gacVar instanceof xdc) {
                i = 2131231950;
            } else if (gacVar instanceof ydc) {
                ydc ydcVar = (ydc) gacVar;
                if (ydcVar.incompleted.size() > ydcVar.completed.size()) {
                    i = 2131231953;
                } else {
                    i = 2131231951;
                }
            } else {
                i = 0;
            }
            if (i != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.insert(0, (CharSequence) "i ");
                spannableStringBuilder2.setSpan(new fn2(i, 0), 0, 1, 33);
                spannableStringBuilder = spannableStringBuilder2;
            }
        }
        z(this.y, spannableStringBuilder);
        if (w()) {
            rca rcaVar = this.x;
            rcaVar.b = null;
            rcaVar.c = 0;
            rcaVar.d = 0;
            rcaVar.f = 0;
            rcaVar.m = true;
            Stack stack = rcaVar.i;
            ArrayList arrayList = rcaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            pn.release(rcaVar.a, rcaVar.k);
            rcaVar.k = null;
        }
        if (z77Var != null) {
            u(spannableStringBuilder);
        }
        int M = pm.M(12.0f);
        q99 q99Var = this.d0;
        q99Var.b = M;
        q99Var.o(this.y - pm.M(24.0f), 1);
    }

    public boolean w() {
        return false;
    }

    public final boolean x(float f, int i) {
        q99 q99Var = this.d0;
        if (!q99Var.H) {
            return false;
        }
        float y = getY() + q99Var.c;
        if (y <= f || (y + q99Var.m) - pm.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void z(int r18, java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl1.z(int, java.lang.CharSequence):void");
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        V();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        V();
    }

    public void a0() {
    }

    public void C(Canvas canvas) {
    }

    public void E(Canvas canvas) {
    }

    public int O(int i) {
        return i;
    }

    public void u(CharSequence charSequence) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public wl1(Context context) {
        this(null, context, false);
    }

    public void D(Canvas canvas, Paint paint, boolean z) {
    }

    public void t(z77 z77Var, boolean z, boolean z2) {
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
