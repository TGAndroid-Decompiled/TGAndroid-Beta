package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class x79 extends View {
    public final byte a;
    public final Object b;

    public x79(Context context, h8c h8cVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, h8cVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(l8c.Ql, l8c.t5, l8c.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(cn.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                svb svbVar = (svb) this.b;
                canvas.translate(svbVar.g1.getX() + svbVar.p0.getX(), svbVar.g1.getY() + svbVar.p0.getY());
                jvb jvbVar = svbVar.g1;
                jvbVar.k(canvas, jvbVar.getBounds(), svbVar.g1.getOver2Alpha());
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
            case 6:
                super.draw(canvas);
                jxa jxaVar = (jxa) this.b;
                ro0 ro0Var = jxaVar.P2;
                ro0Var.setBounds(0, (getMeasuredHeight() - jxaVar.A2.d) - cn.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                ro0Var.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 3:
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
            case 3:
                super.onDetachedFromWindow();
                ((CheckBoxBase) this.b).l = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x79.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                nia niaVar = (nia) this.b;
                int[] iArr = niaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = niaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                cn.a2(niaVar.c, rect, niaVar.M, niaVar.e);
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
            case 3:
                setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(24.0f));
                return;
            case 4:
            case 5:
            case 6:
            case 8:
            case 13:
            default:
                super.onMeasure(i, i2);
                return;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((gxa) obj).O.D1.R, 1073741824));
                return;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((s3b) obj).getMeasuredHeight());
                return;
            case 10:
                djb djbVar = (djb) obj;
                if (djbVar.L) {
                    i3 = (djbVar.x0().getMeasuredHeight() + djbVar.M) - cn.M(16.0f);
                } else {
                    int M = cn.M(140.0f) + djbVar.M;
                    if (cn.M(24.0f) + djbVar.H.getMeasuredHeight() > M) {
                        i3 = cn.M(24.0f) + djbVar.H.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                amb ambVar = (amb) obj;
                imb imbVar = ambVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - cn.M(4.0f);
                int i6 = imbVar.r3;
                if (i6 > 0) {
                    i4 = cn.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(cn.M(4.0f) + ((ambVar.b() - 1) * size2), imbVar.i3 * size2)));
                imbVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(40.0f), 1073741824));
                return;
            case 14:
                d2c d2cVar = (d2c) obj;
                if (d2cVar.L) {
                    i5 = (d2cVar.x0().getMeasuredHeight() + d2cVar.M) - cn.M(16.0f);
                } else {
                    int M2 = cn.M(140.0f) + d2cVar.M;
                    if (cn.M(24.0f) + d2cVar.H.getMeasuredHeight() > M2) {
                        i5 = cn.M(24.0f) + d2cVar.H.getMeasuredHeight();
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
            case 15:
                super.setAlpha(f);
                View view2 = ((qkc) obj).fragmentView;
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
            case 8:
                super.setTranslationX(f);
                invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public x79(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
