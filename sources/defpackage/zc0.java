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
    public final hua a;
    public final cg0 b;
    public final Switch c;
    public final ji2 d;
    public final View e;
    public dqb f;
    public final boolean h;
    public boolean n;

    public zc0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        hua huaVar = new hua(context);
        this.a = huaVar;
        yv7.i(huaVar);
        cke.W(huaVar, aje.A6, null);
        huaVar.setTextSize(16);
        huaVar.setTypeface(nm.o());
        huaVar.setMaxLines(1);
        huaVar.setMaxLines(1);
        huaVar.setGravity(nqh.y() | 16);
        addView(huaVar, nqh.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setAspectFit(true);
        cg0Var.setLayerNum(1);
        addView(cg0Var, nqh.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            ji2 ji2Var = new ji2(26, null, context);
            this.d = ji2Var;
            ji2Var.setDrawUnchecked(false);
            ji2Var.b(-1, -1, aje.b7);
            ji2Var.setDrawBackgroundAsArc(-1);
            addView(ji2Var, nqh.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(aje.G6, aje.H6, aje.K6, aje.L6);
            addView(r14, nqh.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(aje.L0(false));
        addView(view, nqh.c(-1.0f, -1));
        setWillNotDraw(false);
    }

    public final void a(dqb dqbVar, boolean z, int i) {
        boolean z2;
        dqb dqbVar2 = this.f;
        boolean z3 = true;
        if (dqbVar2 != null && dqbVar.reaction.equals(dqbVar2.reaction)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = dqbVar;
        String str = dqbVar.title;
        hua huaVar = this.a;
        huaVar.l(h50.f(huaVar, str, false, null, 0), false);
        this.b.o(yt5.b(dqbVar.activate_animation), "30_30_pcache", "tgs", at3.f(dqbVar.static_icon, aje.U6, 1.0f, null), dqbVar);
        if (!this.h || !dqbVar.premium || b6f.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232505);
            cke.x(this, drawable, aje.Di, null, PorterDuff.Mode.MULTIPLY);
            huaVar.i(drawable);
        } else {
            huaVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        ji2 ji2Var = this.d;
        if (ji2Var != null) {
            ji2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = aje.h0.getStrokeWidth();
        int M = nm.M(81.0f);
        int i = 0;
        if (ki6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, aje.h0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        ji2 ji2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (ji2Var != null) {
                z = ji2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (ji2Var != null) {
                z = ji2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (aje.h0.getStrokeWidth() + nm.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        ji2 ji2Var = this.d;
        if (ji2Var != null) {
            ji2Var.a(z, false);
        }
    }
}
