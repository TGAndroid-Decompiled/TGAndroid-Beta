package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class zy extends FrameLayout implements kvb {
    public final n79 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final cz w;

    public zy(cz czVar, Context context) {
        super(context);
        this.w = czVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new n79((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        cz czVar = this.w;
        float translationY = czVar.d.getTranslationY();
        float b1 = ul.b1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new g0(this, (byte) 9));
        this.c.playTogether(ObjectAnimator.ofFloat(czVar.d, View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / b1) * 250.0f));
        this.c.setInterpolator(n63.f);
        this.c.addListener(new h0(this, (byte) 15));
        yt7.e().k(yt7.l1, 512);
        this.c.start();
    }

    public final void b() {
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.c = null;
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        cz czVar = this.w;
        if (czVar.N) {
            return false;
        }
        b32 b32Var = (b32) czVar;
        if (!b32Var.H1.v(motionEvent)) {
            if (b32Var.H1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (czVar.n(motionEvent.getX(), motionEvent.getY())) {
                    if (b32Var.H1.z()) {
                        b32Var.dismiss();
                        return true;
                    }
                } else {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!czVar.N && this.c == null && czVar.y == null && czVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        cz czVar = this.w;
        if (czVar.d != null && Build.VERSION.SDK_INT < 26) {
            bz bzVar = czVar.T;
            if (bzVar.g == 0 && bzVar.e > 0) {
                Paint paint = this.b;
                paint.setColor(-16777216);
                canvas.drawRect(0.0f, getMeasuredHeight() - czVar.T.e, getMeasuredWidth(), getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (super.dispatchKeyEventPreIme(keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 4) {
            if (keyEvent.getAction() == 0) {
                if (keyEvent.getRepeatCount() == 0) {
                    this.s = true;
                    return false;
                }
            } else if (keyEvent.getAction() == 1) {
                if (this.s && !keyEvent.isCanceled()) {
                    cz czVar = this.w;
                    if (czVar.s(true)) {
                        post(new ty(czVar, (byte) 4));
                    }
                }
                this.s = false;
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        try {
            return super.drawChild(canvas, view, j);
        } catch (Exception e) {
            if4.g(e, true);
            return true;
        }
    }

    @Override
    public int getNestedScrollAxes() {
        return this.a.b();
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new yy(this, (byte) 0));
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestApplyInsets();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        cz czVar = this.w;
        czVar.t();
        VelocityTracker velocityTracker = czVar.m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            czVar.m0 = null;
        }
        czVar.n0 = -1;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        cz czVar = this.w;
        k22 k22Var = czVar.d;
        if (k22Var != null) {
            float left = k22Var.getLeft() + czVar.w;
            float right = czVar.d.getRight() - czVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                czVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                czVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p1 p1Var;
        boolean z2;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int M;
        int measuredWidth;
        cz czVar = this.w;
        Rect rect = czVar.j0;
        boolean z5 = true;
        czVar.Q--;
        k22 k22Var = czVar.d;
        boolean z6 = false;
        if (k22Var != null) {
            int measuredHeight = (i4 - i2) - k22Var.getMeasuredHeight();
            bz bzVar = czVar.T;
            int i10 = bzVar.b;
            int i11 = i3 - i;
            int measuredWidth2 = ((((i11 - i10) - bzVar.d) - czVar.d.getMeasuredWidth()) / 2) + i10;
            if (czVar.g(rect) && rect.width() < i11) {
                measuredWidth2 = t1f.b(rect.centerX() - (czVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i11 - czVar.d.getMeasuredWidth()));
            }
            k22 k22Var2 = czVar.d;
            k22Var2.layout(measuredWidth2, measuredHeight, k22Var2.getMeasuredWidth() + measuredWidth2, czVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && childAt != czVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b32) czVar).p1;
                dcd dcdVar = chatAttachAlertPhotoLayout.x0;
                ld ldVar = chatAttachAlertPhotoLayout.v0;
                x62 x62Var = chatAttachAlertPhotoLayout.K;
                TextView textView = chatAttachAlertPhotoLayout.B0;
                int i13 = i3 - i;
                int i14 = i4 - i2;
                if (i13 < i14) {
                    z4 = z5;
                } else {
                    z4 = z6;
                }
                bz bzVar2 = chatAttachAlertPhotoLayout.d.T;
                int i15 = bzVar2.e;
                if (!z4) {
                    i5 = i3 - bzVar2.d;
                } else {
                    i5 = i3;
                }
                if (childAt == ldVar) {
                    if (z4) {
                        if (x62Var.getVisibility() == 0) {
                            ldVar.layout(0, ez6.x(222.0f, i4, i15), i13, ez6.x(96.0f, i4, i15));
                        } else {
                            ldVar.layout(0, ez6.x(126.0f, i4, i15), i13, i4 - i15);
                        }
                    } else if (x62Var.getVisibility() == 0) {
                        ldVar.layout(ez6.x(222.0f, i5, i15), 0, i5 - ul.M(96.0f), i14 - i15);
                    } else {
                        ldVar.layout(ez6.x(126.0f, i5, i15), 0, i5, i14 - i15);
                    }
                } else if (childAt == dcdVar) {
                    if (z4) {
                        if (x62Var.getVisibility() == 0) {
                            dcdVar.layout(0, ez6.x(310.0f, i4, i15), i13, ez6.x(260.0f, i4, i15));
                        } else {
                            dcdVar.layout(0, ez6.x(176.0f, i4, i15), i13, ez6.x(126.0f, i4, i15));
                        }
                    } else if (x62Var.getVisibility() == 0) {
                        dcdVar.layout(ez6.x(310.0f, i5, i15), 0, i5 - ul.M(260.0f), i14 - i15);
                    } else {
                        dcdVar.layout(ez6.x(176.0f, i5, i15), 0, i5 - ul.M(126.0f), i14 - i15);
                    }
                } else if (childAt == textView) {
                    if (z4) {
                        M = (i13 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - ul.M(167.0f);
                        textView.setRotation(0.0f);
                        if (x62Var.getVisibility() == 0) {
                            M2 -= ul.M(96.0f);
                        }
                        measuredWidth = M2 - i15;
                    } else {
                        M = i5 - ul.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i14 / 2);
                        textView.setRotation(-90.0f);
                        if (x62Var.getVisibility() == 0) {
                            M -= ul.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == x62Var) {
                    if (z4) {
                        int x = ez6.x(88.0f, i14, i15);
                        z3 = false;
                        childAt.layout(0, x, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + x);
                    } else {
                        z3 = false;
                        int M3 = (i + i13) - ul.M(88.0f);
                        childAt.layout(M3, 0, childAt.getMeasuredWidth() + M3, childAt.getMeasuredHeight());
                    }
                    z2 = true;
                } else {
                    z3 = false;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    int measuredWidth3 = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    int i16 = layoutParams.gravity;
                    if (i16 == -1) {
                        i16 = 51;
                    }
                    int i17 = i16 & 7;
                    z2 = true;
                    if (i17 != 1) {
                        if (i17 != 5) {
                            i6 = layoutParams.leftMargin;
                        } else {
                            i6 = (i3 - measuredWidth3) - layoutParams.rightMargin;
                        }
                    } else {
                        i6 = (((i13 - measuredWidth3) / 2) + layoutParams.leftMargin) - layoutParams.rightMargin;
                    }
                    int i18 = i16 & 112;
                    if (i18 != 16) {
                        if (i18 != 80) {
                            i9 = layoutParams.topMargin;
                            childAt.layout(i6, i9, measuredWidth3 + i6, measuredHeight2 + i9);
                        } else {
                            i7 = i14 - measuredHeight2;
                            i8 = layoutParams.bottomMargin;
                        }
                    } else {
                        i7 = ((i14 - measuredHeight2) / 2) + layoutParams.topMargin;
                        i8 = layoutParams.bottomMargin;
                    }
                    i9 = i7 - i8;
                    childAt.layout(i6, i9, measuredWidth3 + i6, measuredHeight2 + i9);
                }
                z3 = false;
                z2 = true;
            } else {
                z2 = z5;
                z3 = z6;
            }
            i12++;
            z5 = z2;
            z6 = z3;
        }
        if (czVar.Q == 0 && (p1Var = czVar.O) != null) {
            ul.r(p1Var);
            p1Var.run();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        zy zyVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        cz czVar = zyVar.w;
        Rect rect = czVar.j0;
        int i4 = czVar.g0;
        if (i4 != 0 && (i4 != size || czVar.h0 != size2)) {
            z = true;
        } else {
            z = false;
        }
        czVar.g0 = size;
        czVar.h0 = size2;
        if (z) {
            b32 b32Var = (b32) czVar;
            b32Var.B3 = 0;
            b32Var.C3 = 0;
            p22 p22Var = b32Var.H1;
            if (p22Var != null) {
                p22Var.S();
            }
            p22 p22Var2 = b32Var.I1;
            if (p22Var2 != null && p22Var2 != b32Var.H1) {
                p22Var2.S();
            }
            b32Var.K();
        }
        zyVar.setMeasuredDimension(size, size2);
        bz bzVar = czVar.T;
        int i5 = (size - bzVar.b) - bzVar.d;
        if (i5 < size2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (czVar.d != null) {
            if (czVar.m()) {
                i3 = (int) Math.min(ul.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(ul.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (czVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            czVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (czVar.w << 1), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
        int childCount = zyVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = zyVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != czVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b32) czVar).p1;
                m72 m72Var = chatAttachAlertPhotoLayout.M;
                x62 x62Var = chatAttachAlertPhotoLayout.K;
                rs rsVar = chatAttachAlertPhotoLayout.L;
                if (size < size2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                h72 h72Var = chatAttachAlertPhotoLayout.e0;
                if (childAt == h72Var) {
                    if (chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
                        h72Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    }
                    zyVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                } else {
                    ld ldVar = chatAttachAlertPhotoLayout.v0;
                    if (childAt == ldVar) {
                        if (z3) {
                            ldVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(126.0f), 1073741824));
                        } else {
                            ldVar.measure(View.MeasureSpec.makeMeasureSpec(ul.M(126.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        }
                    } else {
                        dcd dcdVar = chatAttachAlertPhotoLayout.x0;
                        if (childAt == dcdVar) {
                            if (z3) {
                                dcdVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
                            } else {
                                dcdVar.measure(View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                            }
                        } else {
                            if (childAt == x62Var) {
                                chatAttachAlertPhotoLayout.V0 = true;
                                if (z3) {
                                    x62Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(80.0f), 1073741824));
                                    if (rsVar.o) {
                                        x62Var.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                                        rsVar.i1(0);
                                        m72Var.f();
                                    }
                                } else {
                                    x62Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                                    if (!rsVar.o) {
                                        x62Var.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
                                        rsVar.i1(1);
                                        m72Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.V0 = false;
                            }
                            zyVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(size2, 1073741824), 0);
                        }
                    }
                }
            }
            i6++;
            zyVar = this;
        }
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        cz czVar = this.w;
        if (!czVar.N && ((b32) czVar).L3 && f2 < 0.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        p22 p22Var;
        int currentItemTop;
        int max;
        cz czVar = this.w;
        if (!czVar.N && i2 != 0) {
            b32 b32Var = (b32) czVar;
            int i3 = 0;
            if (i2 < 0) {
                if (b32Var.L3) {
                    i3 = i2;
                } else if (b32Var.y0(view) && (currentItemTop = (p22Var = b32Var.H1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, b32Var.o0(p22Var) - currentItemTop))) {
                    b32Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (!czVar.N && czVar.J) {
            b();
            if (czVar.d.getTranslationY() > 0.0f && i2 > 0) {
                iArr[1] = i2;
                ((b32) czVar).d0();
                if (!this.n) {
                    this.n = true;
                    this.r = czVar.d.getTranslationY();
                }
                k22 k22Var = czVar.d;
                k22Var.setTranslationY(Math.max(0.0f, k22Var.getTranslationY() - i2));
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        cz czVar = this.w;
        if (!czVar.N) {
            if (i4 < 0 && czVar.d.getTranslationY() == 0.0f) {
                int i6 = -i4;
                b32 b32Var = (b32) czVar;
                if (!b32Var.L3 && !b32Var.y0(view)) {
                    i5 = 0;
                } else {
                    if (!b32Var.L3) {
                        b32Var.u0();
                    }
                    i5 = i6;
                }
                i4 += Math.max(0, Math.min(i6, i5));
            }
            if (czVar.J && !this.f) {
                b();
                if (i4 != 0) {
                    ((b32) czVar).d0();
                    if (!this.n) {
                        this.n = true;
                        this.r = czVar.d.getTranslationY();
                    }
                    k22 k22Var = czVar.d;
                    k22Var.setTranslationY(Math.max(0.0f, k22Var.getTranslationY() - i4));
                    invalidate();
                }
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        boolean z;
        this.a.b = i;
        cz czVar = this.w;
        b32 b32Var = (b32) czVar;
        boolean z2 = false;
        b32Var.L3 = false;
        if (!czVar.N && b32Var.y0(view2)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.h = false;
        this.n = false;
        if (!czVar.N && czVar.J) {
            if (this.c != null) {
                z2 = true;
            }
            this.h = z2;
            b();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        cz czVar = this.w;
        if (!czVar.N) {
            if (!czVar.J) {
                b32 b32Var = (b32) czVar;
                if (!b32Var.L3 && !b32Var.y0(view2)) {
                    return false;
                }
            }
            if (i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.a.b = 0;
        boolean z2 = this.f;
        cz czVar = this.w;
        float f = 0.0f;
        if (z2) {
            this.f = false;
            if (this.h && !czVar.N && czVar.J && czVar.d.getTranslationY() > 0.0f) {
                a();
            }
        } else if (!czVar.N && czVar.J) {
            if (!this.n) {
                if (czVar.y == null && this.c == null && czVar.d.getTranslationY() > 0.0f) {
                    a();
                    return;
                }
                return;
            }
            float translationY = czVar.d.getTranslationY() - this.r;
            float b1 = ul.b1(false, 0.8f);
            VelocityTracker velocityTracker = czVar.m0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
                int i = czVar.n0;
                VelocityTracker velocityTracker2 = czVar.m0;
                if (i >= 0) {
                    f = velocityTracker2.getYVelocity(i);
                } else {
                    f = velocityTracker2.getYVelocity();
                }
            }
            if (!czVar.o0 && f >= ul.M(700.0f) && translationY >= ul.M(24.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (f > (-ul.M(400.0f)) && (translationY >= b1 || z)) {
                boolean z3 = czVar.K;
                czVar.K = false;
                czVar.dismiss();
                czVar.K = z3;
                if (!czVar.N) {
                    a();
                    return;
                }
                return;
            }
            a();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return c(motionEvent);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z) {
            this.s = false;
        }
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.d) {
            c(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override
    public final void updateColors() {
        b32 b32Var = (b32) this.w;
        try {
            b32Var.O();
            b32Var.o1();
            int w0 = svb.w0(svb.j5, b32Var.a);
            t7 t7Var = b32Var.w2;
            if (t7Var != null && w0 != b32Var.V3) {
                b32Var.V3 = w0;
                t7Var.setIconColor(w0);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
