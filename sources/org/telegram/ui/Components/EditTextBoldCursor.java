package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
public class EditTextBoldCursor extends v04 {
    public static Field I1;
    public static Field J1;
    public static Field K1;
    public static boolean L1;
    public static Method M1;
    public static Class N1;
    public static Field O1;
    public static Method P1;
    public CharSequence A0;
    public PorterDuffColorFilter A1;
    public int B0;
    public int B1;
    public int C0;
    public Runnable C1;
    public boolean D0;
    public boolean D1;
    public float E0;
    public Paint E1;
    public long F0;
    public LinearGradient F1;
    public boolean G0;
    public Matrix G1;
    public boolean H0;
    public int H1;
    public float I0;
    public boolean J0;
    public boolean K0;
    public boolean L0;
    public int M0;
    public int N0;
    public int O0;
    public float P0;
    public boolean Q0;
    public float R0;
    public long S0;
    public float T0;
    public float U0;
    public boolean V0;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public AnimatorSet Z0;
    public float a1;
    public fv4 b1;
    public wt4 c1;
    public gc d1;
    public Object e0;
    public View e1;
    public final GradientDrawable f0;
    public View f1;
    public jxb g0;
    public int g1;
    public float h0;
    public boolean h1;
    public final go i0;
    public final k04 i1;
    public final Paint j0;
    public final ArrayList j1;
    public final Paint k0;
    public boolean k1;
    public final TextPaint l0;
    public int l1;
    public int m0;
    public final Rect m1;
    public int n0;
    public int n1;
    public int o0;
    public int o1;
    public int p0;
    public LinearGradient p1;
    public float q0;
    public tz q1;
    public final Rect r0;
    public boolean r1;
    public StaticLayout s0;
    public float s1;
    public float t0;
    public float t1;
    public boolean u0;
    public long u1;
    public boolean v0;
    public Rect v1;
    public defpackage.c w0;
    public jo0 w1;
    public j04 x0;
    public Drawable x1;
    public j04 y0;
    public Drawable y1;
    public CharSequence z0;
    public Drawable z1;

