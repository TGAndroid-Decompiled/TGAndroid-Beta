package org.telegram.ui;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.UndoView;
public final class w extends FrameLayout {
    public final PhotoViewer a;

    public w(PhotoViewer photoViewer, Activity activity) {
        super(activity);
        this.a = photoViewer;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        yv1 yv1Var = this.a.n4;
        if (yv1Var != null) {
            yv1Var.o6();
            UndoView undoView = yv1Var.R3;
            if (undoView != null && undoView.getVisibility() == 0) {
                canvas.save();
                View view = (View) undoView.getParent();
                canvas.clipRect(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                canvas.translate(undoView.getX(), undoView.getY());
                undoView.draw(canvas);
                canvas.restore();
                invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.r && photoViewer.g2 != 1 && photoViewer.v1 && photoViewer.J2 != null && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 0 && (keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25)) {
            photoViewer.J2.B0(1.0f);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            PhotoViewer photoViewer = this.a;
            if (photoViewer.U.w()) {
                photoViewer.U.e(false);
            }
            if (photoViewer.L0()) {
                photoViewer.y(true);
                return false;
            } else if (oy2.e().E) {
                oy2.e().c();
                return false;
            } else {
                PhotoViewer.s0().A(true, false);
                return true;
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.w.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void draw(Canvas canvas) {
        Drawable[] drawableArr = PhotoViewer.m9;
        super.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        try {
            return super.drawChild(canvas, view, j);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        PhotoViewer photoViewer = this.a;
        photoViewer.E4.H();
        photoViewer.D4.H();
        photoViewer.F4.H();
        photoViewer.U5 = true;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PhotoViewer photoViewer = this.a;
        photoViewer.E4.J();
        photoViewer.D4.J();
        photoViewer.F4.J();
        photoViewer.U5 = false;
        photoViewer.V5 = false;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.w.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.a.e && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        PhotoViewer photoViewer = this.a;
        photoViewer.l0.layout(getPaddingLeft(), 0, photoViewer.l0.getMeasuredWidth() + getPaddingLeft(), photoViewer.l0.getMeasuredHeight());
        photoViewer.i0.layout(getPaddingLeft(), 0, photoViewer.i0.getMeasuredWidth() + getPaddingLeft(), photoViewer.i0.getMeasuredHeight());
        photoViewer.n0.layout(getPaddingLeft(), photoViewer.i0.getMeasuredHeight(), photoViewer.n0.getMeasuredWidth(), photoViewer.n0.getMeasuredHeight() + photoViewer.i0.getMeasuredHeight());
        photoViewer.V5 = true;
        if (z) {
            if (!photoViewer.W5) {
                float A1 = photoViewer.A1(true);
                photoViewer.c6 = A1;
                photoViewer.Z5 = 0.0f;
                photoViewer.a6 = 0.0f;
                photoViewer.K2(A1);
            }
            CheckBox checkBox = photoViewer.R0;
            if (checkBox != null) {
                checkBox.post(new zh8(this, (byte) 15));
            }
        }
        if (photoViewer.W5) {
            photoViewer.X1();
            photoViewer.W5 = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.s && nm.y) {
            int i3 = nm.q.y;
            if (size2 > i3) {
                size2 = i3;
            }
            size2 += nm.m;
        }
        setMeasuredDimension(size, size2);
        int i4 = size2 - photoViewer.w2.bottom;
        int paddingRight = size - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i4 - getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = photoViewer.l0.getLayoutParams();
        photoViewer.l0.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(layoutParams.height, Integer.MIN_VALUE));
        photoViewer.i0.measure(View.MeasureSpec.makeMeasureSpec(paddingRight, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        photoViewer.n0.measure(View.MeasureSpec.makeMeasureSpec(paddingRight, 1073741824), View.MeasureSpec.makeMeasureSpec(photoViewer.o0, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.e && photoViewer.i1(motionEvent)) {
            return true;
        }
        return false;
    }
}
