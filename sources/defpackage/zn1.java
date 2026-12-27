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
public class zn1 extends ai0 implements a38, rw5 {
    public final yn1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public f2e Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final gra c0;
    public final km9 d0;
    public final p71 e;
    public boolean e0;
    public final boolean f;
    public xn1 f0;
    public vh7 g0;
    public View h;
    public vh7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public wn1 o0;
    public final krd p0;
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
    public final hra x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public zn1(krd krdVar, Context context, boolean z) {
        super(context);
        this.e = new p71(this);
        this.w = mfe.w0;
        this.x = new hra(this);
        this.P = true;
        gra graVar = new gra(null);
        this.c0 = graVar;
        this.d0 = new km9(this, graVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new yn1(this);
        this.f = z;
        this.p0 = krdVar;
        graVar.b = krdVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return J(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static zn1 x(Context context, xd2 xd2Var, boolean z, krd krdVar) {
        switch (xd2Var.ordinal()) {
            case 13:
                return new ac2(krdVar, context, z);
            case 14:
                return new ac2(krdVar, context, z);
            case 15:
                return new ac2(krdVar, context, z);
            case 16:
                return new bc2(krdVar, context, z);
            case 17:
                ?? bc2Var = new bc2(krdVar, context, z);
                bc2Var.I0 = -1;
                return bc2Var;
            case 18:
                return new bc2(krdVar, context, z);
            case 19:
                return new ah2(krdVar, context, z);
            case 20:
                return new bh2(krdVar, context, z);
            default:
                return new zn1(krdVar, context, z);
        }
    }

    public StaticLayout A(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void B(Canvas canvas, boolean z) {
        float f;
        Paint M;
        Paint paint;
        RectF K;
        if (this.f) {
            if (!T() || z) {
                if (!T() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        hra hraVar = this.x;
        if (hraVar.a(getWidth(), getMeasuredWidth() / 2) && (K = K(an.M(4.0f))) != null) {
            hraVar.c(K, an.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        d0(0.0f, 0.0f);
        boolean z2 = this instanceof vt1;
        krd krdVar = this.p0;
        float f2 = 1.0f;
        if (z2 && !ord.h1(krdVar)) {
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
            int u0 = ord.u0(i, krdVar);
            Paint paint2 = this.m0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.m0 = paint2;
            }
            paint2.setColor(u0);
            this.m0.setAlpha(kl4.f(f2, Color.alpha(u0)));
            M = this.m0;
        } else {
            M = M(f2, 1);
        }
        vh7 vh7Var = this.g0;
        if (vh7Var == null || !vh7Var.k2) {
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
            hraVar.b(canvas, M, paint);
            paint3.setAlpha(alpha);
        }
        D(canvas, M, z);
    }

    public void G(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        hra hraVar = this.x;
        hraVar.getClass();
        canvas.save();
        canvas.translate(hraVar.g, hraVar.f);
        ao.drawAnimatedEmojis(canvas, hraVar.b, hraVar.k, 0.0f, hraVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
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
            if (!T() || z) {
                if (!T() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        I(canvas, z, false, null);
    }

    public final void I(Canvas canvas, boolean z, boolean z2, Integer num) {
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
            vh7 vh7Var = this.g0;
            if (vh7Var != null && vh7Var.c6()) {
                km9 km9Var = this.d0;
                km9Var.getClass();
                km9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                yn1 yn1Var = this.A0;
                if (yn1Var.b) {
                    f2 = yn1Var.c;
                }
                if (z2) {
                    km9Var.e(canvas2, f2);
                } else {
                    km9Var.d(canvas2, f2, num);
                }
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    public final ColorFilter J(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.z0 && (porterDuffColorFilter = this.y0) != null) {
            return porterDuffColorFilter;
        }
        this.z0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.y0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF K(int i) {
        return null;
    }

    public CharSequence L(vh7 vh7Var) {
        return null;
    }

    public final Paint M(float f, int i) {
        Paint paint;
        float f2;
        float f3;
        xn1 xn1Var = this.f0;
        if (xn1Var != null) {
            t63 t63Var = (t63) xn1Var;
            if (i == 1) {
                kd8 kd8Var = ((bh7) t63Var.d).h;
                kd8Var.A0 = true;
                to0 to0Var = (to0) t63Var.c;
                boolean z = kd8Var.G0;
                if (to0Var.r != z) {
                    to0Var.r = z;
                    if (to0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (to0Var.r) {
                            f2 = 0.97f;
                        } else {
                            f2 = 0.92f;
                        }
                        an.p2(colorMatrix, f2);
                        if (to0Var.r) {
                            f3 = 0.12f;
                        } else {
                            f3 = -0.06f;
                        }
                        an.h(colorMatrix, f3);
                        to0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        to0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = to0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.c0.b(f, i);
    }

    public final Paint Q(String str) {
        TextPaint textPaint;
        xn1 xn1Var = this.f0;
        Paint paint = null;
        if (xn1Var != null) {
            t63 t63Var = (t63) xn1Var;
            if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
                textPaint = null;
            } else {
                textPaint = (TextPaint) t63Var.b;
            }
            if (textPaint != null) {
                return textPaint;
            }
        }
        krd krdVar = this.p0;
        if (krdVar != null) {
            paint = krdVar.c(str);
        }
        if (paint != null) {
            return paint;
        }
        return ord.W0(str);
    }

    public boolean R() {
        return false;
    }

    public final boolean T() {
        if (this.l0 < 0) {
            krd krdVar = this.p0;
            if (krdVar != null) {
                if (krdVar.g()) {
                    return true;
                }
                return false;
            } else if (ord.X.e()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void U() {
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

    public final void V() {
        wn1 wn1Var = this.o0;
        if (wn1Var != null && wn1Var.i()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int W() {
        return -1;
    }

    public boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void Z(CharacterStyle characterStyle) {
        if (this.o0 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.o0.o(this, this.g0.R1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.n;
                if (uRLSpan instanceof pce) {
                    TLObject tLObject = ((pce) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        jx4.m(this.o0.y(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.n;
                if (uRLSpan2 instanceof pce) {
                    TLObject tLObject2 = ((pce) uRLSpan2).c;
                    if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                        this.o0.z((TLRPC.TL_chatInviteExported) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.o0.G(this, this.g0.R1());
            } else if (url.startsWith("http")) {
                g31.u(getContext(), url);
            } else {
                this.o0.c0(Long.parseLong(url));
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
                    u = qo6.M0(2131748131, "MessageScheduledUntilOnline");
                } else {
                    u = qo6.a0("MessageScheduledOn", null, 2131748167, qo6.u(i, false));
                }
            } else {
                u = qo6.u(i, false);
            }
            this.j0 = i;
            CharSequence charSequence = this.k0;
            if (charSequence == null || !TextUtils.equals(u, charSequence)) {
                this.k0 = u;
                this.v0 = null;
                i0(z2);
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        wn1 wn1Var = this.o0;
        if (wn1Var != null) {
            wn1Var.D(this, reactionCount, z, f, f2);
        }
    }

    public void c0(vh7 vh7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        zn1 zn1Var;
        StaticLayout staticLayout;
        if (vh7Var != null) {
            if (this.g0 == vh7Var && (((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), vh7Var.v)) && ((this.b0 || vh7Var.C == null) && !z && !vh7Var.M1))) {
                return;
            }
            boolean z5 = a41.a;
            this.v0 = null;
            vh7 vh7Var2 = this.g0;
            boolean z6 = true;
            if (vh7Var2 != null && vh7Var2.m1 == vh7Var.m1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                vh7Var.o1 = vh7Var2.o1;
            }
            this.g0 = vh7Var;
            vh7Var.M1 = false;
            if (vh7Var.C != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.b0 = z3;
            this.y = 0;
            if (z2 || vh7Var.H) {
                vh7Var.H = false;
                TLRPC.Message message = vh7Var.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean c6 = vh7Var.c6();
                krd krdVar = this.p0;
                km9 km9Var = this.d0;
                if (c6) {
                    km9Var.r(vh7Var, z4, krdVar);
                } else {
                    km9Var.r(null, false, krdVar);
                }
            }
            if (vh7Var.J0 != -1) {
                m6h.b(this, 0.02f, 1.2f);
                this.u0 = Math.max(an.M(250.0f), ns5.a(vh7Var.v, (TextPaint) Q("paintChatActionText")));
                n99 X0 = ui1.X0(vh7Var.v);
                if (X0 != null) {
                    X0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.u0 = 0;
            }
            xd2 xd2Var = vh7Var.U;
            xd2 xd2Var2 = xd2.b;
            if (xd2Var == xd2Var2) {
                xd2Var2 = xd2.a(vh7Var);
            }
            if (xd2Var2 != getItemType()) {
                z6 = false;
            }
            this.i0 = z6;
            if (z6) {
                this.h0 = null;
            } else if (this.h0 != vh7Var && this.o0 != null) {
                this.h0 = vh7Var;
                post(new xk1(this, vh7Var, (byte) 4));
            }
            r(vh7Var, this.i0, z2);
            if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                this.O = an.M(33.0f);
                f2e f2eVar = this.Q;
                if (f2eVar == null) {
                    zn1Var = this;
                    f2e f2eVar2 = new f2e(this.w, zn1Var, this.p0, this.c0, true);
                    zn1Var.Q = f2eVar2;
                    f2eVar2.t = new vn1(zn1Var, (byte) 0);
                    f2eVar = f2eVar2;
                } else {
                    zn1Var = this;
                }
                if (!f2eVar.e(zn1Var.g0)) {
                    zn1Var.Q.b();
                    zn1Var.Q = null;
                    zn1Var.O = 0;
                } else if (zn1Var.s0) {
                    zn1Var.Q.a();
                }
            } else {
                zn1Var = this;
                f2e f2eVar3 = zn1Var.Q;
                if (f2eVar3 != null) {
                    f2eVar3.b();
                    zn1Var.Q = null;
                }
                zn1Var.O = 0;
            }
            int paddingTop = zn1Var.getPaddingTop();
            int i = zn1Var.O;
            if (paddingTop != i) {
                zn1Var.setPadding(0, i, 0, 0);
            }
            jx4.b(vh7Var);
            zn1Var.requestLayout();
        }
    }

    public final void d0(float f, float f2) {
        float f3 = this.S;
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + f3 + f, this.R + getPaddingTop() + f2);
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.o1) {
            setSpoilersSuppressed(false);
        } else if (i == e38.r4) {
            invalidate();
        } else if (i == e38.n1) {
            setSpoilersSuppressed(true);
        }
    }

    @Override
    public final boolean f() {
        return false;
    }

    public final void f0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(gr2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
    }

    public final void g0(float f, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = 0.0f;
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

    public nh7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public wn1 getDelegate() {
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

    public xd2 getItemType() {
        return xd2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override
    public vh7 getMessageObject() {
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

    public km9 getReactionsLayout() {
        return this.d0;
    }

    public krd getResourcesProvider() {
        return this.p0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        hra hraVar = this.x;
        return hraVar.f + hraVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        vh7 vh7Var = this.g0;
        if (vh7Var != null && vh7Var.t2) {
            return (TextPaint) Q("paintChatActionText2");
        }
        return (TextPaint) Q("paintChatActionText");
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

    public yn1 getTransitionParams() {
        return this.A0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    public boolean h0() {
        return false;
    }

    public final void i0(boolean z) {
        if (getMeasuredWidth() != 0) {
            z(getMeasuredWidth(), this.k0);
            invalidate();
        }
        if (!this.a0) {
            if (z) {
                an.h3(new vn1(this, (byte) 1));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        t();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        U();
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
    public final boolean l() {
        wn1 wn1Var = this.o0;
        if (wn1Var == null) {
            return false;
        }
        if (wn1Var.Y0(this, this.V, this.W)) {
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
        wn1 wn1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        if (this.f && (wn1Var = this.o0) != null && !wn1Var.i()) {
            z = true;
        } else {
            z = false;
        }
        hra hraVar = this.x;
        hraVar.k = ao.update(0, hraVar.a, z, hraVar.k, hraVar.b);
        e38.e().b(this, e38.r4);
        km9 km9Var = this.d0;
        ArrayList arrayList = km9Var.s;
        km9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((hm9) arrayList.get(i)).a();
        }
        f2e f2eVar = this.Q;
        if (f2eVar != null) {
            f2eVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        hra hraVar = this.x;
        ao.release(hraVar.a, hraVar.k);
        e38.e().n(this, e38.r4);
        this.A0.a = false;
        this.d0.p();
        f2e f2eVar = this.Q;
        if (f2eVar != null) {
            f2eVar.b();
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
        hra hraVar = this.x;
        StaticLayout staticLayout = hraVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            t();
        }
        wn1 wn1Var = this.o0;
        if (wn1Var != null && !wn1Var.i()) {
            z = false;
        } else {
            z = true;
        }
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = hraVar.h;
        if (hraVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(hraVar.g, hraVar.f);
            canvas.save();
            r8b.d(canvas, arrayList);
            hraVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                ao.drawAnimatedEmojis(canvas2, hraVar.b, hraVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r8b r8bVar = (r8b) obj;
                r8bVar.h(hraVar.b.getPaint().getColor());
                r8bVar.draw(canvas2);
            }
            canvas2.restore();
        }
        H(canvas2, false);
        yn1 yn1Var = this.A0;
        yn1Var.a = true;
        yn1Var.d.d0.q();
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
        vh7 vh7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && vh7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.k0)) {
                charSequence = this.k0;
            } else {
                charSequence = vh7Var.v;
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
        vh7 vh7Var = this.g0;
        hra hraVar = this.x;
        if (vh7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(14.0f) + this.O + hraVar.d);
            return;
        }
        a0();
        int max = Math.max(an.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            t();
        }
        if (vh7Var != null) {
            i3 = getCardExtraHeight();
        } else {
            i3 = 0;
        }
        int W = W();
        km9 km9Var = this.d0;
        if (W >= 0 && !km9Var.p) {
            int M = an.M(8.0f) + km9Var.m;
            km9Var.n = M;
            W += M;
        }
        if (this.g0 != null && !km9Var.p) {
            int M2 = an.M(8.0f) + km9Var.m;
            km9Var.n = M2;
            i3 += M2;
        }
        int i4 = this.O;
        if (W >= 0) {
            setMeasuredDimension(max, i4 + W);
        } else {
            setMeasuredDimension(max, an.M(14.0f) + i4 + hraVar.d + i3);
        }
        km9Var.c = (getMeasuredHeight() - getPaddingTop()) - km9Var.n;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        int i;
        int i2;
        TLRPC.Message message2;
        vh7 vh7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        hra hraVar = this.x;
        boolean z2 = true;
        if (vh7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= hraVar.n && f <= hraVar.o) {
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
        f2e f2eVar = this.Q;
        if ((f2eVar != null && f2eVar.d(motionEvent, false)) || X(motionEvent, false) || this.d0.c(motionEvent) || X(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = vh7Var.k) != null && fxd.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                this.r = true;
                q();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                k();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < hraVar.n || f > hraVar.o) {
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
                p71 p71Var = this.e;
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.r = false;
                            p71Var.c(false);
                        }
                    } else {
                        this.r = false;
                        z = true;
                    }
                } else {
                    this.r = false;
                    p71Var.c(false);
                    if (this.o0 != null && vh7Var.C != null && (message = vh7Var.k) != null && fxd.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.o0.G(this, this.g0.R1());
                    }
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = hraVar.b;
            int i3 = -1;
            if (staticLayout != null) {
                if (f >= hraVar.e) {
                    float f2 = hraVar.f;
                    if (y >= f2 && f <= i + hraVar.c && y <= i2 + hraVar.d) {
                        float f3 = f - hraVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = hraVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= hraVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i3 = hraVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i3 >= 0) {
                CharSequence charSequence = vh7Var.v;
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
            i0(false);
        }
    }

    public void setDelegate(wn1 wn1Var) {
        this.o0 = wn1Var;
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

    public void setMessageObject(vh7 vh7Var) {
        c0(vh7Var, false);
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

    public void setPaintsOverride(xn1 xn1Var) {
        this.f0 = xn1Var;
    }

    public void setScrimReaction(Integer num) {
        this.d0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.P != z) {
            this.P = z;
            V();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        hra hraVar = this.x;
        hraVar.j = z;
        ArrayList arrayList = hraVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((r8b) obj).invalidateSelf();
        }
    }

    public final void t() {
        CharSequence charSequence;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Chat O0;
        TLRPC.User user;
        String str;
        int i2;
        int i3;
        vh7 vh7Var = this.g0;
        SpannableStringBuilder spannableStringBuilder = "";
        if (vh7Var != null) {
            charSequence = L(vh7Var);
            if (charSequence == null) {
                boolean s3 = vh7Var.s3();
                int i4 = this.w;
                if (s3) {
                    charSequence = vh7Var.k.media.user_id != mfe.h(i4).e() ? dqb.e(new Object[0], 2131750796, true) : dqb.e(new Object[]{kq7.w1(i4).b2(Long.valueOf(vh7.E0(vh7Var.k))).first_name}, 2131750795, true);
                } else {
                    wn1 wn1Var = this.o0;
                    if (wn1Var != null && wn1Var.c() == 0 && vh7.P4(vh7Var)) {
                        TLRPC.TL_forumTopic g = kq7.w1(i4).m4.g(-vh7.E0(vh7Var.k), vh7.i2(i4, vh7Var.k, true, false));
                        int i5 = jx4.a;
                        if (g != null) {
                            TLRPC.MessageAction messageAction2 = vh7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = an.L2(qo6.M0(2131743450, null), jx4.j(g, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long d1 = vh7Var.d1();
                                boolean D = dm3.D(d1);
                                int i6 = vh7Var.K1;
                                if (D) {
                                    user = kq7.w1(i6).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = kq7.w1(i6).O0(Long.valueOf(-d1));
                                    user = null;
                                }
                                if (user != null) {
                                    str = b03.m(0, user.first_name, user.last_name);
                                } else if (O0 != null) {
                                    str = O0.title;
                                } else {
                                    str = null;
                                }
                                int i7 = tL_messageActionTopicEdit.flags;
                                if ((i7 & 8) != 0) {
                                    if (tL_messageActionTopicEdit.hidden) {
                                        i3 = 2131743468;
                                    } else {
                                        i3 = 2131743454;
                                    }
                                    charSequence = an.L2(qo6.M0(i3, null), str, "%s");
                                } else if ((i7 & 4) != 0) {
                                    if (tL_messageActionTopicEdit.closed) {
                                        i2 = 2131743451;
                                    } else {
                                        i2 = 2131743446;
                                    }
                                    charSequence = an.L2(an.L2(qo6.M0(i2, null), jx4.j(g, null, null), "%2$s"), str, "%1$s");
                                } else {
                                    int i8 = i7 & 1;
                                    int i9 = i7 & 2;
                                    if (i8 != 0) {
                                        if (i9 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = an.L2(an.L2(qo6.M0(2131743447, null), jx4.j(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                                        } else {
                                            charSequence = an.L2(an.L2(qo6.M0(2131743448, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                                        }
                                    } else if (i9 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = an.L2(an.L2(qo6.M0(2131743449, null), jx4.j(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = vh7Var.k;
                if (message2 != null && (messageMedia = message2.media) != null && messageMedia.ttl_seconds != 0) {
                    if (messageMedia.photo != null) {
                        charSequence = qo6.M0(2131753900, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty) && (!(messageMedia instanceof TLRPC.TL_messageMediaDocument) || document != null)) {
                            charSequence = ao.cloneSpans(vh7Var.v);
                        } else if (messageMedia.voice) {
                            charSequence = qo6.M0(2131753882, null);
                        } else if (messageMedia.round) {
                            charSequence = qo6.M0(2131753893, null);
                        } else {
                            charSequence = qo6.M0(2131753885, null);
                        }
                    }
                } else {
                    charSequence = ao.cloneSpans(vh7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        vh7 vh7Var2 = this.g0;
        if (vh7Var2 == null || !vh7Var2.k2) {
            spannableStringBuilder = charSequence;
        }
        if (vh7Var2 != null && (message = vh7Var2.k) != null && (messageAction = message.action) != null) {
            if (messageAction instanceof TLRPC.TL_messageActionTodoAppendTasks) {
                i = 2131231950;
            } else if (messageAction instanceof TLRPC.TL_messageActionTodoCompletions) {
                TLRPC.TL_messageActionTodoCompletions tL_messageActionTodoCompletions = (TLRPC.TL_messageActionTodoCompletions) messageAction;
                if (tL_messageActionTodoCompletions.incompleted.size() > tL_messageActionTodoCompletions.completed.size()) {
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
                spannableStringBuilder2.setSpan(new hr2(i, 0), 0, 1, 33);
                spannableStringBuilder = spannableStringBuilder2;
            }
        }
        z(this.y, spannableStringBuilder);
        if (u()) {
            hra hraVar = this.x;
            hraVar.b = null;
            hraVar.c = 0;
            hraVar.d = 0;
            hraVar.f = 0;
            hraVar.m = true;
            Stack stack = hraVar.i;
            ArrayList arrayList = hraVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            ao.release(hraVar.a, hraVar.k);
            hraVar.k = null;
        }
        if (vh7Var != null) {
            s(spannableStringBuilder);
        }
        int M = an.M(12.0f);
        km9 km9Var = this.d0;
        km9Var.b = M;
        km9Var.o(this.y - an.M(24.0f), 1);
    }

    public boolean u() {
        return false;
    }

    public final boolean w(float f, int i) {
        km9 km9Var = this.d0;
        if (!km9Var.H) {
            return false;
        }
        float y = getY() + km9Var.c;
        if (y <= f || (y + km9Var.m) - an.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void z(int r18, java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn1.z(int, java.lang.CharSequence):void");
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        U();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        U();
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

    public void s(CharSequence charSequence) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public zn1(Context context) {
        this(null, context, false);
    }

    public void D(Canvas canvas, Paint paint, boolean z) {
    }

    public void r(vh7 vh7Var, boolean z, boolean z2) {
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
