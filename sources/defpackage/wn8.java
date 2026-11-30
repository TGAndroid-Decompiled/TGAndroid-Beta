package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class wn8 extends FrameLayout implements zx7 {
    public final trb a;
    public final ArrayList b;
    public final vn8 c;
    public final vn8 d;
    public final vn8 e;
    public final boolean f;

    public wn8(Context context, trb trbVar) {
        super(context);
        l46[] values;
        this.b = new ArrayList();
        this.a = trbVar;
        for (l46 l46Var : l46.values()) {
            if (l46Var.e) {
                this.b.add(l46Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            ed4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final vn8 a(Context context, int i) {
        l46 l46Var = (l46) this.b.get(i);
        ?? mrVar = new mr(context);
        yya yyaVar = new yya(20);
        mrVar.e = yyaVar;
        Paint paint = new Paint(1);
        mrVar.f = paint;
        yyaVar.r = (byte) 12;
        yyaVar.s = (byte) 8;
        yyaVar.t = (byte) 6;
        if (i == 1) {
            yyaVar.N = 1001;
        }
        if (i == 0) {
            yyaVar.N = 1002;
        }
        yyaVar.O = this.a;
        yyaVar.P = xrb.Qk;
        yyaVar.c();
        paint.setColor(-1);
        mrVar.setLayoutParams(rwe.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        mrVar.setForeground(l46Var.c);
        mrVar.setBackgroundResource(l46Var.b);
        mrVar.setPadding(hl.M(8.0f));
        mrVar.setBackgroundOuterPadding(hl.M(32.0f));
        addView(mrVar);
        return mrVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = hl.M(76.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.height = M;
        layoutParams.width = M;
        float f = M;
        layoutParams.bottomMargin = (int) ((min * 0.1f) + f);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams2.height = M;
        layoutParams2.width = M;
        int i3 = (int) (f * 0.95f);
        layoutParams2.rightMargin = i3;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams3.height = M;
        layoutParams3.width = M;
        layoutParams3.leftMargin = i3;
    }

    @Override
    public void setOffset(float f) {
        if (this.f) {
            return;
        }
        float abs = Math.abs(f / getMeasuredWidth());
        float interpolation = v43.i.getInterpolation(abs);
        int right = getRight();
        vn8 vn8Var = this.e;
        vn8Var.setTranslationX(((vn8Var.getWidth() * 1.5f) + (right - vn8Var.getRight()) + hl.M(32.0f)) * interpolation);
        vn8Var.setTranslationY(hl.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(hl.S1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        vn8Var.setScaleX(i);
        vn8Var.setScaleY(i);
        int top = getTop();
        vn8 vn8Var2 = this.c;
        vn8Var2.setTranslationY((((top - vn8Var2.getTop()) - (vn8Var2.getHeight() * 1.8f)) - hl.M(32.0f)) * abs);
        vn8Var2.setTranslationX(hl.M(16.0f) * abs);
        float i2 = Utilities.i(hl.S1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        vn8Var2.setScaleX(i2);
        vn8Var2.setScaleY(i2);
        float interpolation2 = v43.g.getInterpolation(abs);
        int left = getLeft();
        vn8 vn8Var3 = this.d;
        vn8Var3.setTranslationX((((left - vn8Var3.getLeft()) - (vn8Var3.getWidth() * 2.5f)) + hl.M(32.0f)) * interpolation2);
        vn8Var3.setTranslationY(((vn8Var3.getHeight() * 2.5f) + (getBottom() - vn8Var3.getBottom()) + hl.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(hl.S1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        vn8Var3.setScaleX(i3);
        vn8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        vn8Var.h = f2;
        vn8Var2.h = f2;
        vn8Var3.h = f2;
    }
}
