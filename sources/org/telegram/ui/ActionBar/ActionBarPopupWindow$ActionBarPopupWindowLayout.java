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
    public l8 L;
    public float M;
    public final tr8 N;
    public final ScrollView O;
    public final oje P;
    public int Q;
    public Drawable R;
    public boolean S;
    public View T;
    public m8 U;
    public Rect V;
    Path W;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public k8 e;
    public float f;
    public float h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public boolean x;
    public ArrayList y;

    public ActionBarPopupWindow$ActionBarPopupWindowLayout(int i, int i2, wie wieVar, Context context) {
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
        if (i != 0) {
            this.R = getResources().getDrawable(i).mutate();
            setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        }
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.getPadding(rect);
            cke.h(aje.A8, wieVar, this);
        }
        setWillNotDraw(false);
        if ((i2 & 2) > 0) {
            this.w = true;
        }
        if ((i2 & 1) > 0) {
            tr8 tr8Var = new tr8(context, wieVar);
            this.N = tr8Var;
            addView(tr8Var, nqh.c(-2.0f, -2));
        }
        if ((i2 & 4) == 0) {
            try {
                ScrollView scrollView = new ScrollView(context);
                this.O = scrollView;
                scrollView.getViewTreeObserver().addOnScrollChangedListener(new h8(this));
                scrollView.setVerticalScrollBarEnabled(false);
                tr8 tr8Var2 = this.N;
                if (tr8Var2 != null) {
                    if (this.w) {
                        i3 = 80;
                    } else {
                        i3 = 48;
                    }
                    tr8Var2.addView(scrollView, nqh.e(-2, -2, i3));
                } else {
                    addView(scrollView, nqh.c(-2.0f, -2));
                }
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        oje ojeVar = new oje((byte) 1, context, this);
        this.P = ojeVar;
        ojeVar.setOrientation(1);
        ScrollView scrollView2 = this.O;
        if (scrollView2 != null) {
            scrollView2.addView(ojeVar, new FrameLayout.LayoutParams(-2, -2));
            return;
        }
        tr8 tr8Var3 = this.N;
        if (tr8Var3 != null) {
            tr8Var3.addView(ojeVar, nqh.e(-2, -2, this.w ? 80 : 48));
        } else {
            addView(ojeVar, nqh.c(-2.0f, -2));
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
        FrameLayout.LayoutParams e = nqh.e(-2, -2, i);
        tr8 tr8Var = this.N;
        tr8Var.addView(view, e);
        return tr8Var.getChildCount() - 1;
    }

    public final void c() {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE);
        oje ojeVar = this.P;
        ojeVar.measure(makeMeasureSpec, makeMeasureSpec);
        ojeVar.getMeasuredHeight();
    }

    public final void d() {
        this.P.removeAllViews();
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int scrollY;
        int scrollY2;
        oje ojeVar;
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
        tr8 tr8Var = this.N;
        float f3 = 16.0f;
        float f4 = 1.0f;
        if (z2) {
            setTranslationX((1.0f - this.f) * getMeasuredWidth());
            View view = this.T;
            if (view != null) {
                view.setTranslationX((1.0f - this.f) * getMeasuredWidth());
                this.T.setAlpha(1.0f - tr8Var.b);
                float f5 = (-(this.T.getMeasuredHeight() - nm.M(16.0f))) * tr8Var.b;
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
                ojeVar = this.P;
                i = 1;
                if (i20 < ojeVar.getChildCount()) {
                    if ((ojeVar.getChildAt(i20) instanceof j8) && ojeVar.getChildAt(i20).getVisibility() == 0) {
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
            while (i21 < 2 && (i21 != i || i17 >= (-nm.M(f3)))) {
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
                    rect2 = nm.Q;
                    i10 = 0;
                    rect2.set(0, (int) ((f2 - this.h) * measuredHeight), (int) (getMeasuredWidth() * this.f), measuredHeight);
                } else {
                    if (i17 > (-nm.M(f))) {
                        int measuredHeight2 = (int) (getMeasuredHeight() * this.h);
                        if (i2 == 0) {
                            if (tr8Var != null && tr8Var.U) {
                                rect2 = nm.Q;
                                int measuredWidth = getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f));
                                if (scrollView == null) {
                                    i14 = 0;
                                } else {
                                    i14 = -scrollView.getScrollY();
                                }
                                if (this.I != i5) {
                                    i15 = nm.M(f2);
                                } else {
                                    i15 = 0;
                                }
                                int i22 = i14 + i15;
                                int measuredWidth2 = getMeasuredWidth();
                                if (this.I != i5) {
                                    measuredHeight2 = Math.min(measuredHeight2, nm.M(f) + i17);
                                }
                                rect2.set(measuredWidth, i22, measuredWidth2, measuredHeight2);
                            } else {
                                rect2 = nm.Q;
                                if (scrollView == null) {
                                    i12 = 0;
                                } else {
                                    i12 = -scrollView.getScrollY();
                                }
                                if (this.I != i5) {
                                    i13 = nm.M(f2);
                                } else {
                                    i13 = 0;
                                }
                                int i23 = i12 + i13;
                                int measuredWidth3 = (int) (getMeasuredWidth() * this.f);
                                if (this.I != i5) {
                                    measuredHeight2 = Math.min(measuredHeight2, nm.M(f) + i17);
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
                        } else if (tr8Var != null && tr8Var.U) {
                            rect2 = nm.Q;
                            rect2.set(getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f)), i19, getMeasuredWidth(), measuredHeight2);
                        } else {
                            rect2 = nm.Q;
                            rect2.set(0, i19, (int) (getMeasuredWidth() * this.f), measuredHeight2);
                        }
                    } else if (tr8Var != null && tr8Var.U) {
                        rect2 = nm.Q;
                        int measuredWidth4 = getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f));
                        if (this.I < 0) {
                            i11 = 0;
                        } else {
                            i11 = -nm.M(f);
                        }
                        rect2.set(measuredWidth4, i11, getMeasuredWidth(), (int) (getMeasuredHeight() * this.h));
                    } else {
                        rect2 = nm.Q;
                        if (this.I < 0) {
                            i9 = 0;
                        } else {
                            i9 = -nm.M(f);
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
                    nm.a2(this.V, rect2, this.M, rect2);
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
                    RectF rectF = nm.P;
                    rectF.set(this.R.getBounds());
                    rectF.inset(nm.M(8.0f), nm.M(8.0f));
                    Path path = this.W;
                    if (path == null) {
                        this.W = new Path();
                    } else {
                        path.rewind();
                    }
                    this.W.addRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), Path.Direction.CW);
                    canvas2.clipPath(this.W);
                    for (int i26 = i10; i26 < ojeVar.getChildCount(); i26++) {
                        if ((ojeVar.getChildAt(i26) instanceof j8) && ojeVar.getChildAt(i26).getVisibility() == 0) {
                            canvas2.save();
                            j8 j8Var = (j8) ojeVar.getChildAt(i26);
                            float f6 = 0.0f;
                            View view2 = j8Var;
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
                            j8Var.draw(canvas2);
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
            Rect rect5 = nm.Q;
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
        k8 k8Var = this.e;
        if (k8Var != null) {
            k8Var.n(keyEvent);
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
            animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, nm.M(f2), 0.0f));
            animatorSet.setDuration(180L);
            animatorSet.addListener(new i8(this, animatorSet, view, (byte) 0));
            animatorSet.setInterpolator(m8.n);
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
        oje ojeVar = this.P;
        int childCount = ojeVar.getChildCount();
        View view = null;
        View view2 = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = ojeVar.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if (view == null) {
                    view = childAt;
                }
                view2 = childAt;
            }
        }
        boolean z3 = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = ojeVar.getChildAt(i2);
            if (childAt2.getVisibility() == 0) {
                Object tag = childAt2.getTag(2131296587);
                if (childAt2 instanceof a8) {
                    a8 a8Var = (a8) childAt2;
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
                    a8Var.o(z, z2);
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

    public tr8 getSwipeBack() {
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
        tr8 tr8Var = this.N;
        if (tr8Var != null) {
            tr8Var.c(!this.n);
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
            l8 l8Var = this.L;
            if (l8Var != null) {
                l8Var.d();
            }
        }
    }

    public void setBackScaleY(float f) {
        Integer num;
        if (this.h != f) {
            this.h = f;
            if (this.x && this.a) {
                int measuredHeight = getMeasuredHeight() - nm.M(16.0f);
                boolean z = this.w;
                HashMap hashMap = this.H;
                oje ojeVar = this.P;
                if (z) {
                    for (int i = this.s; i >= 0; i--) {
                        View childAt = ojeVar.getChildAt(i);
                        if (childAt != null && childAt.getVisibility() == 0 && !(childAt instanceof j8)) {
                            if (((Integer) hashMap.get(childAt)) != null) {
                                if (vs8.C(32.0f, nm.M(48.0f) * num.intValue(), measuredHeight) > measuredHeight * f) {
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
                        View childAt2 = ojeVar.getChildAt(i3);
                        if (childAt2.getVisibility() == 0) {
                            int measuredHeight2 = childAt2.getMeasuredHeight() + i2;
                            if (i3 >= this.s) {
                                if (((Integer) hashMap.get(childAt2)) != null && measuredHeight2 - nm.M(24.0f) > measuredHeight * f) {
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
            l8 l8Var = this.L;
            if (l8Var != null) {
                l8Var.d();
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

    public void setDispatchKeyEventListener(k8 k8Var) {
        this.e = k8Var;
    }

    public void setEdgeRowsInset(int i) {
        int i2;
        int i3;
        int i4;
        oje ojeVar = this.P;
        int childCount = ojeVar.getChildCount();
        a8 a8Var = null;
        int i5 = 0;
        a8 a8Var2 = null;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = ojeVar.getChildAt(i6);
            if (childAt instanceof a8) {
                ((a8) childAt).e(0, 0);
            }
            if (childAt.getVisibility() != 8) {
                if (a8Var == null) {
                    a8Var = childAt;
                }
                a8Var2 = childAt;
            }
        }
        if (i > 0 && a8Var != null) {
            if (a8Var instanceof a8) {
                i3 = i;
            } else {
                i3 = 0;
            }
            if (a8Var2 instanceof a8) {
                i4 = i;
            } else {
                i4 = 0;
            }
            int i7 = i - i3;
            i2 = i - i4;
            if (a8Var == a8Var2) {
                if (i3 > 0 || i4 > 0) {
                    a8Var.e(i3, i4);
                }
            } else {
                if (i3 > 0) {
                    a8Var.e(i3, 0);
                }
                if (i4 > 0) {
                    a8Var2.e(0, i4);
                }
            }
            i5 = i7;
        } else {
            i2 = 0;
        }
        ojeVar.setPadding(ojeVar.getPaddingLeft(), i5, ojeVar.getPaddingRight(), i2);
        tr8 tr8Var = this.N;
        if (tr8Var != null) {
            for (int i8 = 1; i8 < tr8Var.getChildCount(); i8++) {
                if (tr8Var.getChildAt(i8) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) tr8Var.getChildAt(i8)).setEdgeRowsInset(i);
                }
            }
        }
    }

    public void setFitItems(boolean z) {
        this.S = z;
    }

    public void setOnSizeChangedListener(l8 l8Var) {
        this.L = l8Var;
    }

    public void setParentWindow(m8 m8Var) {
        this.U = m8Var;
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
        oje ojeVar = this.P;
        int childCount = ojeVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = ojeVar.getChildAt(i3);
            int i4 = 6;
            if (i3 == 0) {
                i2 = 6;
            } else {
                i2 = 0;
            }
            if (i3 != childCount - 1) {
                i4 = 0;
            }
            childAt.setBackground(aje.W(i, i2, i4));
        }
    }

    public ActionBarPopupWindow$ActionBarPopupWindowLayout(Context context, wie wieVar) {
        this(2131232596, 0, wieVar, context);
    }
}
