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
public final class y91 extends rpa {
    public final byte m0;
    public Object n0;

    public y91(byte b, Context context, Object obj) {
        super(context, null);
        this.m0 = b;
        this.n0 = obj;
    }

    @Override
    public final boolean O() {
        switch (this.m0) {
            case 3:
            case 9:
                return false;
            default:
                return super.O();
        }
    }

    @Override
    public final boolean P() {
        switch (this.m0) {
            case 9:
                return false;
            default:
                return super.P();
        }
    }

    @Override
    public final void addView(View view) {
        switch (this.m0) {
            case 2:
                if (view instanceof t34) {
                    ViewGroup.LayoutParams layoutParams = ((t34) view).getLayoutParams();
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
        o05 o05Var;
        switch (this.m0) {
            case 8:
                mea meaVar = (mea) this.n0;
                meaVar.p0();
                super.dispatchDraw(canvas);
                o05Var = ((e) meaVar).glassEngine;
                o05Var.g();
                if (!meaVar.O) {
                    hm.O(canvas, this, meaVar.getThemedColor(brb.d6), meaVar.d0, 1.0f);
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
        switch (this.m0) {
            case 6:
                if (motionEvent.getY() < ((n77) this.n0).U) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final Drawable getNewDrawable() {
        switch (this.m0) {
            case 3:
                if (rha.D0) {
                    int w0 = brb.w0(null, brb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.n0;
                    if (colorDrawable == null || colorDrawable.getColor() != w0) {
                        this.n0 = new ColorDrawable(w0);
                    }
                    return (ColorDrawable) this.n0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable l = ((xv1) ((n77) this.n0).d0.G).l();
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
        switch (this.m0) {
            case 3:
                if (!rha.D0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final wqb getResourceProvider() {
        switch (this.m0) {
            case 9:
                return ((tmb) this.n0).c;
            default:
                return super.getResourceProvider();
        }
    }

    @Override
    public final void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y91.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 8;
        int i5 = 0;
        switch (this.m0) {
            case 0:
                ((ka1) this.n0).c0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.n0;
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
                t76 t76Var = (t76) this.n0;
                super.onMeasure(i, i2);
                Q();
                int i6 = this.f;
                if (i6 != 0 && i6 < hm.L(20.0f)) {
                    t76Var.G.clearFocus();
                    t76Var.L.clearFocus();
                }
                FrameLayout frameLayout = t76Var.I;
                if (this.f <= hm.L(20.0f)) {
                    i4 = 0;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                rj6 rj6Var = (rj6) this.n0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rj6Var.O.getLayoutParams();
                if (rj6Var.s1()) {
                    i3 = hm.L(226.0f);
                } else {
                    i3 = 0;
                }
                if (rj6Var.s1() && Q() > hm.L(20.0f)) {
                    i3 -= Q();
                }
                v31 v31Var = v31.x;
                if (v31Var != null && v31Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = b10.A(10.0f, v31.x.e.getMeasuredHeight() + hm.L(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = hm.L(14.0f) + i3;
                }
                if (!hm.O1()) {
                    i5 = hm.m;
                }
                ((ViewGroup.MarginLayoutParams) rj6Var.V.getLayoutParams()).topMargin = hm.L(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) rj6Var.X.getLayoutParams()).topMargin = hm.L(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) rj6Var.W.getLayoutParams()).topMargin = hm.L(16.0f) + i5;
                TextView textView = rj6Var.g0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = hm.L(16.0f) + i5;
                }
                if (rj6Var.n0.getMinimumHeight() != i5) {
                    rj6Var.n0.setMinimumHeight(i5);
                }
                if (Q() > hm.L(20.0f) && rj6Var.c.getVisibility() != 8 && !hm.A1() && !rj6Var.b0) {
                    ValueAnimator valueAnimator = rj6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    rj6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                return;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.n0;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (Q() <= hm.L(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i7 = size2;
                int childCount = getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = getChildAt(i8);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.W0(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                        } else if (childAt == popupNotificationActivity.b.C2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(hm.L(10.0f), hm.L(2.0f) + i7), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((tmb) this.n0).d.getMeasuredHeight() + hm.L(24.0f));
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.m0) {
            case 8:
                try {
                    ((mea) this.n0).q0();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public y91(Context context, qm5 qm5Var) {
        super(context, qm5Var);
        this.m0 = (byte) 3;
    }
}
