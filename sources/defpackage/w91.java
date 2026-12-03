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
public final class w91 extends osa {
    public final byte q0;
    public Object r0;

    public w91(byte b, Context context, Object obj) {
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
                if (view instanceof r44) {
                    ViewGroup.LayoutParams layoutParams = ((r44) view).getLayoutParams();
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
        d25 d25Var;
        switch (this.q0) {
            case 8:
                fha fhaVar = (fha) this.r0;
                fhaVar.p0();
                super.dispatchDraw(canvas);
                d25Var = ((e) fhaVar).glassEngine;
                d25Var.g();
                if (!fhaVar.O) {
                    ol.P(canvas, this, fhaVar.getThemedColor(wtb.d6), fhaVar.d0, 1.0f);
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
                if (motionEvent.getY() < ((o97) this.r0).U) {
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
                if (lka.C0) {
                    int w0 = wtb.w0(null, wtb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.r0;
                    if (colorDrawable == null || colorDrawable.getColor() != w0) {
                        this.r0 = new ColorDrawable(w0);
                    }
                    return (ColorDrawable) this.r0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable l = ((zv1) ((o97) this.r0).d0.G).l();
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
                if (!lka.C0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final rtb getResourceProvider() {
        switch (this.q0) {
            case 9:
                return ((opb) this.r0).c;
            default:
                return super.getResourceProvider();
        }
    }

    @Override
    public final void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w91.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 8;
        int i5 = 0;
        switch (this.q0) {
            case 0:
                ((ia1) this.r0).c0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.r0;
                measureChildWithMargins(ContactsActivity.a0(contactsActivity), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) contactsActivity.c.getLayoutParams()).topMargin = ContactsActivity.b0(contactsActivity).getMeasuredHeight();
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
                s96 s96Var = (s96) this.r0;
                super.onMeasure(i, i2);
                R();
                int i6 = this.f;
                if (i6 != 0 && i6 < ol.M(20.0f)) {
                    s96Var.G.clearFocus();
                    s96Var.L.clearFocus();
                }
                FrameLayout frameLayout = s96Var.I;
                if (this.f <= ol.M(20.0f)) {
                    i4 = 0;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                rl6 rl6Var = (rl6) this.r0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rl6Var.O.getLayoutParams();
                if (rl6Var.s1()) {
                    i3 = ol.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (rl6Var.s1() && R() > ol.M(20.0f)) {
                    i3 -= R();
                }
                t31 t31Var = t31.x;
                if (t31Var != null && t31Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = z00.A(10.0f, t31.x.e.getMeasuredHeight() + ol.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = ol.M(14.0f) + i3;
                }
                if (!ol.P1()) {
                    i5 = ol.m;
                }
                ((ViewGroup.MarginLayoutParams) rl6Var.V.getLayoutParams()).topMargin = ol.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) rl6Var.X.getLayoutParams()).topMargin = ol.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) rl6Var.W.getLayoutParams()).topMargin = ol.M(16.0f) + i5;
                TextView textView = rl6Var.g0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = ol.M(16.0f) + i5;
                }
                if (rl6Var.n0.getMinimumHeight() != i5) {
                    rl6Var.n0.setMinimumHeight(i5);
                }
                if (R() > ol.M(20.0f) && rl6Var.c.getVisibility() != 8 && !ol.B1() && !rl6Var.b0) {
                    ValueAnimator valueAnimator = rl6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    rl6Var.c.setVisibility(8);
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
                if (R() <= ol.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i7 = size2;
                int childCount = getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = getChildAt(i8);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.V0(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                        } else if (childAt == popupNotificationActivity.b.C2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(ol.M(10.0f), ol.M(2.0f) + i7), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((opb) this.r0).d.getMeasuredHeight() + ol.M(24.0f));
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.q0) {
            case 8:
                try {
                    ((fha) this.r0).q0();
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public w91(Context context, qo5 qo5Var) {
        super(context, qo5Var);
        this.q0 = (byte) 3;
    }
}
