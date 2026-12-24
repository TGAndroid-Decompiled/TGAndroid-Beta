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
public class ScrollSlidingTextTabStrip extends HorizontalScrollView implements e8c {
    public static final int t0 = 0;
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public float M;
    public int N;
    public final GradientDrawable O;
    public int P;
    public int Q;
    public final m93 R;
    public final SparseIntArray S;
    public final SparseIntArray T;
    public final SparseIntArray U;
    public final SparseIntArray V;
    public float W;
    public final z8c a;
    public int a0;
    public fda b;
    public int b0;
    public final h8c c;
    public int c0;
    public boolean d;
    public float d0;
    public boolean e;
    public float e0;
    public boolean f;
    public short f0;
    public View g0;
    public int h;
    public final kk7 h0;
    public io0 i0;
    public final Path j0;
    public final RectF k0;
    public final RectF l0;
    public final io m0;
    public int n;
    public final io n0;
    public final io o0;
    public boolean p0;
    public boolean q0;
    public int r;
    public boolean r0;
    public int s;
    public boolean s0;
    public int w;
    public int x;
    public int y;

    public ScrollSlidingTextTabStrip(Context context, h8c h8cVar) {
        super(context);
        this.r = -1;
        this.N = -1;
        this.P = l8c.C8;
        this.Q = l8c.D8;
        m93 m93Var = m93.h;
        this.R = m93Var;
        this.S = new SparseIntArray(5);
        this.T = new SparseIntArray(5);
        this.U = new SparseIntArray(5);
        this.V = new SparseIntArray(5);
        this.f0 = (short) 200;
        this.h0 = new kk7(this, (byte) 25);
        this.j0 = new Path();
        this.k0 = new RectF();
        this.l0 = new RectF();
        this.m0 = new io(420L, this, m93Var);
        this.n0 = new io(420L, this, m93Var);
        this.o0 = new io(420L, this, m93Var);
        this.r0 = true;
        this.c = h8cVar;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.O = gradientDrawable;
        float O = cn.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        z8c z8cVar = new z8c((byte) 16, context, this);
        this.a = z8cVar;
        z8cVar.setOrientation(0);
        z8cVar.setPadding(cn.M(7.0f), 0, cn.M(7.0f), 0);
        z8cVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(z8cVar);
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
        this.S.put(i2, i);
        this.T.put(i, i2);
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
            textView = new eda(this, getContext(), i);
            textView.setGravity(17);
            textView.setTextAlignment(4);
            textView.setTextSize(1, 15.0f);
            textView.setSingleLine();
            textView.setMaxLines(1);
            textView.setTypeface(cn.o());
            textView.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
            textView.setOnClickListener(new v0(this, i, (byte) 25));
            textView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    fda fdaVar;
                    int i4 = ScrollSlidingTextTabStrip.t0;
                    ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ScrollSlidingTextTabStrip.this;
                    if (!scrollSlidingTextTabStrip.s0 && (fdaVar = scrollSlidingTextTabStrip.b) != null && fdaVar.Y0(i, view)) {
                        return true;
                    }
                    return false;
                }
            });
            j38.i(textView);
        }
        textView.setText(u24.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        int M = cn.M(32.0f) + ((int) Math.ceil(ws5.h(m, textView.getPaint())));
        this.a.addView(textView, mgf.o(0, -1));
        this.s += M;
        this.V.put(i2, M);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.P));
    }

    public final void b() {
        float f = this.m0.f(false, 1.0f);
        RectF rectF = this.l0;
        rectF.set(getPaddingLeft(), 0.0f, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
        rectF.inset(cn.M(7.0f), cn.M(7.0f));
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF2 = this.k0;
        if (i >= 0) {
            rectF2.set(rectF);
        } else {
            cn.Z1(f, rectF2, rectF, rectF);
        }
        float height = rectF.height() / 2.0f;
        this.j0.rewind();
        this.j0.addRoundRect(rectF, height, height, Path.Direction.CW);
        io0 io0Var = this.i0;
        if (io0Var != null) {
            io0Var.setAlpha(255);
            this.i0.setBounds(((int) rectF.left) - cn.M(7.0f), 0, cn.M(7.0f) + ((int) rectF.right), getMeasuredHeight());
            this.i0.s(height);
        }
    }

    public final void c() {
        SparseIntArray sparseIntArray;
        SparseIntArray sparseIntArray2;
        int i;
        int i2;
        int i3;
        z8c z8cVar = this.a;
        int childCount = z8cVar.getChildCount();
        int i4 = 0;
        while (true) {
            sparseIntArray = this.U;
            sparseIntArray2 = this.V;
            if (i4 >= childCount) {
                break;
            }
            TextView textView = (TextView) z8cVar.getChildAt(i4);
            if (this.n == i4) {
                i = this.P;
            } else {
                i = this.Q;
            }
            textView.setTag(Integer.valueOf(i));
            if (this.n == i4) {
                i2 = this.P;
            } else {
                i2 = this.Q;
            }
            textView.setTextColor(f(l8c.u0(i2, this.c)));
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
        if (this.p0 && this.i0 == null) {
            return Math.max(cn.M(4.0f), (i - cn.M(28.0f)) / 2);
        }
        return cn.M(4.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        if (this.i0 != null) {
            if (this.m0.f(false, 1.0f) < 1.0f) {
                b();
            }
            canvas.translate(getScrollX(), 0.0f);
            this.i0.a0 = this.o0.e(this.r0);
            this.i0.draw(canvas);
            canvas.clipPath(this.j0);
            canvas.translate(-getScrollX(), 0.0f);
            canvas.translate(this.n0.f(false, 0.0f), 0.0f);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        z8c z8cVar = this.a;
        if (view == z8cVar) {
            boolean drawChild = super.drawChild(canvas, view, j);
            int measuredHeight = getMeasuredHeight();
            float f = this.w + this.d0;
            float f2 = this.x + f + this.e0;
            View childAt = z8cVar.getChildAt(this.n);
            if (this.s0 && childAt != null) {
                f += childAt.getTranslationX();
                f2 += childAt.getTranslationX();
            }
            GradientDrawable gradientDrawable = this.O;
            int alpha = gradientDrawable.getAlpha();
            gradientDrawable.setAlpha((int) (z8cVar.getAlpha() * alpha));
            int d = d((measuredHeight - getPaddingTop()) - getPaddingBottom());
            gradientDrawable.setBounds(cn.M(4.0f) + getPaddingLeft() + ((int) f), getPaddingTop() + d, (getPaddingLeft() + ((int) f2)) - cn.M(4.0f), (measuredHeight - getPaddingBottom()) - d);
            gradientDrawable.draw(canvas);
            gradientDrawable.setAlpha(alpha);
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final boolean e(int i) {
        if (this.T.get(i, -1) != -1) {
            return true;
        }
        return false;
    }

    public final SparseArray g() {
        SparseArray sparseArray = new SparseArray();
        int i = 0;
        while (true) {
            z8c z8cVar = this.a;
            int childCount = z8cVar.getChildCount();
            SparseIntArray sparseIntArray = this.S;
            if (i < childCount) {
                sparseArray.put(sparseIntArray.get(i), z8cVar.getChildAt(i));
                i++;
            } else {
                sparseIntArray.clear();
                this.T.clear();
                this.U.clear();
                this.V.clear();
                z8cVar.removeAllViews();
                this.s = 0;
                this.h = 0;
                return sparseArray;
            }
        }
    }

    public float getAnimationIdicatorProgress() {
        return this.M;
    }

    public int getCurrentPosition() {
        return this.n;
    }

    public int getCurrentTabId() {
        return this.r;
    }

    public int getFirstTabId() {
        return this.S.get(0, 0);
    }

    public Drawable getSelectorDrawable() {
        return this.O;
    }

    public ArrayList<Integer> getTabIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            arrayList.add(Integer.valueOf(this.S.get(i)));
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
        fda fdaVar;
        if (i2 >= 0) {
            if (view != null || !this.L) {
                int i3 = this.n;
                if (i2 == i3 && (fdaVar = this.b) != null) {
                    fdaVar.e();
                    return;
                }
                if (i3 < i2) {
                    z = true;
                } else {
                    z = false;
                }
                this.N = -1;
                this.a0 = i3;
                this.n = i2;
                this.r = i;
                boolean z2 = this.L;
                kk7 kk7Var = this.h0;
                if (z2) {
                    cn.r(kk7Var);
                    this.L = false;
                }
                this.W = 0.0f;
                this.L = true;
                this.H = this.w;
                this.I = this.x;
                if (view != null) {
                    TextView textView = (TextView) view;
                    textView.getLayout();
                    this.K = textView.getMeasuredWidth();
                    this.J = j19.h(textView.getMeasuredWidth(), this.K, 2, textView.getLeft());
                }
                setEnabled(false);
                cn.h3(kk7Var, 16L);
                fda fdaVar2 = this.b;
                if (fdaVar2 != null) {
                    fdaVar2.d(i, z);
                }
                i(i2, true);
            }
        }
    }

    public final void i(int i, boolean z) {
        int left;
        int right;
        int i2;
        if (this.h != 0 && this.N != i) {
            this.N = i;
            z8c z8cVar = this.a;
            TextView textView = (TextView) z8cVar.getChildAt(i);
            if (textView != null) {
                int scrollX = getScrollX();
                View childAt = z8cVar.getChildAt(i - 1);
                View childAt2 = z8cVar.getChildAt(i + 1);
                int left2 = z8cVar.getLeft();
                if (childAt != null) {
                    left = childAt.getLeft();
                } else {
                    left = textView.getLeft();
                }
                int i3 = left2 + left;
                int left3 = z8cVar.getLeft();
                if (childAt2 != null) {
                    right = childAt2.getRight();
                } else {
                    right = textView.getRight();
                }
                int i4 = left3 + right;
                int M = cn.M(7.0f) + getPaddingLeft() + scrollX;
                int width = ((getWidth() + scrollX) - getPaddingRight()) - cn.M(7.0f);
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
        int i3 = this.T.get(i, -1);
        if (i3 >= 0 && (i2 = this.n) != i3) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            z8c z8cVar = this.a;
            TextView textView = (TextView) z8cVar.getChildAt(i2);
            TextView textView2 = (TextView) z8cVar.getChildAt(i3);
            if (textView != null && textView2 != null) {
                textView.getLayout();
                this.I = textView.getMeasuredWidth();
                this.H = j19.h(textView.getMeasuredWidth(), this.I, 2, textView.getLeft());
                textView2.getLayout();
                this.K = textView2.getMeasuredWidth();
                this.J = j19.h(textView2.getMeasuredWidth(), this.K, 2, textView2.getLeft());
                k(textView2, textView, f);
                if (f >= 1.0f) {
                    textView.setTag(Integer.valueOf(this.Q));
                    textView2.setTag(Integer.valueOf(this.P));
                }
                i(z8cVar.indexOfChild(textView2), true);
            }
            if (f >= 1.0f) {
                this.n = i3;
                this.r = i;
            }
        }
    }

    public final void k(TextView textView, TextView textView2, float f) {
        int i = this.P;
        h8c h8cVar = this.c;
        int f2 = f(l8c.u0(i, h8cVar));
        int f3 = f(l8c.u0(this.Q, h8cVar));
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
        int i2 = this.H;
        this.w = (int) (((this.J - i2) * f) + i2);
        int i3 = this.I;
        this.x = (int) (((this.K - i3) * f) + i3);
        invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int i6 = i3 - i;
        if (this.y != i6) {
            this.y = i6;
            this.N = -1;
            if (this.L) {
                cn.r(this.h0);
                this.L = false;
                setEnabled(true);
                fda fdaVar = this.b;
                if (fdaVar != null) {
                    fdaVar.a(1.0f);
                }
            }
            TextView textView = (TextView) this.a.getChildAt(this.n);
            if (textView != null) {
                textView.getLayout();
                this.x = textView.getMeasuredWidth();
                int left = textView.getLeft();
                int measuredWidth = textView.getMeasuredWidth();
                int i7 = this.x;
                int h = j19.h(measuredWidth, i7, 2, left);
                this.w = h;
                int i8 = this.b0;
                if (i8 > 0 && (i5 = this.c0) > 0) {
                    if (i8 != h || i5 != i7) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat.addUpdateListener(new ep(this, i8 - h, i5 - i7, (byte) 4));
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(m93.f);
                        ofFloat.start();
                    }
                    this.b0 = 0;
                    this.c0 = 0;
                }
            }
        }
        b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) - cn.M(22.0f);
        z8c z8cVar = this.a;
        int childCount = z8cVar.getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = z8cVar.getChildAt(i3);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            float f = layoutParams.weight;
            int i4 = layoutParams.width;
            boolean z2 = this.e;
            SparseIntArray sparseIntArray = this.V;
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
                    layoutParams.weight = cn.V1(1.0f / childCount, (1.0f / i5) * sparseIntArray.get(i3), 0.5f);
                    layoutParams.width = -2;
                }
            }
            if (Math.abs(f - layoutParams.weight) > 0.001f || i4 != layoutParams.width) {
                childAt.setLayoutParams(layoutParams);
                childAt.requestLayout();
            }
        }
        float weightSum = z8cVar.getWeightSum();
        if (childCount != 1 && this.s <= size) {
            z8cVar.setWeightSum(1.0f);
        } else {
            z8cVar.setWeightSum(0.0f);
        }
        if (Math.abs(weightSum - z8cVar.getWeightSum()) > 0.1f) {
            z8cVar.requestLayout();
        }
        super.onMeasure(i, i2);
        if (getMeasuredWidth() < View.MeasureSpec.getSize(i)) {
            z = true;
        }
        this.f = z;
        b();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.M = f;
        int i = this.n;
        z8c z8cVar = this.a;
        TextView textView = (TextView) z8cVar.getChildAt(i);
        TextView textView2 = (TextView) z8cVar.getChildAt(this.a0);
        if (textView2 != null && textView != null) {
            k(textView, textView2, f);
            if (f >= 1.0f) {
                textView2.setTag(Integer.valueOf(this.Q));
                textView.setTag(Integer.valueOf(this.P));
            }
            fda fdaVar = this.b;
            if (fdaVar != null) {
                fdaVar.a(f);
            }
        }
    }

    public void setBlurredBackground(io0 io0Var) {
        this.i0 = io0Var;
        io0Var.setCallback(this);
    }

    public void setCompactPills(boolean z) {
        if (this.p0 == z) {
            return;
        }
        this.p0 = z;
        updateColors();
        requestLayout();
    }

    public void setDelegate(fda fdaVar) {
        this.b = fdaVar;
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        z8c z8cVar = this.a;
        int childCount = z8cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            z8cVar.getChildAt(i).setEnabled(z);
        }
    }

    public void setInitialTabId(int i) {
        this.q0 = true;
        this.r = i;
        int i2 = this.T.get(i);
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
        if (z == this.r0) {
            return;
        }
        this.r0 = z;
        float f3 = 6.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 6.0f;
        }
        int M = cn.M(f);
        int paddingTop = getPaddingTop();
        if (this.r0) {
            f2 = 0.0f;
        } else {
            f2 = 6.0f;
        }
        setPadding(M, paddingTop, cn.M(f2), getPaddingBottom());
        invalidate();
        if (!this.f) {
            this.k0.set(this.l0);
            this.m0.f(true, 0.0f);
            if (!this.r0) {
                f3 = -6.0f;
            }
            this.n0.f(true, cn.M(f3));
        }
        b();
    }

    public void setReordering(boolean z) {
        if (this.s0 == z) {
            return;
        }
        this.s0 = z;
        cn.d0(this.a, new ap0((byte) 12));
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
        h8c h8cVar;
        int i;
        z8c z8cVar = this.a;
        int childCount = z8cVar.getChildCount();
        int i2 = 0;
        while (true) {
            h8cVar = this.c;
            if (i2 >= childCount) {
                break;
            }
            TextView textView = (TextView) z8cVar.getChildAt(i2);
            if (this.n == i2) {
                i = this.P;
            } else {
                i = this.Q;
            }
            textView.setTextColor(f(l8c.u0(i, h8cVar)));
            textView.setBackground(new h01(this, l8c.d0(l8c.q1(0.15f, f(l8c.u0(this.P, h8cVar))), 7, cn.M(14.0f))));
            if (this.p0) {
                textView.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
            }
            i2++;
        }
        this.O.setColor(l8c.q1(0.15f, f(l8c.u0(this.P, h8cVar))));
        io0 io0Var = this.i0;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.i0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public int f(int i) {
        return i;
    }
}
