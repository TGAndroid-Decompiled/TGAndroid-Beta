package org.telegram.ui.ActionBar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.HashMap;
public class ActionBarPopupWindow$ActionBarPopupWindowLayout extends FrameLayout {
    public final HashMap H;
    public int I;
    public int J;
    public final Rect K;
    public n8 L;
    public float M;
    public final uy8 N;
    public final ScrollView O;
    public final y6c P;
    public int Q;
    public Drawable R;
    public boolean S;
    public View T;
    public o8 U;
    public Rect V;
    Path W;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public m8 e;
    public float f;
    public float h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public boolean x;
    public ArrayList y;

    public ActionBarPopupWindow$ActionBarPopupWindowLayout(int i, int i2, f6c f6cVar, Context context) {
        super(context);
        int i3;
        this.f = 1.0f;
        this.h = 1.0f;
        this.n = false;
        this.r = 255;
        this.s = 0;
        this.x = true;
        this.H = new HashMap();
        this.I = -1000000;
        this.J = -1000000;
        Rect rect = new Rect();
        this.K = rect;
        this.M = 1.0f;
        this.Q = -1;
        f6c a1 = j6c.a1(f6cVar);
        if (i != 0) {
            this.R = getResources().getDrawable(i).mutate();
            setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        }
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.getPadding(rect);
            m7c.h(j6c.A8, a1, this);
        }
        setWillNotDraw(false);
        if ((i2 & 2) > 0) {
            this.w = true;
        }
        if ((i2 & 1) > 0) {
            uy8 uy8Var = new uy8(context, a1);
            this.N = uy8Var;
            addView(uy8Var, zdf.c(-2.0f, -2));
        }
        if ((i2 & 4) == 0) {
            try {
                ScrollView scrollView = new ScrollView(context);
                this.O = scrollView;
                scrollView.getViewTreeObserver().addOnScrollChangedListener(new j8(this));
                scrollView.setVerticalScrollBarEnabled(false);
                uy8 uy8Var2 = this.N;
                if (uy8Var2 != null) {
                    if (this.w) {
                        i3 = 80;
                    } else {
                        i3 = 48;
                    }
                    uy8Var2.addView(scrollView, zdf.e(-2, -2, i3));
                } else {
                    addView(scrollView, zdf.c(-2.0f, -2));
                }
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
        y6c y6cVar = new y6c((byte) 1, context, this);
        this.P = y6cVar;
        y6cVar.setOrientation(1);
        ScrollView scrollView2 = this.O;
        if (scrollView2 != null) {
            scrollView2.addView(y6cVar, new FrameLayout.LayoutParams(-2, -2));
            return;
        }
        uy8 uy8Var3 = this.N;
        if (uy8Var3 != null) {
            uy8Var3.addView(y6cVar, zdf.e(-2, -2, this.w ? 80 : 48));
        } else {
            addView(y6cVar, zdf.c(-2.0f, -2));
        }
    }

    public final void a(View view, LinearLayout.LayoutParams layoutParams) {
        this.P.addView(view, layoutParams);
    }

    @Override
    public final void addView(View view) {
        this.P.addView(view);
    }

    public final int b(View view) {
        int i;
        if (this.w) {
            i = 80;
        } else {
            i = 48;
        }
        FrameLayout.LayoutParams e = zdf.e(-2, -2, i);
        uy8 uy8Var = this.N;
        uy8Var.addView(view, e);
        return uy8Var.getChildCount() - 1;
    }

    public final void c() {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE);
        y6c y6cVar = this.P;
        y6cVar.measure(makeMeasureSpec, makeMeasureSpec);
        y6cVar.getMeasuredHeight();
    }

