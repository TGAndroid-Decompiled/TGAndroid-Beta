package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class xdb extends FrameLayout {
    public final tab a;
    public final wdb b;
    public final wdb c;
    public final wdb d;
    public boolean e;
    public final t63 f;
    public final RectF h;

    public xdb(Context context, krd krdVar, tab tabVar) {
        super(context);
        this.f = new t63((byte) 13);
        this.h = new RectF();
        this.a = tabVar;
        wdb wdbVar = new wdb(context, krdVar);
        this.b = wdbVar;
        wdb wdbVar2 = new wdb(context, krdVar);
        this.c = wdbVar2;
        wdb wdbVar3 = new wdb(context, krdVar);
        this.d = wdbVar3;
        addView(wdbVar, tzg.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(wdbVar2, tzg.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(wdbVar3, tzg.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(ndb ndbVar, float f, boolean z, ndb ndbVar2, float f2, boolean z2, ndb ndbVar3, float f3, boolean z3) {
        float f4;
        tab tabVar = this.a;
        wdb wdbVar = this.b;
        if (ndbVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            wdbVar.setVisibility(0);
            wdbVar.f(ndbVar.a, ndbVar.b, tabVar);
            wdbVar.setTranslationY(an.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            wdbVar.setVisibility(4);
        }
        wdb wdbVar2 = this.c;
        if (ndbVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            wdbVar2.setVisibility(0);
            wdbVar2.f(ndbVar2.a, ndbVar2.b, tabVar);
            wdbVar2.setTranslationY(an.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new hm(wdbVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            wdbVar2.setVisibility(4);
        }
        wdb wdbVar3 = this.d;
        if (ndbVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            wdbVar3.setVisibility(0);
            wdbVar3.f(ndbVar3.a, ndbVar3.b, tabVar);
            wdbVar3.setTranslationY(an.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        wdbVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), an.M(8.0f));
        t63 t63Var = this.f;
        t63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - an.M(8.0f), getWidth(), getHeight());
        t63Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(37.66f), 1073741824));
    }
}
