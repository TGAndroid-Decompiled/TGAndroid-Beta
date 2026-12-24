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
public final class wnb extends oya {
    public final gm3 U;
    public final ScaleGestureDetector V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public float c0;
    public float d0;
    public float e0;
    public final xnb f0;

    public wnb(xnb xnbVar, Activity activity) {
        super(activity, null);
        this.f0 = xnbVar;
        this.b0 = false;
        this.U = new gm3(activity, new vnb(this));
        this.V = new ScaleGestureDetector(activity, new c18(this, (byte) 1));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        xnb xnbVar = this.f0;
        float width = bitmap.getWidth() / xnbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = xnbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = xnbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(xnbVar.i0.getX() + xnbVar.r.getX(), xnbVar.i0.getY() + xnbVar.r.getY());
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
        canvas.translate(xnbVar.r.getX(), xnbVar.r.getY());
        for (int i = 0; i < xnbVar.r.getChildCount(); i++) {
            View childAt = xnbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == xnbVar.i0) {
                    for (int i2 = 0; i2 < xnbVar.i0.getChildCount(); i2++) {
                        View childAt2 = xnbVar.i0.getChildAt(i2);
                        if (childAt2 != xnbVar.Y0 && childAt2 != xnbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wnb.dispatchDraw(android.graphics.Canvas):void");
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
        xnb xnbVar = this.f0;
        on2 on2Var = xnbVar.J0;
        boolean z2 = true;
        if (on2Var != null && on2Var.e) {
            float y = xnbVar.J0.getY() + xnbVar.j0.getY() + xnbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + xnbVar.J0.getHeight()) || this.a0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.a0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            xnbVar.J0.a(false, true);
            xnbVar.m0(true);
        }
        if (this.a0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.a0 = false;
        }
        this.V.onTouchEvent(motionEvent);
        this.U.P(motionEvent);
        if (motionEvent.getAction() == 1 && !this.W) {
            if (xnbVar.r.getTranslationY() > 0.0f) {
                if (xnbVar.L > 0.4f) {
                    xnbVar.p(true);
                } else {
                    xnbVar.c();
                }
            } else {
                oy4 oy4Var = xnbVar.N0;
                if (oy4Var != null && oy4Var.getTranslationY() > 0.0f && !xnbVar.M0) {
                    if (xnbVar.R1 || xnbVar.N0.getTranslationY() >= xnbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    xnbVar.d(z2);
                }
            }
            xnbVar.M0 = false;
            xnbVar.X = false;
            xnbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        xnb xnbVar = this.f0;
        return (height - xnbVar.r.getBottom()) + xnbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.f0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        xnb xnbVar = this.f0;
        return (height - xnbVar.c0) - xnbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        k9a k9aVar;
        n54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xnb xnbVar = this.f0;
        int i6 = xnbVar.a0;
        int measuredHeight2 = xnbVar.n0.getMeasuredHeight();
        if (xnbVar.W) {
            i6 = 0;
        }
        int i7 = xnbVar.T;
        int b = u7f.b((measuredWidth - i7) / 2, xnbVar.Z, (measuredWidth - xnbVar.b0) - i7);
        int i8 = xnbVar.T + b;
        if (xnbVar.W) {
            i5 = xnbVar.U;
        } else {
            int i9 = xnbVar.c0;
            int i10 = xnbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (xnbVar.K) {
                float f = xnbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = xnbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = xnbVar.U;
        }
        xnbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        xnbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        hnb hnbVar = xnbVar.E2;
        if (hnbVar != null) {
            hnbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        oy4 oy4Var = xnbVar.N0;
        if (oy4Var != null) {
            oy4Var.layout((measuredWidth - oy4Var.getMeasuredWidth()) / 2, 0, (xnbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        onb onbVar = xnbVar.d1;
        if (onbVar != null && (emojiView = onbVar.f.getEmojiView()) != null) {
            emojiView.layout(xnbVar.Z, (measuredHeight - xnbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - xnbVar.b0, measuredHeight - xnbVar.c0);
        }
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            n54 n54Var = bnbVar.W1;
            if (n54Var != null) {
                n54Var.layout(xnbVar.Z, (measuredHeight - xnbVar.c0) - n54Var.getMeasuredHeight(), measuredWidth - xnbVar.b0, measuredHeight - xnbVar.c0);
            }
            hf9 hf9Var = xnbVar.w1.C1;
            if (hf9Var != null) {
                int i12 = xnbVar.Z;
                hf9Var.layout(i12, xnbVar.a0, hf9Var.getMeasuredWidth() + i12, xnbVar.w1.C1.getMeasuredHeight() + xnbVar.a0);
                if (xnbVar.w1.C1.getReactionsWindow() != null) {
                    k9aVar = xnbVar.w1.C1.getReactionsWindow().c;
                } else {
                    k9aVar = null;
                }
                if (k9aVar != null) {
                    int i13 = xnbVar.Z;
                    k9aVar.layout(i13, xnbVar.a0, k9aVar.getMeasuredWidth() + i13, k9aVar.getMeasuredHeight() + xnbVar.a0);
                }
            }
        }
        inb inbVar = xnbVar.s1;
        if (inbVar != null) {
            inbVar.e.setPadding(0, xnbVar.a0, 0, xnbVar.c0);
            xnbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            xnbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        jnb jnbVar = xnbVar.t1;
        if (jnbVar != null) {
            jnbVar.f.setPadding(0, xnbVar.a0, 0, xnbVar.c0);
            xnbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            xnbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ht3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof r21) {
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
        xnb xnbVar = this.f0;
        int i7 = (size - xnbVar.Z) - xnbVar.b0;
        int i8 = xnbVar.a0;
        int i9 = xnbVar.c0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        xnbVar.V = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            xnbVar.T = i7;
            xnbVar.U = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            xnbVar.W = z;
        } else {
            xnbVar.W = false;
            xnbVar.U = ((size2 - M) - i9) - i8;
            xnbVar.T = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - xnbVar.U;
        if (xnbVar.W) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        xnbVar.V = Utilities.j(i12 - i4, bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (xnbVar.W) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        xnbVar.r.measure(View.MeasureSpec.makeMeasureSpec(xnbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(xnbVar.U + xnbVar.V, 1073741824));
        xnbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        hnb hnbVar = xnbVar.E2;
        if (hnbVar != null) {
            hnbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        oy4 oy4Var = xnbVar.N0;
        if (oy4Var != null) {
            oy4Var.measure(View.MeasureSpec.makeMeasureSpec(xnbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        onb onbVar = xnbVar.d1;
        if (onbVar != null) {
            n54 emojiView = onbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            n54 n54Var = bnbVar.W1;
            if (n54Var != null) {
                n54Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(xnbVar.w1.W1.getLayoutParams().height, 1073741824));
            }
            hf9 hf9Var = xnbVar.w1.C1;
            if (hf9Var != null) {
                measureChild(hf9Var, i, i2);
                if (xnbVar.w1.C1.getReactionsWindow() != null) {
                    measureChild(xnbVar.w1.C1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof ht3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof r21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = bm.M(340.0f);
                if (xnbVar.W) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        inb inbVar = xnbVar.s1;
        if (inbVar != null) {
            inbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            xnbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        jnb jnbVar = xnbVar.t1;
        if (jnbVar != null) {
            jnbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            xnbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
