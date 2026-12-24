package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yu8 extends FrameLayout implements z48 {
    public final k0c a;
    public final ArrayList b;
    public final xu8 c;
    public final xu8 d;
    public final xu8 e;
    public final boolean f;

    public yu8(Context context, k0c k0cVar) {
        super(context);
        k96[] values;
        this.b = new ArrayList();
        this.a = k0cVar;
        for (k96 k96Var : k96.values()) {
            if (k96Var.e) {
                this.b.add(k96Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            zf4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final xu8 a(Context context, int i) {
        k96 k96Var = (k96) this.b.get(i);
        ?? msVar = new ms(context);
        u6b u6bVar = new u6b(20);
        msVar.e = u6bVar;
        Paint paint = new Paint(1);
        msVar.f = paint;
        u6bVar.r = (byte) 12;
        u6bVar.s = (byte) 8;
        u6bVar.t = (byte) 6;
        if (i == 1) {
            u6bVar.N = 1001;
        }
        if (i == 0) {
            u6bVar.N = 1002;
        }
        u6bVar.O = this.a;
        u6bVar.P = p0c.Ik;
        u6bVar.c();
        paint.setColor(-1);
        msVar.setLayoutParams(n6f.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        msVar.setForeground(k96Var.c);
        msVar.setBackgroundResource(k96Var.b);
        msVar.setPadding(bm.M(8.0f));
        msVar.setBackgroundOuterPadding(bm.M(32.0f));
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
        int M = bm.M(76.0f);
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
        float interpolation = a73.i.getInterpolation(abs);
        int right = getRight();
        xu8 xu8Var = this.e;
        xu8Var.setTranslationX(((xu8Var.getWidth() * 1.5f) + (right - xu8Var.getRight()) + bm.M(32.0f)) * interpolation);
        xu8Var.setTranslationY(bm.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(bm.V1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        xu8Var.setScaleX(i);
        xu8Var.setScaleY(i);
        int top = getTop();
        xu8 xu8Var2 = this.c;
        xu8Var2.setTranslationY((((top - xu8Var2.getTop()) - (xu8Var2.getHeight() * 1.8f)) - bm.M(32.0f)) * abs);
        xu8Var2.setTranslationX(bm.M(16.0f) * abs);
        float i2 = Utilities.i(bm.V1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        xu8Var2.setScaleX(i2);
        xu8Var2.setScaleY(i2);
        float interpolation2 = a73.g.getInterpolation(abs);
        int left = getLeft();
        xu8 xu8Var3 = this.d;
        xu8Var3.setTranslationX((((left - xu8Var3.getLeft()) - (xu8Var3.getWidth() * 2.5f)) + bm.M(32.0f)) * interpolation2);
        xu8Var3.setTranslationY(((xu8Var3.getHeight() * 2.5f) + (getBottom() - xu8Var3.getBottom()) + bm.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(bm.V1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        xu8Var3.setScaleX(i3);
        xu8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        xu8Var.h = f2;
        xu8Var2.h = f2;
        xu8Var3.h = f2;
    }
}