    public EditTextBoldCursor(Context context) {
        super(context);
        this.i0 = new go(this, (byte) 1);
        this.r0 = new Rect();
        this.D0 = true;
        this.E0 = 1.0f;
        this.G0 = true;
        this.H0 = false;
        this.I0 = 2.0f;
        this.L0 = false;
        this.Q0 = false;
        this.R0 = 0.0f;
        this.T0 = 0.0f;
        this.U0 = 0.0f;
        this.X0 = true;
        this.j1 = new ArrayList();
        this.k1 = false;
        this.m1 = new Rect();
        this.n1 = -1;
        this.s1 = Float.NaN;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            setImportantForAutofill(2);
        }
        this.j0 = new Paint();
        this.k0 = new Paint();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(cn.M(11.0f));
        if (i >= 26) {
            setImportantForAutofill(2);
        }
        if (i >= 29) {
            k04 k04Var = new k04(this);
            this.i1 = k04Var;
            k04Var.setShape(new RectShape());
            this.f0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-11230757, -11230757});
            setTextCursorDrawable(this.i1);
        }
        try {
            if (!L1 && K1 == null) {
                L1 = true;
                Field declaredField = View.class.getDeclaredField("mScrollY");
                K1 = declaredField;
                declaredField.setAccessible(true);
            }
        } catch (Throwable unused) {
        }
        try {
            if (N1 == null) {
                Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                I1 = declaredField2;
                declaredField2.setAccessible(true);
                Class<?> cls = Class.forName("android.widget.Editor");
                N1 = cls;
                try {
                    Field declaredField3 = cls.getDeclaredField("mShowCursor");
                    J1 = declaredField3;
                    declaredField3.setAccessible(true);
                } catch (Exception unused2) {
                }
                try {
                    Method declaredMethod = N1.getDeclaredMethod("invalidateTextDisplayList", null);
                    P1 = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused3) {
                }
                Method declaredMethod2 = TextView.class.getDeclaredMethod("getVerticalOffset", Boolean.TYPE);
                M1 = declaredMethod2;
                declaredMethod2.setAccessible(true);
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
        if (this.i1 == null) {
            try {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-11230757, -11230757});
                this.f0 = gradientDrawable;
                if (Build.VERSION.SDK_INT >= 29) {
                    setTextCursorDrawable(gradientDrawable);
                }
                this.e0 = I1.get(this);
            } catch (Throwable unused4) {
            }
            try {
                if (O1 == null) {
                    Field declaredField4 = TextView.class.getDeclaredField("mCursorDrawableRes");
                    O1 = declaredField4;
                    declaredField4.setAccessible(true);
                }
                Field field = O1;
                if (field != null) {
                    field.set(this, 2131231075);
                }
            } catch (Throwable unused5) {
            }
        }
        this.m0 = cn.M(24.0f);
    }

    public final Drawable A(Drawable drawable, boolean z) {
        if (drawable != null) {
            if (z) {
                drawable = drawable.mutate();
            }
            PorterDuffColorFilter porterDuffColorFilter = this.A1;
            if (porterDuffColorFilter != null) {
                drawable.setColorFilter(porterDuffColorFilter);
            }
        }
        return drawable;
    }

    @Override
    public final void addTextChangedListener(TextWatcher textWatcher) {
        this.j1.add(textWatcher);
        if (this.k1) {
            return;
        }
        super.addTextChangedListener(textWatcher);
    }

    public int getActionModeStyle() {
        return 1;
    }

    public int getActiveLineColor() {
        return this.N0;
    }

    @Override
    public int getAutofillType() {
        return 0;
    }

    public int getCursorColor() {
        return this.l1;
    }

    public int getErrorLineColor() {
        return this.O0;
    }

    @Override
    public int getExtendedPaddingBottom() {
        int i = this.o0;
        if (i != 0) {
            this.o0 = i - 1;
            int i2 = this.p0;
            if (i2 != Integer.MAX_VALUE) {
                return -i2;
            }
            return 0;
        }
        return super.getExtendedPaddingBottom();
    }

    @Override
    public int getExtendedPaddingTop() {
        int i = this.n0;
        if (i != 0) {
            this.n0 = i - 1;
            return 0;
        }
        return super.getExtendedPaddingTop();
    }

    public int getHandlesColor() {
        return this.B1;
    }

    public float getHeaderAnimationProgress() {
        return this.a1;
    }

    public int getHeaderHintColor() {
        return this.C0;
    }

    public int getHintColor() {
        return this.B0;
    }

    public Layout getHintLayoutEx() {
        return this.s0;
    }

    public int getLineColor() {
        return this.M0;
    }

    @Override
    public float getLineSpacingExtra() {
        return super.getLineSpacingExtra();
    }

    public float getLineY() {
        return this.P0;
    }

    public Runnable getOnPremiumMenuLockClickListener() {
        return this.C1;
    }

    public z6c getResourcesProvider() {
        return null;
    }

    @Override
    public Drawable getTextCursorDrawable() {
        if (this.i1 != null) {
            return super.getTextCursorDrawable();
        }
        k04 k04Var = new k04(this, new RectShape());
        k04Var.getPaint().setColor(0);
        return k04Var;
    }

    @Override
    public Drawable getTextSelectHandle() {
        Drawable drawable = this.z1;
        if (drawable == null) {
            Drawable A = A(super.getTextSelectHandle(), true);
            this.z1 = A;
            return A;
        }
        return drawable;
    }

    @Override
    public Drawable getTextSelectHandleLeft() {
        Drawable drawable = this.x1;
        if (drawable == null) {
            Drawable A = A(super.getTextSelectHandleLeft(), true);
            this.x1 = A;
            return A;
        }
        return drawable;
    }

    @Override
    public Drawable getTextSelectHandleRight() {
        Drawable drawable = this.y1;
        if (drawable == null) {
            Drawable A = A(super.getTextSelectHandleRight(), true);
            this.y1 = A;
            return A;
        }
        return drawable;
    }

    public final void l(boolean z) {
        boolean z2;
        if (this.W0 && (getText().length() > 0 || (this.X0 && isFocused()))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.Y0 != z2) {
            AnimatorSet animatorSet = this.Z0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Z0 = null;
            }
            this.Y0 = z2;
            float f = 0.0f;
            if (z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Z0 = animatorSet2;
                if (z2) {
                    f = 1.0f;
                }
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "headerAnimationProgress", f));
                this.Z0.setDuration(200L);
                this.Z0.setInterpolator(k93.h);
                this.Z0.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.a1 = f;
            }
            invalidate();
        }
    }

    public final void m() {
        fv4 fv4Var = this.b1;
        if (fv4Var != null) {
            fv4Var.a.removeOnLayoutChangeListener(fv4Var.l);
            dv4 dv4Var = fv4Var.b;
            if (!dv4Var.F) {
                dv4Var.G = false;
                dv4Var.F = true;
                dv4Var.x.cancel();
                dv4Var.w.start();
                dv4Var.D.setEmpty();
            }
            this.b1 = null;
        }
        if (this.d1 != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.d1);
            this.d1 = null;
        }
    }

    public void n(Canvas canvas, GradientDrawable gradientDrawable) {
        gradientDrawable.draw(canvas);
    }

    @Override
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        this.f1 = getRootView();
        if (Build.VERSION.SDK_INT < 29) {
            xl2.e().b(this.i0, 2);
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1 = null;
        if (Build.VERSION.SDK_INT < 29) {
            xl2.e().g(this.i0);
        }
    }

    @Override
    public void onDraw(android.graphics.Canvas r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.EditTextBoldCursor.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public void onFocusChanged(boolean z, int i, Rect rect) {
        try {
            super.onFocusChanged(z, i, rect);
        } catch (Exception e) {
            rk4.g(e, true);
        }
        l(true);
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.EditText");
        if (this.s0 != null) {
            if (getText().length() <= 0) {
                accessibilityNodeInfo.setText(this.s0.getText());
            } else {
                new v4(accessibilityNodeInfo).l(this.s0.getText());
            }
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        j04 j04Var = this.x0;
        if (j04Var != null) {
            j04Var.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        }
        j04 j04Var2 = this.y0;
        if (j04Var2 != null) {
            j04Var2.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        }
        StaticLayout staticLayout = this.s0;
        if (staticLayout != null && this.x0 == null) {
            if (this.g1 != measuredHeight) {
                t(this.z0, false, staticLayout.getPaint());
            }
            if (this.u0) {
                this.P0 = ((((((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - this.s0.getHeight()) / 2.0f) + (getPaddingTop() + getExtendedPaddingTop())) + this.s0.getHeight()) - cn.M(1.0f);
            } else {
                this.P0 = ((getMeasuredHeight() - this.s0.getHeight()) / 2.0f) + this.s0.getHeight() + cn.M(6.0f);
            }
        } else {
            this.P0 = getMeasuredHeight() - cn.M(2.0f);
        }
        this.g1 = measuredHeight;
    }

    @Override
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i != i3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.W0 && !this.X0) {
            l(true);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.n1 = (int) motionEvent.getX();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final StaticLayout p(int i) {
        if (TextUtils.isEmpty(this.A0)) {
            return null;
        }
        return new StaticLayout(this.A0, this.l0, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override
    public final boolean postDelayed(Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT >= 29 && runnable != null && j == 500 && "android.widget.Editor$Blink".equals(runnable.getClass().getName()) && Looper.myLooper() == Looper.getMainLooper()) {
            xl2.e().c(2, runnable);
            return true;
        }
        return super.postDelayed(runnable, j);
    }

    public final void q() {
        invalidate();
        if (isHardwareAccelerated()) {
            try {
                if (P1 != null) {
                    Object obj = this.e0;
                    if (obj == null) {
                        obj = I1.get(this);
                        this.e0 = obj;
                    }
                    if (obj != null) {
                        P1.invoke(obj, null);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void r(CharSequence charSequence) {
        tz tzVar = this.q1;
        if (tzVar == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            tzVar = new tz(this, getPaint().getTextSize());
            this.q1 = tzVar;
        }
        tzVar.j(charSequence, true);
    }

    @Override
    public final boolean removeCallbacks(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xl2.e().i(runnable);
        }
        return super.removeCallbacks(runnable);
    }

    @Override
    public final void removeTextChangedListener(TextWatcher textWatcher) {
        this.j1.remove(textWatcher);
        if (this.k1) {
            return;
        }
        super.removeTextChangedListener(textWatcher);
    }

    public final void s(CharSequence charSequence, boolean z) {
        t(charSequence, z, getPaint());
    }

    public void setActiveLineColor(int i) {
        this.N0 = i;
        this.k0.setColor(i);
        invalidate();
    }

    public void setAllowDrawCursor(boolean z) {
        this.G0 = z;
        invalidate();
    }

    public void setBlurredBackgroundDrawableViewFactory(jo0 jo0Var) {
        this.w1 = jo0Var;
    }

    public void setCursorColor(int i) {
        this.l1 = i;
        k04 k04Var = this.i1;
        if (k04Var != null) {
            k04Var.getPaint().setColor(i);
        }
        GradientDrawable gradientDrawable = this.f0;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i);
        }
        invalidate();
    }

    public void setCursorSize(int i) {
        this.m0 = i;
    }

    public void setCursorWidth(float f) {
        this.I0 = f;
    }

    public void setEllipsizeByGradient(boolean z) {
        this.D1 = z;
        if (z) {
            this.H1 = cn.M(12.0f);
            this.E1 = new Paint(1);
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.H1, 0.0f, new int[]{-1, 16777215}, new float[]{0.4f, 1.0f}, Shader.TileMode.CLAMP);
            this.F1 = linearGradient;
            this.E1.setShader(linearGradient);
            this.G1 = new Matrix();
        }
    }

    public void setErrorLineColor(int i) {
        this.O0 = i;
        this.l0.setColor(i);
        invalidate();
    }

    public void setErrorText(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.A0)) {
            return;
        }
        this.A0 = charSequence;
        requestLayout();
    }

    public void setForceCursorEnd(boolean z) {
        this.H0 = z;
        invalidate();
    }

    public void setHandlesColor(int i) {
        if (Build.VERSION.SDK_INT >= 29 && !wqf.b() && this.B1 != i) {
            this.B1 = i;
            this.A1 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            A(this.x1, false);
            A(this.y1, false);
            A(this.z1, false);
        }
    }

    public void setHeaderAnimationProgress(float f) {
        this.a1 = f;
        invalidate();
    }

    public void setHeaderHintColor(int i) {
        this.C0 = i;
        invalidate();
    }

    public void setHintColor(int i) {
        this.B0 = i;
        j04 j04Var = this.x0;
        if (j04Var != null) {
            j04Var.u(i);
        }
        j04 j04Var2 = this.y0;
        if (j04Var2 != null) {
            j04Var2.u(this.B0);
        }
        invalidate();
    }

    public void setHintRightOffset(int i) {
        float f = i;
        if (this.h0 == f) {
            return;
        }
        this.h0 = f;
        invalidate();
    }

    public void setHintText(CharSequence charSequence) {
        t(charSequence, false, getPaint());
    }

    public void setLineColor(int i) {
        this.M0 = i;
        invalidate();
    }

    @Override
    public final void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.q0 = f;
    }

    public void setNextSetTextAnimated(boolean z) {
        this.V0 = z;
    }

    public void setOnPremiumMenuLockClickListener(Runnable runnable) {
        this.C1 = runnable;
    }

    @Override
    public final void setSelection(int i, int i2) {
        try {
            super.setSelection(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public void setSupportRtlHint(boolean z) {
        this.J0 = z;
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        l(this.V0);
        this.V0 = false;
    }

    @Override
    public void setTextSelectHandle(Drawable drawable) {
        Drawable A = A(drawable, true);
        this.z1 = A;
        super.setTextSelectHandle(A);
    }

    @Override
    public void setTextSelectHandleLeft(Drawable drawable) {
        Drawable A = A(drawable, true);
        this.x1 = A;
        super.setTextSelectHandleLeft(A);
    }

    @Override
    public void setTextSelectHandleRight(Drawable drawable) {
        Drawable A = A(drawable, true);
        this.y1 = A;
        super.setTextSelectHandleRight(A);
    }

    @Override
    public void setTextSize(int i, float f) {
        j04 j04Var = this.x0;
        if (j04Var != null) {
            j04Var.w(cn.M(f));
        }
        j04 j04Var2 = this.y0;
        if (j04Var2 != null) {
            j04Var2.w(cn.M(f));
        }
        super.setTextSize(i, f);
    }

    public void setTransformHintToHeader(boolean z) {
        if (this.W0 != z) {
            this.W0 = z;
            AnimatorSet animatorSet = this.Z0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Z0 = null;
            }
        }
    }

    public void setTransformHintToHeaderOnFocus(boolean z) {
        if (this.X0 == z) {
            return;
        }
        this.X0 = z;
        l(false);
    }

    public void setWindowView(View view) {
        this.e1 = view;
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        if (this.e1 == null && this.f1 == null) {
            return super.startActionMode(callback);
        }
        wt4 wt4Var = this.c1;
        if (wt4Var != null) {
            wt4Var.finish();
        }
        m();
        Context context = getContext();
        View view = this.e1;
        if (view == null) {
            view = this.f1;
        }
        fv4 fv4Var = new fv4(context, view, getActionModeStyle(), getResourcesProvider(), this.w1);
        this.b1 = fv4Var;
        fv4Var.j = this.C1;
        fv4Var.k = new si0(this, (byte) 2);
        wt4 wt4Var2 = new wt4(getContext(), new l04(this, callback), this, this.b1);
        this.c1 = wt4Var2;
        this.d1 = new gc(this, (byte) 7);
        callback.onCreateActionMode(wt4Var2, wt4Var2.c);
        wt4 wt4Var3 = this.c1;
        o(wt4Var3, wt4Var3.c);
        this.c1.invalidate();
        getViewTreeObserver().addOnPreDrawListener(this.d1);
        invalidate();
        return this.c1;
    }

    public final void t(CharSequence charSequence, boolean z, TextPaint textPaint) {
        boolean z2;
        TextPaint textPaint2;
        String charSequence2;
        String charSequence3;
        boolean z3;
        float f;
        CharSequence charSequence4 = charSequence;
        j04 j04Var = this.x0;
        if (j04Var != null) {
            j04Var.t(charSequence4, !uo6.a0, true);
            return;
        }
        if (charSequence4 == null) {
            charSequence4 = "";
        }
        CharSequence charSequence5 = charSequence4;
        if (getMeasuredWidth() == 0) {
            z2 = false;
        } else {
            z2 = z;
        }
        jxb jxbVar = this.g0;
        if (z2) {
            if (jxbVar == null) {
                jxbVar = new jxb(this);
                this.g0 = jxbVar;
            }
            jxb jxbVar2 = jxbVar;
            StaticLayout staticLayout = this.s0;
            CharSequence charSequence6 = this.z0;
            if (staticLayout != null && !charSequence6.equals(charSequence5)) {
                ValueAnimator valueAnimator = jxbVar2.j;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (charSequence6.length() > charSequence5.length()) {
                    charSequence2 = charSequence6.toString();
                    charSequence3 = charSequence5.toString();
                    z3 = true;
                } else {
                    charSequence2 = charSequence5.toString();
                    charSequence3 = charSequence6.toString();
                    z3 = false;
                }
                int indexOf = charSequence2.indexOf(charSequence3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence2);
                    if (indexOf != 0) {
                        spannableStringBuilder2.setSpan(new b33((byte) 1), 0, indexOf, 0);
                    }
                    if (charSequence3.length() + indexOf != charSequence2.length()) {
                        spannableStringBuilder2.setSpan(new b33((byte) 1), charSequence3.length() + indexOf, charSequence2.length(), 0);
                    }
                    spannableStringBuilder.setSpan(new b33((byte) 1), indexOf, charSequence3.length() + indexOf, 0);
                    int M = cn.M(400.0f);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    jxbVar2.b = new StaticLayout(spannableStringBuilder, textPaint, M, alignment, 1.0f, 0.0f, false);
                    StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder2, textPaint, cn.M(400.0f), alignment, 1.0f, 0.0f, false);
                    jxbVar2.d = staticLayout2;
                    jxbVar2.e = true;
                    jxbVar2.f = z3;
                    if (indexOf == 0) {
                        f = 0.0f;
                    } else {
                        f = -staticLayout2.getPrimaryHorizontal(indexOf);
                    }
                    jxbVar2.h = f;
                    jxbVar2.c = null;
                    jxbVar2.g = false;
                } else {
                    int M2 = cn.M(400.0f);
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    jxbVar2.b = new StaticLayout(charSequence5, textPaint, M2, alignment2, 1.0f, 0.0f, false);
                    jxbVar2.c = new StaticLayout(charSequence6, textPaint, cn.M(400.0f), alignment2, 1.0f, 0.0f, false);
                    jxbVar2.d = null;
                    jxbVar2.e = true;
                    jxbVar2.g = true;
                    jxbVar2.h = 0.0f;
                }
                jxbVar2.i = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                jxbVar2.j = ofFloat;
                ofFloat.addUpdateListener(new grb(jxbVar2, (byte) 4));
                jxbVar2.j.addListener(new rhb(jxbVar2, (byte) 10));
                jxbVar2.j.setDuration(150L);
                jxbVar2.j.setInterpolator(k93.f);
                jxbVar2.j.start();
            }
        } else if (jxbVar != null) {
            ValueAnimator valueAnimator2 = jxbVar.j;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            jxbVar.e = false;
        }
        this.z0 = charSequence5;
        if (getMeasuredWidth() != 0) {
            textPaint2 = textPaint;
            charSequence5 = TextUtils.ellipsize(charSequence5, textPaint2, getMeasuredWidth(), TextUtils.TruncateAt.END);
            StaticLayout staticLayout3 = this.s0;
            if (staticLayout3 != null && TextUtils.equals(staticLayout3.getText(), charSequence5)) {
                return;
            }
        } else {
            textPaint2 = textPaint;
        }
        this.s0 = new StaticLayout(charSequence5, textPaint2, cn.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    public final void u(boolean z, boolean z2) {
        float f;
        if (this.D0 == z) {
            return;
        }
        this.F0 = System.currentTimeMillis();
        this.D0 = z;
        if (!z2) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.E0 = f;
        }
        invalidate();
    }

    public final void v(int i, int i2, int i3) {
        this.L0 = true;
        Drawable drawable = getContext().getResources().getDrawable(2131232714);
        Rect rect = this.m1;
        drawable.getPadding(rect);
        setPadding(rect.left, rect.top, rect.right, rect.bottom);
        this.M0 = i;
        this.N0 = i2;
        this.k0.setColor(i2);
        this.O0 = i3;
        this.l0.setColor(i3);
        invalidate();
    }

    public final void w(boolean z, boolean z2) {
        if (this.k1 != z) {
            this.k1 = z;
            int i = 0;
            ArrayList arrayList = this.j1;
            if (z) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    super.removeTextChangedListener((TextWatcher) obj);
                }
                return;
            }
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                TextWatcher textWatcher = (TextWatcher) obj2;
                super.addTextChangedListener(textWatcher);
                if (z2) {
                    textWatcher.beforeTextChanged("", 0, length(), length());
                    textWatcher.onTextChanged(getText(), 0, length(), length());
                    textWatcher.afterTextChanged(getText());
                }
            }
        }
    }

    public final boolean x() {
        Editable text;
        if (!hasSelection() || getSelectionStart() < 0 || getSelectionEnd() < 0 || getSelectionStart() == getSelectionEnd() || (text = getText()) == null) {
            return false;
        }
        ki9[] ki9VarArr = (ki9[]) text.getSpans(getSelectionStart(), getSelectionEnd(), ki9.class);
        if (ki9VarArr != null && ki9VarArr.length != 0) {
            return false;
        }
        return true;
    }

    public final void y(Canvas canvas, Rect rect) {
        if (!this.r1) {
            this.s1 = Float.NaN;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (Float.isNaN(this.s1)) {
            this.s1 = rect.left;
            this.t1 = rect.top;
        } else {
            float exp = 1.0f - ((float) Math.exp(((float) (-Math.min(64L, uptimeMillis - this.u1))) / 60.0f));
            float f = this.s1;
            float f2 = rect.left;
            float z = pl4.z(f2, f, exp, f);
            this.s1 = z;
            float f3 = this.t1;
            this.t1 = pl4.z(rect.top, f3, exp, f3);
            if (Math.abs(f2 - z) < 0.5f && Math.abs(rect.top - this.t1) < 0.5f) {
                this.s1 = rect.left;
                this.t1 = rect.top;
            } else {
                postInvalidateOnAnimation();
            }
        }
        this.u1 = uptimeMillis;
        canvas.translate(this.s1 - rect.left, this.t1 - rect.top);
    }

    public final void z() {
        int selectionStart;
        int i;
        int i2;
        Layout layout = getLayout();
        if (this.H0) {
            selectionStart = layout.getText().length();
        } else {
            selectionStart = getSelectionStart();
        }
        int lineForOffset = layout.getLineForOffset(selectionStart);
        int lineTop = layout.getLineTop(lineForOffset);
        int lineTop2 = layout.getLineTop(lineForOffset + 1);
        float max = Math.max(0.5f, layout.getPrimaryHorizontal(selectionStart) - 0.5f);
        Rect rect = this.v1;
        if (rect == null) {
            rect = new Rect();
            this.v1 = rect;
        }
        GradientDrawable gradientDrawable = this.f0;
        if (gradientDrawable != null) {
            gradientDrawable.getPadding(rect);
            i = gradientDrawable.getIntrinsicWidth();
        } else {
            rect.setEmpty();
            i = 0;
        }
        int scrollX = getScrollX();
        float f = max - scrollX;
        int width = (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        float f2 = width;
        if (f >= f2 - 1.0f) {
            i2 = (width + scrollX) - (i - this.v1.right);
        } else if (Math.abs(f) > 1.0f && (!TextUtils.isEmpty(getText()) || 1048576 - scrollX > f2 + 1.0f || max > 1.0f)) {
            i2 = ((int) max) - this.v1.left;
        } else {
            i2 = scrollX - this.v1.left;
        }
        int M = cn.M(this.I0);
        Rect rect2 = this.v1;
        gradientDrawable.setBounds(i2, lineTop - rect2.top, M + i2, lineTop2 + rect2.bottom);
        layout.getText();
    }

    @Override
    public void setSelection(int i) {
        try {
            super.setSelection(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public void o(ActionMode actionMode, Menu menu) {
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        if (this.e1 == null && this.f1 == null) {
            return super.startActionMode(callback, i);
        }
        return startActionMode(callback);
    }
}
