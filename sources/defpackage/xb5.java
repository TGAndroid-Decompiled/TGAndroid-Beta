package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class xb5 extends xx7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final yb5 m0;

    public xb5(yb5 yb5Var, Activity activity) {
        super(activity);
        this.m0 = yb5Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (cm.B(i) >= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.l0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        View view = this.m0.fragmentView;
        this.l0 = Boolean.valueOf(z);
        cm.p3(view, z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        int round;
        float f;
        float f2;
        int i;
        a aVar;
        boolean z;
        f6c f6cVar;
        aw5 aw5Var;
        a aVar2;
        int i2;
        yb5 yb5Var = this.m0;
        Paint paint = yb5Var.O;
        at0 at0Var = yb5Var.H;
        if (!yb5Var.f) {
            boolean z2 = yb5Var.h;
            float f3 = yb5Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                yb5Var.n = f4;
                if (f4 > 3.0f) {
                    yb5Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                yb5Var.n = f5;
                if (f5 < 1.0f) {
                    yb5Var.h = true;
                }
            }
        }
        if (yb5Var.c.getLayoutManager() != null) {
            view = yb5Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(yb5Var.x0() + view.getBottom());
        }
        yb5Var.r = round;
        FrameLayout w0 = yb5Var.w0();
        int M = cm.M(16.0f) + w0.getBottom();
        float f6 = 1.0f - ((yb5Var.r - M) / (yb5Var.N - M));
        yb5Var.w = f6;
        float f7 = 0.0f;
        yb5Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = cm.M(16.0f) + w0.getBottom();
        int i3 = yb5Var.r;
        if (i3 < M2) {
            yb5Var.r = M2;
            i3 = M2;
        }
        float f8 = yb5Var.y;
        yb5Var.y = 0.0f;
        if (i3 < cm.M(30.0f) + M2) {
            yb5Var.y = ((cm.M(30.0f) + M2) - yb5Var.r) / cm.M(30.0f);
        }
        if (yb5Var.L) {
            yb5Var.y = 1.0f;
            yb5Var.w = 1.0f;
        }
        if (f8 != yb5Var.y) {
            yb5Var.c.invalidate();
        }
        yb5Var.B0(yb5Var.w);
        int measuredHeight = w0.getMeasuredHeight();
        int i4 = yb5Var.r;
        int measuredHeight2 = at0Var.getMeasuredHeight();
        mi6 mi6Var = (mi6) at0Var.c;
        FrameLayout frameLayout = (FrameLayout) at0Var.e;
        TextView textView = (TextView) at0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) at0Var.d;
        int M3 = cm.M(16.0f);
        float max = Math.max((((((measuredHeight - yb5Var.M) - textView.getMeasuredHeight()) / 2.0f) + yb5Var.M) - at0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - yb5Var.M)));
        at0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + cm.M(16.0f) + cm.M(16.0f));
        float f9 = yb5Var.w;
        float z3 = nk4.z(1.0f, f9, 0.4f, 0.6f);
        if (f9 > 0.5f) {
            f = (f9 - 0.5f) / 0.5f;
        } else {
            f = 0.0f;
        }
        float f10 = 1.0f - f;
        frameLayout2.setScaleX(z3);
        frameLayout2.setScaleY(z3);
        frameLayout2.setAlpha(f10);
        frameLayout.setAlpha(f10);
        mi6Var.setAlpha(f10);
        if (yb5Var.H0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            mi6Var.setVisibility(i2);
        }
        yb5Var.e.setAlpha(1.0f - yb5Var.w);
        yb5Var.e.setTranslationY((frameLayout2.getY() + at0Var.getY()) - cm.M(30.0f));
        float M4 = cm.M(72.0f) - textView.getLeft();
        float f11 = yb5Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!yb5Var.H0()) {
            f7 = (1.0f - i83.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!yb5Var.f) {
            invalidate();
        }
        yb5Var.a.d(0, (-getMeasuredWidth()) * 0.1f * yb5Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (yb5Var.Q) {
            int themedColor = yb5Var.getThemedColor(j6c.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yb5Var.a.f);
        }
        int themedColor2 = yb5Var.getThemedColor(j6c.d5);
        if (yb5Var.Q) {
            i = j6c.A6;
        } else {
            i = j6c.Ck;
        }
        int f12 = lq2.f(f10, themedColor2, yb5Var.getThemedColor(i));
        aVar = ((e) yb5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) yb5Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        yb5Var.A0(z);
        int i5 = j6c.Bk;
        f6cVar = ((e) yb5Var).resourceProvider;
        setLightStatusBar(j6c.s(j6c.u0(i5, f6cVar), paint.getColor()));
        if (!yb5Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), w0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && yb5Var.u0()) {
            aw5Var = ((e) yb5Var).parentLayout;
            ((ActionBarLayout) aw5Var).n(canvas, 255, w0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        yb5 yb5Var = this.m0;
        if (!yb5Var.H0()) {
            aVar = ((e) yb5Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) yb5Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = cm.P;
                        if (s3d.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.j0 = true;
                        }
                    }
                    if (this.j0) {
                        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                            return dispatchTouchEvent;
                        }
                        this.j0 = false;
                        return dispatchTouchEvent;
                    }
                }
            }
            at0 at0Var = yb5Var.H;
            float x = at0Var.getX();
            FrameLayout frameLayout = (FrameLayout) at0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) at0Var.d;
            mi6 mi6Var = (mi6) at0Var.c;
            float x2 = mi6Var.getX() + x;
            float y = mi6Var.getY() + at0Var.getY();
            RectF rectF2 = cm.P;
            rectF2.set(x2, y, mi6Var.getMeasuredWidth() + x2, mi6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.h0) && !yb5Var.c.M1 && (layout = mi6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && yb5Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.h0 = false;
                            }
                        } else {
                            this.h0 = true;
                        }
                        mi6Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + at0Var.getX();
            float y2 = frameLayout2.getY() + at0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !yb5Var.c.M1 && isClickable && yb5Var.y < f) {
                motionEvent.offsetLocation(-x3, -y2);
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.g0 = false;
                    }
                } else {
                    this.g0 = true;
                }
                frameLayout2.dispatchTouchEvent(motionEvent);
                return true;
            }
            float x4 = frameLayout.getX() + at0Var.getX();
            float y3 = frameLayout.getY() + at0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !yb5Var.c.M1 && yb5Var.y < f) {
                motionEvent.offsetLocation(-x4, -y3);
                if (motionEvent.getAction() == 0) {
                    this.i0 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    this.i0 = false;
                }
                frameLayout.dispatchTouchEvent(motionEvent);
                if (this.i0) {
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yb5 yb5Var = this.m0;
        if (view == yb5Var.y0() && !yb5Var.H0()) {
            canvas.save();
            canvas.clipRect(0, yb5Var.w0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb5.onMeasure(int, int):void");
    }
}
