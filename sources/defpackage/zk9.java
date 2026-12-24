package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class zk9 extends FrameLayout implements e8c {
    public static final kj7 L;
    public static final kj7 M;
    public static final kj7 N;
    public static final kj7 O;
    public long H;
    public final zb2 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final yk9 c;
    public final ai0 d;
    public final p5b e;
    public final yg0 f;
    public final yg0 h;
    public int n;
    public final le0 r;
    public final View s;
    public final rlb w;
    public final h8c x;
    public final boolean y;

    static {
        int i = l8c.s6;
        L = new kj7(2131232249, i);
        kj7 kj7Var = new kj7(2131232338, i);
        kj7Var.g = 16;
        kj7Var.h = 16;
        kj7Var.i = 5.66f;
        M = kj7Var;
        int i2 = l8c.Qk;
        N = new kj7(2131231985, i2);
        O = new kj7(2131231958, i2);
    }

    public zk9(int i, int i2, h8c h8cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new le0((h8c) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = h8cVar;
        this.I = new zb2(this, h8cVar);
        setLayoutParams(new hp9(-1, cn.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        yk9 yk9Var = new yk9(this, context, i);
        this.c = yk9Var;
        float f5 = i3;
        yk9Var.setRoundRadius(cn.M(f5));
        addView(yk9Var, mgf.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        ai0 ai0Var = new ai0(context, (byte) 4);
        this.d = ai0Var;
        j38.i(ai0Var);
        ai0Var.setTextSize(16);
        n9c.W(ai0Var, l8c.y8, h8cVar);
        ai0Var.setEllipsizeByGradient(true);
        ai0Var.setImportantForAccessibility(2);
        ai0Var.setRightPadding(cn.M(30.0f));
        if (xo6.a0) {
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
        addView(ai0Var, mgf.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        rlb rlbVar = new rlb(this);
        this.w = rlbVar;
        ai0Var.setDrawablePadding(cn.M(3.0f));
        ai0Var.i(rlbVar.a);
        p5b p5bVar = new p5b(context);
        this.e = p5bVar;
        p5bVar.setTextSize(13);
        n9c.W(p5bVar, l8c.s6, h8cVar);
        p5bVar.setEllipsizeByGradient(true);
        p5bVar.setImportantForAccessibility(2);
        p5bVar.setTranslationX(xo6.a0 ? cn.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(p5bVar, mgf.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            yg0 yg0Var = new yg0(context);
            this.f = yg0Var;
            addView(yg0Var, mgf.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            yg0 yg0Var2 = new yg0(context);
            this.h = yg0Var2;
            addView(yg0Var2, mgf.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(l8c.L0(false));
            addView(view, mgf.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new f99(this, (byte) 8));
            this.K.addListener(new v7(this, f, (byte) 6));
            this.K.setInterpolator(m93.h);
            this.K.setDuration(420L);
            this.K.start();
            return;
        }
        this.J = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk9.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            boolean z2 = xo6.a0;
            h8c h8cVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, l8c.V0(h8cVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, l8c.V0(h8cVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public h8c getResourcesProvider() {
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
        TLRPC.Chat N0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long F1 = fi7.F1(messagePeerReaction.peer_id);
        int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = pq7.v1(i2).a2(Long.valueOf(F1));
            N0 = null;
        } else {
            N0 = pq7.v1(i2).N0(Long.valueOf(-F1));
            user = null;
        }
        c(user, N0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        rlb rlbVar = this.w;
        if (rlbVar != null) {
            try {
                pn pnVar = rlbVar.a;
                if (pnVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && pnVar.J != null) {
                    if (this.y) {
                        i = l8c.A6;
                    } else {
                        i = l8c.t9;
                    }
                    pnVar.k(Integer.valueOf(l8c.u0(i, this.x)));
                    ai0 ai0Var = this.d;
                    if (ai0Var != null) {
                        ai0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
