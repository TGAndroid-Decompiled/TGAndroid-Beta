package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class y2b extends FrameLayout {
    public final a0b a;
    public final x2b b;
    public final x2b c;
    public final x2b d;
    public boolean e;
    public final xo3 f;
    public final RectF h;

    public y2b(Context context, iwb iwbVar, a0b a0bVar) {
        super(context);
        this.f = new xo3((byte) 8);
        this.h = new RectF();
        this.a = a0bVar;
        x2b x2bVar = new x2b(context, iwbVar);
        this.b = x2bVar;
        x2b x2bVar2 = new x2b(context, iwbVar);
        this.c = x2bVar2;
        x2b x2bVar3 = new x2b(context, iwbVar);
        this.d = x2bVar3;
        addView(x2bVar, k1f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(x2bVar2, k1f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(x2bVar3, k1f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(o2b o2bVar, float f, boolean z, o2b o2bVar2, float f2, boolean z2, o2b o2bVar3, float f3, boolean z3) {
        float f4;
        a0b a0bVar = this.a;
        x2b x2bVar = this.b;
        if (o2bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            x2bVar.setVisibility(0);
            x2bVar.e(o2bVar.a, o2bVar.b, a0bVar);
            x2bVar.setTranslationY(bm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            x2bVar.setVisibility(4);
        }
        x2b x2bVar2 = this.c;
        if (o2bVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            x2bVar2.setVisibility(0);
            x2bVar2.e(o2bVar2.a, o2bVar2.b, a0bVar);
            x2bVar2.setTranslationY(bm.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new il(x2bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            x2bVar2.setVisibility(4);
        }
        x2b x2bVar3 = this.d;
        if (o2bVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            x2bVar3.setVisibility(0);
            x2bVar3.e(o2bVar3.a, o2bVar3.b, a0bVar);
            x2bVar3.setTranslationY(bm.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        x2bVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), bm.M(8.0f));
        xo3 xo3Var = this.f;
        xo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - bm.M(8.0f), getWidth(), getHeight());
        xo3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(37.66f), 1073741824));
    }
}
