package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class yac extends vn {
    public final Paint s;
    public final va6 w;
    public final abc x;

    public yac(abc abcVar, Context context) {
        super(context, false, false, false);
        this.x = abcVar;
        this.s = new Paint(1);
        this.w = new va6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (ag6.a0) {
            rectF = pl.P;
            rectF.set(getWidth() - d(), (getHeight() - pl.M(18.0f)) / 2.0f, getWidth(), (pl.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = pl.P;
            rectF.set(0.0f, (getHeight() - pl.M(18.0f)) / 2.0f, d(), (pl.M(18.0f) + getHeight()) / 2.0f);
        }
        dbc dbcVar = this.x.n;
        int i = lvb.Gj;
        String[] strArr = dbc.N1;
        int p1 = lvb.p1(0.1175f, lvb.v0(i, dbcVar.H0));
        Paint paint = this.s;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        dbc dbcVar = this.x.n;
        int action = motionEvent.getAction();
        va6 va6Var = this.w;
        if (action == 0) {
            String[] strArr = dbc.N1;
            za6 za6Var = new za6(null, dbcVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
            za6Var.d(lvb.p1(0.1175f, lvb.v0(lvb.Gj, dbcVar.H0)));
            oa6 b = za6Var.b();
            if (ag6.a0) {
                rectF = pl.P;
                rectF.set(getWidth() - d(), (getHeight() - pl.M(18.0f)) / 2.0f, getWidth(), (pl.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = pl.P;
                rectF.set(0.0f, (getHeight() - pl.M(18.0f)) / 2.0f, d(), (pl.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            va6Var.a(za6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            va6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
