package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
public final class y2b extends FrameLayout {
    public final t3b[] a;
    public t3b b;
    public t3b c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final z2b w;

    public y2b(z2b z2bVar, Context context) {
        super(context);
        this.w = z2bVar;
        this.a = new t3b[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(t3b t3bVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        t3bVar.forceLayout();
        t3bVar.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), makeMeasureSpec);
        int min = Math.min(i, t3bVar.getPaddingRight() + t3bVar.getSideDrawablesSize() + t3bVar.getTextWidth() + t3bVar.getPaddingLeft());
        if (min != t3bVar.getMeasuredWidth()) {
            t3bVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        int i2;
        t3b t3bVar = this.a[i];
        if (t3bVar != null) {
            this.r[i] = this.n;
            t3bVar.i(null);
            t3bVar.setLeftDrawable((Drawable) null);
            t3bVar.setDrawablePadding(cm.M(4.0f));
            byte b = this.n;
            z2b z2bVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231261).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(z2bVar.s0, PorterDuff.Mode.SRC_IN));
                t3bVar.i(new InsetDrawable(mutate, -cm.M(7.0f), 0, -cm.M(7.0f), 0));
                t3bVar.setRightDrawableTopPadding(-cm.M(1.0f));
                t3bVar.setDrawablePadding(cm.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.n == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(z2bVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    t3bVar.i(mutate2);
                    t3bVar.setRightDrawableTopPadding(cm.M(1.0f));
                    return;
                }
                t3bVar.setLeftDrawable(mutate2);
                t3bVar.setLeftDrawableTopPadding(cm.M(1.0f));
            }
        }
    }

    public final t3b b() {
        t3b t3bVar = new t3b(getContext());
        t3bVar.setGravity(17);
        t3bVar.setTextSize(14);
        t3bVar.setTextColor(this.w.t0);
        addView(t3bVar, zdf.e(-2, -2, 51));
        return t3bVar;
    }

    public final void c(int i) {
        t3b[] t3bVarArr = this.a;
        if (t3bVarArr[i] != null) {
            return;
        }
        t3b t3bVar = new t3b(getContext());
        t3bVar.setGravity(17);
        t3bVar.setTypeface(cm.o());
        t3bVar.setTextSize(17);
        z2b z2bVar = this.w;
        t3bVar.setTextColor(z2bVar.s0);
        t3bVar.setEmojiColor(z2bVar.s0);
        t3bVar.setDrawablePadding(cm.M(4.0f));
        t3bVar.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        t3bVar.setRightDrawableTopPadding(-cm.M(1.0f));
        t3bVarArr[i] = t3bVar;
        if (this.n != 0) {
            a(i);
        }
        addView(t3bVar, 0, zdf.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        t3b t3bVar = this.c;
        int i = 8;
        if (t3bVar != null) {
            t3bVar.animate().cancel();
            this.c.setVisibility(8);
        }
        t3b t3bVar2 = this.b;
        if (t3bVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            t3bVar2 = b();
            this.b = t3bVar2;
        }
        t3bVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        t3b t3bVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        t3bVar3.setVisibility(i);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, i83 i83Var) {
        int M;
        c(0);
        c(1);
        t3b[] t3bVarArr = this.a;
        t3b t3bVar = t3bVarArr[0];
        t3b t3bVar2 = t3bVarArr[1];
        t3bVarArr[0] = t3bVar2;
        t3bVarArr[1] = t3bVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        t3bVar2.animate().cancel();
        t3bVar2.k(charSequence);
        t3bVar2.setVisibility(0);
        t3bVar2.setAlpha(0.0f);
        int M2 = cm.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        t3bVar2.setTranslationY(M2);
        t3bVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(i83Var).start();
        t3bVar.animate().cancel();
        ViewPropertyAnimator alpha = t3bVar.animate().alpha(0.0f);
        if (z) {
            M = -cm.M(16.0f);
        } else {
            M = cm.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(i83Var).withEndAction(new x2b(t3bVar, (byte) 1)).start();
        requestLayout();
    }

    public final void g() {
        z2b z2bVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            t3b[] t3bVarArr = this.a;
            int length = t3bVarArr.length;
            z2bVar = this.w;
            if (i >= length) {
                break;
            }
            t3b t3bVar = t3bVarArr[i];
            if (t3bVar != null) {
                t3bVar.setTextColor(z2bVar.s0);
                t3bVar.setEmojiColor(z2bVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = t3bVar.getLeftDrawable();
                    } else {
                        rightDrawable = t3bVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(z2bVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        t3b t3bVar2 = this.b;
        if (t3bVar2 != null) {
            t3bVar2.setTextColor(z2bVar.t0);
        }
        t3b t3bVar3 = this.c;
        if (t3bVar3 != null) {
            t3bVar3.setTextColor(z2bVar.t0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        t3b t3bVar = this.b;
        if (t3bVar != null && t3bVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        t3b[] t3bVarArr = this.a;
        for (t3b t3bVar2 : t3bVarArr) {
            if (t3bVar2 != null && t3bVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = cm.M(5.0f) + (((i6 / 2) - t3bVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - t3bVar2.getTextHeight()) / 2;
                }
                int measuredWidth = t3bVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = textHeight - t3bVar2.getPaddingTop();
                t3bVar2.layout(max, paddingTop, t3bVar2.getMeasuredWidth() + max, t3bVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            t3b[] t3bVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                t3b t3bVar3 = t3bVarArr2[i7];
                if (t3bVar3 != null && t3bVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - t3bVar3.getTextHeight()) / 2) + i8) - cm.M(2.0f);
                    int measuredWidth2 = t3bVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    t3bVar3.layout(max2, textHeight2, t3bVar3.getMeasuredWidth() + max2, t3bVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != t3bVarArr[0] && childAt != t3bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int i10 = layoutParams.leftMargin;
                int measuredHeight = (((i6 - childAt.getMeasuredHeight()) / 2) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i10, measuredHeight, childAt.getMeasuredWidth() + i10, childAt.getMeasuredHeight() + measuredHeight);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int max = Math.max(0, (size - this.e) - this.f);
        t3b[] t3bVarArr = this.a;
        for (t3b t3bVar : t3bVarArr) {
            if (t3bVar != null && t3bVar.getVisibility() != 8) {
                d(t3bVar, max, t3bVar.getPaddingBottom() + t3bVar.getPaddingTop() + cm.M(24.0f));
            }
        }
        t3b t3bVar2 = this.b;
        if (t3bVar2 != null && t3bVar2.getVisibility() != 8) {
            d(this.b, max, cm.M(20.0f));
        }
        t3b t3bVar3 = this.c;
        if (t3bVar3 != null && t3bVar3.getVisibility() != 8) {
            d(this.c, max, cm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != t3bVarArr[0] && childAt != t3bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        t3b t3bVar = this.a[0];
        if (this.h != null && t3bVar != null && t3bVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            z2b z2bVar = this.w;
            if (x >= z2b.n(z2bVar) && x <= z2b.o(z2bVar) && y >= 0.0f && y <= getHeight()) {
                z = true;
            } else {
                z = false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 3) {
                        return this.s;
                    }
                    this.s = false;
                    return true;
                }
                if (this.s && z) {
                    playSoundEffect(0);
                    this.h.run();
                }
                this.s = false;
                return true;
            }
            this.s = z;
            return z;
        }
        this.s = false;
        return false;
    }
}
