package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class w99 extends FrameLayout implements evb {
    public static final ka7 I;
    public static final ka7 J;
    public static final ka7 K;
    public static final ka7 L;
    public long E;
    public final o92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final v99 c;
    public final dg0 d;
    public final gta e;
    public final bf0 f;
    public final bf0 h;
    public int n;
    public final pc0 r;
    public final View s;
    public final i9b w;
    public final hvb x;
    public final boolean y;

    static {
        int i = lvb.y6;
        I = new ka7(2131232242, i);
        ka7 ka7Var = new ka7(2131232331, i);
        ka7Var.g = 16;
        ka7Var.h = 16;
        ka7Var.i = 5.66f;
        J = ka7Var;
        int i2 = lvb.Yk;
        K = new ka7(2131231978, i2);
        L = new ka7(2131231952, i2);
    }

    public w99(int i, int i2, hvb hvbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new pc0((hvb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = hvbVar;
        this.F = new o92(this, hvbVar);
        setLayoutParams(new ge9(-1, pl.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        v99 v99Var = new v99(this, context, i);
        this.c = v99Var;
        float f5 = i3;
        v99Var.setRoundRadius(pl.M(f5));
        addView(v99Var, j0f.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        dg0 dg0Var = new dg0(context, (byte) 4);
        this.d = dg0Var;
        rt7.i(dg0Var);
        dg0Var.setTextSize(16);
        jwb.W(dg0Var, lvb.E8, hvbVar);
        dg0Var.setEllipsizeByGradient(true);
        dg0Var.setImportantForAccessibility(2);
        dg0Var.setRightPadding(pl.M(30.0f));
        if (ag6.a0) {
            f = pl.M(30.0f);
        } else {
            f = 0.0f;
        }
        dg0Var.setTranslationX(f);
        dg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(dg0Var, j0f.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        i9b i9bVar = new i9b(this);
        this.w = i9bVar;
        dg0Var.setDrawablePadding(pl.M(3.0f));
        dg0Var.i(i9bVar.a);
        gta gtaVar = new gta(context);
        this.e = gtaVar;
        gtaVar.setTextSize(13);
        jwb.W(gtaVar, lvb.y6, hvbVar);
        gtaVar.setEllipsizeByGradient(true);
        gtaVar.setImportantForAccessibility(2);
        gtaVar.setTranslationX(ag6.a0 ? pl.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(gtaVar, j0f.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            bf0 bf0Var = new bf0(context);
            this.f = bf0Var;
            addView(bf0Var, j0f.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            bf0 bf0Var2 = new bf0(context);
            this.h = bf0Var2;
            addView(bf0Var2, j0f.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(lvb.L0(false));
            addView(view, j0f.c(-1.0f, -1));
        }
    }

    public final void a(boolean z, float f) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.H = null;
        }
        if (z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new e49(this, (byte) 3));
            this.H.addListener(new u7(this, f, (byte) 6));
            this.H.setInterpolator(j63.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w99.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        if (this.G < 1.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.G * 255.0f), 31);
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
            float M = pl.M(f);
            boolean z2 = ag6.a0;
            hvb hvbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, lvb.U0("paintDivider", hvbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, lvb.U0("paintDivider", hvbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public hvb getResourcesProvider() {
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
        this.F.g();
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long C1 = e97.C1(messagePeerReaction.peer_id);
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = kh7.s1(i2).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = kh7.s1(i2).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        i9b i9bVar = this.w;
        if (i9bVar != null) {
            try {
                cm cmVar = i9bVar.a;
                if (cmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && cmVar.G != null) {
                    if (this.y) {
                        i = lvb.G6;
                    } else {
                        i = lvb.z9;
                    }
                    cmVar.k(Integer.valueOf(lvb.v0(i, this.x)));
                    dg0 dg0Var = this.d;
                    if (dg0Var != null) {
                        dg0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
