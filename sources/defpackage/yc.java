package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ShutterButton;
public final class yc extends FrameLayout {
    public final byte a;
    public Object b;

    public yc(yg4 yg4Var, Context context) {
        super(context);
        String M0;
        this.a = (byte) 21;
        this.b = yg4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232208);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(22.0f);
        int i = ctb.Fi;
        byte b = 0;
        ShapeDrawable b0 = ctb.b0(M, ctb.w0(null, i, false));
        wtb M2 = aub.M(i);
        imageView.setBackground(b0);
        aub.j(imageView, b0, M2, null, null);
        addView(imageView, uxe.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        rua ruaVar = new rua(context);
        ruaVar.setTypeface(gl.o());
        ruaVar.setTextSize(1, 20.0f);
        int i2 = ctb.j5;
        aub.X(ruaVar, i2, null);
        ruaVar.setGravity(1);
        ruaVar.setText(yg4Var.U0(ruaVar));
        lf7 lf7Var = yg4Var.P1;
        if (lf7Var != null && lf7Var.n) {
            b = 26;
        }
        ruaVar.s = b;
        addView(ruaVar, uxe.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        if (yg4Var.Q1.isEmpty()) {
            M0 = ve6.M0(2131750596, null);
        } else {
            M0 = ve6.M0(2131750597, null);
        }
        textView.setText(M0);
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        aub.X(textView, i2, null);
        addView(textView, uxe.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232104);
        aub.s(imageView2, ctb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new ri3(this, (byte) 12));
        addView(imageView2, uxe.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final je2 a() {
        return ((je2[]) this.b)[0];
    }

    @Override
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((bb2) this.b).e();
                return;
            default:
                super.addView(view, i, i2);
                return;
        }
    }

    public final void b(wl0 wl0Var, zl0 zl0Var) {
        xz1 xz1Var = (xz1) this.b;
        xz1Var.c(wl0Var, zl0Var);
        xz1Var.setIgnoreFastWay(true);
        xz1Var.setFadeHeightTop(gl.M(48.0f));
        xz1Var.setFadeHeightBottom(gl.M(48.0f));
    }

    public final void c() {
        je2[] je2VarArr = (je2[]) this.b;
        je2 je2Var = je2VarArr[0];
        je2 je2Var2 = je2VarArr[1];
        je2VarArr[0] = je2Var2;
        je2VarArr[1] = je2Var;
        je2Var2.n = true;
        je2Var2.setVisibility(0);
        je2VarArr[0].setScaleX(0.8f);
        je2VarArr[0].setScaleY(0.8f);
        je2VarArr[0].setAlpha(0.0f);
        je2VarArr[0].setTranslationY(gl.M(20.0f));
        ViewPropertyAnimator translationY = je2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        q53 q53Var = q53.h;
        yo8.t(translationY, q53Var, 320L);
        je2 je2Var3 = je2VarArr[1];
        je2Var3.n = false;
        je2Var3.setVisibility(0);
        je2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-gl.M(20.0f)).setInterpolator(q53Var).setDuration(320L).withEndAction(new od2(je2Var3, (byte) 1)).start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - gl.M(8.0f);
                a71 a71Var = (a71) this.b;
                gn gnVar = a71Var.c;
                gn gnVar2 = a71Var.b;
                int c = ((measuredWidth - ((int) gnVar.c())) + ((int) gnVar2.c())) / 2;
                if (ve6.a0) {
                    super.dispatchDraw(canvas);
                    return;
                }
                gnVar2.setBounds(0, 0, c, getHeight());
                gnVar2.draw(canvas);
                gnVar.setBounds(gl.M(8.0f) + c, 0, getWidth(), getHeight());
                gnVar.draw(canvas);
                return;
            case 25:
                sf5 sf5Var = (sf5) this.b;
                bs3 bs3Var = sf5Var.q0;
                h25 h25Var = sf5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && bs3Var != null) {
                    sf5Var.f0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (h25Var != null && !h25Var.r && h25Var.k(measuredWidth2, measuredHeight)) {
                        bs3Var.b(h25Var.i(measuredWidth2, measuredHeight), -3);
                        h25Var.j();
                    }
                }
                super.dispatchDraw(canvas);
                gl.P(canvas, this, sf5Var.getThemedColor(ctb.d6), sf5Var.n0, 1.0f);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 16:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    vx2 vx2Var = (vx2) this.b;
                    if (!vx2Var.n && !vx2Var.K) {
                        vx2Var.b();
                        return true;
                    }
                    vx2Var.c();
                    return true;
                }
                return super.dispatchKeyEvent(keyEvent);
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View[] viewPages;
        switch (this.a) {
            case 8:
                sj1 sj1Var = (sj1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    sj1Var.x.X0.G0();
                    for (View view : sj1Var.b.getViewPages()) {
                        if (view instanceof qj1) {
                            ((qj1) view).a.G0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 9:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                p52 p52Var = (p52) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < p52Var.N0 || motionEvent.getY() > p52Var.O0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                p52 p52Var = (p52) this.b;
                boolean z = false;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - p52Var.P0);
                if (!p52Var.O) {
                    z = super.drawChild(canvas, view, j);
                }
                canvas.restore();
                return z;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 5:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 17:
                sw3 sw3Var = (sw3) this.b;
                z3d z3dVar = sw3Var.i1;
                ow3 ow3Var = sw3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!sw3Var.C0() || ow3Var.getVisibility() != 0) && ow3Var.getParent() != null) {
                        removeView(ow3Var);
                        ow3Var.stopLoading();
                        ow3Var.loadUrl("about:blank");
                        ow3Var.destroy();
                    }
                    if (!z3dVar.f() && !sw3Var.C0()) {
                        if (sw3.N1 == sw3Var) {
                            sw3.N1 = null;
                        }
                        z3dVar.b();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.onDraw(canvas);
                te1 te1Var = (te1) this.b;
                if (te1Var == null) {
                    te1Var = new te1();
                    this.b = te1Var;
                    te1Var.k = false;
                    te1Var.m = 2.0f;
                }
                te1Var.f = getMeasuredWidth();
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((te1) this.b).a(gl.M(4.0f), canvas, rectF, null);
                invalidate();
                return;
            case 4:
                ((dl0) this.b).e.a(canvas);
                return;
            case 10:
                p52 p52Var = (p52) this.b;
                Paint paint = p52Var.r0;
                paint.setColor(ctb.v0(ctb.h5, p52Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - p52Var.P0, paint);
                return;
            case 12:
                super.onDraw(canvas);
                u92 u92Var = (u92) this.b;
                if (u92Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - u92Var.y, getWidth(), getHeight(), u92Var.E);
                    return;
                }
                return;
            case 29:
                super.onDraw(canvas);
                tg8 tg8Var = (tg8) this.b;
                Paint paint2 = tg8Var.r1;
                uz7 uz7Var = tg8Var.k1;
                paint2.setAlpha((int) ((1.0f - tg8Var.t1) * uz7Var.getAlpha() * 102.0f));
                RectF rectF2 = gl.P;
                uz7Var.b(rectF2);
                v16 v16Var = tg8Var.S0;
                int top = v16Var.getTop();
                float translationY = uz7Var.getTranslationY() + v16Var.getTranslationY() + uz7Var.getTop() + top;
                float f = rectF2.left;
                f08 f08Var = tg8Var.l1;
                rectF2.set(gl.S1(f, f08Var.getLeft(), tg8Var.t1), gl.S1(rectF2.top + translationY, f08Var.getTop() - f08Var.getTranslationY(), tg8Var.t1), gl.S1(rectF2.right, f08Var.getRight(), tg8Var.t1), gl.S1(translationY + rectF2.bottom, f08Var.getBottom() - f08Var.getTranslationY(), tg8Var.t1));
                float M = gl.M(gl.V1(tg8Var.t1, 32, 16));
                Paint paint3 = tg8Var.s1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * tg8Var.t1));
                canvas.drawRoundRect(rectF2, M, M, paint3);
                paint3.setAlpha(alpha);
                canvas.drawRoundRect(rectF2, M, M, paint2);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((RadioButton) this.b).f);
                accessibilityNodeInfo.setCheckable(true);
                return;
            case 6:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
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
                super.onInterceptTouchEvent(motionEvent);
                return true;
            case 10:
                p52 p52Var = (p52) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < p52Var.N0 || motionEvent.getY() > p52Var.O0)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        char c;
        int i5;
        int i6;
        int right;
        int left;
        int measuredWidth;
        int measuredWidth2;
        int measuredHeight;
        int M;
        int measuredHeight2;
        int i7;
        int i8;
        char c2 = 2;
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                int i9 = i3 - i;
                if (((hd) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i9 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - gl.M(8.0f)) / 2);
                    int i10 = paddingRight - max;
                    if (!ve6.a0) {
                        paddingLeft = i10;
                        i10 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = gl.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i10, paddingTop, i10 + max, gl.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, gl.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i10, M2, i10 + max, gl.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, gl.M(40.0f) + M2);
                        return;
                    }
                    return;
                }
                View view = null;
                int i11 = 0;
                while (i11 < childCount) {
                    View childAt = getChildAt(i11);
                    Integer num = (Integer) childAt.getTag();
                    if (num != null) {
                        if (num.intValue() == -1) {
                            if (ve6.a0) {
                                childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                            }
                            c = c2;
                            view = childAt;
                        } else if (num.intValue() == -2) {
                            if (ve6.a0) {
                                int paddingLeft2 = getPaddingLeft();
                                if (view != null) {
                                    paddingLeft2 = mm9.v(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                }
                                c = c2;
                                childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                c = c2;
                                int paddingRight2 = (i9 - getPaddingRight()) - childAt.getMeasuredWidth();
                                if (view != null) {
                                    paddingRight2 = yo8.B(8.0f, view.getMeasuredWidth(), paddingRight2);
                                }
                                childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                            }
                        } else {
                            c = c2;
                            if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (ve6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i9 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - gl.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i12 = left - measuredWidth;
                                    childAt.layout(i12, getPaddingTop(), childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    if (findViewWithTag5 == null) {
                                        right = getPaddingLeft();
                                    } else {
                                        right = findViewWithTag5.getRight() + gl.M(8.0f);
                                    }
                                    childAt.layout(right, getPaddingTop(), childAt.getMeasuredWidth() + right, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (ve6.a0) {
                                    childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        }
                    } else {
                        c = c2;
                        int measuredWidth3 = childAt.getMeasuredWidth();
                        int measuredHeight3 = childAt.getMeasuredHeight();
                        if (view != null) {
                            i6 = ((view.getMeasuredWidth() - measuredWidth3) / 2) + view.getLeft();
                            i5 = ((view.getMeasuredHeight() - measuredHeight3) / 2) + view.getTop();
                        } else {
                            i5 = 0;
                            i6 = 0;
                        }
                        childAt.layout(i6, i5, measuredWidth3 + i6, measuredHeight3 + i5);
                    }
                    i11++;
                    c2 = c;
                }
                return;
            case 2:
                int paddingLeft3 = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
                int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
                int min = Math.min(paddingLeft3, paddingTop2) - gl.M(24.0f);
                int min2 = Math.min(gl.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - gl.M(48.0f);
                nc0 nc0Var = (nc0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = nc0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M3, Integer.MIN_VALUE));
                int b = aze.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - gl.M(48.0f), min2, min);
                fc0 fc0Var = nc0Var.c;
                fc0Var.measure(View.MeasureSpec.makeMeasureSpec(b, 1073741824), View.MeasureSpec.makeMeasureSpec(b, 1073741824));
                int D = yo8.D(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                ((FrameLayout.LayoutParams) fc0Var.getLayoutParams()).topMargin = gl.M(8.0f) + D;
                layoutParams.topMargin = gl.M(4.0f) + mm9.v(8.0f, D, b);
                layoutParams.leftMargin = gl.M(4.0f);
                layoutParams.rightMargin = gl.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = gl.M(36.0f);
                int i13 = ((i3 - i) - M4) / 2;
                int i14 = ((i4 - i2) - M4) / 2;
                ((dl0) this.b).e.f(i13, i14, i13 + M4, M4 + i14);
                return;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
                TextView textView = chatAttachAlertPhotoLayout.C0;
                if (getMeasuredWidth() == gl.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i15 = measuredHeight / 2;
                    measuredHeight2 = gl.M(17.0f) + measuredHeight + i15;
                    i8 = i15 - gl.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - gl.M(13.0f);
                    int i16 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i16 + gl.M(17.0f);
                    M = i16 - gl.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - gl.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - gl.M(12.0f);
                if (getMeasuredWidth() == gl.M(126.0f)) {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), getMeasuredHeight(), (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + getMeasuredHeight());
                } else {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), measuredHeight4, (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + measuredHeight4);
                }
                shutterButton.layout(measuredWidth2 - (shutterButton.getMeasuredWidth() / 2), measuredHeight - (shutterButton.getMeasuredHeight() / 2), (shutterButton.getMeasuredWidth() / 2) + measuredWidth2, (shutterButton.getMeasuredHeight() / 2) + measuredHeight);
                imageView.layout(i7 - (imageView.getMeasuredWidth() / 2), measuredHeight2 - (imageView.getMeasuredHeight() / 2), (imageView.getMeasuredWidth() / 2) + i7, (imageView.getMeasuredHeight() / 2) + measuredHeight2);
                for (int i17 = 0; i17 < 2; i17++) {
                    ImageView imageView2 = imageViewArr[i17];
                    imageView2.layout(M - (imageView2.getMeasuredWidth() / 2), i8 - (imageViewArr[i17].getMeasuredHeight() / 2), (imageViewArr[i17].getMeasuredWidth() / 2) + M, (imageViewArr[i17].getMeasuredHeight() / 2) + i8);
                }
                return;
            case 12:
                super.onLayout(z, i, i2, i3, i4);
                u92 u92Var = (u92) this.b;
                if (u92Var.P && z) {
                    u92Var.i0(u92Var.R.e);
                    return;
                }
                return;
            case 20:
                nb4 nb4Var = (nb4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int h = nb4.h() + nb4Var.e0[intValue];
                        boolean z2 = childAt2 instanceof ne0;
                        int[] iArr = nb4Var.f0;
                        if (z2) {
                            childAt2.layout(h, 0, iArr[intValue] + h, nb4Var.d0);
                        } else {
                            int M6 = (h + iArr[intValue]) - gl.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), nb4Var.d0 - gl.M(22.0f), M6, nb4Var.d0 - gl.M(6.0f));
                        }
                    }
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                sd5 sd5Var = (sd5) this.b;
                yc ycVar = sd5Var.b;
                int[] iArr2 = sd5Var.I;
                ycVar.getLocationOnScreen(iArr2);
                sd5Var.P = iArr2[0];
                sd5Var.O = iArr2[1] - gl.M(25.0f);
                return;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                sf5 sf5Var = (sf5) this.b;
                sf5Var.h0();
                sf5Var.i0();
                qs4 qs4Var = sf5Var.f;
                aa4 aa4Var = sf5Var.b;
                qs4Var.setTranslationY(aa4Var.f);
                sf5Var.j0();
                sf5Var.e.setTranslationY(gl.M(48.0f) + aa4Var.f);
                return;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                ap5 ap5Var = (ap5) this.b;
                TextView textView2 = ap5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((ap5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (ap5Var.c.getMeasuredWidth() / 2);
                    int top = (ap5Var.e.getTop() + ((ap5Var.b.getMeasuredHeight() - ap5Var.c.getMeasuredHeight()) / 2)) - gl.M(16.0f);
                    TextView textView3 = ap5Var.c;
                    textView3.layout(measuredWidth4, top, textView3.getMeasuredWidth() + measuredWidth4, ap5Var.c.getMeasuredHeight() + top);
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
        View view;
        int M;
        float f;
        int i3;
        int M2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int childCount = getChildCount();
                if (((hd) this.b).L0) {
                    int max = Math.max(0, (measuredWidth - gl.M(8.0f)) / 2);
                    while (i4 < childCount) {
                        View childAt = getChildAt(i4);
                        if (childAt.getTag() != null) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), 1073741824));
                        }
                        i4++;
                    }
                    return;
                }
                int i5 = 0;
                while (i4 < childCount) {
                    View childAt2 = getChildAt(i4);
                    if ((childAt2 instanceof TextView) && childAt2.getTag() != null) {
                        i5 = childAt2.getMeasuredWidth() + i5;
                    }
                    i4++;
                }
                if (i5 > measuredWidth) {
                    View findViewWithTag = findViewWithTag(-2);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-3);
                    if (findViewWithTag != null && findViewWithTag3 != null) {
                        if (findViewWithTag.getMeasuredWidth() < findViewWithTag3.getMeasuredWidth()) {
                            findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i5 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), 1073741824));
                            return;
                        } else {
                            findViewWithTag.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredWidth() - (i5 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredHeight(), 1073741824));
                            return;
                        }
                    } else if (findViewWithTag2 != null && findViewWithTag3 != null) {
                        if (findViewWithTag2.getMeasuredWidth() < findViewWithTag3.getMeasuredWidth()) {
                            findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i5 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), 1073741824));
                            return;
                        } else {
                            findViewWithTag2.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredWidth() - (i5 - measuredWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredHeight(), 1073741824));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
                return;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                return;
            case 3:
                if (View.MeasureSpec.getSize(i) > gl.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                sw3 sw3Var = (sw3) this.b;
                int min = (int) Math.min(sw3Var.x1 / (sw3Var.w1 / size), gl.q.y / 2);
                if (sw3Var.z1) {
                    i4 = 22;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(i4 + 84) + min + 1, 1073741824));
                return;
            case 18:
                x34 x34Var = ((x24) this.b).G;
                if (((View) x34Var.getParent()) != null) {
                    M = (int) (view.getMeasuredHeight() - x34Var.getY());
                } else {
                    M = gl.M(120.0f);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M - x34Var.c1, 1073741824));
                return;
            case 19:
                x34 x34Var2 = ((s34) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (yo8.D(8.0f, x34Var2.E0.getMeasuredHeight() - x34Var2.c1, 3) * 1.7f), 1073741824));
                return;
            case 20:
                nb4 nb4Var = (nb4) this.b;
                int h = nb4.h();
                if (ve6.a0) {
                    f = 60.0f;
                } else {
                    f = 14.0f;
                }
                int M3 = h + gl.M(f);
                int i6 = 0;
                while (true) {
                    int[] iArr = nb4Var.f0;
                    if (i6 < iArr.length) {
                        int i7 = iArr[i6];
                        if (i6 > 0) {
                            i3 = gl.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        M3 += i7 + i3;
                        i6++;
                    } else {
                        while (i4 < getChildCount()) {
                            View childAt3 = getChildAt(i4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof ne0;
                                int[] iArr2 = nb4Var.f0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], 1073741824), View.MeasureSpec.makeMeasureSpec(nb4Var.d0, 1073741824));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), 1073741824));
                                }
                            }
                            i4++;
                        }
                        setMeasuredDimension(M3, nb4Var.d0);
                        return;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(171.0f), 1073741824));
                return;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(156.0f), 1073741824));
                return;
            case 23:
                super.onMeasure(i, i2);
                ((h05) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                return;
            case 25:
                sf5 sf5Var = (sf5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (!gl.P1() && size3 <= size2) {
                    sf5Var.d0 = gl.M(56.0f);
                } else {
                    sf5Var.d0 = gl.M(144.0f);
                }
                measureChildWithMargins(sf5.Y(sf5Var), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) sf5Var.s.getLayoutParams()).topMargin = gl.M(48.0f) + sf5.Z(sf5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) sf5Var.e.getLayoutParams()).topMargin = sf5.a0(sf5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) sf5Var.f.getLayoutParams()).topMargin = sf5.b0(sf5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) sf5Var.h.getLayoutParams()).topMargin = sf5.c0(sf5Var).getMeasuredHeight();
                sf5Var.h.getLayoutParams().height = sf5Var.d0;
                ((ViewGroup.MarginLayoutParams) sf5Var.d.getLayoutParams()).height = gl.M(53.0f) + sf5.d0(sf5Var).getMeasuredHeight() + sf5Var.d0;
                sf5Var.k0();
                super.onMeasure(i, i2);
                return;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                jv5 jv5Var = (jv5) this.b;
                if (!gl.P1() && size5 <= size4) {
                    M2 = gl.M(78.0f);
                } else {
                    M2 = gl.M(144.0f);
                }
                jv5Var.x = M2;
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 16:
                super.onSizeChanged(i, i2, i3, i4);
                vx2 vx2Var = (vx2) this.b;
                fl0.d(vx2Var.s, vx2Var.y);
                vx2Var.t.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 29:
                if (motionEvent.getActionMasked() == 0) {
                    tg8 tg8Var = (tg8) this.b;
                    if (tg8Var.u1) {
                        tg8Var.C0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 9:
                super.onViewAdded(view);
                bringChildToFront((xz1) this.b);
                return;
            default:
                super.onViewAdded(view);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 5:
                super.setTranslationY(f);
                yx0 yx0Var = (yx0) this.b;
                FrameLayout frameLayout = yx0Var.E;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(yx0Var.c.getHeight() - yx0Var.b.getY())) + yx0Var.r0);
                }
                yx0Var.a0(f);
                return;
            case 6:
            default:
                super.setTranslationY(f);
                return;
            case 7:
                super.setTranslationY(f);
                ((kg1) this.b).Y.invalidate();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 24:
                super.setVisibility(i);
                ((sd5) this.b).d.setVisibility(i);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 6:
                a71 a71Var = (a71) this.b;
                if (drawable != a71Var.c && drawable != a71Var.b && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public yc(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public yc(Context context) {
        super(context);
        this.a = (byte) 9;
        xz1 xz1Var = new xz1(context);
        this.b = xz1Var;
        addView(xz1Var, uxe.g());
    }

    public yc(Context context, ysb ysbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new je2[2];
        int i = 0;
        while (true) {
            je2[] je2VarArr = (je2[]) this.b;
            if (i < je2VarArr.length) {
                je2VarArr[i] = new je2(context, ysbVar);
                addView(((je2[]) this.b)[i], uxe.e(-1, -1, 119));
                i++;
            } else {
                je2VarArr[0].setVisibility(0);
                ((je2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    public yc(Context context, String str, d73 d73Var) {
        super(context);
        this.a = (byte) 26;
        int M = gl.M(12.0f);
        int i = ctb.j5;
        Drawable b0 = ctb.b0(M, ctb.p1(0.06f, ctb.v0(i, d73Var)));
        wtb K = aub.K(0.06f, i);
        setBackground(b0);
        aub.j(this, b0, K, null, d73Var);
        LinearLayout i2 = mm9.i(context, 1);
        addView(i2, uxe.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        hn hnVar = new hn(context, false, true, true);
        this.b = hnVar;
        hnVar.b(0.6f, 450L, q53.h);
        hnVar.setTextSize(gl.M(17.0f));
        aub.U(hnVar, i, d73Var);
        hnVar.setScaleProperty(0.7f);
        hnVar.setGravity(17);
        hnVar.setTypeface(gl.o());
        hnVar.setAllowCancel(true);
        i2.addView(hnVar, uxe.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        aub.X(textView, i, d73Var);
        textView.setGravity(17);
        i2.addView(textView, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    public yc(u92 u92Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = u92Var;
        setWillNotDraw(false);
    }

    public yc(tg8 tg8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = tg8Var;
        setWillNotDraw(false);
    }

    public yc(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
