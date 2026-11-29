package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class xm8 extends FrameLayout implements cx7 {
    public final wqb a;
    public final ArrayList b;
    public final wm8 c;
    public final wm8 d;
    public final wm8 e;
    public final boolean f;

    public xm8(Context context, wqb wqbVar) {
        super(context);
        d46[] values;
        this.b = new ArrayList();
        this.a = wqbVar;
        for (d46 d46Var : d46.values()) {
            if (d46Var.e) {
                this.b.add(d46Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            fd4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final wm8 a(Context context, int i) {
        d46 d46Var = (d46) this.b.get(i);
        ?? msVar = new ms(context);
        yxa yxaVar = new yxa(20);
        msVar.e = yxaVar;
        Paint paint = new Paint(1);
        msVar.f = paint;
        yxaVar.r = (byte) 12;
        yxaVar.s = (byte) 8;
        yxaVar.t = (byte) 6;
        if (i == 1) {
            yxaVar.N = 1001;
        }
        if (i == 0) {
            yxaVar.N = 1002;
        }
        yxaVar.O = this.a;
        yxaVar.P = brb.Qk;
        yxaVar.c();
        paint.setColor(-1);
        msVar.setLayoutParams(dve.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        msVar.setForeground(d46Var.c);
        msVar.setBackgroundResource(d46Var.b);
        msVar.setPadding(hm.L(8.0f));
        msVar.setBackgroundOuterPadding(hm.L(32.0f));
        addView(msVar);
        return msVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int L = hm.L(76.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.height = L;
        layoutParams.width = L;
        float f = L;
        layoutParams.bottomMargin = (int) ((min * 0.1f) + f);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams2.height = L;
        layoutParams2.width = L;
        int i3 = (int) (f * 0.95f);
        layoutParams2.rightMargin = i3;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams3.height = L;
        layoutParams3.width = L;
        layoutParams3.leftMargin = i3;
    }

    @Override
    public void setOffset(float f) {
        if (this.f) {
            return;
        }
        float abs = Math.abs(f / getMeasuredWidth());
        float interpolation = r53.i.getInterpolation(abs);
        int right = getRight();
        wm8 wm8Var = this.e;
        wm8Var.setTranslationX(((wm8Var.getWidth() * 1.5f) + (right - wm8Var.getRight()) + hm.L(32.0f)) * interpolation);
        wm8Var.setTranslationY(hm.L(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(hm.R1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        wm8Var.setScaleX(i);
        wm8Var.setScaleY(i);
        int top = getTop();
        wm8 wm8Var2 = this.c;
        wm8Var2.setTranslationY((((top - wm8Var2.getTop()) - (wm8Var2.getHeight() * 1.8f)) - hm.L(32.0f)) * abs);
        wm8Var2.setTranslationX(hm.L(16.0f) * abs);
        float i2 = Utilities.i(hm.R1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        wm8Var2.setScaleX(i2);
        wm8Var2.setScaleY(i2);
        float interpolation2 = r53.g.getInterpolation(abs);
        int left = getLeft();
        wm8 wm8Var3 = this.d;
        wm8Var3.setTranslationX((((left - wm8Var3.getLeft()) - (wm8Var3.getWidth() * 2.5f)) + hm.L(32.0f)) * interpolation2);
        wm8Var3.setTranslationY(((wm8Var3.getHeight() * 2.5f) + (getBottom() - wm8Var3.getBottom()) + hm.L(32.0f)) * interpolation2);
        float i3 = Utilities.i(hm.R1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        wm8Var3.setScaleX(i3);
        wm8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        wm8Var.h = f2;
        wm8Var2.h = f2;
        wm8Var3.h = f2;
    }
}
