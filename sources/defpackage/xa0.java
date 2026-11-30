package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;
public final class xa0 extends FrameLayout {
    public final qoa a;
    public final de0 b;
    public final Switch c;
    public final xg2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public xa0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        ep7.i(qoaVar);
        nrb.W(qoaVar, pqb.G6, null);
        qoaVar.setTextSize(16);
        qoaVar.setTypeface(gl.o());
        qoaVar.setMaxLines(1);
        qoaVar.setMaxLines(1);
        qoaVar.setGravity(que.y() | 16);
        addView(qoaVar, que.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setAspectFit(true);
        de0Var.setLayerNum(1);
        addView(de0Var, que.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            xg2 xg2Var = new xg2(26, null, context);
            this.d = xg2Var;
            xg2Var.setDrawUnchecked(false);
            xg2Var.b(-1, -1, pqb.h7);
            xg2Var.setDrawBackgroundAsArc(-1);
            addView(xg2Var, que.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(pqb.M6, pqb.N6, pqb.Q6, pqb.R6);
            addView(r14, que.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(pqb.L0(false));
        addView(view, que.c(-1.0f, -1));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_availableReaction tL_availableReaction, boolean z, int i) {
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction2 = this.f;
        boolean z3 = true;
        if (tL_availableReaction2 != null && tL_availableReaction.reaction.equals(tL_availableReaction2.reaction)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = tL_availableReaction;
        String str = tL_availableReaction.title;
        qoa qoaVar = this.a;
        qoaVar.l(b00.f(qoaVar, str, false, null, 0), false);
        this.b.o(io5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", vp3.f(tL_availableReaction.static_icon, pqb.a7, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || pdc.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232493);
            nrb.x(this, drawable, pqb.Li, null, PorterDuff.Mode.MULTIPLY);
            qoaVar.i(drawable);
        } else {
            qoaVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            xg2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = pqb.j0.getStrokeWidth();
        int M = gl.M(81.0f);
        int i = 0;
        if (sc6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, pqb.j0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        xg2 xg2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (xg2Var != null) {
                z = xg2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (xg2Var != null) {
                z = xg2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (pqb.j0.getStrokeWidth() + gl.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            xg2Var.a(z, false);
        }
    }
}
