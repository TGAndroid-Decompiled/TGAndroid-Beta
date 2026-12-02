package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class yv8 extends View {
    public final byte a;
    public final Object b;

    public yv8(Context context, stb stbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, stbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(xtb.Yl, xtb.z5, xtb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(ol.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 12:
                canvas.save();
                ohb ohbVar = (ohb) this.b;
                canvas.translate(ohbVar.d1.getX() + ohbVar.m0.getX(), ohbVar.d1.getY() + ohbVar.m0.getY());
                ehb ehbVar = ohbVar.d1;
                ehbVar.k(canvas, ehbVar.getBounds(), ohbVar.d1.getOver2Alpha());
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
                zja zjaVar = (zja) this.b;
                om0 om0Var = zjaVar.M2;
                om0Var.setBounds(0, (getMeasuredHeight() - zjaVar.x2.d) - ol.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                n5a n5aVar = (n5a) this.b;
                int[] iArr = n5aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = n5aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                ol.X1(n5aVar.c, rect, n5aVar.J, n5aVar.e);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((wja) obj).L.A1.R, 1073741824));
                return;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((nqa) obj).getMeasuredHeight());
                return;
            case 9:
                f5b f5bVar = (f5b) obj;
                if (f5bVar.I) {
                    i3 = (f5bVar.p0().getMeasuredHeight() + f5bVar.J) - ol.M(16.0f);
                } else {
                    int M = ol.M(140.0f) + f5bVar.J;
                    if (ol.M(24.0f) + f5bVar.E.getMeasuredHeight() > M) {
                        i3 = ol.M(24.0f) + f5bVar.E.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 10:
                f8b f8bVar = (f8b) obj;
                n8b n8bVar = f8bVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - ol.M(4.0f);
                int i6 = n8bVar.o3;
                if (i6 > 0) {
                    i4 = ol.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(ol.M(4.0f) + ((f8bVar.b() - 1) * size2), n8bVar.f3 * size2)));
                n8bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(40.0f), 1073741824));
                return;
            case 13:
                pnb pnbVar = (pnb) obj;
                if (pnbVar.I) {
                    i5 = (pnbVar.p0().getMeasuredHeight() + pnbVar.J) - ol.M(16.0f);
                } else {
                    int M2 = ol.M(140.0f) + pnbVar.J;
                    if (ol.M(24.0f) + pnbVar.E.getMeasuredHeight() > M2) {
                        i5 = ol.M(24.0f) + pnbVar.E.getMeasuredHeight();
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
                View view2 = ((r5c) obj).fragmentView;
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

    public yv8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
