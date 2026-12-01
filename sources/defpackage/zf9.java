package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class zf9 extends FrameLayout {
    public final lm a;
    public float b;
    private final Path c;
    public Boolean d;
    public final fg9 e;

    public zf9(fg9 fg9Var, Context context) {
        super(context);
        this.e = fg9Var;
        this.a = new lm(250L, this, q53.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        lec lecVar;
        View[] viewArr;
        cdc G;
        fg9 fg9Var = this.e;
        View[] viewPages = fg9Var.h1.getViewPages();
        float f2 = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                eg9 eg9Var = (eg9) view;
                FrameLayout frameLayout = eg9Var.e;
                qec qecVar = eg9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(eg9Var.getTranslationX() / eg9Var.getMeasuredWidth()), 1.0f, f2);
                float f3 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = qecVar.getChildCount();
                    lecVar = qecVar.g3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = qecVar.getChildAt(i3);
                    qecVar.f3.getClass();
                    int G2 = gc9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < lecVar.E.size() && (G = lecVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f3;
                if (eg9Var.getVisibility() == 0) {
                    uo0 uo0Var = eg9Var.h;
                    float f4 = -uo0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= qecVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = qecVar.getChildAt(i4);
                        qecVar.f3.getClass();
                        if (lecVar.G(gc9.G(childAt2)).a == 28) {
                            f4 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    uo0Var.setTranslationY(Math.max(gl.m, f4));
                }
            }
            i++;
            viewPages = viewArr;
            f2 = 0.0f;
        }
        if (this.b <= gl.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float f5 = gl.m;
        float f6 = f5 * e;
        float max = Math.max(f5, this.b) - (gl.m * e);
        this.b = max;
        RectF rectF = gl.P;
        rectF.set(fg9Var.s0, max, getWidth() - fg9Var.s0, gl.M(8.0f) + getHeight());
        float V1 = gl.V1(e, gl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, fg9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (f6 > gl.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (gl.B(zsb.v0(zsb.h5, fg9Var.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (gl.B(zsb.v(zsb.v0(zsb.s8, fg9Var.H0), 855638016)) > 0.721f) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        gl.o3(fg9Var.getWindow(), z2);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.b) {
            this.e.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
