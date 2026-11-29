package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
public final class w72 extends View {
    public final byte a;

    public w72(Context context, byte b) {
        super(context);
        this.a = b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i = 0;
        float f = 0.0f;
        switch (this.a) {
            case 14:
                if (!nd6.a0) {
                    f = hm.L(20.0f);
                }
                float f2 = f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (nd6.a0) {
                    i = hm.L(20.0f);
                }
                canvas.drawLine(f2, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
                return;
            case 15:
                if (!nd6.a0) {
                    f = hm.L(20.0f);
                }
                float f3 = f;
                float measuredHeight2 = getMeasuredHeight() - 1;
                int measuredWidth2 = getMeasuredWidth();
                if (nd6.a0) {
                    i = hm.L(20.0f);
                }
                canvas.drawLine(f3, measuredHeight2, measuredWidth2 - i, getMeasuredHeight() - 1, brb.j0);
                return;
            case 16:
                if (!nd6.a0) {
                    f = hm.L(20.0f);
                }
                float f4 = f;
                float measuredHeight3 = getMeasuredHeight() - 1;
                int measuredWidth3 = getMeasuredWidth();
                if (nd6.a0) {
                    i = hm.L(20.0f);
                }
                canvas.drawLine(f4, measuredHeight3, measuredWidth3 - i, getMeasuredHeight() - 1, brb.j0);
                return;
            case 17:
                if (!nd6.a0) {
                    f = hm.L(20.0f);
                }
                float f5 = f;
                float measuredHeight4 = getMeasuredHeight() - 1;
                int measuredWidth4 = getMeasuredWidth();
                if (nd6.a0) {
                    i = hm.L(20.0f);
                }
                canvas.drawLine(f5, measuredHeight4, measuredWidth4 - i, getMeasuredHeight() - 1, brb.j0);
                return;
            case 27:
                super.onDraw(canvas);
                canvas.drawLine(0.0f, hm.L(14.0f), 2.0f, getMeasuredHeight() - hm.L(14.0f), brb.j0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        float f2 = 8.0f;
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(6.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (hm.q.y * 0.4f), 1073741824));
                return;
            case 3:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(300.0f), 1073741824));
                return;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(60.0f), 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), 1073741824));
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(4.0f), 1073741824));
                return;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(81.0f), 1073741824));
                return;
            case 8:
                Point point = hm.q;
                int i3 = point.x;
                int i4 = point.y;
                if (i3 < i4) {
                    z = true;
                } else {
                    z = false;
                }
                float f3 = i4;
                if (z) {
                    f = 0.56f;
                } else {
                    f = 0.3f;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f3 * f), 1073741824));
                return;
            case 9:
                if (db5.u5) {
                    f2 = 0.0f;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(f2), 1073741824));
                return;
            case 10:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(5.0f), 1073741824));
                return;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(16.0f), 1073741824));
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), 1073741824));
                return;
            case 13:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(8.0f), 1073741824));
                return;
            case 14:
            case 15:
            case 16:
            case 17:
            case 27:
            default:
                super.onMeasure(i, i2);
                return;
            case 18:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(12.0f), 1073741824));
                return;
            case 19:
                setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(36.0f));
                return;
            case 20:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(68.0f), 1073741824));
                return;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(7.33f), 1073741824));
                return;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(16.0f), 1073741824));
                return;
            case 23:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), 1073741824));
                return;
            case 24:
                super.onMeasure(i, i2);
                setPivotX(getMeasuredWidth() / 2);
                setPivotY(getMeasuredHeight());
                return;
            case 25:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), 1073741824));
                return;
            case 26:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), 1073741824));
                return;
            case 28:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(4.0f), 1073741824));
                return;
        }
    }
}
