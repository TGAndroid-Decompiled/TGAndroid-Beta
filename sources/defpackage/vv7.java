package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public class vv7 extends LinearLayout implements tue {
    public static final t43 B0 = new t43(0.0f, 0.5f, 0.5f, 1.0f);
    public int A0;
    public int H;
    public boolean I;
    public int J;
    public boolean K;
    public int L;
    public int M;
    public tv7 N;
    public sv7 O;
    public rv7 P;
    public long Q;
    public final SparseArray R;
    public int[] S;
    public final Paint T;
    public int U;
    public int V;
    public int W;
    public boolean a;
    public final ez9 a0;
    public int b;
    public final ez9 b0;
    public int c;
    public int c0;
    public int d;
    public my d0;
    public final TextView e;
    public float e0;
    public final int f;
    public long f0;
    public float g0;
    public final int h;
    public VelocityTracker h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public boolean l0;
    public boolean m0;
    public final int n;
    public final Paint n0;
    public final int o0;
    public byte p0;
    public int q0;
    public int r;
    public int r0;
    public final boolean s;
    public boolean s0;
    public boolean t0;
    public final uv7 u0;
    public int v0;
    public final int w;
    public final wue w0;
    public int x;
    public boolean x0;
    public String[] y;
    public zjf y0;
    public Integer z0;

    public vv7(int i, wue wueVar, Context context) {
        super(context);
        this.b = 3;
        this.c = 1;
        this.Q = 300L;
        this.R = new SparseArray();
        this.S = new int[this.b];
        this.V = Integer.MIN_VALUE;
        this.p0 = (byte) 0;
        this.v0 = -1;
        this.x0 = true;
        this.w0 = wueVar;
        int M = pm.M(i);
        this.w = M;
        Paint paint = new Paint();
        this.n0 = paint;
        paint.setColor(ave.u0(ave.xi, wueVar));
        this.o0 = (int) TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics());
        TypedValue.applyDimension(1, 48.0f, getResources().getDisplayMetrics());
        this.f = -1;
        int applyDimension = (int) TypedValue.applyDimension(1, 180.0f, getResources().getDisplayMetrics());
        this.h = applyDimension;
        int i2 = this.f;
        if (i2 != -1 && applyDimension != -1 && i2 > applyDimension) {
            qf6.j("minHeight > maxHeight");
            throw null;
        }
        this.n = (int) TypedValue.applyDimension(1, 64.0f, getResources().getDisplayMetrics());
        this.r = -1;
        this.s = true;
        this.u0 = new uv7(this);
        setWillNotDraw(false);
        TextView textView = new TextView(getContext());
        this.e = textView;
        textView.setGravity(17);
        this.e.setSingleLine(true);
        bwe.X(this.e, ave.d5, wueVar);
        this.e.setBackgroundResource(0);
        float f = M;
        this.e.setTextSize(0, f);
        this.e.setVisibility(4);
        addView(this.e, new LinearLayout.LayoutParams(-1, -2));
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.i0 = viewConfiguration.getScaledTouchSlop();
        this.j0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.k0 = viewConfiguration.getScaledMaximumFlingVelocity() / 8;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setTextSize(f);
        paint2.setTypeface(this.e.getTypeface());
        paint2.setColor(this.e.getTextColors().getColorForState(LinearLayout.ENABLED_STATE_SET, -1));
        this.T = paint2;
        this.a0 = new ez9(getContext(), null);
        this.b0 = new ez9(getContext(), new DecelerateInterpolator(2.5f));
        n();
        setImportantForAccessibility(1);
        setAccessibilityDelegate(new qv7(this));
    }

    public static int g(int i, int i2) {
        if (i2 != -1) {
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            if (mode != Integer.MIN_VALUE) {
                if (mode != 0) {
                    if (mode != 1073741824) {
                        qf6.j(loa.k(mode, "Unknown measure mode: "));
                        return 0;
                    }
                } else {
                    return View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
                }
            } else {
                return View.MeasureSpec.makeMeasureSpec(Math.min(size, i2), 1073741824);
            }
        }
        return i;
    }

    public static int k(int i, int i2, int i3) {
        if (i != -1) {
            int max = Math.max(i, i2);
            int mode = View.MeasureSpec.getMode(i3);
            int size = View.MeasureSpec.getSize(i3);
            if (mode != Integer.MIN_VALUE) {
                if (mode == 1073741824) {
                    return size;
                }
            } else if (size < max) {
                return size | 16777216;
            }
            return max;
        }
        return i2;
    }

    public final void a(boolean z) {
        this.e.setVisibility(4);
        if (!h(this.a0)) {
            h(this.b0);
        }
        this.c0 = 0;
        int i = this.U;
        ez9 ez9Var = this.a0;
        if (z) {
            ez9Var.d(-i, 300);
        } else {
            ez9Var.d(i, 300);
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.xi));
    }

    public final void b(int i) {
        String str;
        SparseArray sparseArray = this.R;
        if (((String) sparseArray.get(i)) != null) {
            return;
        }
        int i2 = this.H;
        if (i >= i2 && i <= this.J) {
            String[] strArr = this.y;
            if (strArr != null) {
                str = strArr[i - i2];
            } else {
                rv7 rv7Var = this.P;
                if (rv7Var != null) {
                    str = rv7Var.b(i);
                } else {
                    str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i));
                }
            }
        } else {
            str = "";
        }
        sparseArray.put(i, str);
    }

    public final boolean c() {
        int i = this.V - this.W;
        if (i == 0) {
            return false;
        }
        this.c0 = 0;
        int abs = Math.abs(i);
        int i2 = this.U;
        if (abs > i2 / 2) {
            if (i > 0) {
                i2 = -i2;
            }
            i += i2;
        }
        this.b0.d(i, 800);
        invalidate();
        return true;
    }

    @Override
    public final void computeScroll() {
        ez9 ez9Var;
        ez9 ez9Var2 = this.a0;
        if (ez9Var2.q) {
            ez9Var = this.b0;
            if (ez9Var.q) {
                return;
            }
        } else {
            ez9Var = ez9Var2;
        }
        ez9Var.b();
        int i = ez9Var.k;
        int i2 = this.c0;
        if (i2 == 0) {
            i2 = ez9Var.c;
            this.c0 = i2;
        }
        scrollBy(0, i - i2);
        this.c0 = i;
        if (ez9Var.q) {
            if (ez9Var == ez9Var2) {
                if (!c()) {
                    n();
                }
                i(0);
                return;
            } else if (this.p0 != 1) {
                n();
                return;
            } else {
                return;
            }
        }
        invalidate();
    }

    @Override
    public final int computeVerticalScrollExtent() {
        return getHeight();
    }

    @Override
    public final int computeVerticalScrollOffset() {
        return this.W;
    }

    @Override
    public final int computeVerticalScrollRange() {
        return ((this.J - this.H) + 1) * this.U;
    }

    public CharSequence d(int i) {
        return this.e.getText();
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vv7.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            j();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            j();
        }
        return super.dispatchTrackballEvent(motionEvent);
    }

    public final int e(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.K && i > (i5 = this.J) && (i7 = i5 - (i6 = this.H)) != 0) {
            return (((i - i5) % i7) + i6) - 1;
        }
        if (this.I && i < (i2 = this.H) && (i4 = (i3 = this.J) - i2) != 0) {
            return (i3 - ((i2 - i) % i4)) + 1;
        }
        return i;
    }

    public final void f() {
        this.R.clear();
        int[] iArr = this.S;
        int value = getValue();
        for (int i = 0; i < this.S.length; i++) {
            int i2 = (i - this.c) + value;
            if (this.l0) {
                i2 = e(i2);
            }
            iArr[i] = i2;
            b(i2);
        }
    }

    @Override
    public float getBottomFadingEdgeStrength() {
        return 0.9f;
    }

    public String[] getDisplayedValues() {
        return this.y;
    }

    public int getItemsCount() {
        return this.b;
    }

    public int getMaxValue() {
        return this.J;
    }

    public int getMinValue() {
        return this.H;
    }

    @Override
    public int getSolidColor() {
        return 0;
    }

    @Override
    public float getTopFadingEdgeStrength() {
        return 0.9f;
    }

    public int getValue() {
        return this.L;
    }

    public boolean getWrapSelectorWheel() {
        return this.l0;
    }

    public final boolean h(ez9 ez9Var) {
        ez9Var.q = true;
        int i = ez9Var.e - ez9Var.k;
        int i2 = this.V - ((this.W + i) % this.U);
        if (i2 == 0) {
            return false;
        }
        int abs = Math.abs(i2);
        int i3 = this.U;
        if (abs > i3 / 2) {
            if (i2 > 0) {
                i2 -= i3;
            } else {
                i2 += i3;
            }
        }
        scrollBy(0, i + i2);
        return true;
    }

    public final void i(int i) {
        String str;
        if (this.p0 != i) {
            this.p0 = i;
            sv7 sv7Var = this.O;
            if (sv7Var != null) {
                sv7Var.c(i);
            }
            if (i == 0) {
                AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    String[] strArr = this.y;
                    int i2 = this.L;
                    if (strArr == null) {
                        rv7 rv7Var = this.P;
                        if (rv7Var != null) {
                            str = rv7Var.b(i2);
                        } else {
                            str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i2));
                        }
                    } else {
                        str = strArr[i2 - this.H];
                    }
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(16384);
                    obtain.getText().add(str);
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
            }
        }
    }

    public final void j() {
        my myVar = this.d0;
        if (myVar != null) {
            removeCallbacks(myVar);
        }
        this.u0.a();
    }

    public final void l(int i, boolean z) {
        int min;
        sv7 sv7Var;
        tv7 tv7Var;
        if (this.L != i) {
            if (this.l0) {
                min = e(i);
            } else {
                min = Math.min(Math.max(i, this.H), this.J);
            }
            int i2 = this.L;
            this.M = min;
            this.L = min;
            n();
            if (Math.abs(i2 - min) > 0.9f) {
                pm.c4(this);
            }
            if (z && (tv7Var = this.N) != null) {
                tv7Var.f(this, this.L);
            }
            f();
            invalidate();
            if (this.p0 == 0 && (sv7Var = this.O) != null) {
                sv7Var.c(0);
            }
        }
    }

    public final void m() {
        int i;
        if (this.s) {
            String[] strArr = this.y;
            Paint paint = this.T;
            int i2 = 0;
            if (strArr == null) {
                float f = 0.0f;
                for (int i3 = 0; i3 <= 9; i3++) {
                    float measureText = paint.measureText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i3)));
                    if (measureText > f) {
                        f = measureText;
                    }
                }
                for (int i4 = this.J; i4 > 0; i4 /= 10) {
                    i2++;
                }
                i = (int) (i2 * f);
            } else {
                int length = strArr.length;
                int i5 = 0;
                while (i2 < length) {
                    float measureText2 = paint.measureText(strArr[i2]);
                    if (measureText2 > i5) {
                        i5 = (int) measureText2;
                    }
                    i2++;
                }
                i = i5;
            }
            TextView textView = this.e;
            int paddingRight = textView.getPaddingRight() + textView.getPaddingLeft() + i;
            if (this.r != paddingRight) {
                int i6 = this.n;
                if (paddingRight > i6) {
                    this.r = paddingRight;
                } else {
                    this.r = i6;
                }
                invalidate();
            }
        }
    }

    public final void n() {
        String str;
        String[] strArr = this.y;
        int i = this.L;
        if (strArr == null) {
            rv7 rv7Var = this.P;
            if (rv7Var != null) {
                str = rv7Var.b(i);
            } else {
                str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i));
            }
        } else {
            str = strArr[i - this.H];
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView = this.e;
            if (!str.equals(textView.getText().toString())) {
                textView.setText(str);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float width;
        int i;
        float measuredHeight;
        boolean z;
        int i2;
        int i3 = this.A0;
        Paint paint = this.T;
        int i4 = 3;
        if (i3 == 5) {
            paint.setTextAlign(Paint.Align.RIGHT);
            width = getWidth();
        } else if (i3 == 3) {
            paint.setTextAlign(Paint.Align.LEFT);
            width = 0.0f;
        } else {
            paint.setTextAlign(Paint.Align.CENTER);
            width = getWidth() / 2.0f;
        }
        float f = width + this.d;
        float f2 = this.W;
        int[] iArr = this.S;
        int i5 = 0;
        while (i5 < iArr.length) {
            String str = (String) this.R.get(iArr[i5]);
            if (str != null && (i5 != this.c || this.e.getVisibility() != 0)) {
                if (this.b > i4) {
                    float measuredHeight2 = getMeasuredHeight() * 0.5f;
                    float textSize = f2 - (paint.getTextSize() / 2.0f);
                    if (textSize < getMeasuredHeight() / 2.0f) {
                        measuredHeight = textSize / measuredHeight2;
                        z = true;
                    } else {
                        measuredHeight = (getMeasuredHeight() - textSize) / measuredHeight2;
                        z = false;
                    }
                    float interpolation = B0.getInterpolation(Utilities.i(measuredHeight, 1.0f, 0.0f));
                    float textSize2 = paint.getTextSize() * (1.0f - interpolation);
                    if (!z) {
                        textSize2 = -textSize2;
                    }
                    canvas.save();
                    canvas.translate(0.0f, textSize2);
                    canvas.scale((0.2f * interpolation) + 0.8f, interpolation, f, textSize);
                    if (interpolation < 0.1f) {
                        i2 = paint.getAlpha();
                        paint.setAlpha((int) ((i2 * interpolation) / 0.1f));
                    } else {
                        i2 = -1;
                    }
                    canvas.drawText(str, f, f2, paint);
                    canvas.restore();
                    if (i2 != -1) {
                        paint.setAlpha(i2);
                    }
                } else {
                    canvas.drawText(str, f, f2, paint);
                }
            }
            f2 += this.U;
            i5++;
            i4 = 3;
        }
        if (this.x0) {
            int i6 = this.q0;
            int i7 = this.o0;
            canvas.drawRect(0.0f, i6, getRight(), i6 + i7, this.n0);
            canvas.drawRect(0.0f, i - i7, getRight(), this.r0, this.n0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || motionEvent.getActionMasked() != 0) {
            return false;
        }
        j();
        this.e.setVisibility(4);
        float y = motionEvent.getY();
        this.e0 = y;
        this.g0 = y;
        this.f0 = motionEvent.getEventTime();
        float f = this.e0;
        int i = (f > this.q0 ? 1 : (f == this.q0 ? 0 : -1));
        uv7 uv7Var = this.u0;
        if (i < 0) {
            if (this.p0 == 0) {
                uv7Var.a();
                uv7Var.b = (byte) 1;
                uv7Var.a = (byte) 2;
                uv7Var.c.postDelayed(uv7Var, ViewConfiguration.getTapTimeout());
            }
        } else if (f > this.r0 && this.p0 == 0) {
            uv7Var.a();
            uv7Var.b = (byte) 1;
            uv7Var.a = (byte) 1;
            uv7Var.c.postDelayed(uv7Var, ViewConfiguration.getTapTimeout());
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        ez9 ez9Var = this.a0;
        boolean z = ez9Var.q;
        ez9 ez9Var2 = this.b0;
        if (!z) {
            ez9Var.q = true;
            ez9Var2.q = true;
            i(0);
            return true;
        } else if (!ez9Var2.q) {
            ez9Var.q = true;
            ez9Var2.q = true;
            return true;
        } else {
            float f2 = this.e0;
            if (f2 < this.q0) {
                long longPressTimeout = ViewConfiguration.getLongPressTimeout();
                Runnable runnable = this.d0;
                if (runnable == null) {
                    this.d0 = new my(this, (byte) 2);
                } else {
                    removeCallbacks(runnable);
                }
                my myVar = this.d0;
                myVar.b = false;
                postDelayed(myVar, longPressTimeout);
                return true;
            }
            if (f2 > this.r0) {
                long longPressTimeout2 = ViewConfiguration.getLongPressTimeout();
                Runnable runnable2 = this.d0;
                if (runnable2 == null) {
                    this.d0 = new my(this, (byte) 2);
                } else {
                    removeCallbacks(runnable2);
                }
                my myVar2 = this.d0;
                myVar2.b = true;
                postDelayed(myVar2, longPressTimeout2);
            }
            return true;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        TextView textView = this.e;
        int measuredWidth2 = textView.getMeasuredWidth();
        int measuredHeight2 = textView.getMeasuredHeight();
        int i5 = (measuredWidth - measuredWidth2) / 2;
        int i6 = (measuredHeight - measuredHeight2) / 2;
        textView.layout(i5, i6, measuredWidth2 + i5, measuredHeight2 + i6);
        if (z) {
            f();
            int[] iArr = this.S;
            int length = iArr.length;
            int i7 = this.w;
            int bottom = (int) (((((getBottom() - getTop()) + i7) - (length * i7)) / iArr.length) + 0.5f);
            this.x = bottom;
            this.U = bottom + i7;
            int top = (textView.getTop() + textView.getBaseline()) - (this.U * this.c);
            this.V = top;
            this.W = top;
            n();
            setVerticalFadingEdgeEnabled(true);
            setFadingEdgeLength(((getBottom() - getTop()) - i7) / 2);
            this.q0 = ((getHeight() - i7) - this.x) / 2;
            this.r0 = ((getHeight() + i7) + this.x) / 2;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(g(i, this.r), g(i2, this.h));
        setMeasuredDimension(k(this.n, getMeasuredWidth(), i), k(this.f, getMeasuredHeight(), i2));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        VelocityTracker velocityTracker = this.h0;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            this.h0 = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i = this.i0;
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                return true;
            }
            float y = motionEvent.getY();
            if (this.p0 != 1) {
                if (((int) Math.abs(y - this.e0)) > i) {
                    j();
                    i(1);
                }
            } else {
                scrollBy(0, (int) (y - this.g0));
                invalidate();
            }
            this.g0 = y;
            return true;
        }
        my myVar = this.d0;
        if (myVar != null) {
            removeCallbacks(myVar);
        }
        uv7 uv7Var = this.u0;
        uv7Var.a();
        VelocityTracker velocityTracker2 = this.h0;
        velocityTracker2.computeCurrentVelocity(1000, this.k0);
        int yVelocity = (int) velocityTracker2.getYVelocity();
        if (Math.abs(yVelocity) > this.j0) {
            this.c0 = 0;
            ez9 ez9Var = this.a0;
            if (yVelocity > 0) {
                ez9Var.c(0, 0, 0, yVelocity, 0, 0, 0, Integer.MAX_VALUE);
            } else {
                ez9Var.c(0, Integer.MAX_VALUE, 0, yVelocity, 0, 0, 0, Integer.MAX_VALUE);
            }
            invalidate();
            i(2);
        } else {
            int y2 = (int) motionEvent.getY();
            int abs = (int) Math.abs(y2 - this.e0);
            long eventTime = motionEvent.getEventTime() - this.f0;
            if (abs <= i && eventTime < ViewConfiguration.getTapTimeout()) {
                int i2 = (y2 / this.U) - this.c;
                if (i2 > 0) {
                    a(true);
                    uv7Var.a();
                    uv7Var.b = (byte) 2;
                    uv7Var.a = (byte) 1;
                    uv7Var.c.post(uv7Var);
                } else if (i2 < 0) {
                    a(false);
                    uv7Var.a();
                    uv7Var.b = (byte) 2;
                    uv7Var.a = (byte) 2;
                    uv7Var.c.post(uv7Var);
                }
            } else {
                c();
            }
            i(0);
        }
        this.h0.recycle();
        this.h0 = null;
        return true;
    }

    @Override
    public final void scrollBy(int i, int i2) {
        int[] iArr = this.S;
        boolean z = this.l0;
        if (!z && i2 > 0 && iArr[this.c] <= this.H) {
            int i3 = this.W + i2;
            int i4 = this.V;
            if (i3 > i4) {
                this.W = i4;
                return;
            }
        }
        if (!z && i2 < 0 && iArr[this.c] >= this.J) {
            int i5 = this.W + i2;
            int i6 = this.V;
            if (i5 < i6) {
                this.W = i6;
                return;
            }
        }
        this.W += i2;
        while (true) {
            int i7 = this.W;
            if (i7 - this.V <= this.x) {
                break;
            }
            this.W = i7 - this.U;
            System.arraycopy(iArr, 0, iArr, 1, iArr.length - 1);
            int i8 = iArr[1] - 1;
            if (this.l0 && i8 < this.H) {
                i8 = this.J;
            }
            iArr[0] = i8;
            b(i8);
            if (!this.l0 && iArr[this.c] <= this.H) {
                int i9 = this.W;
                int i10 = this.V;
                if (i9 > i10) {
                    this.W = i10;
                }
            }
        }
        while (true) {
            int i11 = this.W;
            if (i11 - this.V < (-this.x)) {
                this.W = i11 + this.U;
                System.arraycopy(iArr, 1, iArr, 0, iArr.length - 1);
                int i12 = iArr[iArr.length - 2] + 1;
                if (this.l0 && i12 > this.J) {
                    i12 = this.H;
                }
                iArr[iArr.length - 1] = i12;
                b(i12);
                if (!this.l0 && iArr[this.c] >= this.J) {
                    int i13 = this.W;
                    int i14 = this.V;
                    if (i13 < i14) {
                        this.W = i14;
                    }
                }
            } else {
                l(iArr[this.c], true);
                return;
            }
        }
    }

    public void setAllItemsCount(int i) {
        this.z0 = Integer.valueOf(i);
        setWrapSelectorWheel(this.m0);
    }

    public void setContentDescriptionCallback(zjf zjfVar) {
        this.y0 = zjfVar;
    }

    public void setDisplayedValues(String[] strArr) {
        if (this.y == strArr) {
            return;
        }
        this.y = strArr;
        n();
        f();
        m();
    }

    public void setDrawDividers(boolean z) {
        this.x0 = z;
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.e.setEnabled(z);
    }

    public void setFormatter(rv7 rv7Var) {
        if (rv7Var == this.P) {
            return;
        }
        this.P = rv7Var;
        f();
        n();
    }

    @Override
    public void setGravity(int i) {
        this.A0 = i;
        super.setGravity(i);
    }

    public void setItemCount(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        this.c = i / 2;
        this.S = new int[i];
        f();
    }

    public void setMaxValue(int i) {
        sv7 sv7Var;
        this.K = true;
        if (this.J != i) {
            if (i >= 0) {
                this.J = i;
                if (i < this.L) {
                    int i2 = this.M;
                    if (i >= i2) {
                        this.L = i2;
                    } else {
                        this.L = i;
                    }
                }
                setWrapSelectorWheel(this.m0);
                f();
                n();
                m();
                invalidate();
                if (this.p0 == 0 && (sv7Var = this.O) != null) {
                    sv7Var.c(0);
                    return;
                }
                return;
            }
            qf6.j("maxValue must be >= 0");
        }
    }

    public void setMinValue(int i) {
        sv7 sv7Var;
        this.I = true;
        if (this.H != i) {
            if (i >= 0) {
                this.H = i;
                if (i > this.L) {
                    int i2 = this.M;
                    if (i <= i2) {
                        this.L = i2;
                    } else {
                        this.L = i;
                    }
                }
                setWrapSelectorWheel(this.m0);
                f();
                n();
                m();
                invalidate();
                if (this.p0 == 0 && (sv7Var = this.O) != null) {
                    sv7Var.c(0);
                    return;
                }
                return;
            }
            qf6.j("minValue must be >= 0");
        }
    }

    public void setOnLongPressUpdateInterval(long j) {
        this.Q = j;
    }

    public void setOnScrollListener(sv7 sv7Var) {
        this.O = sv7Var;
    }

    public void setOnValueChangedListener(tv7 tv7Var) {
        this.N = tv7Var;
    }

    public void setSelectorColor(int i) {
        this.a = true;
        this.n0.setColor(i);
    }

    public void setTextColor(int i) {
        bwe.q(this.e);
        this.e.setTextColor(i);
        this.T.setColor(i);
    }

    public void setTextOffset(int i) {
        this.d = i;
        invalidate();
    }

    public void setValue(int i) {
        l(i, false);
    }

    public void setWrapSelectorWheel(boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vv7.setWrapSelectorWheel(boolean):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            if (!this.a && (paint = this.n0) != null) {
                paint.setColor(ave.u0(ave.xi, this.w0));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public vv7(Context context, wue wueVar) {
        this(18, wueVar, context);
    }

    public vv7(LaunchActivity launchActivity) {
        this(launchActivity, null);
    }
}
