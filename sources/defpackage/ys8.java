package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ys8 extends FrameLayout implements q38 {
    public final wie a;
    public final ArrayList b;
    public final xs8 c;
    public final xs8 d;
    public final xs8 e;
    public final boolean f;

    public ys8(Context context, wie wieVar) {
        super(context);
        b96[] values;
        this.b = new ArrayList();
        this.a = wieVar;
        for (b96 b96Var : b96.values()) {
            if (b96Var.e) {
                this.b.add(b96Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            tg4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final xs8 a(Context context, int i) {
        b96 b96Var = (b96) this.b.get(i);
        ?? ysVar = new ys(context);
        i3b i3bVar = new i3b(20);
        ysVar.e = i3bVar;
        Paint paint = new Paint(1);
        ysVar.f = paint;
        i3bVar.r = (byte) 12;
        i3bVar.s = (byte) 8;
        i3bVar.t = (byte) 6;
        if (i == 1) {
            i3bVar.N = 1001;
        }
        if (i == 0) {
            i3bVar.N = 1002;
        }
        i3bVar.O = this.a;
        i3bVar.P = aje.Ik;
        i3bVar.c();
        paint.setColor(-1);
        ysVar.setLayoutParams(nqh.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        ysVar.setForeground(b96Var.c);
        ysVar.setBackgroundResource(b96Var.b);
        ysVar.setPadding(nm.M(8.0f));
        ysVar.setBackgroundOuterPadding(nm.M(32.0f));
        addView(ysVar);
        return ysVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = nm.M(76.0f);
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
        float interpolation = h63.i.getInterpolation(abs);
        int right = getRight();
        xs8 xs8Var = this.e;
        xs8Var.setTranslationX(((xs8Var.getWidth() * 1.5f) + (right - xs8Var.getRight()) + nm.M(32.0f)) * interpolation);
        xs8Var.setTranslationY(nm.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(nm.V1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        xs8Var.setScaleX(i);
        xs8Var.setScaleY(i);
        int top = getTop();
        xs8 xs8Var2 = this.c;
        xs8Var2.setTranslationY((((top - xs8Var2.getTop()) - (xs8Var2.getHeight() * 1.8f)) - nm.M(32.0f)) * abs);
        xs8Var2.setTranslationX(nm.M(16.0f) * abs);
        float i2 = Utilities.i(nm.V1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        xs8Var2.setScaleX(i2);
        xs8Var2.setScaleY(i2);
        float interpolation2 = h63.g.getInterpolation(abs);
        int left = getLeft();
        xs8 xs8Var3 = this.d;
        xs8Var3.setTranslationX((((left - xs8Var3.getLeft()) - (xs8Var3.getWidth() * 2.5f)) + nm.M(32.0f)) * interpolation2);
        xs8Var3.setTranslationY(((xs8Var3.getHeight() * 2.5f) + (getBottom() - xs8Var3.getBottom()) + nm.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(nm.V1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        xs8Var3.setScaleX(i3);
        xs8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        xs8Var.h = f2;
        xs8Var2.h = f2;
        xs8Var3.h = f2;
    }
}
