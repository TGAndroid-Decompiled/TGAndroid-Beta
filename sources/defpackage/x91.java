package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.PopupNotificationActivity;
public final class x91 extends psa {
    public final byte q0;
    public Object r0;

    public x91(byte b, Context context, Object obj) {
        super(context, null);
        this.q0 = b;
        this.r0 = obj;
    }

    @Override
    public final boolean P() {
        switch (this.q0) {
            case 3:
            case 9:
                return false;
            default:
                return super.P();
        }
    }

    @Override
    public final boolean Q() {
        switch (this.q0) {
            case 9:
                return false;
            default:
                return super.Q();
        }
    }

    @Override
    public final void addView(View view) {
        switch (this.q0) {
            case 2:
                if (view instanceof s44) {
                    ViewGroup.LayoutParams layoutParams = ((s44) view).getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    }
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 87;
                    }
                    view.setLayoutParams(layoutParams);
                }
                super.addView(view);
                return;
            default:
                super.addView(view);
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        f25 f25Var;
        switch (this.q0) {
            case 8:
                gha ghaVar = (gha) this.r0;
                ghaVar.p0();
                super.dispatchDraw(canvas);
                f25Var = ((e) ghaVar).glassEngine;
                f25Var.g();
                if (!ghaVar.O) {
                    pl.P(canvas, this, ghaVar.getThemedColor(wtb.d6), ghaVar.d0, 1.0f);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.q0) {
            case 6:
                if (motionEvent.getY() < ((q97) this.r0).U) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final Drawable getNewDrawable() {
        switch (this.q0) {
            case 3:
                if (mka.C0) {
                    int w0 = wtb.w0(null, wtb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.r0;
                    if (colorDrawable == null || colorDrawable.getColor() != w0) {
                        this.r0 = new ColorDrawable(w0);
                    }
                    return (ColorDrawable) this.r0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable l = ((aw1) ((q97) this.r0).d0.G).l();
                if (l == null) {
                    return super.getNewDrawable();
                }
                return l;
            default:
                return super.getNewDrawable();
        }
    }

    @Override
    public final boolean getNewDrawableMotion() {
        switch (this.q0) {
            case 3:
                if (!mka.C0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final stb getResourceProvider() {
        switch (this.q0) {
            case 9:
                return ((ppb) this.r0).c;
            default:
                return super.getResourceProvider();
        }
    }

    @Override
    public final void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x91.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 8;
        int i5 = 0;
        switch (this.q0) {
            case 0:
                ((ja1) this.r0).c0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.r0;
                measureChildWithMargins(ContactsActivity.a0(contactsActivity), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) contactsActivity.c.getLayoutParams()).topMargin = contactsActivity.d.getPaddingTop() + ((ViewGroup.MarginLayoutParams) contactsActivity.d.getLayoutParams()).topMargin;
                super.onMeasure(i, i2);
                return;
            case 2:
            case 3:
            case 6:
            case 8:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                u96 u96Var = (u96) this.r0;
                super.onMeasure(i, i2);
                R();
                int i6 = this.f;
                if (i6 != 0 && i6 < pl.M(20.0f)) {
                    u96Var.G.clearFocus();
                    u96Var.L.clearFocus();
                }
                FrameLayout frameLayout = u96Var.I;
                if (this.f <= pl.M(20.0f)) {
                    i4 = 0;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                tl6 tl6Var = (tl6) this.r0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tl6Var.O.getLayoutParams();
                if (tl6Var.s1()) {
                    i3 = pl.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (tl6Var.s1() && R() > pl.M(20.0f)) {
                    i3 -= R();
                }
                u31 u31Var = u31.x;
                if (u31Var != null && u31Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = a10.A(10.0f, u31.x.e.getMeasuredHeight() + pl.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = pl.M(14.0f) + i3;
                }
                if (!pl.Q1()) {
                    i5 = pl.m;
                }
                ((ViewGroup.MarginLayoutParams) tl6Var.V.getLayoutParams()).topMargin = pl.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) tl6Var.X.getLayoutParams()).topMargin = pl.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) tl6Var.W.getLayoutParams()).topMargin = pl.M(16.0f) + i5;
                TextView textView = tl6Var.g0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = pl.M(16.0f) + i5;
                }
                if (tl6Var.n0.getMinimumHeight() != i5) {
                    tl6Var.n0.setMinimumHeight(i5);
                }
                if (R() > pl.M(20.0f) && tl6Var.c.getVisibility() != 8 && !pl.C1() && !tl6Var.b0) {
                    ValueAnimator valueAnimator = tl6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    tl6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                return;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.r0;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (R() <= pl.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i7 = size2;
                int childCount = getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = getChildAt(i8);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.U0(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                        } else if (childAt == popupNotificationActivity.b.C2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(pl.M(10.0f), pl.M(2.0f) + i7), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((ppb) this.r0).d.getMeasuredHeight() + pl.M(24.0f));
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.q0) {
            case 8:
                try {
                    ((gha) this.r0).q0();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public x91(Context context, so5 so5Var) {
        super(context, so5Var);
        this.q0 = (byte) 3;
    }
}
