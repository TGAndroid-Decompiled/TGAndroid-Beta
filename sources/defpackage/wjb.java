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
public final class wjb extends zua {
    public final yd3 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final xjb i0;

    public wjb(xjb xjbVar, Activity activity) {
        super(activity, null);
        this.i0 = xjbVar;
        this.e0 = false;
        this.a0 = new yd3(activity, new ujb(this));
        this.b0 = new ScaleGestureDetector(activity, new vjb(this));
    }

    public final void Q(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        xjb xjbVar = this.i0;
        float width = bitmap.getWidth() / xjbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = xjbVar.b1.getTextureView();
        if (textureView == null) {
            textureView = xjbVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(xjbVar.l0.getX() + xjbVar.r.getX(), xjbVar.l0.getY() + xjbVar.r.getY());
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
        canvas.translate(xjbVar.r.getX(), xjbVar.r.getY());
        for (int i = 0; i < xjbVar.r.getChildCount(); i++) {
            View childAt = xjbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == xjbVar.l0) {
                    for (int i2 = 0; i2 < xjbVar.l0.getChildCount(); i2++) {
                        View childAt2 = xjbVar.l0.getChildAt(i2);
                        if (childAt2 != xjbVar.b1 && childAt2 != xjbVar.F0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wjb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.i0.L();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.c0 = false;
        xjb xjbVar = this.i0;
        ym2 ym2Var = xjbVar.M0;
        boolean z2 = true;
        if (ym2Var != null && ym2Var.e) {
            float y = xjbVar.M0.getY() + xjbVar.m0.getY() + xjbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + xjbVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            xjbVar.M0.a(false, true);
            xjbVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.x0(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (xjbVar.r.getTranslationY() > 0.0f) {
                if (xjbVar.O > 0.4f) {
                    xjbVar.p(true);
                } else {
                    xjbVar.c();
                }
            } else {
                jz4 jz4Var = xjbVar.Q0;
                if (jz4Var != null && jz4Var.getTranslationY() > 0.0f && !xjbVar.P0) {
                    if (xjbVar.U1 || xjbVar.Q0.getTranslationY() >= xjbVar.Q0.getPadding()) {
                        z2 = false;
                    }
                    xjbVar.d(z2);
                }
            }
            xjbVar.P0 = false;
            xjbVar.a0 = false;
            xjbVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        xjb xjbVar = this.i0;
        return (height - xjbVar.r.getBottom()) + xjbVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        xjb xjbVar = this.i0;
        return (height - xjbVar.f0) - xjbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        u6a u6aVar;
        t54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xjb xjbVar = this.i0;
        int i6 = xjbVar.d0;
        int measuredHeight2 = xjbVar.q0.getMeasuredHeight();
        if (xjbVar.Z) {
            i6 = 0;
        }
        int i7 = xjbVar.W;
        int b = trh.b((measuredWidth - i7) / 2, xjbVar.c0, (measuredWidth - xjbVar.e0) - i7);
        int i8 = xjbVar.W + b;
        if (xjbVar.Z) {
            i5 = xjbVar.X;
        } else {
            int i9 = xjbVar.f0;
            int i10 = xjbVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (xjbVar.N) {
                float f = xjbVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = xjbVar.X;
                }
            }
            if (i11 - i6 >= nm.M(40.0f)) {
                i6 = i11;
            }
            i5 = xjbVar.X;
        }
        xjbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        xjbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        hjb hjbVar = xjbVar.H2;
        if (hjbVar != null) {
            hjbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        jz4 jz4Var = xjbVar.Q0;
        if (jz4Var != null) {
            jz4Var.layout((measuredWidth - jz4Var.getMeasuredWidth()) / 2, 0, (xjbVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        njb njbVar = xjbVar.g1;
        if (njbVar != null && (emojiView = njbVar.f.getEmojiView()) != null) {
            emojiView.layout(xjbVar.c0, (measuredHeight - xjbVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - xjbVar.e0, measuredHeight - xjbVar.f0);
        }
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            t54 t54Var = bjbVar.Z1;
            if (t54Var != null) {
                t54Var.layout(xjbVar.c0, (measuredHeight - xjbVar.f0) - t54Var.getMeasuredHeight(), measuredWidth - xjbVar.e0, measuredHeight - xjbVar.f0);
            }
            vc9 vc9Var = xjbVar.z1.F1;
            if (vc9Var != null) {
                int i12 = xjbVar.c0;
                vc9Var.layout(i12, xjbVar.d0, vc9Var.getMeasuredWidth() + i12, xjbVar.z1.F1.getMeasuredHeight() + xjbVar.d0);
                if (xjbVar.z1.F1.getReactionsWindow() != null) {
                    u6aVar = xjbVar.z1.F1.getReactionsWindow().c;
                } else {
                    u6aVar = null;
                }
                if (u6aVar != null) {
                    int i13 = xjbVar.c0;
                    u6aVar.layout(i13, xjbVar.d0, u6aVar.getMeasuredWidth() + i13, u6aVar.getMeasuredHeight() + xjbVar.d0);
                }
            }
        }
        ijb ijbVar = xjbVar.v1;
        if (ijbVar != null) {
            ijbVar.e.setPadding(0, xjbVar.d0, 0, xjbVar.f0);
            xjbVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            xjbVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        jjb jjbVar = xjbVar.w1;
        if (jjbVar != null) {
            jjbVar.f.setPadding(0, xjbVar.d0, 0, xjbVar.f0);
            xjbVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            xjbVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof tt3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof e31) {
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
        xjb xjbVar = this.i0;
        int i7 = (size - xjbVar.c0) - xjbVar.e0;
        int i8 = xjbVar.d0;
        int i9 = xjbVar.f0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = nm.M(48.0f);
        xjbVar.Y = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            xjbVar.W = i7;
            xjbVar.X = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            xjbVar.Z = z;
        } else {
            xjbVar.Z = false;
            xjbVar.X = ((size2 - M) - i9) - i8;
            xjbVar.W = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - xjbVar.X;
        if (xjbVar.Z) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        xjbVar.Y = Utilities.j(i12 - i4, nm.M(68.0f), nm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (xjbVar.Z) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        xjbVar.r.measure(View.MeasureSpec.makeMeasureSpec(xjbVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(xjbVar.X + xjbVar.Y, 1073741824));
        xjbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        hjb hjbVar = xjbVar.H2;
        if (hjbVar != null) {
            hjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        jz4 jz4Var = xjbVar.Q0;
        if (jz4Var != null) {
            jz4Var.measure(View.MeasureSpec.makeMeasureSpec(xjbVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        njb njbVar = xjbVar.g1;
        if (njbVar != null) {
            t54 emojiView = njbVar.f.getEmojiView();
            J();
            nm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            t54 t54Var = bjbVar.Z1;
            if (t54Var != null) {
                t54Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(xjbVar.z1.Z1.getLayoutParams().height, 1073741824));
            }
            vc9 vc9Var = xjbVar.z1.F1;
            if (vc9Var != null) {
                measureChild(vc9Var, i, i2);
                if (xjbVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(xjbVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof tt3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof e31) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = nm.M(340.0f);
                if (xjbVar.Z) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        ijb ijbVar = xjbVar.v1;
        if (ijbVar != null) {
            ijbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            xjbVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        jjb jjbVar = xjbVar.w1;
        if (jjbVar != null) {
            jjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            xjbVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
