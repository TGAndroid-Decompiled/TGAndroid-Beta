package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class xv8 extends View {
    public final byte a;
    public final Object b;

    public xv8(Context context, rtb rtbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, rtbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(wtb.Yl, wtb.z5, wtb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(ol.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 12:
                canvas.save();
                nhb nhbVar = (nhb) this.b;
                canvas.translate(nhbVar.d1.getX() + nhbVar.m0.getX(), nhbVar.d1.getY() + nhbVar.m0.getY());
                dhb dhbVar = nhbVar.d1;
                dhbVar.k(canvas, dhbVar.getBounds(), nhbVar.d1.getOver2Alpha());
                canvas.restore();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                super.draw(canvas);
                yja yjaVar = (yja) this.b;
                om0 om0Var = yjaVar.M2;
                om0Var.setBounds(0, (getMeasuredHeight() - yjaVar.x2.d) - ol.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                om0Var.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 2:
                super.onAttachedToWindow();
                ((CheckBoxBase) this.b).l = true;
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 2:
                super.onDetachedFromWindow();
                ((CheckBoxBase) this.b).l = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                m5a m5aVar = (m5a) this.b;
                int[] iArr = m5aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = m5aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                ol.X1(m5aVar.c, rect, m5aVar.J, m5aVar.e);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(24.0f));
                return;
            case 3:
            case 4:
            case 5:
            case 7:
            case 12:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((vja) obj).L.A1.R, 1073741824));
                return;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((mqa) obj).getMeasuredHeight());
                return;
            case 9:
                e5b e5bVar = (e5b) obj;
                if (e5bVar.I) {
                    i3 = (e5bVar.p0().getMeasuredHeight() + e5bVar.J) - ol.M(16.0f);
                } else {
                    int M = ol.M(140.0f) + e5bVar.J;
                    if (ol.M(24.0f) + e5bVar.E.getMeasuredHeight() > M) {
                        i3 = ol.M(24.0f) + e5bVar.E.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 10:
                e8b e8bVar = (e8b) obj;
                m8b m8bVar = e8bVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - ol.M(4.0f);
                int i6 = m8bVar.o3;
                if (i6 > 0) {
                    i4 = ol.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(ol.M(4.0f) + ((e8bVar.b() - 1) * size2), m8bVar.f3 * size2)));
                m8bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(40.0f), 1073741824));
                return;
            case 13:
                onb onbVar = (onb) obj;
                if (onbVar.I) {
                    i5 = (onbVar.p0().getMeasuredHeight() + onbVar.J) - ol.M(16.0f);
                } else {
                    int M2 = ol.M(140.0f) + onbVar.J;
                    if (ol.M(24.0f) + onbVar.E.getMeasuredHeight() > M2) {
                        i5 = ol.M(24.0f) + onbVar.E.getMeasuredHeight();
                    } else {
                        i5 = M2;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i5 - 0.0f), 1073741824));
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 14:
                super.setAlpha(f);
                View view2 = ((q5c) obj).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 7:
                super.setTranslationX(f);
                invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public xv8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
