package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class zg2 extends xo {
    public final byte s;
    public Object w;

    public zg2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - pm.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, qp8.E(17.0f, getMeasuredHeight(), 2), pm.M(17.0f) + measuredWidth, (pm.M(17.0f) + getMeasuredHeight()) / 2);
                drawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void invalidate() {
        switch (this.s) {
            case 3:
                super.invalidate();
                yn8 yn8Var = (yn8) this.w;
                do8 do8Var = yn8Var.d;
                if (yn8Var == do8Var.k1.getPinnedHeader()) {
                    do8Var.k1.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int q1;
        switch (this.s) {
            case 0:
                super.onDraw(canvas);
                ((bh2) this.w).f();
                return;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (q1 = ave.q1(0.15f, ave.v0(null, ave.F6, false)))) {
                    shapeDrawable.getPaint().setColor(q1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                return;
            case 5:
                canvas.save();
                canvas.translate(pm.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - pm.M(30.0f), pm.M(11.0f));
                ((lhf) this.w).b.draw(canvas);
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.s) {
            case 2:
                yb6 yb6Var = (yb6) this.w;
                TextView textView = yb6Var.f;
                TextView textView2 = yb6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = pm.q.x - pm.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - qp8.e(textView2, textView2.getPaint())) - qp8.e(textView, textView.getPaint())), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean post(Runnable runnable) {
        switch (this.s) {
            case 3:
                do8 do8Var = ((yn8) this.w).d;
                eo eoVar = do8.K1;
                return do8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                do8 do8Var = ((yn8) this.w).d;
                eo eoVar = do8.K1;
                return do8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    public zg2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    public zg2(lhf lhfVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = lhfVar;
    }

    public zg2(yb6 yb6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = yb6Var;
    }

    public zg2(b2b b2bVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}
