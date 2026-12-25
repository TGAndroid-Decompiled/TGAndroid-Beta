package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class yj9 extends FrameLayout implements w6c {
    public static final wi7 L;
    public static final wi7 M;
    public static final wi7 N;
    public static final wi7 O;
    public long H;
    public final xb2 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final xj9 c;
    public final ai0 d;
    public final q4b e;
    public final yg0 f;
    public final yg0 h;
    public int n;
    public final le0 r;
    public final View s;
    public final skb w;
    public final z6c x;
    public final boolean y;

    static {
        int i = d7c.s6;
        L = new wi7(2131232249, i);
        wi7 wi7Var = new wi7(2131232338, i);
        wi7Var.g = 16;
        wi7Var.h = 16;
        wi7Var.i = 5.66f;
        M = wi7Var;
        int i2 = d7c.Qk;
        N = new wi7(2131231985, i2);
        O = new wi7(2131231958, i2);
    }

    public yj9(int i, int i2, z6c z6cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new le0((z6c) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = z6cVar;
        this.I = new xb2(this, z6cVar);
        setLayoutParams(new ho9(-1, cn.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        xj9 xj9Var = new xj9(this, context, i);
        this.c = xj9Var;
        float f5 = i3;
        xj9Var.setRoundRadius(cn.M(f5));
        addView(xj9Var, eff.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        ai0 ai0Var = new ai0(context, (byte) 4);
        this.d = ai0Var;
        v28.i(ai0Var);
        ai0Var.setTextSize(16);
        f8c.W(ai0Var, d7c.y8, z6cVar);
        ai0Var.setEllipsizeByGradient(true);
        ai0Var.setImportantForAccessibility(2);
        ai0Var.setRightPadding(cn.M(30.0f));
        if (uo6.a0) {
            f = cn.M(30.0f);
        } else {
            f = 0.0f;
        }
        ai0Var.setTranslationX(f);
        ai0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(ai0Var, eff.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        skb skbVar = new skb(this);
        this.w = skbVar;
        ai0Var.setDrawablePadding(cn.M(3.0f));
        ai0Var.i(skbVar.a);
        q4b q4bVar = new q4b(context);
        this.e = q4bVar;
        q4bVar.setTextSize(13);
        f8c.W(q4bVar, d7c.s6, z6cVar);
        q4bVar.setEllipsizeByGradient(true);
        q4bVar.setImportantForAccessibility(2);
        q4bVar.setTranslationX(uo6.a0 ? cn.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(q4bVar, eff.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            yg0 yg0Var = new yg0(context);
            this.f = yg0Var;
            addView(yg0Var, eff.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            yg0 yg0Var2 = new yg0(context);
            this.h = yg0Var2;
            addView(yg0Var2, eff.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(d7c.L0(false));
            addView(view, eff.c(-1.0f, -1));
        }
    }

    public final void a(boolean z, float f) {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        if (z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new j69(this, (byte) 9));
            this.K.addListener(new v7(this, f, (byte) 6));
            this.K.setInterpolator(k93.h);
            this.K.setDuration(420L);
            this.K.start();
            return;
        }
        this.J = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj9.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        if (this.J < 1.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.J * 255.0f), 31);
            z = true;
        } else {
            z = false;
        }
        super.dispatchDraw(canvas);
        if (this.a) {
            if (this.y) {
                f = 73.0f;
            } else {
                f = 55.0f;
            }
            float M2 = cn.M(f);
            boolean z2 = uo6.a0;
            z6c z6cVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, d7c.V0(z6cVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d7c.V0(z6cVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public z6c getResourcesProvider() {
        return this.x;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.a.b();
        this.I.g();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (!this.y) {
            i3 = 50;
        } else {
            i3 = 58;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat O0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long F1 = qh7.F1(messagePeerReaction.peer_id);
        int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = cq7.w1(i2).b2(Long.valueOf(F1));
            O0 = null;
        } else {
            O0 = cq7.w1(i2).O0(Long.valueOf(-F1));
            user = null;
        }
        c(user, O0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        skb skbVar = this.w;
        if (skbVar != null) {
            try {
                pn pnVar = skbVar.a;
                if (pnVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && pnVar.J != null) {
                    if (this.y) {
                        i = d7c.A6;
                    } else {
                        i = d7c.t9;
                    }
                    pnVar.k(Integer.valueOf(d7c.u0(i, this.x)));
                    ai0 ai0Var = this.d;
                    if (ai0Var != null) {
                        ai0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
