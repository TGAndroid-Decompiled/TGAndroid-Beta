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
public final class xua extends FrameLayout {
    public final sva[] a;
    public sva b;
    public sva c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final yua w;

    public xua(yua yuaVar, Context context) {
        super(context);
        this.w = yuaVar;
        this.a = new sva[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(sva svaVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        svaVar.forceLayout();
        svaVar.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), makeMeasureSpec);
        int min = Math.min(i, svaVar.getPaddingRight() + svaVar.getSideDrawablesSize() + svaVar.getTextWidth() + svaVar.getPaddingLeft());
        if (min != svaVar.getMeasuredWidth()) {
            svaVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        int i2;
        sva svaVar = this.a[i];
        if (svaVar != null) {
            this.r[i] = this.n;
            svaVar.i(null);
            svaVar.setLeftDrawable((Drawable) null);
            svaVar.setDrawablePadding(bm.M(4.0f));
            byte b = this.n;
            yua yuaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(yuaVar.p0, PorterDuff.Mode.SRC_IN));
                svaVar.i(new InsetDrawable(mutate, -bm.M(7.0f), 0, -bm.M(7.0f), 0));
                svaVar.setRightDrawableTopPadding(-bm.M(1.0f));
                svaVar.setDrawablePadding(bm.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.n == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(yuaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    svaVar.i(mutate2);
                    svaVar.setRightDrawableTopPadding(bm.M(1.0f));
                    return;
                }
                svaVar.setLeftDrawable(mutate2);
                svaVar.setLeftDrawableTopPadding(bm.M(1.0f));
            }
        }
    }

    public final sva b() {
        sva svaVar = new sva(getContext());
        svaVar.setGravity(17);
        svaVar.setTextSize(14);
        svaVar.setTextColor(this.w.q0);
        addView(svaVar, x2f.e(-2, -2, 51));
        return svaVar;
    }

    public final void c(int i) {
        sva[] svaVarArr = this.a;
        if (svaVarArr[i] != null) {
            return;
        }
        sva svaVar = new sva(getContext());
        svaVar.setGravity(17);
        svaVar.setTypeface(bm.o());
        svaVar.setTextSize(17);
        yua yuaVar = this.w;
        svaVar.setTextColor(yuaVar.p0);
        svaVar.setEmojiColor(yuaVar.p0);
        svaVar.setDrawablePadding(bm.M(4.0f));
        svaVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        svaVar.setRightDrawableTopPadding(-bm.M(1.0f));
        svaVarArr[i] = svaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(svaVar, 0, x2f.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        sva svaVar = this.c;
        int i = 8;
        if (svaVar != null) {
            svaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        sva svaVar2 = this.b;
        if (svaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            svaVar2 = b();
            this.b = svaVar2;
        }
        svaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        sva svaVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        svaVar3.setVisibility(i);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, f73 f73Var) {
        int M;
        c(0);
        c(1);
        sva[] svaVarArr = this.a;
        sva svaVar = svaVarArr[0];
        sva svaVar2 = svaVarArr[1];
        svaVarArr[0] = svaVar2;
        svaVarArr[1] = svaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        svaVar2.animate().cancel();
        svaVar2.k(charSequence);
        svaVar2.setVisibility(0);
        svaVar2.setAlpha(0.0f);
        int M2 = bm.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        svaVar2.setTranslationY(M2);
        svaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(f73Var).start();
        svaVar.animate().cancel();
        ViewPropertyAnimator alpha = svaVar.animate().alpha(0.0f);
        if (z) {
            M = -bm.M(16.0f);
        } else {
            M = bm.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(f73Var).withEndAction(new wua(svaVar, (byte) 1)).start();
        requestLayout();
    }

    public final void g() {
        yua yuaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            sva[] svaVarArr = this.a;
            int length = svaVarArr.length;
            yuaVar = this.w;
            if (i >= length) {
                break;
            }
            sva svaVar = svaVarArr[i];
            if (svaVar != null) {
                svaVar.setTextColor(yuaVar.p0);
                svaVar.setEmojiColor(yuaVar.p0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = svaVar.getLeftDrawable();
                    } else {
                        rightDrawable = svaVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(yuaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        sva svaVar2 = this.b;
        if (svaVar2 != null) {
            svaVar2.setTextColor(yuaVar.q0);
        }
        sva svaVar3 = this.c;
        if (svaVar3 != null) {
            svaVar3.setTextColor(yuaVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        sva svaVar = this.b;
        if (svaVar != null && svaVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        sva[] svaVarArr = this.a;
        for (sva svaVar2 : svaVarArr) {
            if (svaVar2 != null && svaVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = bm.M(5.0f) + (((i6 / 2) - svaVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - svaVar2.getTextHeight()) / 2;
                }
                int measuredWidth = svaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = textHeight - svaVar2.getPaddingTop();
                svaVar2.layout(max, paddingTop, svaVar2.getMeasuredWidth() + max, svaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            sva[] svaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                sva svaVar3 = svaVarArr2[i7];
                if (svaVar3 != null && svaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - svaVar3.getTextHeight()) / 2) + i8) - bm.M(2.0f);
                    int measuredWidth2 = svaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    svaVar3.layout(max2, textHeight2, svaVar3.getMeasuredWidth() + max2, svaVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != svaVarArr[0] && childAt != svaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        sva[] svaVarArr = this.a;
        for (sva svaVar : svaVarArr) {
            if (svaVar != null && svaVar.getVisibility() != 8) {
                d(svaVar, max, svaVar.getPaddingBottom() + svaVar.getPaddingTop() + bm.M(24.0f));
            }
        }
        sva svaVar2 = this.b;
        if (svaVar2 != null && svaVar2.getVisibility() != 8) {
            d(this.b, max, bm.M(20.0f));
        }
        sva svaVar3 = this.c;
        if (svaVar3 != null && svaVar3.getVisibility() != 8) {
            d(this.c, max, bm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != svaVarArr[0] && childAt != svaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        sva svaVar = this.a[0];
        if (this.h != null && svaVar != null && svaVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            yua yuaVar = this.w;
            if (x >= yua.n(yuaVar) && x <= yua.o(yuaVar) && y >= 0.0f && y <= getHeight()) {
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
