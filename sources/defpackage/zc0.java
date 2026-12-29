package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.Switch;
public final class zc0 extends FrameLayout {
    public final bwa a;
    public final cg0 b;
    public final Switch c;
    public final ki2 d;
    public final View e;
    public lsb f;
    public final boolean h;
    public boolean n;

    public zc0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        ex7.i(bwaVar);
        ane.W(bwaVar, yle.A6, null);
        bwaVar.setTextSize(16);
        bwaVar.setTypeface(nm.o());
        bwaVar.setMaxLines(1);
        bwaVar.setMaxLines(1);
        bwaVar.setGravity(euh.y() | 16);
        addView(bwaVar, euh.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setAspectFit(true);
        cg0Var.setLayerNum(1);
        addView(cg0Var, euh.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            ki2 ki2Var = new ki2(26, null, context);
            this.d = ki2Var;
            ki2Var.setDrawUnchecked(false);
            ki2Var.b(-1, -1, yle.b7);
            ki2Var.setDrawBackgroundAsArc(-1);
            addView(ki2Var, euh.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(yle.G6, yle.H6, yle.K6, yle.L6);
            addView(r14, euh.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(yle.L0(false));
        addView(view, euh.c(-1.0f, -1));
        setWillNotDraw(false);
    }

    public final void a(lsb lsbVar, boolean z, int i) {
        boolean z2;
        lsb lsbVar2 = this.f;
        boolean z3 = true;
        if (lsbVar2 != null && lsbVar.reaction.equals(lsbVar2.reaction)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = lsbVar;
        String str = lsbVar.title;
        bwa bwaVar = this.a;
        bwaVar.l(h50.f(bwaVar, str, false, null, 0), false);
        this.b.o(au5.b(lsbVar.activate_animation), "30_30_pcache", "tgs", bt3.f(lsbVar.static_icon, yle.U6, 1.0f, null), lsbVar);
        if (!this.h || !lsbVar.premium || t9f.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232505);
            ane.x(this, drawable, yle.Di, null, PorterDuff.Mode.MULTIPLY);
            bwaVar.i(drawable);
        } else {
            bwaVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        ki2 ki2Var = this.d;
        if (ki2Var != null) {
            ki2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = yle.h0.getStrokeWidth();
        int M = nm.M(81.0f);
        int i = 0;
        if (fj6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, yle.h0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        ki2 ki2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (ki2Var != null) {
                z = ki2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (ki2Var != null) {
                z = ki2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (yle.h0.getStrokeWidth() + nm.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        ki2 ki2Var = this.d;
        if (ki2Var != null) {
            ki2Var.a(z, false);
        }
    }
}
