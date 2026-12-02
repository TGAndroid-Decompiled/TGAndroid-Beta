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
public final class w91 extends psa {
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
        e25 e25Var;
        switch (this.q0) {
            case 8:
                gha ghaVar = (gha) this.r0;
                ghaVar.p0();
                super.dispatchDraw(canvas);
                e25Var = ((e) ghaVar).glassEngine;
                e25Var.g();
                if (!ghaVar.O) {
                    ol.P(canvas, this, ghaVar.getThemedColor(xtb.d6), ghaVar.d0, 1.0f);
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
                if (motionEvent.getY() < ((p97) this.r0).U) {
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
                    int w0 = xtb.w0(null, xtb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.r0;
                    if (colorDrawable == null || colorDrawable.getColor() != w0) {
                        this.r0 = new ColorDrawable(w0);
                    }
                    return (ColorDrawable) this.r0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable l = ((zv1) ((p97) this.r0).d0.G).l();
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
                t96 t96Var = (t96) this.r0;
                super.onMeasure(i, i2);
                R();
                int i6 = this.f;
                if (i6 != 0 && i6 < ol.M(20.0f)) {
                    t96Var.G.clearFocus();
                    t96Var.L.clearFocus();
                }
                FrameLayout frameLayout = t96Var.I;
                if (this.f <= ol.M(20.0f)) {
                    i4 = 0;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                sl6 sl6Var = (sl6) this.r0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sl6Var.O.getLayoutParams();
                if (sl6Var.s1()) {
                    i3 = ol.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (sl6Var.s1() && R() > ol.M(20.0f)) {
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
                ((ViewGroup.MarginLayoutParams) sl6Var.V.getLayoutParams()).topMargin = ol.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) sl6Var.X.getLayoutParams()).topMargin = ol.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) sl6Var.W.getLayoutParams()).topMargin = ol.M(16.0f) + i5;
                TextView textView = sl6Var.g0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = ol.M(16.0f) + i5;
                }
                if (sl6Var.n0.getMinimumHeight() != i5) {
                    sl6Var.n0.setMinimumHeight(i5);
                }
                if (R() > ol.M(20.0f) && sl6Var.c.getVisibility() != 8 && !ol.B1() && !sl6Var.b0) {
                    ValueAnimator valueAnimator = sl6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    sl6Var.c.setVisibility(8);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((ppb) this.r0).d.getMeasuredHeight() + ol.M(24.0f));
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

    public w91(Context context, ro5 ro5Var) {
        super(context, ro5Var);
        this.q0 = (byte) 3;
    }
}
