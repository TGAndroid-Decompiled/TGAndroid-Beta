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
public final class x0 extends LinearLayout {
    public final byte a = 0;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final Paint e;
    public final rtb f;
    public final FrameLayout h;

    public x0(a1 a1Var, Context context, rtb rtbVar) {
        super(context);
        this.h = a1Var;
        this.f = rtbVar;
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float e;
        float e2;
        float f2;
        float f3;
        float f4;
        byte b = this.a;
        rtb rtbVar = this.f;
        FrameLayout frameLayout = this.h;
        RectF rectF = this.b;
        RectF rectF2 = this.c;
        RectF rectF3 = this.d;
        Paint paint = this.e;
        switch (b) {
            case 0:
                a1 a1Var = (a1) frameLayout;
                tm tmVar = a1Var.s;
                if (tmVar == null) {
                    e = 1.0f;
                } else {
                    if (a1Var.h >= 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    e = tmVar.e(false, f);
                }
                tm tmVar2 = a1Var.n;
                if (tmVar2 == null) {
                    e2 = 0.0f;
                } else {
                    int i = a1Var.h;
                    if (i < 0) {
                        i = a1Var.r;
                    }
                    e2 = tmVar2.e(false, i);
                }
                double d = e2;
                float f5 = e2;
                int floor = (int) Math.floor(d);
                int ceil = (int) Math.ceil(d);
                float f6 = f5 - floor;
                if (floor >= 0 && floor < getChildCount()) {
                    View childAt = getChildAt(floor);
                    f3 = 1.0f;
                    f2 = 0.0f;
                    rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                } else {
                    f2 = 0.0f;
                    f3 = 1.0f;
                }
                if (ceil >= 0 && ceil < getChildCount()) {
                    View childAt2 = getChildAt(ceil);
                    rectF2.set(childAt2.getLeft(), childAt2.getTop(), childAt2.getRight(), childAt2.getBottom());
                }
                ol.W1(f6, rectF, rectF2, rectF3);
                paint.setColor(wtb.p1(e * 0.1f, wtb.v0(wtb.Fi, rtbVar)));
                if (e > f2) {
                    canvas.drawRoundRect(rectF3, ol.M(a1Var.e), ol.M(a1Var.e), paint);
                }
                int i2 = 0;
                while (i2 < getChildCount()) {
                    View childAt3 = getChildAt(i2);
                    if (childAt3 instanceof z0) {
                        f4 = f2;
                        ((z0) childAt3).b(false, Math.max(f4, f3 - Math.abs(i2 - f5)) * e);
                    } else {
                        f4 = f2;
                    }
                    i2++;
                    f2 = f4;
                }
                super.dispatchDraw(canvas);
                return;
            default:
                swc swcVar = (swc) frameLayout;
                float e3 = swcVar.f.e(false, swcVar.d);
                double d2 = e3;
                TextView[] textViewArr = swcVar.c;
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
                ol.W1(e3 - j, rectF, rectF2, rectF3);
                paint.setColor(wtb.p1(0.1f, wtb.v0(wtb.Fi, rtbVar)));
                canvas.drawRoundRect(rectF3, ol.M(14.0f), ol.M(14.0f), paint);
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
                    childAt.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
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
                    childAt2.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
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

    public x0(swc swcVar, Context context, rtb rtbVar) {
        super(context);
        this.h = swcVar;
        this.f = rtbVar;
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Paint(1);
    }
}
