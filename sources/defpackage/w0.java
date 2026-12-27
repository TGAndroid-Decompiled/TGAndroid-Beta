package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class w0 extends LinearLayout {
    public final byte a = 1;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final Paint e;
    public final krd f;
    public final FrameLayout h;

    public w0(z0 z0Var, Context context, krd krdVar) {
        super(context);
        this.h = z0Var;
        this.f = krdVar;
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        byte b = this.a;
        krd krdVar = this.f;
        FrameLayout frameLayout = this.h;
        RectF rectF = this.b;
        RectF rectF2 = this.c;
        RectF rectF3 = this.d;
        Paint paint = this.e;
        switch (b) {
            case 0:
                z0 z0Var = (z0) frameLayout;
                go goVar = z0Var.s;
                if (goVar == null) {
                    f2 = 1.0f;
                } else {
                    if (z0Var.h >= 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    f2 = goVar.f(false, f);
                }
                go goVar2 = z0Var.n;
                if (goVar2 == null) {
                    f3 = 0.0f;
                } else {
                    int i = z0Var.h;
                    if (i < 0) {
                        i = z0Var.r;
                    }
                    f3 = goVar2.f(false, i);
                }
                double d = f3;
                float f7 = f3;
                int floor = (int) Math.floor(d);
                int ceil = (int) Math.ceil(d);
                float f8 = f7 - floor;
                if (floor >= 0 && floor < getChildCount()) {
                    View childAt = getChildAt(floor);
                    f5 = 1.0f;
                    f4 = 0.0f;
                    rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                } else {
                    f4 = 0.0f;
                    f5 = 1.0f;
                }
                if (ceil >= 0 && ceil < getChildCount()) {
                    View childAt2 = getChildAt(ceil);
                    rectF2.set(childAt2.getLeft(), childAt2.getTop(), childAt2.getRight(), childAt2.getBottom());
                }
                an.Z1(f8, rectF, rectF2, rectF3);
                paint.setColor(ord.q1(f2 * 0.1f, ord.u0(ord.xi, krdVar)));
                if (f2 > f4) {
                    canvas.drawRoundRect(rectF3, an.M(z0Var.e), an.M(z0Var.e), paint);
                }
                int i2 = 0;
                while (i2 < getChildCount()) {
                    View childAt3 = getChildAt(i2);
                    if (childAt3 instanceof y0) {
                        f6 = f4;
                        ((y0) childAt3).b(false, Math.max(f6, f5 - Math.abs(i2 - f7)) * f2);
                    } else {
                        f6 = f4;
                    }
                    i2++;
                    f4 = f6;
                }
                super.dispatchDraw(canvas);
                return;
            default:
                jxe jxeVar = (jxe) frameLayout;
                float f9 = jxeVar.f.f(false, jxeVar.d);
                double d2 = f9;
                TextView[] textViewArr = jxeVar.c;
                int j = Utilities.j((int) Math.floor(d2), textViewArr.length, 0);
                int j2 = Utilities.j((int) Math.ceil(d2), textViewArr.length, 0);
                if (j >= 0 && j < textViewArr.length) {
                    TextView textView = textViewArr[j];
                    rectF.set(textView.getX(), textView.getY(), textView.getX() + textView.getWidth(), textView.getY() + textView.getHeight());
                }
                if (j2 >= 0 && j2 < textViewArr.length) {
                    TextView textView2 = textViewArr[j2];
                    rectF2.set(textView2.getX(), textView2.getY(), textView2.getX() + textView2.getWidth(), textView2.getY() + textView2.getHeight());
                }
                an.Z1(f9 - j, rectF, rectF2, rectF3);
                paint.setColor(ord.q1(0.1f, ord.u0(ord.xi, krdVar)));
                canvas.drawRoundRect(rectF3, an.M(14.0f), an.M(14.0f), paint);
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int size;
        int i3;
        int i4;
        int measuredHeight;
        switch (this.a) {
            case 0:
                boolean z2 = true;
                if (getOrientation() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    size = View.MeasureSpec.getSize(i);
                } else {
                    size = View.MeasureSpec.getSize(i2);
                }
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < getChildCount(); i7++) {
                    View childAt = getChildAt(i7);
                    childAt.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                    if (z) {
                        i4 = i2;
                        i3 = 0;
                    } else {
                        i3 = i;
                        i4 = 0;
                    }
                    childAt.measure(i3, i4);
                    if (z) {
                        measuredHeight = childAt.getMeasuredWidth();
                    } else {
                        measuredHeight = childAt.getMeasuredHeight();
                    }
                    i6 = Math.max(i6, measuredHeight);
                    i5 += measuredHeight;
                }
                z2 = (i5 > size || i6 >= size / getChildCount()) ? false : false;
                for (int i8 = 0; i8 < getChildCount(); i8++) {
                    View childAt2 = getChildAt(i8);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt2.getLayoutParams();
                    childAt2.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                    if (z2) {
                        if (z) {
                            layoutParams.width = 0;
                        } else {
                            layoutParams.height = 0;
                        }
                        layoutParams.weight = 1.0f;
                    } else {
                        if (z) {
                            layoutParams.width = -2;
                        } else {
                            layoutParams.height = -2;
                        }
                        layoutParams.weight = 0.0f;
                    }
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public w0(jxe jxeVar, Context context, krd krdVar) {
        super(context);
        this.h = jxeVar;
        this.f = krdVar;
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Paint(1);
    }
}
