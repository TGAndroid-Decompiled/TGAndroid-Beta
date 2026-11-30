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
public final class y81 extends rqa {
    public final byte m0;
    public Object n0;

    public y81(byte b, Context context, Object obj) {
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
                if (view instanceof a34) {
                    ViewGroup.LayoutParams layoutParams = ((a34) view).getLayoutParams();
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
        n05 n05Var;
        switch (this.m0) {
            case 8:
                mfa mfaVar = (mfa) this.n0;
                mfaVar.o0();
                super.dispatchDraw(canvas);
                n05Var = ((e) mfaVar).glassEngine;
                n05Var.g();
                if (!mfaVar.O) {
                    hl.P(canvas, this, mfaVar.getThemedColor(xrb.d6), mfaVar.d0, 1.0f);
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
                if (motionEvent.getY() < ((v77) this.n0).U) {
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
                if (qia.D0) {
                    int w0 = xrb.w0(null, xrb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.n0;
                    if (colorDrawable == null || colorDrawable.getColor() != w0) {
                        this.n0 = new ColorDrawable(w0);
                    }
                    return (ColorDrawable) this.n0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable l = ((av1) ((v77) this.n0).d0.G).l();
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
                if (!qia.D0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final trb getResourceProvider() {
        switch (this.m0) {
            case 9:
                return ((pnb) this.n0).c;
            default:
                return super.getResourceProvider();
        }
    }

    @Override
    public final void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y81.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 8;
        int i5 = 0;
        switch (this.m0) {
            case 0:
                ((k91) this.n0).b0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.n0;
                measureChildWithMargins(ContactsActivity.Z(contactsActivity), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) contactsActivity.c.getLayoutParams()).topMargin = ContactsActivity.a0(contactsActivity).getMeasuredHeight();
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
                c86 c86Var = (c86) this.n0;
                super.onMeasure(i, i2);
                Q();
                int i6 = this.f;
                if (i6 != 0 && i6 < hl.M(20.0f)) {
                    c86Var.G.clearFocus();
                    c86Var.L.clearFocus();
                }
                FrameLayout frameLayout = c86Var.I;
                if (this.f <= hl.M(20.0f)) {
                    i4 = 0;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                ak6 ak6Var = (ak6) this.n0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ak6Var.O.getLayoutParams();
                if (ak6Var.r1()) {
                    i3 = hl.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (ak6Var.r1() && Q() > hl.M(20.0f)) {
                    i3 -= Q();
                }
                w21 w21Var = w21.x;
                if (w21Var != null && w21Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = b00.A(10.0f, w21.x.e.getMeasuredHeight() + hl.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = hl.M(14.0f) + i3;
                }
                if (!hl.P1()) {
                    i5 = hl.m;
                }
                ((ViewGroup.MarginLayoutParams) ak6Var.V.getLayoutParams()).topMargin = hl.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) ak6Var.X.getLayoutParams()).topMargin = hl.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) ak6Var.W.getLayoutParams()).topMargin = hl.M(16.0f) + i5;
                TextView textView = ak6Var.g0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = hl.M(16.0f) + i5;
                }
                if (ak6Var.n0.getMinimumHeight() != i5) {
                    ak6Var.n0.setMinimumHeight(i5);
                }
                if (Q() > hl.M(20.0f) && ak6Var.c.getVisibility() != 8 && !hl.B1() && !ak6Var.b0) {
                    ValueAnimator valueAnimator = ak6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ak6Var.c.setVisibility(8);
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
                if (Q() <= hl.M(20.0f)) {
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
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(hl.M(10.0f), hl.M(2.0f) + i7), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((pnb) this.n0).d.getMeasuredHeight() + hl.M(24.0f));
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.m0) {
            case 8:
                try {
                    ((mfa) this.n0).p0();
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public y81(Context context, zm5 zm5Var) {
        super(context, zm5Var);
        this.m0 = (byte) 3;
    }
}
