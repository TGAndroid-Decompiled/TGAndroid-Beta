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
public final class zsa extends FrameLayout {
    public final tta[] a;
    public tta b;
    public tta c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final ata s;

    public zsa(ata ataVar, Context context) {
        super(context);
        this.s = ataVar;
        this.a = new tta[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        int i2;
        tta ttaVar = this.a[i];
        if (ttaVar != null) {
            this.n[i] = this.h;
            ttaVar.i(null);
            ttaVar.setLeftDrawable((Drawable) null);
            ttaVar.setDrawablePadding(ul.M(4.0f));
            byte b = this.h;
            ata ataVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(ataVar.p0, PorterDuff.Mode.SRC_IN));
                ttaVar.i(new InsetDrawable(mutate, -ul.M(7.0f), 0, -ul.M(7.0f), 0));
                ttaVar.setRightDrawableTopPadding(-ul.M(1.0f));
                ttaVar.setDrawablePadding(ul.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.h == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(ataVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    ttaVar.i(mutate2);
                    ttaVar.setRightDrawableTopPadding(ul.M(1.0f));
                    return;
                }
                ttaVar.setLeftDrawable(mutate2);
                ttaVar.setLeftDrawableTopPadding(ul.M(1.0f));
            }
        }
    }

    public final tta b() {
        tta ttaVar = new tta(getContext());
        ttaVar.setGravity(17);
        ttaVar.setTextSize(14);
        ttaVar.setTextColor(this.s.q0);
        addView(ttaVar, n0f.e(-2, -2, 51));
        return ttaVar;
    }

    public final void c(int i) {
        tta[] ttaVarArr = this.a;
        if (ttaVarArr[i] != null) {
            return;
        }
        tta ttaVar = new tta(getContext());
        ttaVar.setGravity(17);
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(17);
        ata ataVar = this.s;
        ttaVar.setTextColor(ataVar.p0);
        ttaVar.setEmojiColor(ataVar.p0);
        ttaVar.setDrawablePadding(ul.M(4.0f));
        ttaVar.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        ttaVar.setRightDrawableTopPadding(-ul.M(1.0f));
        ttaVarArr[i] = ttaVar;
        if (this.h != 0) {
            a(i);
        }
        addView(ttaVar, 0, n0f.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        tta ttaVar = this.c;
        int i = 8;
        if (ttaVar != null) {
            ttaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        tta ttaVar2 = this.b;
        if (ttaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            ttaVar2 = b();
            this.b = ttaVar2;
        }
        ttaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        tta ttaVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        ttaVar3.setVisibility(i);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, n63 n63Var) {
        int M;
        c(0);
        c(1);
        tta[] ttaVarArr = this.a;
        tta ttaVar = ttaVarArr[0];
        tta ttaVar2 = ttaVarArr[1];
        ttaVarArr[0] = ttaVar2;
        ttaVarArr[1] = ttaVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        ttaVar2.animate().cancel();
        ttaVar2.k(charSequence);
        ttaVar2.setVisibility(0);
        ttaVar2.setAlpha(0.0f);
        int M2 = ul.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        ttaVar2.setTranslationY(M2);
        ttaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(n63Var).start();
        ttaVar.animate().cancel();
        ViewPropertyAnimator alpha = ttaVar.animate().alpha(0.0f);
        if (z) {
            M = -ul.M(16.0f);
        } else {
            M = ul.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(n63Var).withEndAction(new ysa(ttaVar, (byte) 1)).start();
        requestLayout();
    }

    public final void f() {
        ata ataVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            tta[] ttaVarArr = this.a;
            int length = ttaVarArr.length;
            ataVar = this.s;
            if (i >= length) {
                break;
            }
            tta ttaVar = ttaVarArr[i];
            if (ttaVar != null) {
                ttaVar.setTextColor(ataVar.p0);
                ttaVar.setEmojiColor(ataVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = ttaVar.getLeftDrawable();
                    } else {
                        rightDrawable = ttaVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(ataVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        tta ttaVar2 = this.b;
        if (ttaVar2 != null) {
            ttaVar2.setTextColor(ataVar.q0);
        }
        tta ttaVar3 = this.c;
        if (ttaVar3 != null) {
            ttaVar3.setTextColor(ataVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        tta ttaVar = this.b;
        if (ttaVar != null && ttaVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        tta[] ttaVarArr = this.a;
        for (tta ttaVar2 : ttaVarArr) {
            if (ttaVar2 != null && ttaVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = ul.M(5.0f) + (((i6 / 2) - ttaVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - ttaVar2.getTextHeight()) / 2;
                }
                int measuredWidth = (i5 - ttaVar2.getMeasuredWidth()) / 2;
                int paddingTop = textHeight - ttaVar2.getPaddingTop();
                ttaVar2.layout(measuredWidth, paddingTop, ttaVar2.getMeasuredWidth() + measuredWidth, ttaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            tta[] ttaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                tta ttaVar3 = ttaVarArr2[i7];
                if (ttaVar3 != null && ttaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - ttaVar3.getTextHeight()) / 2) + i8) - ul.M(2.0f);
                    int measuredWidth2 = (i5 - ttaVar3.getMeasuredWidth()) / 2;
                    ttaVar3.layout(measuredWidth2, textHeight2, ttaVar3.getMeasuredWidth() + measuredWidth2, ttaVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != ttaVarArr[0] && childAt != ttaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        tta[] ttaVarArr = this.a;
        for (tta ttaVar : ttaVarArr) {
            if (ttaVar != null && ttaVar.getVisibility() != 8) {
                ttaVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ttaVar.getPaddingBottom() + ttaVar.getPaddingTop() + ul.M(24.0f), Integer.MIN_VALUE));
            }
        }
        tta ttaVar2 = this.b;
        if (ttaVar2 != null && ttaVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), Integer.MIN_VALUE));
        }
        tta ttaVar3 = this.c;
        if (ttaVar3 != null && ttaVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), Integer.MIN_VALUE));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != ttaVarArr[0] && childAt != ttaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zsa.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
