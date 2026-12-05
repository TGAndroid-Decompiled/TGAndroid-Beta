package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class wac extends FrameLayout implements evb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final dbc d;

    public wac(dbc dbcVar, Context context) {
        super(context);
        this.d = dbcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(lvb.v0(lvb.h5, dbcVar.H0));
        lvb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v;
        dbc dbcVar = this.d;
        boolean z2 = true;
        float B0 = dbcVar.B0(true);
        float W1 = pl.W1(p1f.a(B0 / pl.O(24.0f), 0.0f, 1.0f), 0, pl.M(12.0f));
        dbcVar.s1.setTranslationY(Math.max(pl.m, B0));
        if (B0 <= pl.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = dbcVar.getWindow();
            if (z) {
                v = lvb.v0(lvb.h5, dbcVar.H0);
            } else {
                v = lvb.v(lvb.v0(lvb.s8, dbcVar.H0), 855638016);
            }
            if (pl.B(v) <= 0.721f) {
                z2 = false;
            }
            pl.p3(window, z2);
        }
        FrameLayout frameLayout = dbcVar.E;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - dbcVar.E.getHeight());
        int i = pl.m;
        frameLayout.setTranslationY(Math.max(dbcVar.E.getHeight() + pl.M(56.0f) + i, B0) + translationY);
        this.a.rewind();
        RectF rectF = pl.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + W1);
        this.a.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dbc dbcVar = this.d;
        xtb xtbVar = dbcVar.F1;
        mtb mtbVar = dbcVar.E1;
        if (mtbVar != null && xtbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + mtbVar.w());
            }
            if (mtbVar.w() && xtbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = xtbVar.b(motionEvent);
            if (motionEvent.getAction() == 1) {
                Log.d("TA2", "checkOnTap=" + b);
            }
            if (b) {
                motionEvent.setAction(3);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new oz((byte) 17));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        dbc dbcVar = this.d;
        FrameLayout frameLayout = dbcVar.E;
        frameLayout.setTranslationY(Math.max(dbcVar.E.getHeight() + pl.M(56.0f) + pl.m, dbcVar.B0(true)) + ((-frameLayout.getTop()) - dbcVar.E.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(lvb.v0(lvb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
