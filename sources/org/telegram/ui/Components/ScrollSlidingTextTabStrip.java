package org.telegram.ui.Components;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public class ScrollSlidingTextTabStrip extends HorizontalScrollView implements zxb {
    public static final int q0 = 0;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public float J;
    public int K;
    public final GradientDrawable L;
    public int M;
    public int N;
    public final f73 O;
    public final SparseIntArray P;
    public final SparseIntArray Q;
    public final SparseIntArray R;
    public final SparseIntArray S;
    public float T;
    public int U;
    public int V;
    public int W;
    public final uyb a;
    public float a0;
    public b4a b;
    public float b0;
    public final cyb c;
    public short c0;
    public boolean d;
    public View d0;
    public boolean e;
    public final jd7 e0;
    public boolean f;
    public rm0 f0;
    public final Path g0;
    public int h;
    public final RectF h0;
    public final RectF i0;
    public final gn j0;
    public final gn k0;
    public final gn l0;
    public boolean m0;
    public int n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ScrollSlidingTextTabStrip(Context context, cyb cybVar) {
        super(context);
        this.r = -1;
        this.K = -1;
        this.M = gyb.C8;
        this.N = gyb.D8;
        f73 f73Var = f73.h;
        this.O = f73Var;
        this.P = new SparseIntArray(5);
        this.Q = new SparseIntArray(5);
        this.R = new SparseIntArray(5);
        this.S = new SparseIntArray(5);
        this.c0 = (short) 200;
        this.e0 = new jd7(this, (byte) 25);
        this.g0 = new Path();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new gn(420L, this, f73Var);
        this.k0 = new gn(420L, this, f73Var);
        this.l0 = new gn(420L, this, f73Var);
        this.o0 = true;
        this.c = cybVar;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.L = gradientDrawable;
        float O = bm.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        uyb uybVar = new uyb((byte) 15, context, this);
        this.a = uybVar;
        uybVar.setOrientation(0);
        uybVar.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        uybVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(uybVar);
        updateColors();
    }

    public final void a(final int i, CharSequence charSequence, SparseArray sparseArray) {
        TextView textView;
        CharSequence m;
        int i2 = this.h;
        this.h = i2 + 1;
        if (i2 == 0 && this.r == -1) {
            this.r = i;
        }
        this.P.put(i2, i);
        this.Q.put(i, i2);
        int i3 = this.r;
        if (i3 != -1 && i3 == i) {
            this.n = i2;
            this.y = 0;
        }
        if (sparseArray != null) {
            textView = (TextView) sparseArray.get(i);
            sparseArray.delete(i);
        } else {
            textView = null;
        }
        if (textView == null) {
            textView = new a4a(this, getContext(), i);
            textView.setGravity(17);
            textView.setTextAlignment(4);
            textView.setTextSize(1, 15.0f);
            textView.setSingleLine();
            textView.setMaxLines(1);
            textView.setTypeface(bm.o());
            textView.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
            textView.setOnClickListener(new w0(this, i, (byte) 25));
            textView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    b4a b4aVar;
                    int i4 = ScrollSlidingTextTabStrip.q0;
                    ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ScrollSlidingTextTabStrip.this;
                    if (!scrollSlidingTextTabStrip.p0 && (b4aVar = scrollSlidingTextTabStrip.b) != null && b4aVar.o2(i, view)) {
                        return true;
                    }
                    return false;
                }
            });
            uv7.i(textView);
        }
        textView.setText(ry3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        int M = bm.M(32.0f) + ((int) Math.ceil(xm5.h(m, textView.getPaint())));
        this.a.addView(textView, l3f.o(0, -1));
        this.s += M;
        this.S.put(i2, M);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.M));
    }

    public final void b() {
        float e = this.j0.e(false, 1.0f);
        RectF rectF = this.i0;
        rectF.set(getPaddingLeft(), 0.0f, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
        rectF.inset(bm.M(7.0f), bm.M(7.0f));
        int i = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        RectF rectF2 = this.h0;
        if (i >= 0) {
            rectF2.set(rectF);
        } else {
            bm.Y1(e, rectF2, rectF, rectF);
        }
        float height = rectF.height() / 2.0f;
        this.g0.rewind();
        this.g0.addRoundRect(rectF, height, height, Path.Direction.CW);
        rm0 rm0Var = this.f0;
        if (rm0Var != null) {
            rm0Var.setAlpha(255);
            this.f0.setBounds(((int) rectF.left) - bm.M(7.0f), 0, bm.M(7.0f) + ((int) rectF.right), getMeasuredHeight());
            this.f0.s(height);
        }
    }

    public final void c() {
        SparseIntArray sparseIntArray;
        SparseIntArray sparseIntArray2;
        int i;
        int i2;
        int i3;
        uyb uybVar = this.a;
        int childCount = uybVar.getChildCount();
        int i4 = 0;
        while (true) {
            sparseIntArray = this.R;
            sparseIntArray2 = this.S;
            if (i4 >= childCount) {
                break;
            }
            TextView textView = (TextView) uybVar.getChildAt(i4);
            if (this.n == i4) {
                i = this.M;
            } else {
                i = this.N;
            }
            textView.setTag(Integer.valueOf(i));
            if (this.n == i4) {
                i2 = this.M;
            } else {
                i2 = this.N;
            }
            textView.setTextColor(f(gyb.u0(i2, this.c)));
            if (this.e) {
                if (sparseIntArray.size() != sparseIntArray2.size() || sparseIntArray.get(i4) != sparseIntArray2.get(i4)) {
                    textView.requestLayout();
                }
            } else if (i4 == 0) {
                int i5 = textView.getLayoutParams().width;
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (childCount == 1) {
                    i3 = -2;
                } else {
                    i3 = 0;
                }
                layoutParams.width = i3;
                if (i5 != textView.getLayoutParams().width) {
                    textView.requestLayout();
                }
            }
            i4++;
        }
        sparseIntArray.clear();
        for (int i6 = 0; i6 < sparseIntArray2.size(); i6++) {
            sparseIntArray.put(sparseIntArray2.keyAt(i6), sparseIntArray2.valueAt(i6));
        }
    }

    public final int d(int i) {
        if (this.m0 && this.f0 == null) {
            return Math.max(bm.M(4.0f), (i - bm.M(28.0f)) / 2);
        }
        return bm.M(4.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        if (this.f0 != null) {
            if (this.j0.e(false, 1.0f) < 1.0f) {
                b();
            }
            canvas.translate(getScrollX(), 0.0f);
            this.f0.Z = this.l0.d(this.o0);
            this.f0.draw(canvas);
            canvas.clipPath(this.g0);
            canvas.translate(-getScrollX(), 0.0f);
            canvas.translate(this.k0.e(false, 0.0f), 0.0f);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        uyb uybVar = this.a;
        if (view == uybVar) {
            boolean drawChild = super.drawChild(canvas, view, j);
            int measuredHeight = getMeasuredHeight();
            float f = this.w + this.a0;
            float f2 = this.x + f + this.b0;
            View childAt = uybVar.getChildAt(this.n);
            if (this.p0 && childAt != null) {
                f += childAt.getTranslationX();
                f2 += childAt.getTranslationX();
            }
            GradientDrawable gradientDrawable = this.L;
            int alpha = gradientDrawable.getAlpha();
            gradientDrawable.setAlpha((int) (uybVar.getAlpha() * alpha));
            int d = d((measuredHeight - getPaddingTop()) - getPaddingBottom());
            gradientDrawable.setBounds(bm.M(4.0f) + getPaddingLeft() + ((int) f), getPaddingTop() + d, (getPaddingLeft() + ((int) f2)) - bm.M(4.0f), (measuredHeight - getPaddingBottom()) - d);
            gradientDrawable.draw(canvas);
            gradientDrawable.setAlpha(alpha);
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final boolean e(int i) {
        if (this.Q.get(i, -1) != -1) {
            return true;
        }
        return false;
    }

    public final SparseArray g() {
        SparseArray sparseArray = new SparseArray();
        int i = 0;
        while (true) {
            uyb uybVar = this.a;
            int childCount = uybVar.getChildCount();
            SparseIntArray sparseIntArray = this.P;
            if (i < childCount) {
                sparseArray.put(sparseIntArray.get(i), uybVar.getChildAt(i));
                i++;
            } else {
                sparseIntArray.clear();
                this.Q.clear();
                this.R.clear();
                this.S.clear();
                uybVar.removeAllViews();
                this.s = 0;
                this.h = 0;
                return sparseArray;
            }
        }
    }

    public float getAnimationIdicatorProgress() {
        return this.J;
    }

    public int getCurrentPosition() {
        return this.n;
    }

    public int getCurrentTabId() {
        return this.r;
    }

    public int getFirstTabId() {
        return this.P.get(0, 0);
    }

    public Drawable getSelectorDrawable() {
        return this.L;
    }

    public ArrayList<Integer> getTabIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            arrayList.add(Integer.valueOf(this.P.get(i)));
        }
        return arrayList;
    }

    public ViewGroup getTabsContainer() {
        return this.a;
    }

    public int getTabsCount() {
        return this.h;
    }

    public final void h(View view, int i, int i2) {
        boolean z;
        b4a b4aVar;
        if (i2 >= 0) {
            if (view != null || !this.I) {
                int i3 = this.n;
                if (i2 == i3 && (b4aVar = this.b) != null) {
                    b4aVar.d();
                    return;
                }
                if (i3 < i2) {
                    z = true;
                } else {
                    z = false;
                }
                this.K = -1;
                this.U = i3;
                this.n = i2;
                this.r = i;
                boolean z2 = this.I;
                jd7 jd7Var = this.e0;
                if (z2) {
                    bm.r(jd7Var);
                    this.I = false;
                }
                this.T = 0.0f;
                this.I = true;
                this.E = this.w;
                this.F = this.x;
                if (view != null) {
                    TextView textView = (TextView) view;
                    textView.getLayout();
                    this.H = textView.getMeasuredWidth();
                    this.G = ft8.g(textView.getMeasuredWidth(), this.H, 2, textView.getLeft());
                }
                setEnabled(false);
                bm.g3(jd7Var, 16L);
                b4a b4aVar2 = this.b;
                if (b4aVar2 != null) {
                    b4aVar2.c(i, z);
                }
                i(i2, true);
            }
        }
    }

    public final void i(int i, boolean z) {
        int left;
        int right;
        int i2;
        if (this.h != 0 && this.K != i) {
            this.K = i;
            uyb uybVar = this.a;
            TextView textView = (TextView) uybVar.getChildAt(i);
            if (textView != null) {
                int scrollX = getScrollX();
                View childAt = uybVar.getChildAt(i - 1);
                View childAt2 = uybVar.getChildAt(i + 1);
                int left2 = uybVar.getLeft();
                if (childAt != null) {
                    left = childAt.getLeft();
                } else {
                    left = textView.getLeft();
                }
                int i3 = left2 + left;
                int left3 = uybVar.getLeft();
                if (childAt2 != null) {
                    right = childAt2.getRight();
                } else {
                    right = textView.getRight();
                }
                int i4 = left3 + right;
                int M = bm.M(7.0f) + getPaddingLeft() + scrollX;
                int width = ((getWidth() + scrollX) - getPaddingRight()) - bm.M(7.0f);
                if (i3 < M) {
                    i2 = (scrollX + i3) - M;
                } else if (i4 > width) {
                    i2 = (scrollX + i4) - width;
                } else {
                    return;
                }
                if (z) {
                    smoothScrollTo(i2, 0);
                } else {
                    scrollTo(i2, 0);
                }
            }
        }
    }

    public final void j(float f, int i) {
        int i2;
        int i3 = this.Q.get(i, -1);
        if (i3 >= 0 && (i2 = this.n) != i3) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            uyb uybVar = this.a;
            TextView textView = (TextView) uybVar.getChildAt(i2);
            TextView textView2 = (TextView) uybVar.getChildAt(i3);
            if (textView != null && textView2 != null) {
                textView.getLayout();
                this.F = textView.getMeasuredWidth();
                this.E = ft8.g(textView.getMeasuredWidth(), this.F, 2, textView.getLeft());
                textView2.getLayout();
                this.H = textView2.getMeasuredWidth();
                this.G = ft8.g(textView2.getMeasuredWidth(), this.H, 2, textView2.getLeft());
                k(textView2, textView, f);
                if (f >= 1.0f) {
                    textView.setTag(Integer.valueOf(this.N));
                    textView2.setTag(Integer.valueOf(this.M));
                }
                i(uybVar.indexOfChild(textView2), true);
            }
            if (f >= 1.0f) {
                this.n = i3;
                this.r = i;
            }
        }
    }

    public final void k(TextView textView, TextView textView2, float f) {
        int i = this.M;
        cyb cybVar = this.c;
        int f2 = f(gyb.u0(i, cybVar));
        int f3 = f(gyb.u0(this.N, cybVar));
        int red = Color.red(f2);
        int green = Color.green(f2);
        int blue = Color.blue(f2);
        int alpha = Color.alpha(f2);
        int red2 = Color.red(f3);
        int green2 = Color.green(f3);
        int blue2 = Color.blue(f3);
        int alpha2 = Color.alpha(f3);
        textView2.setTextColor(Color.argb((int) (((alpha2 - alpha) * f) + alpha), (int) (((red2 - red) * f) + red), (int) (((green2 - green) * f) + green), (int) (((blue2 - blue) * f) + blue)));
        textView.setTextColor(Color.argb((int) (((alpha - alpha2) * f) + alpha2), (int) (((red - red2) * f) + red2), (int) (((green - green2) * f) + green2), (int) (((blue - blue2) * f) + blue2)));
        int i2 = this.E;
        this.w = (int) (((this.G - i2) * f) + i2);
        int i3 = this.F;
        this.x = (int) (((this.H - i3) * f) + i3);
        invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int i6 = i3 - i;
        if (this.y != i6) {
            this.y = i6;
            this.K = -1;
            if (this.I) {
                bm.r(this.e0);
                this.I = false;
                setEnabled(true);
                b4a b4aVar = this.b;
                if (b4aVar != null) {
                    b4aVar.a(1.0f);
                }
            }
            TextView textView = (TextView) this.a.getChildAt(this.n);
            if (textView != null) {
                textView.getLayout();
                this.x = textView.getMeasuredWidth();
                int left = textView.getLeft();
                int measuredWidth = textView.getMeasuredWidth();
                int i7 = this.x;
                int g = ft8.g(measuredWidth, i7, 2, left);
                this.w = g;
                int i8 = this.V;
                if (i8 > 0 && (i5 = this.W) > 0) {
                    if (i8 != g || i5 != i7) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat.addUpdateListener(new co(this, i8 - g, i5 - i7, (byte) 4));
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(f73.f);
                        ofFloat.start();
                    }
                    this.V = 0;
                    this.W = 0;
                }
            }
        }
        b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) - bm.M(22.0f);
        uyb uybVar = this.a;
        int childCount = uybVar.getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = uybVar.getChildAt(i3);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            float f = layoutParams.weight;
            int i4 = layoutParams.width;
            boolean z2 = this.e;
            SparseIntArray sparseIntArray = this.S;
            if (z2) {
                layoutParams.weight = 0.0f;
                layoutParams.width = sparseIntArray.get(i3);
            } else {
                int i5 = this.s;
                if (i5 > size) {
                    layoutParams.weight = 0.0f;
                    layoutParams.width = -2;
                } else if (this.d) {
                    layoutParams.weight = 1.0f / childCount;
                    layoutParams.width = 0;
                } else if (i3 == 0 && childCount == 1) {
                    layoutParams.weight = 0.0f;
                    layoutParams.width = -2;
                } else {
                    layoutParams.weight = bm.U1(1.0f / childCount, (1.0f / i5) * sparseIntArray.get(i3), 0.5f);
                    layoutParams.width = -2;
                }
            }
            if (Math.abs(f - layoutParams.weight) > 0.001f || i4 != layoutParams.width) {
                childAt.setLayoutParams(layoutParams);
                childAt.requestLayout();
            }
        }
        float weightSum = uybVar.getWeightSum();
        if (childCount != 1 && this.s <= size) {
            uybVar.setWeightSum(1.0f);
        } else {
            uybVar.setWeightSum(0.0f);
        }
        if (Math.abs(weightSum - uybVar.getWeightSum()) > 0.1f) {
            uybVar.requestLayout();
        }
        super.onMeasure(i, i2);
        if (getMeasuredWidth() < View.MeasureSpec.getSize(i)) {
            z = true;
        }
        this.f = z;
        b();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.J = f;
        int i = this.n;
        uyb uybVar = this.a;
        TextView textView = (TextView) uybVar.getChildAt(i);
        TextView textView2 = (TextView) uybVar.getChildAt(this.U);
        if (textView2 != null && textView != null) {
            k(textView, textView2, f);
            if (f >= 1.0f) {
                textView2.setTag(Integer.valueOf(this.N));
                textView.setTag(Integer.valueOf(this.M));
            }
            b4a b4aVar = this.b;
            if (b4aVar != null) {
                b4aVar.a(f);
            }
        }
    }

    public void setBlurredBackground(rm0 rm0Var) {
        this.f0 = rm0Var;
        rm0Var.setCallback(this);
    }

    public void setCompactPills(boolean z) {
        if (this.m0 == z) {
            return;
        }
        this.m0 = z;
        updateColors();
        requestLayout();
    }

    public void setDelegate(b4a b4aVar) {
        this.b = b4aVar;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        uyb uybVar = this.a;
        int childCount = uybVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            uybVar.getChildAt(i).setEnabled(z);
        }
    }

    public void setInitialTabId(int i) {
        this.n0 = true;
        this.r = i;
        int i2 = this.Q.get(i);
        if (((TextView) this.a.getChildAt(i2)) != null) {
            this.n = i2;
            this.y = 0;
            c();
            requestLayout();
        }
    }

    public void setOpen(boolean z) {
        float f;
        float f2;
        if (z == this.o0) {
            return;
        }
        this.o0 = z;
        float f3 = 6.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 6.0f;
        }
        int M = bm.M(f);
        int paddingTop = getPaddingTop();
        if (this.o0) {
            f2 = 0.0f;
        } else {
            f2 = 6.0f;
        }
        setPadding(M, paddingTop, bm.M(f2), getPaddingBottom());
        invalidate();
        if (!this.f) {
            this.h0.set(this.i0);
            this.j0.e(true, 0.0f);
            if (!this.o0) {
                f3 = -6.0f;
            }
            this.k0.e(true, bm.M(f3));
        }
        b();
    }

    public void setReordering(boolean z) {
        if (this.p0 == z) {
            return;
        }
        this.p0 = z;
        bm.d0(this.a, new jn0((byte) 12));
    }

    public void setUseMinimalWidth(boolean z) {
        int i;
        this.e = z;
        if (this.e) {
            i = -2;
        } else {
            i = -1;
        }
        this.a.setLayoutParams(new FrameLayout.LayoutParams(i, -1));
    }

    public void setUseSameWidth(boolean z) {
        this.d = z;
    }

    @Override
    public final void updateColors() {
        cyb cybVar;
        int i;
        uyb uybVar = this.a;
        int childCount = uybVar.getChildCount();
        int i2 = 0;
        while (true) {
            cybVar = this.c;
            if (i2 >= childCount) {
                break;
            }
            TextView textView = (TextView) uybVar.getChildAt(i2);
            if (this.n == i2) {
                i = this.M;
            } else {
                i = this.N;
            }
            textView.setTextColor(f(gyb.u0(i, cybVar)));
            textView.setBackground(new uy0(this, gyb.c0(gyb.p1(0.15f, f(gyb.u0(this.M, cybVar))), 7, bm.M(14.0f))));
            if (this.m0) {
                textView.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
            }
            i2++;
        }
        this.L.setColor(gyb.p1(0.15f, f(gyb.u0(this.M, cybVar))));
        rm0 rm0Var = this.f0;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public int f(int i) {
        return i;
    }
}
