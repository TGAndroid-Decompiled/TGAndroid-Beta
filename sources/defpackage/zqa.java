package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
public final class zqa extends FrameLayout {
    public final tra[] a;
    public tra b;
    public tra c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final ara s;

    public zqa(ara araVar, Context context) {
        super(context);
        this.s = araVar;
        this.a = new tra[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        int i2;
        tra traVar = this.a[i];
        if (traVar != null) {
            this.n[i] = this.h;
            traVar.i(null);
            traVar.setLeftDrawable((Drawable) null);
            traVar.setDrawablePadding(ol.M(4.0f));
            byte b = this.h;
            ara araVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(araVar.p0, PorterDuff.Mode.SRC_IN));
                traVar.i(new InsetDrawable(mutate, -ol.M(7.0f), 0, -ol.M(7.0f), 0));
                traVar.setRightDrawableTopPadding(-ol.M(1.0f));
                traVar.setDrawablePadding(ol.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.h == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(araVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    traVar.i(mutate2);
                    traVar.setRightDrawableTopPadding(ol.M(1.0f));
                    return;
                }
                traVar.setLeftDrawable(mutate2);
                traVar.setLeftDrawableTopPadding(ol.M(1.0f));
            }
        }
    }

    public final tra b() {
        tra traVar = new tra(getContext());
        traVar.setGravity(17);
        traVar.setTextSize(14);
        traVar.setTextColor(this.s.q0);
        addView(traVar, sye.e(-2, -2, 51));
        return traVar;
    }

    public final void c(int i) {
        tra[] traVarArr = this.a;
        if (traVarArr[i] != null) {
            return;
        }
        tra traVar = new tra(getContext());
        traVar.setGravity(17);
        traVar.setTypeface(ol.o());
        traVar.setTextSize(17);
        ara araVar = this.s;
        traVar.setTextColor(araVar.p0);
        traVar.setEmojiColor(araVar.p0);
        traVar.setDrawablePadding(ol.M(4.0f));
        traVar.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        traVar.setRightDrawableTopPadding(-ol.M(1.0f));
        traVarArr[i] = traVar;
        if (this.h != 0) {
            a(i);
        }
        addView(traVar, 0, sye.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        tra traVar = this.c;
        int i = 8;
        if (traVar != null) {
            traVar.animate().cancel();
            this.c.setVisibility(8);
        }
        tra traVar2 = this.b;
        if (traVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            traVar2 = b();
            this.b = traVar2;
        }
        traVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        tra traVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        traVar3.setVisibility(i);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, j63 j63Var) {
        int M;
        c(0);
        c(1);
        tra[] traVarArr = this.a;
        tra traVar = traVarArr[0];
        tra traVar2 = traVarArr[1];
        traVarArr[0] = traVar2;
        traVarArr[1] = traVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        traVar2.animate().cancel();
        traVar2.k(charSequence);
        traVar2.setVisibility(0);
        traVar2.setAlpha(0.0f);
        int M2 = ol.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        traVar2.setTranslationY(M2);
        traVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(j63Var).start();
        traVar.animate().cancel();
        ViewPropertyAnimator alpha = traVar.animate().alpha(0.0f);
        if (z) {
            M = -ol.M(16.0f);
        } else {
            M = ol.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(j63Var).withEndAction(new yqa(traVar, (byte) 1)).start();
        requestLayout();
    }

    public final void f() {
        ara araVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            tra[] traVarArr = this.a;
            int length = traVarArr.length;
            araVar = this.s;
            if (i >= length) {
                break;
            }
            tra traVar = traVarArr[i];
            if (traVar != null) {
                traVar.setTextColor(araVar.p0);
                traVar.setEmojiColor(araVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = traVar.getLeftDrawable();
                    } else {
                        rightDrawable = traVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(araVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        tra traVar2 = this.b;
        if (traVar2 != null) {
            traVar2.setTextColor(araVar.q0);
        }
        tra traVar3 = this.c;
        if (traVar3 != null) {
            traVar3.setTextColor(araVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        tra traVar = this.b;
        if (traVar != null && traVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        tra[] traVarArr = this.a;
        for (tra traVar2 : traVarArr) {
            if (traVar2 != null && traVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = ol.M(5.0f) + (((i6 / 2) - traVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - traVar2.getTextHeight()) / 2;
                }
                int measuredWidth = (i5 - traVar2.getMeasuredWidth()) / 2;
                int paddingTop = textHeight - traVar2.getPaddingTop();
                traVar2.layout(measuredWidth, paddingTop, traVar2.getMeasuredWidth() + measuredWidth, traVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            tra[] traVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                tra traVar3 = traVarArr2[i7];
                if (traVar3 != null && traVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - traVar3.getTextHeight()) / 2) + i8) - ol.M(2.0f);
                    int measuredWidth2 = (i5 - traVar3.getMeasuredWidth()) / 2;
                    traVar3.layout(measuredWidth2, textHeight2, traVar3.getMeasuredWidth() + measuredWidth2, traVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != traVarArr[0] && childAt != traVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        int max = Math.max(0, size - (this.e << 1));
        tra[] traVarArr = this.a;
        for (tra traVar : traVarArr) {
            if (traVar != null && traVar.getVisibility() != 8) {
                traVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(traVar.getPaddingBottom() + traVar.getPaddingTop() + ol.M(24.0f), Integer.MIN_VALUE));
            }
        }
        tra traVar2 = this.b;
        if (traVar2 != null && traVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), Integer.MIN_VALUE));
        }
        tra traVar3 = this.c;
        if (traVar3 != null && traVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), Integer.MIN_VALUE));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != traVarArr[0] && childAt != traVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zqa.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
