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
public final class zd extends FrameLayout {
    public final byte a;
    public Object b;

    public zd(eg4 eg4Var, Context context) {
        super(context);
        String M0;
        this.a = (byte) 21;
        this.b = eg4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232206);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int L = hm.L(22.0f);
        int i = brb.Fi;
        byte b = 0;
        ShapeDrawable b0 = brb.b0(L, brb.w0(null, i, false));
        wrb M = asb.M(i);
        imageView.setBackground(b0);
        asb.j(imageView, b0, M, null, null);
        addView(imageView, dve.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        osa osaVar = new osa(context);
        osaVar.setTypeface(hm.o());
        osaVar.setTextSize(1, 20.0f);
        int i2 = brb.j5;
        asb.X(osaVar, i2, null);
        osaVar.setGravity(1);
        osaVar.setText(eg4Var.a1(osaVar));
        ee7 ee7Var = eg4Var.T1;
        if (ee7Var != null && ee7Var.n) {
            b = 26;
        }
        osaVar.s = b;
        addView(osaVar, dve.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        if (eg4Var.U1.isEmpty()) {
            M0 = nd6.M0(2131750572, null);
        } else {
            M0 = nd6.M0(2131750573, null);
        }
        textView.setText(M0);
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        asb.X(textView, i2, null);
        addView(textView, dve.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232102);
        asb.s(imageView2, brb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new jg3(this, (byte) 13));
        addView(imageView2, dve.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final me2 a() {
        return ((me2[]) this.b)[0];
    }

    @Override
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((db2) this.b).e();
                return;
            default:
                super.addView(view, i, i2);
                return;
        }
    }

    public final void b(lm0 lm0Var, om0 om0Var) {
        i02 i02Var = (i02) this.b;
        i02Var.c(lm0Var, om0Var);
        i02Var.setIgnoreFastWay(true);
        i02Var.setFadeHeightTop(hm.L(48.0f));
        i02Var.setFadeHeightBottom(hm.L(48.0f));
    }

    public final void c() {
        me2[] me2VarArr = (me2[]) this.b;
        me2 me2Var = me2VarArr[0];
        me2 me2Var2 = me2VarArr[1];
        me2VarArr[0] = me2Var2;
        me2VarArr[1] = me2Var;
        me2Var2.n = true;
        me2Var2.setVisibility(0);
        me2VarArr[0].setScaleX(0.8f);
        me2VarArr[0].setScaleY(0.8f);
        me2VarArr[0].setAlpha(0.0f);
        me2VarArr[0].setTranslationY(hm.L(20.0f));
        ViewPropertyAnimator translationY = me2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        r53 r53Var = r53.h;
        um8.t(translationY, r53Var, 320L);
        me2 me2Var3 = me2VarArr[1];
        me2Var3.n = false;
        me2Var3.setVisibility(0);
        me2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-hm.L(20.0f)).setInterpolator(r53Var).setDuration(320L).withEndAction(new rd2(me2Var3, (byte) 1)).start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - hm.L(8.0f);
                o71 o71Var = (o71) this.b;
                io ioVar = o71Var.c;
                io ioVar2 = o71Var.b;
                int c = ((measuredWidth - ((int) ioVar.c())) + ((int) ioVar2.c())) / 2;
                if (nd6.a0) {
                    super.dispatchDraw(canvas);
                    return;
                }
                ioVar2.setBounds(0, 0, c, getHeight());
                ioVar2.draw(canvas);
                ioVar.setBounds(hm.L(8.0f) + c, 0, getWidth(), getHeight());
                ioVar.draw(canvas);
                return;
            case 25:
                le5 le5Var = (le5) this.b;
                as3 as3Var = le5Var.q0;
                k15 k15Var = le5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
                    le5Var.g0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (k15Var != null && !k15Var.r && k15Var.k(measuredWidth2, measuredHeight)) {
                        as3Var.b(k15Var.i(measuredWidth2, measuredHeight), -3);
                        k15Var.j();
                    }
                }
                super.dispatchDraw(canvas);
                hm.O(canvas, this, le5Var.getThemedColor(brb.d6), le5Var.n0, 1.0f);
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
                    xx2 xx2Var = (xx2) this.b;
                    if (!xx2Var.n && !xx2Var.K) {
                        xx2Var.b();
                        return true;
                    }
                    xx2Var.c();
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
                fk1 fk1Var = (fk1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    fk1Var.x.X0.E0();
                    for (View view : fk1Var.b.getViewPages()) {
                        if (view instanceof dk1) {
                            ((dk1) view).a.E0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 9:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                t52 t52Var = (t52) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < t52Var.x0 || motionEvent.getY() > t52Var.y0)) {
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
                t52 t52Var = (t52) this.b;
                boolean z = false;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - t52Var.z0);
                if (!t52Var.y) {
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
                nw3 nw3Var = (nw3) this.b;
                p1d p1dVar = nw3Var.m1;
                jw3 jw3Var = nw3Var.l1;
                super.onDetachedFromWindow();
                try {
                    if ((!nw3Var.I0() || jw3Var.getVisibility() != 0) && jw3Var.getParent() != null) {
                        removeView(jw3Var);
                        jw3Var.stopLoading();
                        jw3Var.loadUrl("about:blank");
                        jw3Var.destroy();
                    }
                    if (!p1dVar.f() && !nw3Var.I0()) {
                        if (nw3.R1 == nw3Var) {
                            nw3.R1 = null;
                        }
                        p1dVar.b();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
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
                ff1 ff1Var = (ff1) this.b;
                if (ff1Var == null) {
                    ff1Var = new ff1();
                    this.b = ff1Var;
                    ff1Var.k = false;
                    ff1Var.m = 2.0f;
                }
                ff1Var.f = getMeasuredWidth();
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((ff1) this.b).a(hm.L(4.0f), canvas, rectF, null);
                invalidate();
                return;
            case 4:
                ((sl0) this.b).e.a(canvas);
                return;
            case 10:
                t52 t52Var = (t52) this.b;
                Paint paint = t52Var.a0;
                paint.setColor(brb.v0(brb.h5, t52Var.a));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - t52Var.z0, paint);
                return;
            case 12:
                super.onDraw(canvas);
                w92 w92Var = (w92) this.b;
                if (w92Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - w92Var.y, getWidth(), getHeight(), w92Var.E);
                    return;
                }
                return;
            case 29:
                super.onDraw(canvas);
                re8 re8Var = (re8) this.b;
                Paint paint2 = re8Var.r1;
                ux7 ux7Var = re8Var.k1;
                paint2.setAlpha((int) ((1.0f - re8Var.t1) * ux7Var.getAlpha() * 102.0f));
                RectF rectF2 = hm.P;
                ux7Var.b(rectF2);
                p06 p06Var = re8Var.S0;
                int top = p06Var.getTop();
                float translationY = ux7Var.getTranslationY() + p06Var.getTranslationY() + ux7Var.getTop() + top;
                float f = rectF2.left;
                fy7 fy7Var = re8Var.l1;
                rectF2.set(hm.R1(f, fy7Var.getLeft(), re8Var.t1), hm.R1(rectF2.top + translationY, fy7Var.getTop() - fy7Var.getTranslationY(), re8Var.t1), hm.R1(rectF2.right, fy7Var.getRight(), re8Var.t1), hm.R1(translationY + rectF2.bottom, fy7Var.getBottom() - fy7Var.getTranslationY(), re8Var.t1));
                float L = hm.L(hm.U1(re8Var.t1, 32, 16));
                Paint paint3 = re8Var.s1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * re8Var.t1));
                canvas.drawRoundRect(rectF2, L, L, paint3);
                paint3.setAlpha(alpha);
                canvas.drawRoundRect(rectF2, L, L, paint2);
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
                t52 t52Var = (t52) this.b;
                if (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < t52Var.x0 || motionEvent.getY() > t52Var.y0)) {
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
        int L;
        int measuredHeight2;
        int i7;
        int i8;
        char c2 = 2;
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                int i9 = i3 - i;
                if (((ie) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i9 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - hm.L(8.0f)) / 2);
                    int i10 = paddingRight - max;
                    if (!nd6.a0) {
                        paddingLeft = i10;
                        i10 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int L2 = hm.L(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i10, paddingTop, i10 + max, hm.L(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, hm.L(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i10, L2, i10 + max, hm.L(40.0f) + L2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, L2, max + paddingLeft, hm.L(40.0f) + L2);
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
                            if (nd6.a0) {
                                childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                            }
                            c = c2;
                            view = childAt;
                        } else if (num.intValue() == -2) {
                            if (nd6.a0) {
                                int paddingLeft2 = getPaddingLeft();
                                if (view != null) {
                                    paddingLeft2 = mk9.w(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                }
                                c = c2;
                                childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                c = c2;
                                int paddingRight2 = (i9 - getPaddingRight()) - childAt.getMeasuredWidth();
                                if (view != null) {
                                    paddingRight2 = um8.B(8.0f, view.getMeasuredWidth(), paddingRight2);
                                }
                                childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                            }
                        } else {
                            c = c2;
                            if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (nd6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i9 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - hm.L(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i12 = left - measuredWidth;
                                    childAt.layout(i12, getPaddingTop(), childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    if (findViewWithTag5 == null) {
                                        right = getPaddingLeft();
                                    } else {
                                        right = findViewWithTag5.getRight() + hm.L(8.0f);
                                    }
                                    childAt.layout(right, getPaddingTop(), childAt.getMeasuredWidth() + right, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (nd6.a0) {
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
                int min = Math.min(paddingLeft3, paddingTop2) - hm.L(24.0f);
                int min2 = Math.min(hm.L(60.0f), min);
                int L3 = (paddingTop2 - min2) - hm.L(48.0f);
                dd0 dd0Var = (dd0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dd0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(L3, Integer.MIN_VALUE));
                int b = owe.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - hm.L(48.0f), min2, min);
                vc0 vc0Var = dd0Var.c;
                vc0Var.measure(View.MeasureSpec.makeMeasureSpec(b, 1073741824), View.MeasureSpec.makeMeasureSpec(b, 1073741824));
                int D = um8.D(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                ((FrameLayout.LayoutParams) vc0Var.getLayoutParams()).topMargin = hm.L(8.0f) + D;
                layoutParams.topMargin = hm.L(4.0f) + mk9.w(8.0f, D, b);
                layoutParams.leftMargin = hm.L(4.0f);
                layoutParams.rightMargin = hm.L(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int L4 = hm.L(36.0f);
                int i13 = ((i3 - i) - L4) / 2;
                int i14 = ((i4 - i2) - L4) / 2;
                ((sl0) this.b).e.f(i13, i14, i13 + L4, L4 + i14);
                return;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.T;
                ImageView imageView = chatAttachAlertPhotoLayout.s0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.l0;
                TextView textView = chatAttachAlertPhotoLayout.r0;
                if (getMeasuredWidth() == hm.L(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i15 = measuredHeight / 2;
                    measuredHeight2 = hm.L(17.0f) + measuredHeight + i15;
                    i8 = i15 - hm.L(17.0f);
                    L = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - hm.L(13.0f);
                    int i16 = measuredWidth2 / 2;
                    int L5 = measuredWidth2 + i16 + hm.L(17.0f);
                    L = i16 - hm.L(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - hm.L(13.0f);
                    i7 = L5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - hm.L(12.0f);
                if (getMeasuredWidth() == hm.L(126.0f)) {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), getMeasuredHeight(), (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + getMeasuredHeight());
                } else {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), measuredHeight4, (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + measuredHeight4);
                }
                shutterButton.layout(measuredWidth2 - (shutterButton.getMeasuredWidth() / 2), measuredHeight - (shutterButton.getMeasuredHeight() / 2), (shutterButton.getMeasuredWidth() / 2) + measuredWidth2, (shutterButton.getMeasuredHeight() / 2) + measuredHeight);
                imageView.layout(i7 - (imageView.getMeasuredWidth() / 2), measuredHeight2 - (imageView.getMeasuredHeight() / 2), (imageView.getMeasuredWidth() / 2) + i7, (imageView.getMeasuredHeight() / 2) + measuredHeight2);
                for (int i17 = 0; i17 < 2; i17++) {
                    ImageView imageView2 = imageViewArr[i17];
                    imageView2.layout(L - (imageView2.getMeasuredWidth() / 2), i8 - (imageViewArr[i17].getMeasuredHeight() / 2), (imageViewArr[i17].getMeasuredWidth() / 2) + L, (imageViewArr[i17].getMeasuredHeight() / 2) + i8);
                }
                return;
            case 12:
                super.onLayout(z, i, i2, i3, i4);
                w92 w92Var = (w92) this.b;
                if (w92Var.P && z) {
                    w92Var.j0(w92Var.R.e);
                    return;
                }
                return;
            case 20:
                ya4 ya4Var = (ya4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int g = ya4.g() + ya4Var.d0[intValue];
                        boolean z2 = childAt2 instanceof df0;
                        int[] iArr = ya4Var.e0;
                        if (z2) {
                            childAt2.layout(g, 0, iArr[intValue] + g, ya4Var.c0);
                        } else {
                            int L6 = (g + iArr[intValue]) - hm.L(6.0f);
                            childAt2.layout(L6 - childAt2.getMeasuredWidth(), ya4Var.c0 - hm.L(22.0f), L6, ya4Var.c0 - hm.L(6.0f));
                        }
                    }
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                mc5 mc5Var = (mc5) this.b;
                zd zdVar = mc5Var.b;
                int[] iArr2 = mc5Var.I;
                zdVar.getLocationOnScreen(iArr2);
                mc5Var.P = iArr2[0];
                mc5Var.O = iArr2[1] - hm.L(25.0f);
                return;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                le5 le5Var = (le5) this.b;
                le5Var.i0();
                le5Var.j0();
                tr4 tr4Var = le5Var.f;
                w94 w94Var = le5Var.b;
                tr4Var.setTranslationY(w94Var.f);
                le5Var.k0();
                le5Var.e.setTranslationY(hm.L(48.0f) + w94Var.f);
                return;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                un5 un5Var = (un5) this.b;
                TextView textView2 = un5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((un5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (un5Var.c.getMeasuredWidth() / 2);
                    int top = (un5Var.e.getTop() + ((un5Var.b.getMeasuredHeight() - un5Var.c.getMeasuredHeight()) / 2)) - hm.L(16.0f);
                    TextView textView3 = un5Var.c;
                    textView3.layout(measuredWidth4, top, textView3.getMeasuredWidth() + measuredWidth4, un5Var.c.getMeasuredHeight() + top);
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
        int L;
        float f;
        int i3;
        int L2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int childCount = getChildCount();
                if (((ie) this.b).L0) {
                    int max = Math.max(0, (measuredWidth - hm.L(8.0f)) / 2);
                    while (i4 < childCount) {
                        View childAt = getChildAt(i4);
                        if (childAt.getTag() != null) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(40.0f), 1073741824));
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
                return;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                return;
            case 3:
                if (View.MeasureSpec.getSize(i) > hm.L(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                nw3 nw3Var = (nw3) this.b;
                int min = (int) Math.min(nw3Var.B1 / (nw3Var.A1 / size), hm.q.y / 2);
                if (nw3Var.D1) {
                    i4 = 22;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(i4 + 84) + min + 1, 1073741824));
                return;
            case 18:
                t34 t34Var = ((t24) this.b).G;
                if (((View) t34Var.getParent()) != null) {
                    L = (int) (view.getMeasuredHeight() - t34Var.getY());
                } else {
                    L = hm.L(120.0f);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(L - t34Var.c1, 1073741824));
                return;
            case 19:
                t34 t34Var2 = ((o34) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (um8.D(8.0f, t34Var2.E0.getMeasuredHeight() - t34Var2.c1, 3) * 1.7f), 1073741824));
                return;
            case 20:
                ya4 ya4Var = (ya4) this.b;
                int g = ya4.g();
                if (nd6.a0) {
                    f = 60.0f;
                } else {
                    f = 14.0f;
                }
                int L3 = g + hm.L(f);
                int i6 = 0;
                while (true) {
                    int[] iArr = ya4Var.e0;
                    if (i6 < iArr.length) {
                        int i7 = iArr[i6];
                        if (i6 > 0) {
                            i3 = hm.L(4.0f);
                        } else {
                            i3 = 0;
                        }
                        L3 += i7 + i3;
                        i6++;
                    } else {
                        while (i4 < getChildCount()) {
                            View childAt3 = getChildAt(i4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof df0;
                                int[] iArr2 = ya4Var.e0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], 1073741824), View.MeasureSpec.makeMeasureSpec(ya4Var.c0, 1073741824));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(16.0f), 1073741824));
                                }
                            }
                            i4++;
                        }
                        setMeasuredDimension(L3, ya4Var.c0);
                        return;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(171.0f), 1073741824));
                return;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(156.0f), 1073741824));
                return;
            case 23:
                super.onMeasure(i, i2);
                ((lz4) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                return;
            case 25:
                le5 le5Var = (le5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (!hm.O1() && size3 <= size2) {
                    le5Var.d0 = hm.L(56.0f);
                } else {
                    le5Var.d0 = hm.L(144.0f);
                }
                measureChildWithMargins(le5.Z(le5Var), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) le5Var.s.getLayoutParams()).topMargin = hm.L(48.0f) + le5.a0(le5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) le5Var.e.getLayoutParams()).topMargin = le5.b0(le5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) le5Var.f.getLayoutParams()).topMargin = le5.c0(le5Var).getMeasuredHeight();
                ((ViewGroup.MarginLayoutParams) le5Var.h.getLayoutParams()).topMargin = le5.d0(le5Var).getMeasuredHeight();
                le5Var.h.getLayoutParams().height = le5Var.d0;
                ((ViewGroup.MarginLayoutParams) le5Var.d.getLayoutParams()).height = hm.L(53.0f) + le5.e0(le5Var).getMeasuredHeight() + le5Var.d0;
                le5Var.l0();
                super.onMeasure(i, i2);
                return;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                cu5 cu5Var = (cu5) this.b;
                if (!hm.O1() && size5 <= size4) {
                    L2 = hm.L(78.0f);
                } else {
                    L2 = hm.L(144.0f);
                }
                cu5Var.x = L2;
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
                xx2 xx2Var = (xx2) this.b;
                ul0.c(xx2Var.s, xx2Var.y);
                xx2Var.t.d();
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
                    re8 re8Var = (re8) this.b;
                    if (re8Var.u1) {
                        re8Var.B0(false);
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
                bringChildToFront((i02) this.b);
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
                my0 my0Var = (my0) this.b;
                FrameLayout frameLayout = my0Var.F;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(my0Var.c.getHeight() - my0Var.b.getY())) + my0Var.t0);
                }
                my0Var.e0(f);
                return;
            case 6:
            default:
                super.setTranslationY(f);
                return;
            case 7:
                super.setTranslationY(f);
                ((wg1) this.b).Y.invalidate();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 24:
                super.setVisibility(i);
                ((mc5) this.b).d.setVisibility(i);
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
                o71 o71Var = (o71) this.b;
                if (drawable != o71Var.c && drawable != o71Var.b && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public zd(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public zd(Context context) {
        super(context);
        this.a = (byte) 9;
        i02 i02Var = new i02(context);
        this.b = i02Var;
        addView(i02Var, dve.g());
    }

    public zd(Context context, wqb wqbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new me2[2];
        int i = 0;
        while (true) {
            me2[] me2VarArr = (me2[]) this.b;
            if (i < me2VarArr.length) {
                me2VarArr[i] = new me2(context, wqbVar);
                addView(((me2[]) this.b)[i], dve.e(-1, -1, 119));
                i++;
            } else {
                me2VarArr[0].setVisibility(0);
                ((me2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    public zd(Context context, String str, f73 f73Var) {
        super(context);
        this.a = (byte) 26;
        int L = hm.L(12.0f);
        int i = brb.j5;
        Drawable b0 = brb.b0(L, brb.p1(0.06f, brb.v0(i, f73Var)));
        wrb K = asb.K(0.06f, i);
        setBackground(b0);
        asb.j(this, b0, K, null, f73Var);
        LinearLayout j = mk9.j(context, 1);
        addView(j, dve.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        jo joVar = new jo(context, false, true, true);
        this.b = joVar;
        joVar.b(0.6f, 450L, r53.h);
        joVar.setTextSize(hm.L(17.0f));
        asb.U(joVar, i, f73Var);
        joVar.setScaleProperty(0.7f);
        joVar.setGravity(17);
        joVar.setTypeface(hm.o());
        joVar.setAllowCancel(true);
        j.addView(joVar, dve.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        asb.X(textView, i, f73Var);
        textView.setGravity(17);
        j.addView(textView, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    public zd(w92 w92Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = w92Var;
        setWillNotDraw(false);
    }

    public zd(re8 re8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = re8Var;
        setWillNotDraw(false);
    }

    public zd(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