    public final void d() {
        this.P.removeAllViews();
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int scrollY;
        int scrollY2;
        y6c y6cVar;
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        float f2;
        Canvas canvas2;
        int i6;
        Rect rect;
        int i7;
        int i8;
        Rect rect2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float scaleY;
        int scrollY3;
        boolean z2 = this.c;
        uy8 uy8Var = this.N;
        float f3 = 16.0f;
        float f4 = 1.0f;
        if (z2) {
            setTranslationX((1.0f - this.f) * getMeasuredWidth());
            View view = this.T;
            if (view != null) {
                view.setTranslationX((1.0f - this.f) * getMeasuredWidth());
                this.T.setAlpha(1.0f - uy8Var.b);
                float f5 = (-(this.T.getMeasuredHeight() - cm.M(16.0f))) * uy8Var.b;
                this.T.setTranslationY(f5);
                setTranslationY(f5);
            }
        }
        if (this.d) {
            setTranslationY((1.0f - this.h) * getMeasuredHeight());
        }
        if (this.R != null) {
            int i16 = this.I;
            ScrollView scrollView = this.O;
            if (scrollView == null) {
                scrollY = 0;
            } else {
                scrollY = scrollView.getScrollY();
            }
            int i17 = i16 - scrollY;
            int i18 = this.J;
            if (scrollView == null) {
                scrollY2 = 0;
            } else {
                scrollY2 = scrollView.getScrollY();
            }
            int i19 = i18 - scrollY2;
            int i20 = 0;
            while (true) {
                y6cVar = this.P;
                i = 1;
                if (i20 < y6cVar.getChildCount()) {
                    if ((y6cVar.getChildAt(i20) instanceof l8) && y6cVar.getChildAt(i20).getVisibility() == 0) {
                        z = true;
                        break;
                    }
                    i20++;
                } else {
                    z = false;
                    break;
                }
            }
            int i21 = 0;
            while (i21 < 2 && (i21 != i || i17 >= (-cm.M(f3)))) {
                int saveCount = canvas.getSaveCount();
                Rect rect3 = this.K;
                if (z && this.r != 255) {
                    f = f3;
                    i6 = saveCount;
                    f2 = f4;
                    rect = rect3;
                    i5 = -1000000;
                    i3 = 1;
                    i4 = 255;
                    i2 = i21;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, rect3.top, getMeasuredWidth(), getMeasuredHeight(), this.r, 31);
                    i7 = 0;
                } else {
                    i2 = i21;
                    i3 = i;
                    i4 = 255;
                    i5 = -1000000;
                    f = f3;
                    f2 = f4;
                    canvas2 = canvas;
                    i6 = saveCount;
                    rect = rect3;
                    if (this.I != -1000000) {
                        canvas2.save();
                        canvas2.clipRect(0, rect.top, getMeasuredWidth(), getMeasuredHeight());
                    }
                    i7 = i3;
                }
                Drawable drawable = this.R;
                if (i7 != 0) {
                    i8 = this.r;
                } else {
                    i8 = i4;
                }
                drawable.setAlpha(i8);
                if (this.w) {
                    int measuredHeight = getMeasuredHeight();
                    rect2 = cm.Q;
                    i10 = 0;
                    rect2.set(0, (int) ((f2 - this.h) * measuredHeight), (int) (getMeasuredWidth() * this.f), measuredHeight);
                } else {
                    if (i17 > (-cm.M(f))) {
                        int measuredHeight2 = (int) (getMeasuredHeight() * this.h);
                        if (i2 == 0) {
                            if (uy8Var != null && uy8Var.U) {
                                rect2 = cm.Q;
                                int measuredWidth = getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f));
                                if (scrollView == null) {
                                    i14 = 0;
                                } else {
                                    i14 = -scrollView.getScrollY();
                                }
                                if (this.I != i5) {
                                    i15 = cm.M(f2);
                                } else {
                                    i15 = 0;
                                }
                                int i22 = i14 + i15;
                                int measuredWidth2 = getMeasuredWidth();
                                if (this.I != i5) {
                                    measuredHeight2 = Math.min(measuredHeight2, cm.M(f) + i17);
                                }
                                rect2.set(measuredWidth, i22, measuredWidth2, measuredHeight2);
                            } else {
                                rect2 = cm.Q;
                                if (scrollView == null) {
                                    i12 = 0;
                                } else {
                                    i12 = -scrollView.getScrollY();
                                }
                                if (this.I != i5) {
                                    i13 = cm.M(f2);
                                } else {
                                    i13 = 0;
                                }
                                int i23 = i12 + i13;
                                int measuredWidth3 = (int) (getMeasuredWidth() * this.f);
                                if (this.I != i5) {
                                    measuredHeight2 = Math.min(measuredHeight2, cm.M(f) + i17);
                                }
                                rect2.set(0, i23, measuredWidth3, measuredHeight2);
                            }
                        } else if (measuredHeight2 < i19) {
                            if (this.I != i5) {
                                canvas2.restore();
                            }
                            i21 = i2 + 1;
                            i = i3;
                            f3 = f;
                            f4 = f2;
                        } else if (uy8Var != null && uy8Var.U) {
                            rect2 = cm.Q;
                            rect2.set(getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f)), i19, getMeasuredWidth(), measuredHeight2);
                        } else {
                            rect2 = cm.Q;
                            rect2.set(0, i19, (int) (getMeasuredWidth() * this.f), measuredHeight2);
                        }
                    } else if (uy8Var != null && uy8Var.U) {
                        rect2 = cm.Q;
                        int measuredWidth4 = getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f));
                        if (this.I < 0) {
                            i11 = 0;
                        } else {
                            i11 = -cm.M(f);
                        }
                        rect2.set(measuredWidth4, i11, getMeasuredWidth(), (int) (getMeasuredHeight() * this.h));
                    } else {
                        rect2 = cm.Q;
                        if (this.I < 0) {
                            i9 = 0;
                        } else {
                            i9 = -cm.M(f);
                        }
                        i10 = 0;
                        rect2.set(0, i9, (int) (getMeasuredWidth() * this.f), (int) (getMeasuredHeight() * this.h));
                    }
                    i10 = 0;
                }
                if (this.M != f2) {
                    Rect rect4 = this.V;
                    if (rect4 == null) {
                        rect4 = new Rect();
                        this.V = rect4;
                    }
                    int i24 = rect2.right;
                    int i25 = rect2.top;
                    rect4.set(i24, i25, i24, i25);
                    cm.Z1(this.V, rect2, this.M, rect2);
                }
                this.R.setBounds(rect2);
                this.R.draw(canvas2);
                if (this.b) {
                    rect2.left += rect.left;
                    rect2.top += rect.top;
                    rect2.right -= rect.right;
                    rect2.bottom -= rect.bottom;
                    canvas2.clipRect(rect2);
                }
                if (z) {
                    canvas2.save();
                    RectF rectF = cm.P;
                    rectF.set(this.R.getBounds());
                    rectF.inset(cm.M(8.0f), cm.M(8.0f));
                    Path path = this.W;
                    if (path == null) {
                        this.W = new Path();
                    } else {
                        path.rewind();
                    }
                    this.W.addRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), Path.Direction.CW);
                    canvas2.clipPath(this.W);
                    for (int i26 = i10; i26 < y6cVar.getChildCount(); i26++) {
                        if ((y6cVar.getChildAt(i26) instanceof l8) && y6cVar.getChildAt(i26).getVisibility() == 0) {
                            canvas2.save();
                            l8 l8Var = (l8) y6cVar.getChildAt(i26);
                            float f6 = 0.0f;
                            View view2 = l8Var;
                            float f7 = 0.0f;
                            while (view2 != this) {
                                f6 += view2.getX();
                                f7 += view2.getY();
                                view2 = (View) view2.getParent();
                                if (view2 == null) {
                                    break;
                                }
                            }
                            if (scrollView == null) {
                                scaleY = f2;
                            } else {
                                scaleY = scrollView.getScaleY();
                            }
                            float f8 = f7 * scaleY;
                            if (scrollView == null) {
                                scrollY3 = i10;
                            } else {
                                scrollY3 = scrollView.getScrollY();
                            }
                            canvas2.translate(f6, f8 - scrollY3);
                            l8Var.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                    canvas2.restore();
                }
                canvas2.restoreToCount(i6);
                i21 = i2 + 1;
                i = i3;
                f3 = f;
                f4 = f2;
            }
        }
        float f9 = this.M;
        if (f9 != f4) {
            Rect rect5 = cm.Q;
            canvas.saveLayerAlpha(rect5.left, rect5.top, rect5.right, rect5.bottom, (int) (f9 * 255.0f), 31);
            float f10 = (this.M * 0.5f) + 0.5f;
            canvas.scale(f10, f10, rect5.right, rect5.top);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        m8 m8Var = this.e;
        if (m8Var != null) {
            m8Var.o(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e(View view) {
        float f;
        float f2;
        if (this.x) {
            AnimatorSet animatorSet = new AnimatorSet();
            if (view.isEnabled()) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, f);
            if (this.w) {
                f2 = 6.0f;
            } else {
                f2 = -6.0f;
            }
            animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, cm.M(f2), 0.0f));
            animatorSet.setDuration(180L);
            animatorSet.addListener(new k8(this, animatorSet, view, (byte) 0));
            animatorSet.setInterpolator(o8.n);
            animatorSet.start();
            ArrayList arrayList = this.y;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.y = arrayList;
            }
            arrayList.add(animatorSet);
        }
    }

    public final void f() {
        boolean z;
        boolean z2;
        y6c y6cVar = this.P;
        int childCount = y6cVar.getChildCount();
        View view = null;
        View view2 = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = y6cVar.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if (view == null) {
                    view = childAt;
                }
                view2 = childAt;
            }
        }
        boolean z3 = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = y6cVar.getChildAt(i2);
            if (childAt2.getVisibility() == 0) {
                Object tag = childAt2.getTag(2131296587);
                if (childAt2 instanceof c8) {
                    c8 c8Var = (c8) childAt2;
                    if (childAt2 != view && !z3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (childAt2 == view2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c8Var.o(z, z2);
                }
                if (tag != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
    }

    public int getBackAlpha() {
        return this.r;
    }

    public float getBackScaleX() {
        return this.f;
    }

    public float getBackScaleY() {
        return this.h;
    }

    public int getBackgroundColor() {
        return this.Q;
    }

    public Drawable getBackgroundDrawable() {
        return this.R;
    }

    public int getItemsCount() {
        return this.P.getChildCount();
    }

    public Rect getPadding() {
        return this.K;
    }

    public uy8 getSwipeBack() {
        return this.N;
    }

    public int getViewsCount() {
        return this.P.getChildCount();
    }

    public int getVisibleHeight() {
        return (int) (getMeasuredHeight() * this.h);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        uy8 uy8Var = this.N;
        if (uy8Var != null) {
            uy8Var.c(!this.n);
        }
    }

    public void setAnimationEnabled(boolean z) {
        this.x = z;
    }

    public void setBackAlpha(int i) {
        if (this.r != i) {
            invalidate();
        }
        this.r = i;
    }

    public void setBackScaleX(float f) {
        if (this.f != f) {
            this.f = f;
            invalidate();
            n8 n8Var = this.L;
            if (n8Var != null) {
                n8Var.b();
            }
        }
    }

    public void setBackScaleY(float f) {
        Integer num;
        if (this.h != f) {
            this.h = f;
            if (this.x && this.a) {
                int measuredHeight = getMeasuredHeight() - cm.M(16.0f);
                boolean z = this.w;
                HashMap hashMap = this.H;
                y6c y6cVar = this.P;
                if (z) {
                    for (int i = this.s; i >= 0; i--) {
                        View childAt = y6cVar.getChildAt(i);
                        if (childAt != null && childAt.getVisibility() == 0 && !(childAt instanceof l8)) {
                            if (((Integer) hashMap.get(childAt)) != null) {
                                if (wz8.C(32.0f, cm.M(48.0f) * num.intValue(), measuredHeight) > measuredHeight * f) {
                                    break;
                                }
                            }
                            this.s = i - 1;
                            e(childAt);
                        }
                    }
                } else {
                    int itemsCount = getItemsCount();
                    int i2 = 0;
                    for (int i3 = 0; i3 < itemsCount; i3++) {
                        View childAt2 = y6cVar.getChildAt(i3);
                        if (childAt2.getVisibility() == 0) {
                            int measuredHeight2 = childAt2.getMeasuredHeight() + i2;
                            if (i3 >= this.s) {
                                if (((Integer) hashMap.get(childAt2)) != null && measuredHeight2 - cm.M(24.0f) > measuredHeight * f) {
                                    break;
                                }
                                this.s = i3 + 1;
                                e(childAt2);
                            }
                            i2 = measuredHeight2;
                        }
                    }
                }
            }
            invalidate();
            n8 n8Var = this.L;
            if (n8Var != null) {
                n8Var.b();
            }
        }
    }

    @Override
    public void setBackgroundColor(int i) {
        Drawable drawable;
        if (this.Q != i && (drawable = this.R) != null) {
            this.Q = i;
            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        }
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        this.Q = -1;
        this.R = drawable;
        Rect rect = this.K;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
    }

    public void setDispatchKeyEventListener(m8 m8Var) {
        this.e = m8Var;
    }

    public void setEdgeRowsInset(int i) {
        int i2;
        int i3;
        int i4;
        y6c y6cVar = this.P;
        int childCount = y6cVar.getChildCount();
        c8 c8Var = null;
        int i5 = 0;
        c8 c8Var2 = null;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = y6cVar.getChildAt(i6);
            if (childAt instanceof c8) {
                ((c8) childAt).e(0, 0);
            }
            if (childAt.getVisibility() != 8) {
                if (c8Var == null) {
                    c8Var = childAt;
                }
                c8Var2 = childAt;
            }
        }
        if (i > 0 && c8Var != null) {
            if (c8Var instanceof c8) {
                i3 = i;
            } else {
                i3 = 0;
            }
            if (c8Var2 instanceof c8) {
                i4 = i;
            } else {
                i4 = 0;
            }
            int i7 = i - i3;
            i2 = i - i4;
            if (c8Var == c8Var2) {
                if (i3 > 0 || i4 > 0) {
                    c8Var.e(i3, i4);
                }
            } else {
                if (i3 > 0) {
                    c8Var.e(i3, 0);
                }
                if (i4 > 0) {
                    c8Var2.e(0, i4);
                }
            }
            i5 = i7;
        } else {
            i2 = 0;
        }
        y6cVar.setPadding(y6cVar.getPaddingLeft(), i5, y6cVar.getPaddingRight(), i2);
        uy8 uy8Var = this.N;
        if (uy8Var != null) {
            for (int i8 = 1; i8 < uy8Var.getChildCount(); i8++) {
                if (uy8Var.getChildAt(i8) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) uy8Var.getChildAt(i8)).setEdgeRowsInset(i);
                }
            }
        }
    }

    public void setFitItems(boolean z) {
        this.S = z;
    }

    public void setOnSizeChangedListener(n8 n8Var) {
        this.L = n8Var;
    }

    public void setParentWindow(o8 o8Var) {
        this.U = o8Var;
    }

    public void setReactionsTransitionProgress(float f) {
        this.M = f;
        invalidate();
    }

    public void setShownFromBottom(boolean z) {
        this.w = z;
    }

    public void setSwipeBackForegroundColor(int i) {
        getSwipeBack().setForegroundColor(i);
    }

    public void setTopView(View view) {
        this.T = view;
    }

    public void setupRadialSelectors(int i) {
        int i2;
        y6c y6cVar = this.P;
        int childCount = y6cVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = y6cVar.getChildAt(i3);
            int i4 = 6;
            if (i3 == 0) {
                i2 = 6;
            } else {
                i2 = 0;
            }
            if (i3 != childCount - 1) {
                i4 = 0;
            }
            childAt.setBackground(j6c.V(i, i2, i4));
        }
    }

    public ActionBarPopupWindow$ActionBarPopupWindowLayout(Context context, f6c f6cVar) {
        this(2131232595, 0, f6cVar, context);
    }
}
