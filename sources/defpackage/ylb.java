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
public final class ylb extends pwa {
    public final yl4 U;
    public final ScaleGestureDetector V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public float c0;
    public float d0;
    public float e0;
    public final zlb f0;

    public ylb(zlb zlbVar, Activity activity) {
        super(activity, null);
        this.f0 = zlbVar;
        this.b0 = false;
        this.U = new yl4(activity, new wlb(this));
        this.V = new ScaleGestureDetector(activity, new xlb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        zlb zlbVar = this.f0;
        float width = bitmap.getWidth() / zlbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = zlbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = zlbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(zlbVar.i0.getX() + zlbVar.r.getX(), zlbVar.i0.getY() + zlbVar.r.getY());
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
        canvas.translate(zlbVar.r.getX(), zlbVar.r.getY());
        for (int i = 0; i < zlbVar.r.getChildCount(); i++) {
            View childAt = zlbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == zlbVar.i0) {
                    for (int i2 = 0; i2 < zlbVar.i0.getChildCount(); i2++) {
                        View childAt2 = zlbVar.i0.getChildAt(i2);
                        if (childAt2 != zlbVar.Y0 && childAt2 != zlbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ylb.dispatchDraw(android.graphics.Canvas):void");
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
        zlb zlbVar = this.f0;
        qn2 qn2Var = zlbVar.J0;
        boolean z2 = true;
        if (qn2Var != null && qn2Var.e) {
            float y = zlbVar.J0.getY() + zlbVar.j0.getY() + zlbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + zlbVar.J0.getHeight()) || this.a0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.a0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            zlbVar.J0.a(false, true);
            zlbVar.m0(true);
        }
        if (this.a0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.a0 = false;
        }
        this.V.onTouchEvent(motionEvent);
        this.U.y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.W) {
            if (zlbVar.r.getTranslationY() > 0.0f) {
                if (zlbVar.L > 0.4f) {
                    zlbVar.p(true);
                } else {
                    zlbVar.c();
                }
            } else {
                ky4 ky4Var = zlbVar.N0;
                if (ky4Var != null && ky4Var.getTranslationY() > 0.0f && !zlbVar.M0) {
                    if (zlbVar.R1 || zlbVar.N0.getTranslationY() >= zlbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    zlbVar.d(z2);
                }
            }
            zlbVar.M0 = false;
            zlbVar.X = false;
            zlbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        zlb zlbVar = this.f0;
        return (height - zlbVar.r.getBottom()) + zlbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.f0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        zlb zlbVar = this.f0;
        return (height - zlbVar.c0) - zlbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        p7a p7aVar;
        p54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        zlb zlbVar = this.f0;
        int i6 = zlbVar.a0;
        int measuredHeight2 = zlbVar.n0.getMeasuredHeight();
        if (zlbVar.W) {
            i6 = 0;
        }
        int i7 = zlbVar.T;
        int b = q4f.b((measuredWidth - i7) / 2, zlbVar.Z, (measuredWidth - zlbVar.b0) - i7);
        int i8 = zlbVar.T + b;
        if (zlbVar.W) {
            i5 = zlbVar.U;
        } else {
            int i9 = zlbVar.c0;
            int i10 = zlbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (zlbVar.K) {
                float f = zlbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = zlbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = zlbVar.U;
        }
        zlbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        zlbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        jlb jlbVar = zlbVar.E2;
        if (jlbVar != null) {
            jlbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        ky4 ky4Var = zlbVar.N0;
        if (ky4Var != null) {
            ky4Var.layout((measuredWidth - ky4Var.getMeasuredWidth()) / 2, 0, (zlbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        plb plbVar = zlbVar.d1;
        if (plbVar != null && (emojiView = plbVar.f.getEmojiView()) != null) {
            emojiView.layout(zlbVar.Z, (measuredHeight - zlbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - zlbVar.b0, measuredHeight - zlbVar.c0);
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            p54 p54Var = dlbVar.U1;
            if (p54Var != null) {
                p54Var.layout(zlbVar.Z, (measuredHeight - zlbVar.c0) - p54Var.getMeasuredHeight(), measuredWidth - zlbVar.b0, measuredHeight - zlbVar.c0);
            }
            md9 md9Var = zlbVar.w1.A1;
            if (md9Var != null) {
                int i12 = zlbVar.Z;
                md9Var.layout(i12, zlbVar.a0, md9Var.getMeasuredWidth() + i12, zlbVar.w1.A1.getMeasuredHeight() + zlbVar.a0);
                if (zlbVar.w1.A1.getReactionsWindow() != null) {
                    p7aVar = zlbVar.w1.A1.getReactionsWindow().c;
                } else {
                    p7aVar = null;
                }
                if (p7aVar != null) {
                    int i13 = zlbVar.Z;
                    p7aVar.layout(i13, zlbVar.a0, p7aVar.getMeasuredWidth() + i13, p7aVar.getMeasuredHeight() + zlbVar.a0);
                }
            }
        }
        klb klbVar = zlbVar.s1;
        if (klbVar != null) {
            klbVar.e.setPadding(0, zlbVar.a0, 0, zlbVar.c0);
            zlbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            zlbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        llb llbVar = zlbVar.t1;
        if (llbVar != null) {
            llbVar.f.setPadding(0, zlbVar.a0, 0, zlbVar.c0);
            zlbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            zlbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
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
        zlb zlbVar = this.f0;
        int i7 = (size - zlbVar.Z) - zlbVar.b0;
        int i8 = zlbVar.a0;
        int i9 = zlbVar.c0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        zlbVar.V = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            zlbVar.T = i7;
            zlbVar.U = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            zlbVar.W = z;
        } else {
            zlbVar.W = false;
            zlbVar.U = ((size2 - M) - i9) - i8;
            zlbVar.T = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - zlbVar.U;
        if (zlbVar.W) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        zlbVar.V = Utilities.j(i12 - i4, bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (zlbVar.W) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        zlbVar.r.measure(View.MeasureSpec.makeMeasureSpec(zlbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(zlbVar.U + zlbVar.V, 1073741824));
        zlbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        jlb jlbVar = zlbVar.E2;
        if (jlbVar != null) {
            jlbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        ky4 ky4Var = zlbVar.N0;
        if (ky4Var != null) {
            ky4Var.measure(View.MeasureSpec.makeMeasureSpec(zlbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        plb plbVar = zlbVar.d1;
        if (plbVar != null) {
            p54 emojiView = plbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            p54 p54Var = dlbVar.U1;
            if (p54Var != null) {
                p54Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(zlbVar.w1.U1.getLayoutParams().height, 1073741824));
            }
            md9 md9Var = zlbVar.w1.A1;
            if (md9Var != null) {
                measureChild(md9Var, i, i2);
                if (zlbVar.w1.A1.getReactionsWindow() != null) {
                    measureChild(zlbVar.w1.A1.getReactionsWindow().c, i, i2);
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
                if (zlbVar.W) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        klb klbVar = zlbVar.s1;
        if (klbVar != null) {
            klbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            zlbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        llb llbVar = zlbVar.t1;
        if (llbVar != null) {
            llbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            zlbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
