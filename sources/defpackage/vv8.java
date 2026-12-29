package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.y;
public final class vv8 extends View {
    public final byte a;
    public final Object b;

    public vv8(Context context, ule uleVar) {
        super(context);
        this.a = (byte) 4;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, uleVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(yle.Ql, yle.t5, yle.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(nm.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 14:
                canvas.save();
                rlb rlbVar = (rlb) this.b;
                canvas.translate(rlbVar.g1.getX() + rlbVar.p0.getX(), rlbVar.g1.getY() + rlbVar.p0.getY());
                ilb ilbVar = rlbVar.g1;
                ilbVar.k(canvas, ilbVar.getBounds(), rlbVar.g1.getOver2Alpha());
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
            case 7:
                super.draw(canvas);
                noa noaVar = (noa) this.b;
                rn0 rn0Var = noaVar.P2;
                rn0Var.setBounds(0, (getMeasuredHeight() - noaVar.A2.d) - nm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                rn0Var.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 4:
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
            case 4:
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vv8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                gaa gaaVar = (gaa) this.b;
                int[] iArr = gaaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = gaaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                nm.a2(gaaVar.c, rect, gaaVar.M, gaaVar.e);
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
        byte b = this.a;
        int i5 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M = nm.M(64.0f);
                    if (nm.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M) {
                        M = premiumPreviewFragment.Y.getMeasuredHeight() + nm.M(8.0f);
                    }
                    premiumPreviewFragment.c0 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.c0, 1073741824));
                return;
            case 4:
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(24.0f));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((koa) obj).O.D1.R, 1073741824));
                return;
            case 10:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((fua) obj).getMeasuredHeight());
                return;
            case 11:
                l9b l9bVar = (l9b) obj;
                if (l9bVar.L) {
                    i3 = (l9bVar.x0().getMeasuredHeight() + l9bVar.M) - nm.M(16.0f);
                } else {
                    int M2 = nm.M(140.0f) + l9bVar.M;
                    if (nm.M(24.0f) + l9bVar.H.getMeasuredHeight() > M2) {
                        i3 = nm.M(24.0f) + l9bVar.H.getMeasuredHeight();
                    } else {
                        i3 = M2;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 12:
                ecb ecbVar = (ecb) obj;
                mcb mcbVar = ecbVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - nm.M(4.0f);
                int i6 = mcbVar.r3;
                if (i6 > 0) {
                    i5 = nm.M(4.0f) + i6;
                }
                int max = Math.max(i5, (int) (size - Math.min(nm.M(4.0f) + ((ecbVar.b() - 1) * size2), mcbVar.i3 * size2)));
                mcbVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 13:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(40.0f), 1073741824));
                return;
            case 15:
                wfe wfeVar = (wfe) obj;
                if (wfeVar.L) {
                    i4 = (wfeVar.x0().getMeasuredHeight() + wfeVar.M) - nm.M(16.0f);
                } else {
                    int M3 = nm.M(140.0f) + wfeVar.M;
                    if (nm.M(24.0f) + wfeVar.H.getMeasuredHeight() > M3) {
                        i4 = nm.M(24.0f) + wfeVar.H.getMeasuredHeight();
                    } else {
                        i4 = M3;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i4 - 0.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 16:
                super.setAlpha(f);
                View view2 = ((xxe) obj).fragmentView;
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
            case 9:
                super.setTranslationX(f);
                invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public vv8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
