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

    public yc(xg4 xg4Var, Context context) {
        super(context);
        String M0;
        this.a = (byte) 21;
        this.b = xg4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232208);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(22.0f);
        int i = etb.Fi;
        byte b = 0;
        ShapeDrawable b0 = etb.b0(M, etb.w0(null, i, false));
        ytb M2 = cub.M(i);
        imageView.setBackground(b0);
        cub.j(imageView, b0, M2, null, null);
        addView(imageView, vxe.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        sua suaVar = new sua(context);
        suaVar.setTypeface(gl.o());
        suaVar.setTextSize(1, 20.0f);
        int i2 = etb.j5;
        cub.X(suaVar, i2, null);
        suaVar.setGravity(1);
        suaVar.setText(xg4Var.U0(suaVar));
        lf7 lf7Var = xg4Var.P1;
        if (lf7Var != null && lf7Var.n) {
            b = 26;
        }
        suaVar.s = b;
        addView(suaVar, vxe.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        if (xg4Var.Q1.isEmpty()) {
            M0 = ue6.M0(2131750596, null);
        } else {
            M0 = ue6.M0(2131750597, null);
        }
        textView.setText(M0);
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        cub.X(textView, i2, null);
        addView(textView, vxe.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232104);
        cub.s(imageView2, etb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new ri3(this, (byte) 12));
        addView(imageView2, vxe.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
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
        zo8.t(translationY, q53Var, 320L);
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
                if (ue6.a0) {
                    super.dispatchDraw(canvas);
                    return;
                }
                gnVar2.setBounds(0, 0, c, getHeight());
                gnVar2.draw(canvas);
                gnVar.setBounds(gl.M(8.0f) + c, 0, getWidth(), getHeight());
                gnVar.draw(canvas);
                return;
            case 25:
                rf5 rf5Var = (rf5) this.b;
                as3 as3Var = rf5Var.q0;
                g25 g25Var = rf5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
                    rf5Var.g0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (g25Var != null && !g25Var.r && g25Var.k(measuredWidth2, measuredHeight)) {
                        as3Var.b(g25Var.i(measuredWidth2, measuredHeight), -3);
                        g25Var.j();
                    }
                }
                super.dispatchDraw(canvas);
                gl.P(canvas, this, rf5Var.getThemedColor(etb.d6), rf5Var.n0, 1.0f);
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
                rw3 rw3Var = (rw3) this.b;
                a4d a4dVar = rw3Var.i1;
                nw3 nw3Var = rw3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!rw3Var.C0() || nw3Var.getVisibility() != 0) && nw3Var.getParent() != null) {
                        removeView(nw3Var);
                        nw3Var.stopLoading();
                        nw3Var.loadUrl("about:blank");
                        nw3Var.destroy();
                    }
                    if (!a4dVar.f() && !rw3Var.C0()) {
                        if (rw3.N1 == rw3Var) {
                            rw3.N1 = null;
                        }
                        a4dVar.b();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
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
                paint.setColor(etb.v0(etb.h5, p52Var.c));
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
                ug8 ug8Var = (ug8) this.b;
                Paint paint2 = ug8Var.r1;
                vz7 vz7Var = ug8Var.k1;
                paint2.setAlpha((int) ((1.0f - ug8Var.t1) * vz7Var.getAlpha() * 102.0f));
                RectF rectF2 = gl.P;
                vz7Var.b(rectF2);
                u16 u16Var = ug8Var.S0;
                int top = u16Var.getTop();
                float translationY = vz7Var.getTranslationY() + u16Var.getTranslationY() + vz7Var.getTop() + top;
                float f = rectF2.left;
                g08 g08Var = ug8Var.l1;
                rectF2.set(gl.S1(f, g08Var.getLeft(), ug8Var.t1), gl.S1(rectF2.top + translationY, g08Var.getTop() - g08Var.getTranslationY(), ug8Var.t1), gl.S1(rectF2.right, g08Var.getRight(), ug8Var.t1), gl.S1(translationY + rectF2.bottom, g08Var.getBottom() - g08Var.getTranslationY(), ug8Var.t1));
                float M = gl.M(gl.V1(ug8Var.t1, 32, 16));
                Paint paint3 = ug8Var.s1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * ug8Var.t1));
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
                    if (!ue6.a0) {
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
                            if (ue6.a0) {
                                childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                            }
                            c = c2;
                            view = childAt;
                        } else if (num.intValue() == -2) {
                            if (ue6.a0) {
                                int paddingLeft2 = getPaddingLeft();
                                if (view != null) {
                                    paddingLeft2 = nm9.v(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                }
                                c = c2;
                                childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                c = c2;
                                int paddingRight2 = (i9 - getPaddingRight()) - childAt.getMeasuredWidth();
                                if (view != null) {
                                    paddingRight2 = zo8.B(8.0f, view.getMeasuredWidth(), paddingRight2);
                                }
                                childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                            }
                        } else {
                            c = c2;
                            if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (ue6.a0) {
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
                                if (ue6.a0) {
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
                int b = bze.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - gl.M(48.0f), min2, min);
                fc0 fc0Var = nc0Var.c;
                fc0Var.measure(View.MeasureSpec.makeMeasureSpec(b, 1073741824), View.MeasureSpec.makeMeasureSpec(b, 1073741824));
                int D = zo8.D(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                ((FrameLayout.LayoutParams) fc0Var.getLayoutParams()).topMargin = gl.M(8.0f) + D;
                layoutParams.topMargin = gl.M(4.0f) + nm9.v(8.0f, D, b);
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
                    u92Var.j0(u92Var.R.e);
                    return;
                }
                return;
            case 20:
                mb4 mb4Var = (mb4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int j = mb4.j() + mb4Var.h0[intValue];
                        boolean z2 = childAt2 instanceof ne0;
                        int[] iArr = mb4Var.i0;
                        if (z2) {
                            childAt2.layout(j, 0, iArr[intValue] + j, mb4Var.f0);
                        } else {
                            int M6 = (j + iArr[intValue]) - gl.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), mb4Var.f0 - gl.M(22.0f), M6, mb4Var.f0 - gl.M(6.0f));
                        }
                    }
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                rd5 rd5Var = (rd5) this.b;
                yc ycVar = rd5Var.b;
                int[] iArr2 = rd5Var.I;
                ycVar.getLocationOnScreen(iArr2);
                rd5Var.P = iArr2[0];
                rd5Var.O = iArr2[1] - gl.M(25.0f);
                return;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                rf5 rf5Var = (rf5) this.b;
                rf5Var.i0();
                rf5Var.j0();
                ps4 ps4Var = rf5Var.f;
                z94 z94Var = rf5Var.b;
                ps4Var.setTranslationY(z94Var.f);
                rf5Var.k0();
                rf5Var.e.setTranslationY(gl.M(48.0f) + z94Var.f);
                return;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                zo5 zo5Var = (zo5) this.b;
                TextView textView2 = zo5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((zo5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (zo5Var.c.getMeasuredWidth() / 2);
                    int top = (zo5Var.e.getTop() + ((zo5Var.b.getMeasuredHeight() - zo5Var.c.getMeasuredHeight()) / 2)) - gl.M(16.0f);
                    TextView textView3 = zo5Var.c;
                    textView3.layout(measuredWidth4, top, textView3.getMeasuredWidth() + measuredWidth4, zo5Var.c.getMeasuredHeight() + top);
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
        int M2;
        int i3;
        int M3;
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
                rw3 rw3Var = (rw3) this.b;
                int min = (int) Math.min(rw3Var.x1 / (rw3Var.w1 / size), gl.q.y / 2);
                if (rw3Var.z1) {
                    i4 = 22;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(i4 + 84) + min + 1, 1073741824));
                return;
            case 18:
                w34 w34Var = ((w24) this.b).G;
                if (((View) w34Var.getParent()) != null) {
                    M = (int) (view.getMeasuredHeight() - w34Var.getY());
                } else {
                    M = gl.M(120.0f);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M - w34Var.c1, 1073741824));
                return;
            case 19:
                w34 w34Var2 = ((r34) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (zo8.D(8.0f, w34Var2.E0.getMeasuredHeight() - w34Var2.c1, 3) * 1.7f), 1073741824));
                return;
            case 20:
                mb4 mb4Var = (mb4) this.b;
                int j = mb4.j();
                if (ue6.a0) {
                    M2 = mb4.i();
                } else {
                    M2 = gl.M(14.0f);
                }
                int i6 = j + M2;
                int i7 = 0;
                while (true) {
                    int[] iArr = mb4Var.i0;
                    if (i7 < iArr.length) {
                        int i8 = iArr[i7];
                        if (i7 > 0) {
                            i3 = gl.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        i6 += i8 + i3;
                        i7++;
                    } else {
                        while (i4 < getChildCount()) {
                            View childAt3 = getChildAt(i4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof ne0;
                                int[] iArr2 = mb4Var.i0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], 1073741824), View.MeasureSpec.makeMeasureSpec(mb4Var.f0, 1073741824));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), 1073741824));
                                }
                            }
                            i4++;
                        }
                        setMeasuredDimension(i6, mb4Var.f0);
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
                ((g05) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                return;
            case 25:
                rf5 rf5Var = (rf5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (!gl.P1() && size3 <= size2) {
                    rf5Var.d0 = gl.M(56.0f);
                } else {
                    rf5Var.d0 = gl.M(144.0f);
                }
                measureChildWithMargins(rf5.Z(rf5Var), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) rf5Var.s.getLayoutParams()).topMargin = gl.M(48.0f) + rf5.a0(rf5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) rf5Var.e.getLayoutParams()).topMargin = rf5.b0(rf5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) rf5Var.f.getLayoutParams()).topMargin = rf5.c0(rf5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) rf5Var.h.getLayoutParams()).topMargin = rf5.d0(rf5Var).getMeasuredHeight();
                rf5Var.h.getLayoutParams().height = rf5Var.d0;
                ((ViewGroup.MarginLayoutParams) rf5Var.d.getLayoutParams()).height = gl.M(53.0f) + rf5.e0(rf5Var).getMeasuredHeight() + rf5Var.d0;
                rf5Var.l0();
                super.onMeasure(i, i2);
                return;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                iv5 iv5Var = (iv5) this.b;
                if (!gl.P1() && size5 <= size4) {
                    M3 = gl.M(78.0f);
                } else {
                    M3 = gl.M(144.0f);
                }
                iv5Var.x = M3;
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
                    ug8 ug8Var = (ug8) this.b;
                    if (ug8Var.u1) {
                        ug8Var.B0(false);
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
                ((rd5) this.b).d.setVisibility(i);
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
        addView(xz1Var, vxe.g());
    }

    public yc(Context context, atb atbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new je2[2];
        int i = 0;
        while (true) {
            je2[] je2VarArr = (je2[]) this.b;
            if (i < je2VarArr.length) {
                je2VarArr[i] = new je2(context, atbVar);
                addView(((je2[]) this.b)[i], vxe.e(-1, -1, 119));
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
        int i = etb.j5;
        Drawable b0 = etb.b0(M, etb.p1(0.06f, etb.v0(i, d73Var)));
        ytb K = cub.K(0.06f, i);
        setBackground(b0);
        cub.j(this, b0, K, null, d73Var);
        LinearLayout i2 = nm9.i(context, 1);
        addView(i2, vxe.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        hn hnVar = new hn(context, false, true, true);
        this.b = hnVar;
        hnVar.b(0.6f, 450L, q53.h);
        hnVar.setTextSize(gl.M(17.0f));
        cub.U(hnVar, i, d73Var);
        hnVar.setScaleProperty(0.7f);
        hnVar.setGravity(17);
        hnVar.setTypeface(gl.o());
        hnVar.setAllowCancel(true);
        i2.addView(hnVar, vxe.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        cub.X(textView, i, d73Var);
        textView.setGravity(17);
        i2.addView(textView, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    public yc(u92 u92Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = u92Var;
        setWillNotDraw(false);
    }

    public yc(ug8 ug8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = ug8Var;
        setWillNotDraw(false);
    }

    public yc(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
