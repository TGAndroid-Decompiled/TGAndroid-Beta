package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.Components.s;
import org.telegram.ui.PhotoViewer;
public final class z8c extends LinearLayout {
    public final byte a;
    public Object b;

    public z8c(ContextThemeWrapper contextThemeWrapper, final cr8 cr8Var) {
        super(contextThemeWrapper);
        this.a = (byte) 17;
        this.b = r1;
        setOrientation(1);
        c8 c = t7.c(false, false, this, 2131232384, xo6.M0(2131744713, null), false, null);
        c.d(-328966, -328966);
        c.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                cr8 cr8Var2 = cr8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = cr8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.i9;
                        photoViewer.z(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = cr8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.i9;
                        photoViewer2.z(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = cr8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.i9;
                        photoViewer3.z(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = cr8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.i9;
                        photoViewer4.z(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = cr8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.i9;
                        photoViewer5.z(true, true, 2.0f);
                        return;
                }
            }
        });
        c.setSelectorColor(268435455);
        c8 c2 = t7.c(false, false, this, 2131232388, xo6.M0(2131744716, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                cr8 cr8Var2 = cr8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = cr8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.i9;
                        photoViewer.z(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = cr8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.i9;
                        photoViewer2.z(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = cr8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.i9;
                        photoViewer3.z(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = cr8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.i9;
                        photoViewer4.z(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = cr8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.i9;
                        photoViewer5.z(true, true, 2.0f);
                        return;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8 c3 = t7.c(false, false, this, 2131232387, xo6.M0(2131744717, null), false, null);
        c3.d(-328966, -328966);
        c3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                cr8 cr8Var2 = cr8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = cr8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.i9;
                        photoViewer.z(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = cr8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.i9;
                        photoViewer2.z(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = cr8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.i9;
                        photoViewer3.z(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = cr8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.i9;
                        photoViewer4.z(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = cr8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.i9;
                        photoViewer5.z(true, true, 2.0f);
                        return;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8 c4 = t7.c(false, false, this, 2131232385, xo6.M0(2131744720, null), false, null);
        c4.d(-328966, -328966);
        c4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                cr8 cr8Var2 = cr8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = cr8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.i9;
                        photoViewer.z(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = cr8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.i9;
                        photoViewer2.z(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = cr8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.i9;
                        photoViewer3.z(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = cr8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.i9;
                        photoViewer4.z(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = cr8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.i9;
                        photoViewer5.z(true, true, 2.0f);
                        return;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8 c5 = t7.c(false, false, this, 2131232389, xo6.M0(2131744714, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                cr8 cr8Var2 = cr8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = cr8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.i9;
                        photoViewer.z(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = cr8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.i9;
                        photoViewer2.z(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = cr8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.i9;
                        photoViewer3.z(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = cr8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.i9;
                        photoViewer4.z(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = cr8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.i9;
                        photoViewer5.z(true, true, 2.0f);
                        return;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8[] c8VarArr = {c, c2, c3, c4, c5};
        View p89Var = new p89(contextThemeWrapper, (byte) 8);
        p89Var.setMinimumWidth(cn.M(196.0f));
        p89Var.setBackgroundColor(-15198184);
        addView(p89Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) p89Var.getLayoutParams();
        if (xo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cn.M(8.0f);
        p89Var.setLayoutParams(layoutParams);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        switch (this.a) {
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                float f = chatActivityEnterView.B1;
                if (f < 1.0f) {
                    if (f > 0.0f) {
                        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - chatActivityEnterView.B1) * 255.0f));
                        super.dispatchDraw(canvas);
                        canvas.restoreToCount(saveLayerAlpha);
                        return;
                    }
                    super.dispatchDraw(canvas);
                    return;
                }
                return;
            case 11:
                int width = getWidth() / 2;
                int height = getHeight() / 2;
                l7d l7dVar = (l7d) this.b;
                Camera camera = l7dVar.P;
                camera.save();
                camera.rotateY(7.0f);
                Matrix matrix = l7dVar.Q;
                camera.getMatrix(matrix);
                camera.restore();
                float f2 = -width;
                float f3 = -height;
                matrix.preTranslate(f2, f3);
                float f4 = width;
                float f5 = height;
                matrix.postTranslate(f4, f5);
                canvas.save();
                canvas.clipRect(width, 0, getWidth(), getHeight());
                canvas.concat(matrix);
                super.dispatchDraw(canvas);
                canvas.restore();
                camera.save();
                camera.rotateY(-7.0f);
                Matrix matrix2 = l7dVar.R;
                camera.getMatrix(matrix2);
                camera.restore();
                matrix2.preTranslate(f2, f3);
                matrix2.postTranslate(f4, f5);
                canvas.save();
                canvas.clipRect(0, 0, width, getHeight());
                canvas.concat(matrix2);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            case 12:
                wg9 wg9Var = (wg9) this.b;
                z8c z8cVar = wg9Var.c;
                int i = wg9Var.e;
                if (i >= 0 && i < z8cVar.getChildCount()) {
                    float width2 = (childAt.getWidth() / 2.0f) + childAt.getLeft();
                    if (z8cVar.getChildAt(wg9Var.e).getWidth() != 0) {
                        if (Float.isNaN(wg9Var.f)) {
                            wg9Var.f = width2;
                        } else {
                            float f6 = wg9Var.f;
                            if (f6 != width2) {
                                float f7 = width2 - f6;
                                if (Math.abs(f7) >= 0.5f) {
                                    width2 = (f7 * 0.3f) + wg9Var.f;
                                }
                                wg9Var.f = width2;
                                z8cVar.invalidate();
                            }
                        }
                        canvas.drawCircle(wg9Var.f, z8cVar.getHeight() / 2.0f, (wg9Var.getHeight() - cn.M(6.0f)) / 2.0f, wg9Var.d);
                    }
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        View view;
        switch (this.a) {
            case 16:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.S;
                if (scrollSlidingTextTabStrip.b != null && scrollSlidingTextTabStrip.s0) {
                    if (motionEvent.getAction() == 0) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        int i2 = 0;
                        while (true) {
                            if (i2 < getChildCount()) {
                                view = getChildAt(i2);
                                if (x < view.getX() || x > view.getX() + view.getWidth() || y < view.getY() || y > view.getY() + view.getHeight()) {
                                    i2++;
                                }
                            } else {
                                view = null;
                            }
                        }
                        scrollSlidingTextTabStrip.g0 = view;
                        if (view != null && getParent() != null) {
                            sparseIntArray.get(indexOfChild(scrollSlidingTextTabStrip.g0));
                            scrollSlidingTextTabStrip.b.getClass();
                            scrollSlidingTextTabStrip.g0 = null;
                            return super.dispatchTouchEvent(motionEvent);
                        }
                    } else if (motionEvent.getAction() == 2) {
                        View view2 = scrollSlidingTextTabStrip.g0;
                        if (view2 != null) {
                            view2.setTranslationX(motionEvent.getX() - 0.0f);
                            int indexOfChild = indexOfChild(scrollSlidingTextTabStrip.g0);
                            if (scrollSlidingTextTabStrip.n == indexOfChild) {
                                scrollSlidingTextTabStrip.invalidate();
                            }
                            if (motionEvent.getX() < cn.M(16.0f)) {
                                scrollSlidingTextTabStrip.scrollBy(-cn.M(1.0f), 0);
                            } else if (motionEvent.getX() >= getWidth() - cn.M(16.0f)) {
                                scrollSlidingTextTabStrip.scrollBy(cn.M(1.0f), 0);
                            }
                            float width = (scrollSlidingTextTabStrip.g0.getWidth() / 2.0f) + scrollSlidingTextTabStrip.g0.getX();
                            int width2 = scrollSlidingTextTabStrip.g0.getWidth();
                            if (width < 0.0f) {
                                i = 0;
                            } else {
                                i = 0;
                                while (true) {
                                    if (i < getChildCount()) {
                                        View childAt = getChildAt(i);
                                        float width3 = (childAt.getWidth() / 2.0f) + childAt.getLeft();
                                        if (width < width3 - (Math.min(width2, childAt.getWidth()) / 2.0f) || width > (Math.min(width2, childAt.getWidth()) / 2.0f) + width3) {
                                            i++;
                                        }
                                    } else {
                                        i = getChildCount() - 1;
                                    }
                                }
                            }
                            if (i != indexOfChild) {
                                fda fdaVar = scrollSlidingTextTabStrip.b;
                                sparseIntArray.get(i);
                                fdaVar.getClass();
                            }
                        }
                    } else if (motionEvent.getAction() == 1) {
                        View view3 = scrollSlidingTextTabStrip.g0;
                        if (view3 != null) {
                            view3.animate().translationX(0.0f).translationY(0.0f).setDuration(320L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                                public final z8c b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b = r2;
                                    z8c z8cVar = this.b;
                                    switch (b) {
                                        case 0:
                                            z8cVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) z8cVar.b).invalidate();
                                            return;
                                        default:
                                            z8cVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) z8cVar.b).invalidate();
                                            return;
                                    }
                                }
                            }).setInterpolator(m93.h).start();
                        }
                        scrollSlidingTextTabStrip.g0 = null;
                    } else if (motionEvent.getAction() == 3) {
                        View view4 = scrollSlidingTextTabStrip.g0;
                        if (view4 != null) {
                            view4.animate().translationX(0.0f).translationY(0.0f).setDuration(320L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                                public final z8c b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b = r2;
                                    z8c z8cVar = this.b;
                                    switch (b) {
                                        case 0:
                                            z8cVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) z8cVar.b).invalidate();
                                            return;
                                        default:
                                            z8cVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) z8cVar.b).invalidate();
                                            return;
                                    }
                                }
                            }).setInterpolator(m93.h).start();
                        }
                        scrollSlidingTextTabStrip.g0 = null;
                    }
                    if (scrollSlidingTextTabStrip.g0 == null && !super.dispatchTouchEvent(motionEvent)) {
                        return false;
                    }
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 17:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 18:
                if (!((ieb) this.b).f0.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 19:
                if (!((djb) this.b).x0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 9:
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (getChildAt(i).getVisibility() == 0) {
                        super.draw(canvas);
                        return;
                    }
                }
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 1:
                if ((view instanceof l8) && ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).R != null) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 2:
                if (view == ((ie0) this.b).a) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 10:
                n29 n29Var = (n29) ((j01) this.b).d;
                if (view == n29Var.l2 && n29Var.B2) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 15:
                bda bdaVar = (bda) this.b;
                if (view instanceof lnb) {
                    ((lnb) view).a(bdaVar.m0);
                }
                if (view == bdaVar.s) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                int i = 0;
                while (true) {
                    ve2[] ve2VarArr = (ve2[]) this.b;
                    if (i < ve2VarArr.length) {
                        ve2VarArr[i].invalidate();
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 24:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                jid jidVar = (jid) this.b;
                viewTreeObserver.addOnPreDrawListener(jidVar.W);
                getViewTreeObserver().addOnWindowFocusChangeListener(jidVar.Z);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 24:
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                jid jidVar = (jid) this.b;
                viewTreeObserver.removeOnPreDrawListener(jidVar.W);
                getViewTreeObserver().removeOnWindowFocusChangeListener(jidVar.Z);
                super.onDetachedFromWindow();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 22:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setVisibleToUser(((r7d) this.b).E0);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 6:
                return ((fv4) this.b).d();
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                setPivotX(getWidth());
                return;
            case 5:
                int paddingLeft = getPaddingLeft();
                int i5 = (i4 - i2) / 2;
                for (int i6 = 0; i6 < getChildCount(); i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt != ((z54) this.b).s.I && childAt != null) {
                        childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                        paddingLeft = dg9.w(2.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                return;
            case 7:
                ((oz4) this.b).c.a(getMeasuredWidth());
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 16:
                super.onLayout(z, i, i2, i3, i4);
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.T;
                if (scrollSlidingTextTabStrip.q0 && sparseIntArray.indexOfKey(scrollSlidingTextTabStrip.r) >= 0 && scrollSlidingTextTabStrip.a.getChildAt(sparseIntArray.get(scrollSlidingTextTabStrip.r)) != null) {
                    scrollSlidingTextTabStrip.i(sparseIntArray.get(scrollSlidingTextTabStrip.r), false);
                    scrollSlidingTextTabStrip.q0 = false;
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Size size;
        int i3;
        int i4 = i2;
        int i5 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(123.0f), 1073741824));
                return;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout.S) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.I = -1000000;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.J = -1000000;
                    int childCount = getChildCount();
                    ArrayList arrayList = null;
                    int i6 = 0;
                    int i7 = 0;
                    int i8 = 0;
                    while (i6 < childCount) {
                        View childAt = getChildAt(i6);
                        if (childAt.getVisibility() != 8) {
                            Object tag = childAt.getTag(2131296741);
                            Object tag2 = childAt.getTag(2131296587);
                            Object tag3 = childAt.getTag(2131296439);
                            if (tag != null) {
                                childAt.getLayoutParams().width = -2;
                            }
                            measureChildWithMargins(childAt, i, 0, i4, 0);
                            if (tag3 == null) {
                                if (!(tag instanceof Integer)) {
                                    if (tag2 == null) {
                                        i7 = Math.max(i7, childAt.getMeasuredWidth());
                                    }
                                } else {
                                    i8 = Math.max(((Integer) tag).intValue(), childAt.getMeasuredWidth());
                                    int measuredHeight = childAt.getMeasuredHeight();
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.I = measuredHeight;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.J = cn.M(6.0f) + measuredHeight;
                                }
                            }
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(childAt);
                        }
                        i6++;
                        i4 = i2;
                    }
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        while (i5 < size2) {
                            ((View) arrayList.get(i5)).getLayoutParams().width = Math.max(i7, i8);
                            i5++;
                        }
                    }
                }
                super.onMeasure(i, i2);
                return;
            case 5:
                super.onMeasure(Math.max(View.MeasureSpec.getSize(i), View.MeasureSpec.makeMeasureSpec(cn.M(((z54) this.b).b.getChildCount() << 5), 1073741824)), i4);
                return;
            case 6:
                int i9 = i;
                fv4 fv4Var = (fv4) this.b;
                if (fv4Var.d() && (size = fv4Var.J) != null) {
                    i9 = View.MeasureSpec.makeMeasureSpec(size.getWidth(), 1073741824);
                }
                super.onMeasure(i9, i4);
                return;
            case 9:
                int childCount2 = getChildCount();
                int i10 = 0;
                for (int i11 = 0; i11 < childCount2; i11++) {
                    if (getChildAt(i11).getVisibility() == 0) {
                        i10++;
                    }
                }
                int size3 = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
                int size4 = View.MeasureSpec.getSize(i4);
                if (i10 != 0) {
                    int min = Math.min(cn.M(56.0f), size3 / i10);
                    if (((PhotoViewer) this.b).n1.getVisibility() == 0) {
                        if (((PhotoViewer) this.b).i8 < 2) {
                            i3 = 48;
                        } else {
                            i3 = 64;
                        }
                        int max = Math.max(0, (min - cn.M(i3)) / 2);
                        ((PhotoViewer) this.b).n1.setPadding(max, 0, max, 0);
                    }
                    while (i5 < childCount2) {
                        View childAt2 = getChildAt(i5);
                        if (childAt2.getVisibility() != 8) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                        }
                        i5++;
                    }
                    setMeasuredDimension(getPaddingRight() + getPaddingLeft() + (min * i10), size4);
                    return;
                }
                setMeasuredDimension(getPaddingRight() + getPaddingLeft() + size3, size4);
                return;
            case 13:
                int size5 = View.MeasureSpec.getSize(i);
                int paddingRight = getPaddingRight() + getPaddingLeft();
                ly9 ly9Var = (ly9) this.b;
                LinearLayout linearLayout = ly9Var.q0;
                if (linearLayout != null) {
                    linearLayout.measure(View.MeasureSpec.makeMeasureSpec(size5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ly9Var.q0.getLayoutParams();
                    paddingRight += ly9Var.q0.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                }
                LinearLayout linearLayout2 = ly9Var.r0;
                if (linearLayout2 != null) {
                    linearLayout2.measure(View.MeasureSpec.makeMeasureSpec(size5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ly9Var.r0.getLayoutParams();
                    paddingRight += ly9Var.r0.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
                LinearLayout linearLayout3 = ly9Var.s0;
                if (linearLayout3 != null) {
                    linearLayout3.measure(View.MeasureSpec.makeMeasureSpec(size5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ly9Var.s0.getLayoutParams();
                    paddingRight += ly9Var.s0.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                }
                ly9Var.o0 = Math.max(0, size5 - paddingRight);
                super.onMeasure(i, i2);
                return;
            case 14:
                int size6 = View.MeasureSpec.getSize(i);
                int paddingRight2 = getPaddingRight() + getPaddingLeft();
                g0a g0aVar = (g0a) this.b;
                LinearLayout linearLayout4 = g0aVar.R;
                LinearLayout linearLayout5 = g0aVar.Q;
                LinearLayout linearLayout6 = g0aVar.P;
                if (linearLayout6 != null) {
                    linearLayout6.measure(View.MeasureSpec.makeMeasureSpec(size6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) linearLayout6.getLayoutParams();
                    paddingRight2 += linearLayout6.getMeasuredWidth() + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin;
                }
                if (linearLayout5 != null) {
                    linearLayout5.measure(View.MeasureSpec.makeMeasureSpec(size6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) linearLayout5.getLayoutParams();
                    paddingRight2 += linearLayout5.getMeasuredWidth() + marginLayoutParams5.leftMargin + marginLayoutParams5.rightMargin;
                }
                if (linearLayout4 != null) {
                    linearLayout4.measure(View.MeasureSpec.makeMeasureSpec(size6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) linearLayout4.getLayoutParams();
                    paddingRight2 += linearLayout4.getMeasuredWidth() + marginLayoutParams6.leftMargin + marginLayoutParams6.rightMargin;
                }
                g0aVar.O = Math.max(0, size6 - paddingRight2);
                super.onMeasure(i, i2);
                return;
            case 21:
                super.onMeasure(i, i2);
                if (xo6.a0) {
                    ((soc) this.b).c.setPivotX(getMeasuredWidth());
                    return;
                }
                return;
            case 23:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round((1.0f - ((ied) this.b).L0) * getMeasuredHeight()));
                return;
            case 24:
                super.onMeasure(i, 0);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 8:
                super.setAlpha(f);
                s sVar = (s) this.b;
                z1d z1dVar = sVar.O1;
                if (z1dVar != null) {
                    z1dVar.setAlpha(f * sVar.u2);
                    return;
                }
                return;
            case 16:
                super.setAlpha(f);
                ((ScrollSlidingTextTabStrip) this.b).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 20:
                omb ombVar = (omb) this.b;
                yg0 yg0Var = ombVar.b;
                if (getVisibility() == 8 && i == 0) {
                    ombVar.c();
                    if (ol6.e(3)) {
                        yg0Var.getImageReceiver().v0(false);
                    }
                } else if (i == 8) {
                    yg0Var.getImageReceiver().f();
                }
                super.setVisibility(i);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public z8c(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public z8c(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
