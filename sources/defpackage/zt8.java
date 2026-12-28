package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class zt8 extends FrameLayout {
    public boolean a;
    public boolean b;
    public final Paint c;
    public final PremiumPreviewFragment d;

    public zt8(PremiumPreviewFragment premiumPreviewFragment, Context context) {
        super(context);
        this.d = premiumPreviewFragment;
        this.c = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        int bottom;
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        a aVar4;
        float f2;
        j3b j3bVar;
        float f3;
        ?? r11;
        Canvas canvas2;
        jr5 jr5Var;
        jr5 jr5Var2;
        a aVar5;
        a aVar6;
        a aVar7;
        PremiumPreviewFragment premiumPreviewFragment = this.d;
        boolean z = premiumPreviewFragment.l0;
        ot8 ot8Var = premiumPreviewFragment.q0;
        if (Build.VERSION.SDK_INT >= 31 && premiumPreviewFragment.A0 != null) {
            premiumPreviewFragment.v0();
        }
        if (!premiumPreviewFragment.d0) {
            boolean z2 = premiumPreviewFragment.e0;
            float f4 = premiumPreviewFragment.f0;
            if (z2) {
                float f5 = f4 + 0.016f;
                premiumPreviewFragment.f0 = f5;
                if (f5 > 3.0f) {
                    premiumPreviewFragment.e0 = false;
                }
            } else {
                float f6 = f4 - 0.016f;
                premiumPreviewFragment.f0 = f6;
                if (f6 < 1.0f) {
                    premiumPreviewFragment.e0 = true;
                }
            }
        }
        if (premiumPreviewFragment.a.getLayoutManager() != null) {
            view = premiumPreviewFragment.a.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            bottom = 0;
        } else {
            bottom = view.getBottom();
        }
        premiumPreviewFragment.g0 = bottom;
        aVar = ((e) premiumPreviewFragment).actionBar;
        float f7 = 16.0f;
        int M = nm.M(16.0f) + aVar.getBottom();
        float f8 = 1.0f - ((premiumPreviewFragment.g0 - M) / (premiumPreviewFragment.c0 - M));
        premiumPreviewFragment.j0 = f8;
        premiumPreviewFragment.j0 = Utilities.i(f8, 1.0f, 0.0f);
        aVar2 = ((e) premiumPreviewFragment).actionBar;
        int M2 = nm.M(16.0f) + aVar2.getBottom();
        int i = premiumPreviewFragment.g0;
        if (i < M2) {
            premiumPreviewFragment.g0 = M2;
            i = M2;
        }
        float f9 = premiumPreviewFragment.u0;
        premiumPreviewFragment.u0 = 0.0f;
        if (i < nm.M(30.0f) + M2) {
            premiumPreviewFragment.u0 = ((nm.M(30.0f) + M2) - premiumPreviewFragment.g0) / nm.M(30.0f);
        }
        if (premiumPreviewFragment.a0) {
            premiumPreviewFragment.u0 = 1.0f;
            premiumPreviewFragment.j0 = 1.0f;
        }
        if (f9 != premiumPreviewFragment.u0) {
            premiumPreviewFragment.a.invalidate();
        }
        int i2 = premiumPreviewFragment.g0;
        aVar3 = ((e) premiumPreviewFragment).actionBar;
        int measuredHeight = i2 - ((premiumPreviewFragment.Y.getMeasuredHeight() + aVar3.getMeasuredHeight()) - premiumPreviewFragment.b0);
        if (premiumPreviewFragment.Y.e.getVisibility() == 0) {
            f = 24.0f;
        } else {
            f = 16.0f;
        }
        int M3 = nm.M(f) + measuredHeight;
        aVar4 = ((e) premiumPreviewFragment).actionBar;
        float max = Math.max((((((aVar4.getMeasuredHeight() - premiumPreviewFragment.b0) - premiumPreviewFragment.Y.a.getMeasuredHeight()) / 2.0f) + premiumPreviewFragment.b0) - premiumPreviewFragment.Y.getTop()) - premiumPreviewFragment.Y.a.getTop(), nm.M(24.0f) + M3);
        float M4 = ((-max) / 4.0f) + nm.M(16.0f);
        premiumPreviewFragment.Y.setTranslationY(max);
        yc4 yc4Var = premiumPreviewFragment.Y.d;
        if (premiumPreviewFragment.k0) {
            f7 = 9.0f;
        }
        yc4Var.setTranslationY(M4 + nm.M(f7));
        float f10 = premiumPreviewFragment.j0;
        float z3 = rh4.z(1.0f, f10, 0.4f, 0.6f);
        if (f10 > 0.5f) {
            f2 = (f10 - 0.5f) / 0.5f;
        } else {
            f2 = 0.0f;
        }
        float f11 = 1.0f - f2;
        premiumPreviewFragment.Y.d.setScaleX(z3);
        premiumPreviewFragment.Y.d.setScaleY(z3);
        premiumPreviewFragment.Y.d.setAlpha(f11);
        premiumPreviewFragment.Y.b.setAlpha(f11);
        premiumPreviewFragment.Y.e.setAlpha(f11);
        premiumPreviewFragment.Z.setAlpha(1.0f - premiumPreviewFragment.j0);
        premiumPreviewFragment.Z.setTranslationY(premiumPreviewFragment.Y.c.getY() + premiumPreviewFragment.Y.getY() + ((-(j3bVar.getMeasuredHeight() - premiumPreviewFragment.Y.d.getMeasuredWidth())) / 2.0f));
        float M5 = nm.M(72.0f) - premiumPreviewFragment.Y.a.getLeft();
        float f12 = premiumPreviewFragment.j0;
        if (f12 > 0.3f) {
            f3 = (f12 - 0.3f) / 0.7f;
        } else {
            f3 = 0.0f;
        }
        premiumPreviewFragment.Y.a.setTranslationX((1.0f - h63.h.getInterpolation(1.0f - f3)) * M5);
        fu8 fu8Var = premiumPreviewFragment.Y;
        fu8Var.d.b.s = (((getMeasuredWidth() * 0.1f) * premiumPreviewFragment.f0) + (premiumPreviewFragment.Y.c.getX() + fu8Var.getX())) / getMeasuredWidth();
        fu8 fu8Var2 = premiumPreviewFragment.Y;
        fu8Var2.d.b.t = (premiumPreviewFragment.Y.c.getY() + fu8Var2.getY()) / getMeasuredHeight();
        if (!premiumPreviewFragment.d0) {
            invalidate();
            premiumPreviewFragment.O.invalidate();
            premiumPreviewFragment.N.invalidate();
        }
        ot8Var.d(0, (-getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (z) {
            int i3 = aje.U6;
            int themedColor = premiumPreviewFragment.getThemedColor(i3);
            Paint paint = this.c;
            paint.setColor(themedColor);
            boolean z4 = false;
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
            if (premiumPreviewFragment.u0 > 0.0f) {
                aVar6 = ((e) premiumPreviewFragment).actionBar;
                if (aVar6 != null) {
                    paint.setColor(ro2.f(premiumPreviewFragment.u0, premiumPreviewFragment.getThemedColor(i3), premiumPreviewFragment.getThemedColor(aje.X5)));
                    float measuredWidth = getMeasuredWidth();
                    aVar7 = ((e) premiumPreviewFragment).actionBar;
                    float height = aVar7.getHeight();
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, measuredWidth, height, paint);
                    r11 = z4;
                }
            }
            canvas2 = canvas;
            r11 = z4;
        } else {
            r11 = 0;
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ot8Var.f);
        }
        super.dispatchDraw(canvas);
        if (premiumPreviewFragment.N.getVisibility() != 0) {
            premiumPreviewFragment.z0.b(premiumPreviewFragment.s0.d, r11);
            premiumPreviewFragment.z0.setBounds(r11, getHeight() - premiumPreviewFragment.s0.d, getWidth(), getHeight());
            premiumPreviewFragment.z0.draw(canvas2);
        }
        jr5Var = ((e) premiumPreviewFragment).parentLayout;
        if (jr5Var != null && z) {
            jr5Var2 = ((e) premiumPreviewFragment).parentLayout;
            int i4 = (int) (premiumPreviewFragment.u0 * 255.0f);
            aVar5 = ((e) premiumPreviewFragment).actionBar;
            ((ActionBarLayout) jr5Var2).o(canvas2, i4, aVar5.getBottom());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int measuredWidth;
        int measuredHeight;
        PremiumPreviewFragment premiumPreviewFragment = this.d;
        float x = premiumPreviewFragment.Y.c.getX() + premiumPreviewFragment.Y.getX();
        float y = premiumPreviewFragment.Y.c.getY() + premiumPreviewFragment.Y.getY();
        RectF rectF = nm.P;
        yc4 yc4Var = premiumPreviewFragment.Y.d;
        if (yc4Var == null) {
            measuredWidth = 0;
        } else {
            measuredWidth = yc4Var.getMeasuredWidth();
        }
        float f = measuredWidth + x;
        yc4 yc4Var2 = premiumPreviewFragment.Y.d;
        if (yc4Var2 == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = yc4Var2.getMeasuredHeight();
        }
        rectF.set(x, y, f, measuredHeight + y);
        if ((rectF.contains(motionEvent.getX(), motionEvent.getY()) || this.a) && !premiumPreviewFragment.a.M1) {
            motionEvent.offsetLocation(-x, -y);
            if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    this.a = false;
                }
            } else {
                this.a = true;
            }
            premiumPreviewFragment.Y.d.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x2 = premiumPreviewFragment.Y.e.getX() + premiumPreviewFragment.Y.getX();
        float y2 = premiumPreviewFragment.Y.e.getY() + premiumPreviewFragment.Y.getY();
        rectF.set(x2, y2, premiumPreviewFragment.Y.e.getWidth() + x2, premiumPreviewFragment.Y.e.getHeight() + y2);
        if (premiumPreviewFragment.u0 < 1.0f && ((rectF.contains(motionEvent.getX(), motionEvent.getY()) || this.b) && !premiumPreviewFragment.a.M1)) {
            motionEvent.offsetLocation(-x2, -y2);
            if (motionEvent.getAction() == 0) {
                this.b = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.b = false;
            }
            premiumPreviewFragment.Y.e.dispatchTouchEvent(motionEvent);
            if (this.b) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.d;
        yc4 yc4Var = premiumPreviewFragment.Y.d;
        yc4Var.b.u = yc4Var.getMeasuredWidth() / getMeasuredWidth();
        yc4 yc4Var2 = premiumPreviewFragment.Y.d;
        yc4Var2.b.v = yc4Var2.getMeasuredHeight() / getMeasuredHeight();
        fu8 fu8Var = premiumPreviewFragment.Y;
        fu8Var.d.b.s = (premiumPreviewFragment.Y.d.getX() + fu8Var.getX()) / getMeasuredWidth();
        fu8 fu8Var2 = premiumPreviewFragment.Y;
        fu8Var2.d.b.t = (premiumPreviewFragment.Y.d.getY() + fu8Var2.getY()) / getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int i3 = 0;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        PremiumPreviewFragment premiumPreviewFragment = this.d;
        premiumPreviewFragment.a0 = z;
        premiumPreviewFragment.b0 = nm.m;
        premiumPreviewFragment.Y.measure(i, 0);
        premiumPreviewFragment.Z.getLayoutParams().height = premiumPreviewFragment.Y.getMeasuredHeight();
        FrameLayout frameLayout = premiumPreviewFragment.N;
        if (frameLayout != null && frameLayout.getVisibility() != 8) {
            i3 = nm.M(68.0f);
        }
        mi4 mi4Var = premiumPreviewFragment.T;
        mi4Var.M = (premiumPreviewFragment.b0 + i3) - nm.M(16.0f);
        mi4Var.o1();
        premiumPreviewFragment.T.S = i3;
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) != 0) {
            premiumPreviewFragment.F0();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.d;
        ArrayList arrayList = premiumPreviewFragment.c;
        ArrayList arrayList2 = premiumPreviewFragment.b;
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
            premiumPreviewFragment.P.a((gu8) arrayList2.get(i6), false);
            premiumPreviewFragment.P.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            ((gu8) arrayList2.get(i6)).e = i5;
            i5 += premiumPreviewFragment.P.getMeasuredHeight();
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            premiumPreviewFragment.P.a((gu8) arrayList.get(i7), false);
            premiumPreviewFragment.P.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            ((gu8) arrayList.get(i7)).e = i5;
            i5 += premiumPreviewFragment.P.getMeasuredHeight();
        }
        premiumPreviewFragment.R = i5;
    }
}
