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
public final class y85 extends et7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final z85 m0;

    public y85(z85 z85Var, Activity activity) {
        super(activity);
        this.m0 = z85Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (nm.B(i) >= 0.721f) {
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
        nm.r3(view, z);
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
        ule uleVar;
        lr5 lr5Var;
        a aVar2;
        int i2;
        z85 z85Var = this.m0;
        Paint paint = z85Var.O;
        ys0 ys0Var = z85Var.H;
        if (!z85Var.f) {
            boolean z2 = z85Var.h;
            float f3 = z85Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                z85Var.n = f4;
                if (f4 > 3.0f) {
                    z85Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                z85Var.n = f5;
                if (f5 < 1.0f) {
                    z85Var.h = true;
                }
            }
        }
        if (z85Var.c.getLayoutManager() != null) {
            view = z85Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(z85Var.y0() + view.getBottom());
        }
        z85Var.r = round;
        FrameLayout x0 = z85Var.x0();
        int M = nm.M(16.0f) + x0.getBottom();
        float f6 = 1.0f - ((z85Var.r - M) / (z85Var.N - M));
        z85Var.w = f6;
        float f7 = 0.0f;
        z85Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = nm.M(16.0f) + x0.getBottom();
        int i3 = z85Var.r;
        if (i3 < M2) {
            z85Var.r = M2;
            i3 = M2;
        }
        float f8 = z85Var.y;
        z85Var.y = 0.0f;
        if (i3 < nm.M(30.0f) + M2) {
            z85Var.y = ((nm.M(30.0f) + M2) - z85Var.r) / nm.M(30.0f);
        }
        if (z85Var.L) {
            z85Var.y = 1.0f;
            z85Var.w = 1.0f;
        }
        if (f8 != z85Var.y) {
            z85Var.c.invalidate();
        }
        z85Var.B0(z85Var.w);
        int measuredHeight = x0.getMeasuredHeight();
        int i4 = z85Var.r;
        int measuredHeight2 = ys0Var.getMeasuredHeight();
        od6 od6Var = (od6) ys0Var.c;
        FrameLayout frameLayout = (FrameLayout) ys0Var.e;
        TextView textView = (TextView) ys0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ys0Var.d;
        int M3 = nm.M(16.0f);
        float max = Math.max((((((measuredHeight - z85Var.M) - textView.getMeasuredHeight()) / 2.0f) + z85Var.M) - ys0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - z85Var.M)));
        ys0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + nm.M(16.0f) + nm.M(16.0f));
        float f9 = z85Var.w;
        float z3 = sh4.z(1.0f, f9, 0.4f, 0.6f);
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
        od6Var.setAlpha(f10);
        if (z85Var.H0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            od6Var.setVisibility(i2);
        }
        z85Var.e.setAlpha(1.0f - z85Var.w);
        z85Var.e.setTranslationY((frameLayout2.getY() + ys0Var.getY()) - nm.M(30.0f));
        float M4 = nm.M(72.0f) - textView.getLeft();
        float f11 = z85Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!z85Var.H0()) {
            f7 = (1.0f - i63.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!z85Var.f) {
            invalidate();
        }
        z85Var.a.d(0, (-getMeasuredWidth()) * 0.1f * z85Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (z85Var.Q) {
            int themedColor = z85Var.getThemedColor(yle.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), z85Var.a.f);
        }
        int themedColor2 = z85Var.getThemedColor(yle.d5);
        if (z85Var.Q) {
            i = yle.A6;
        } else {
            i = yle.Ck;
        }
        int f12 = so2.f(f10, themedColor2, z85Var.getThemedColor(i));
        aVar = ((e) z85Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) z85Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        z85Var.A0(z);
        int i5 = yle.Bk;
        uleVar = ((e) z85Var).resourceProvider;
        setLightStatusBar(yle.s(yle.u0(i5, uleVar), paint.getColor()));
        if (!z85Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && z85Var.v0()) {
            lr5Var = ((e) z85Var).parentLayout;
            ((ActionBarLayout) lr5Var).o(canvas, 255, x0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        z85 z85Var = this.m0;
        if (!z85Var.H0()) {
            aVar = ((e) z85Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) z85Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = nm.P;
                        if (tjf.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
            ys0 ys0Var = z85Var.H;
            float x = ys0Var.getX();
            FrameLayout frameLayout = (FrameLayout) ys0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) ys0Var.d;
            od6 od6Var = (od6) ys0Var.c;
            float x2 = od6Var.getX() + x;
            float y = od6Var.getY() + ys0Var.getY();
            RectF rectF2 = nm.P;
            rectF2.set(x2, y, od6Var.getMeasuredWidth() + x2, od6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.h0) && !z85Var.c.M1 && (layout = od6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && z85Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.h0 = false;
                            }
                        } else {
                            this.h0 = true;
                        }
                        od6Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + ys0Var.getX();
            float y2 = frameLayout2.getY() + ys0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !z85Var.c.M1 && isClickable && z85Var.y < f) {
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
            float x4 = frameLayout.getX() + ys0Var.getX();
            float y3 = frameLayout.getY() + ys0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !z85Var.c.M1 && z85Var.y < f) {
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
        z85 z85Var = this.m0;
        if (view == z85Var.z0() && !z85Var.H0()) {
            canvas.save();
            canvas.clipRect(0, z85Var.x0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y85.onMeasure(int, int):void");
    }
}
