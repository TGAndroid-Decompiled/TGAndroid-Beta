package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
public final class w08 extends mc9 implements as7 {
    private Path f3;
    public mv2 g3;

    public w08(Context context) {
        super(context, null);
        this.f3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new w86());
        setAdapter(new sc9());
        setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer a1(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.F5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        mv2 mv2Var = this.g3;
        if (mv2Var != null) {
            mv2Var.accept(this.f3);
            canvas.save();
            canvas.clipPath(this.f3);
        }
        super.draw(canvas);
        if (this.g3 != null) {
            canvas.restore();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.F5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, op8.E(16.0f, pl.M(48.0f) * Math.min(u08.a().size(), 6), 1073741824));
    }

    public void setMaskProvider(mv2 mv2Var) {
        this.g3 = mv2Var;
        invalidate();
    }
}
