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
public final class y81 extends jpa {
    public final byte g0;
    public Object h0;

    public y81(byte b, Context context, Object obj) {
        super(context, null);
        this.g0 = b;
        this.h0 = obj;
    }

    @Override
    public final boolean O() {
        switch (this.g0) {
            case 3:
            case 9:
                return false;
            default:
                return super.O();
        }
    }

    @Override
    public final boolean P() {
        switch (this.g0) {
            case 9:
                return false;
            default:
                return super.P();
        }
    }

    @Override
    public final void addView(View view) {
        switch (this.g0) {
            case 2:
                if (view instanceof x24) {
                    ViewGroup.LayoutParams layoutParams = ((x24) view).getLayoutParams();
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
        sz4 sz4Var;
        switch (this.g0) {
            case 8:
                gea geaVar = (gea) this.h0;
                geaVar.n0();
                super.dispatchDraw(canvas);
                sz4Var = ((e) geaVar).glassEngine;
                sz4Var.g();
                if (!geaVar.O) {
                    gl.P(canvas, this, geaVar.getThemedColor(pqb.d6), geaVar.d0, 1.0f);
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
        switch (this.g0) {
            case 6:
                if (motionEvent.getY() < ((t67) this.h0).U) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final Drawable getNewDrawable() {
        switch (this.g0) {
            case 3:
                if (kha.D0) {
                    int w0 = pqb.w0(null, pqb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.h0;
                    if (colorDrawable == null || colorDrawable.getColor() != w0) {
                        this.h0 = new ColorDrawable(w0);
                    }
                    return (ColorDrawable) this.h0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable l = ((av1) ((t67) this.h0).d0.G).l();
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
        switch (this.g0) {
            case 3:
                if (!kha.D0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final kqb getResourceProvider() {
        switch (this.g0) {
            case 9:
                return ((hmb) this.h0).c;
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
        switch (this.g0) {
            case 0:
                ((k91) this.h0).a0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.h0;
                measureChildWithMargins(ContactsActivity.Y(contactsActivity), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) contactsActivity.c.getLayoutParams()).topMargin = ContactsActivity.Z(contactsActivity).getMeasuredHeight();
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
                y66 y66Var = (y66) this.h0;
                super.onMeasure(i, i2);
                Q();
                int i6 = this.f;
                if (i6 != 0 && i6 < gl.M(20.0f)) {
                    y66Var.G.clearFocus();
                    y66Var.L.clearFocus();
                }
                FrameLayout frameLayout = y66Var.I;
                if (this.f <= gl.M(20.0f)) {
                    i4 = 0;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                vi6 vi6Var = (vi6) this.h0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vi6Var.O.getLayoutParams();
                if (vi6Var.r1()) {
                    i3 = gl.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (vi6Var.r1() && Q() > gl.M(20.0f)) {
                    i3 -= Q();
                }
                w21 w21Var = w21.x;
                if (w21Var != null && w21Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = b00.A(10.0f, w21.x.e.getMeasuredHeight() + gl.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = gl.M(14.0f) + i3;
                }
                if (!gl.P1()) {
                    i5 = gl.m;
                }
                ((ViewGroup.MarginLayoutParams) vi6Var.V.getLayoutParams()).topMargin = gl.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) vi6Var.X.getLayoutParams()).topMargin = gl.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) vi6Var.W.getLayoutParams()).topMargin = gl.M(16.0f) + i5;
                TextView textView = vi6Var.g0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = gl.M(16.0f) + i5;
                }
                if (vi6Var.n0.getMinimumHeight() != i5) {
                    vi6Var.n0.setMinimumHeight(i5);
                }
                if (Q() > gl.M(20.0f) && vi6Var.c.getVisibility() != 8 && !gl.B1() && !vi6Var.b0) {
                    ValueAnimator valueAnimator = vi6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    vi6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                return;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.h0;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (Q() <= gl.M(20.0f)) {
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
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), gl.M(2.0f) + i7), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((hmb) this.h0).d.getMeasuredHeight() + gl.M(24.0f));
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.g0) {
            case 8:
                try {
                    ((gea) this.h0).o0();
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public y81(Context context, vl5 vl5Var) {
        super(context, vl5Var);
        this.g0 = (byte) 3;
    }
}
