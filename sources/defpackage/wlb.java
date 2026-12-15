package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class wlb extends nwa {
    public final yl4 U;
    public final ScaleGestureDetector V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public float c0;
    public float d0;
    public float e0;
    public final xlb f0;

    public wlb(xlb xlbVar, Activity activity) {
        super(activity, null);
        this.f0 = xlbVar;
        this.b0 = false;
        this.U = new yl4(activity, new ulb(this));
        this.V = new ScaleGestureDetector(activity, new vlb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        xlb xlbVar = this.f0;
        float width = bitmap.getWidth() / xlbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = xlbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = xlbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(xlbVar.i0.getX() + xlbVar.r.getX(), xlbVar.i0.getY() + xlbVar.r.getY());
            try {
                Bitmap bitmap2 = textureView.getBitmap((int) (textureView.getWidth() / f), (int) (textureView.getHeight() / f));
                float f2 = 1.0f / width;
                canvas.scale(f2, f2);
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, new Paint(2));
                bitmap2.recycle();
            } catch (Exception unused) {
            }
            canvas.restore();
        }
        canvas.save();
        canvas.translate(xlbVar.r.getX(), xlbVar.r.getY());
        for (int i = 0; i < xlbVar.r.getChildCount(); i++) {
            View childAt = xlbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == xlbVar.i0) {
                    for (int i2 = 0; i2 < xlbVar.i0.getChildCount(); i2++) {
                        View childAt2 = xlbVar.i0.getChildAt(i2);
                        if (childAt2 != xlbVar.Y0 && childAt2 != xlbVar.C0 && childAt2.getVisibility() == 0) {
                            canvas.save();
                            canvas.translate(childAt2.getX(), childAt2.getY());
                            childAt2.draw(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    childAt.draw(canvas);
                }
                canvas.restore();
            }
        }
        canvas.restore();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wlb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.f0.L();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.W = false;
        xlb xlbVar = this.f0;
        qn2 qn2Var = xlbVar.J0;
        boolean z2 = true;
        if (qn2Var != null && qn2Var.e) {
            float y = xlbVar.J0.getY() + xlbVar.j0.getY() + xlbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + xlbVar.J0.getHeight()) || this.a0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.a0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            xlbVar.J0.a(false, true);
            xlbVar.m0(true);
        }
        if (this.a0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.a0 = false;
        }
        this.V.onTouchEvent(motionEvent);
        this.U.y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.W) {
            if (xlbVar.r.getTranslationY() > 0.0f) {
                if (xlbVar.L > 0.4f) {
                    xlbVar.p(true);
                } else {
                    xlbVar.c();
                }
            } else {
                iy4 iy4Var = xlbVar.N0;
                if (iy4Var != null && iy4Var.getTranslationY() > 0.0f && !xlbVar.M0) {
                    if (xlbVar.R1 || xlbVar.N0.getTranslationY() >= xlbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    xlbVar.d(z2);
                }
            }
            xlbVar.M0 = false;
            xlbVar.X = false;
            xlbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        xlb xlbVar = this.f0;
        return (height - xlbVar.r.getBottom()) + xlbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.f0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        xlb xlbVar = this.f0;
        return (height - xlbVar.c0) - xlbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        n7a n7aVar;
        p54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xlb xlbVar = this.f0;
        int i6 = xlbVar.a0;
        int measuredHeight2 = xlbVar.n0.getMeasuredHeight();
        if (xlbVar.W) {
            i6 = 0;
        }
        int i7 = xlbVar.T;
        int b = o4f.b((measuredWidth - i7) / 2, xlbVar.Z, (measuredWidth - xlbVar.b0) - i7);
        int i8 = xlbVar.T + b;
        if (xlbVar.W) {
            i5 = xlbVar.U;
        } else {
            int i9 = xlbVar.c0;
            int i10 = xlbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (xlbVar.K) {
                float f = xlbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = xlbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = xlbVar.U;
        }
        xlbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        xlbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        hlb hlbVar = xlbVar.E2;
        if (hlbVar != null) {
            hlbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        iy4 iy4Var = xlbVar.N0;
        if (iy4Var != null) {
            iy4Var.layout((measuredWidth - iy4Var.getMeasuredWidth()) / 2, 0, (xlbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        nlb nlbVar = xlbVar.d1;
        if (nlbVar != null && (emojiView = nlbVar.f.getEmojiView()) != null) {
            emojiView.layout(xlbVar.Z, (measuredHeight - xlbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - xlbVar.b0, measuredHeight - xlbVar.c0);
        }
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            p54 p54Var = blbVar.U1;
            if (p54Var != null) {
                p54Var.layout(xlbVar.Z, (measuredHeight - xlbVar.c0) - p54Var.getMeasuredHeight(), measuredWidth - xlbVar.b0, measuredHeight - xlbVar.c0);
            }
            kd9 kd9Var = xlbVar.w1.A1;
            if (kd9Var != null) {
                int i12 = xlbVar.Z;
                kd9Var.layout(i12, xlbVar.a0, kd9Var.getMeasuredWidth() + i12, xlbVar.w1.A1.getMeasuredHeight() + xlbVar.a0);
                if (xlbVar.w1.A1.getReactionsWindow() != null) {
                    n7aVar = xlbVar.w1.A1.getReactionsWindow().c;
                } else {
                    n7aVar = null;
                }
                if (n7aVar != null) {
                    int i13 = xlbVar.Z;
                    n7aVar.layout(i13, xlbVar.a0, n7aVar.getMeasuredWidth() + i13, n7aVar.getMeasuredHeight() + xlbVar.a0);
                }
            }
        }
        ilb ilbVar = xlbVar.s1;
        if (ilbVar != null) {
            ilbVar.e.setPadding(0, xlbVar.a0, 0, xlbVar.c0);
            xlbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            xlbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        jlb jlbVar = xlbVar.t1;
        if (jlbVar != null) {
            jlbVar.f.setPadding(0, xlbVar.a0, 0, xlbVar.c0);
            xlbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            xlbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof et3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof u21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xlb xlbVar = this.f0;
        int i7 = (size - xlbVar.Z) - xlbVar.b0;
        int i8 = xlbVar.a0;
        int i9 = xlbVar.c0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        xlbVar.V = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            xlbVar.T = i7;
            xlbVar.U = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            xlbVar.W = z;
        } else {
            xlbVar.W = false;
            xlbVar.U = ((size2 - M) - i9) - i8;
            xlbVar.T = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - xlbVar.U;
        if (xlbVar.W) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        xlbVar.V = Utilities.j(i12 - i4, bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (xlbVar.W) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        xlbVar.r.measure(View.MeasureSpec.makeMeasureSpec(xlbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(xlbVar.U + xlbVar.V, 1073741824));
        xlbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        hlb hlbVar = xlbVar.E2;
        if (hlbVar != null) {
            hlbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        iy4 iy4Var = xlbVar.N0;
        if (iy4Var != null) {
            iy4Var.measure(View.MeasureSpec.makeMeasureSpec(xlbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        nlb nlbVar = xlbVar.d1;
        if (nlbVar != null) {
            p54 emojiView = nlbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            p54 p54Var = blbVar.U1;
            if (p54Var != null) {
                p54Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(xlbVar.w1.U1.getLayoutParams().height, 1073741824));
            }
            kd9 kd9Var = xlbVar.w1.A1;
            if (kd9Var != null) {
                measureChild(kd9Var, i, i2);
                if (xlbVar.w1.A1.getReactionsWindow() != null) {
                    measureChild(xlbVar.w1.A1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof et3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof u21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = bm.M(340.0f);
                if (xlbVar.W) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        ilb ilbVar = xlbVar.s1;
        if (ilbVar != null) {
            ilbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            xlbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        jlb jlbVar = xlbVar.t1;
        if (jlbVar != null) {
            jlbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            xlbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
