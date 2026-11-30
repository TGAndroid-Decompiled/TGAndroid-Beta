package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class xc8 extends FrameLayout {
    public final byte a = 1;
    public int b;
    public Object c;
    public View d;
    public View e;
    public Object f;
    public final Object h;

    public xc8(cpa cpaVar, Context context) {
        super(context);
        this.h = cpaVar;
        this.c = new xpa[2];
        setClipChildren(false);
    }

    public final xpa a() {
        xpa xpaVar = new xpa(getContext());
        xpaVar.setGravity(17);
        xpaVar.setTextSize(14);
        xpaVar.setTextColor(((cpa) this.h).l0);
        addView(xpaVar, rwe.e(-2, -2, 51));
        return xpaVar;
    }

    public final void b(int i) {
        cpa cpaVar = (cpa) this.h;
        xpa[] xpaVarArr = (xpa[]) this.c;
        if (xpaVarArr[i] != null) {
            return;
        }
        xpa xpaVar = new xpa(getContext());
        xpaVar.setGravity(17);
        xpaVar.setTypeface(hl.o());
        xpaVar.setTextSize(17);
        xpaVar.setTextColor(cpaVar.k0);
        xpaVar.setEmojiColor(cpaVar.k0);
        xpaVar.setDrawablePadding(hl.M(4.0f));
        xpaVar.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        xpaVar.setRightDrawableTopPadding(-hl.M(1.0f));
        xpaVarArr[i] = xpaVar;
        addView(xpaVar, 0, rwe.e(-2, -2, 51));
    }

    public final void c(CharSequence charSequence) {
        this.f = charSequence;
        xpa xpaVar = (xpa) this.e;
        int i = 8;
        if (xpaVar != null) {
            xpaVar.animate().cancel();
            ((xpa) this.e).setVisibility(8);
        }
        xpa xpaVar2 = (xpa) this.d;
        if (xpaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            xpaVar2 = a();
            this.d = xpaVar2;
        }
        xpaVar2.animate().cancel();
        ((xpa) this.d).setAlpha(1.0f);
        ((xpa) this.d).setTranslationY(0.0f);
        ((xpa) this.d).k(charSequence);
        xpa xpaVar3 = (xpa) this.d;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        xpaVar3.setVisibility(i);
        requestLayout();
    }

    public final void d() {
        xpa[] xpaVarArr;
        cpa cpaVar = (cpa) this.h;
        for (xpa xpaVar : (xpa[]) this.c) {
            if (xpaVar != null) {
                xpaVar.setTextColor(cpaVar.k0);
                xpaVar.setEmojiColor(cpaVar.k0);
            }
        }
        xpa xpaVar2 = (xpa) this.d;
        if (xpaVar2 != null) {
            xpaVar2.setTextColor(cpaVar.l0);
        }
        xpa xpaVar3 = (xpa) this.e;
        if (xpaVar3 != null) {
            xpaVar3.setTextColor(cpaVar.l0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        switch (this.a) {
            case 1:
                int i5 = i3 - i;
                int i6 = i4 - i2;
                xpa xpaVar = (xpa) this.d;
                if (xpaVar != null && xpaVar.getVisibility() != 8) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xpa[] xpaVarArr = (xpa[]) this.c;
                for (xpa xpaVar2 : xpaVarArr) {
                    if (xpaVar2 != null && xpaVar2.getVisibility() != 8) {
                        if (z2) {
                            textHeight = hl.M(5.0f) + (((i6 / 2) - xpaVar2.getTextHeight()) / 2);
                        } else {
                            textHeight = (i6 - xpaVar2.getTextHeight()) / 2;
                        }
                        int measuredWidth = (i5 - xpaVar2.getMeasuredWidth()) / 2;
                        int paddingTop = textHeight - xpaVar2.getPaddingTop();
                        xpaVar2.layout(measuredWidth, paddingTop, xpaVar2.getMeasuredWidth() + measuredWidth, xpaVar2.getMeasuredHeight() + paddingTop);
                    }
                }
                if (z2) {
                    xpa[] xpaVarArr2 = {(xpa) this.d, (xpa) this.e};
                    for (int i7 = 0; i7 < 2; i7++) {
                        xpa xpaVar3 = xpaVarArr2[i7];
                        if (xpaVar3 != null && xpaVar3.getVisibility() != 8) {
                            int i8 = i6 / 2;
                            int textHeight2 = (((i8 - xpaVar3.getTextHeight()) / 2) + i8) - hl.M(2.0f);
                            int measuredWidth2 = (i5 - xpaVar3.getMeasuredWidth()) / 2;
                            xpaVar3.layout(measuredWidth2, textHeight2, xpaVar3.getMeasuredWidth() + measuredWidth2, xpaVar3.getTextHeight() + textHeight2);
                        }
                    }
                }
                int childCount = getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = getChildAt(i9);
                    if (childAt != xpaVarArr[0] && childAt != xpaVarArr[1] && childAt != ((xpa) this.d) && childAt != ((xpa) this.e) && childAt.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                        int i10 = layoutParams.leftMargin;
                        int measuredHeight = (((i6 - childAt.getMeasuredHeight()) / 2) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i10, measuredHeight, childAt.getMeasuredWidth() + i10, childAt.getMeasuredHeight() + measuredHeight);
                    }
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                int max = Math.max(0, size - (this.b << 1));
                xpa[] xpaVarArr = (xpa[]) this.c;
                for (xpa xpaVar : xpaVarArr) {
                    if (xpaVar != null && xpaVar.getVisibility() != 8) {
                        xpaVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(xpaVar.getPaddingBottom() + xpaVar.getPaddingTop() + hl.M(24.0f), Integer.MIN_VALUE));
                    }
                }
                xpa xpaVar2 = (xpa) this.d;
                if (xpaVar2 != null && xpaVar2.getVisibility() != 8) {
                    ((xpa) this.d).measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), Integer.MIN_VALUE));
                }
                xpa xpaVar3 = (xpa) this.e;
                if (xpaVar3 != null && xpaVar3.getVisibility() != 8) {
                    ((xpa) this.e).measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), Integer.MIN_VALUE));
                }
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt != xpaVarArr[0] && childAt != xpaVarArr[1] && childAt != ((xpa) this.d) && childAt != ((xpa) this.e) && childAt.getVisibility() != 8) {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
                setMeasuredDimension(size, size2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTranslationX(float f) {
        xc8 xc8Var;
        switch (this.a) {
            case 0:
                super.setTranslationX(f);
                yc8 yc8Var = (yc8) this.h;
                xc8[] xc8VarArr = yc8Var.n;
                if (yc8Var.s && (xc8Var = xc8VarArr[0]) == this) {
                    yc8Var.h.i(Math.abs(xc8Var.getTranslationX()) / xc8VarArr[0].getMeasuredWidth(), xc8VarArr[1].b);
                    return;
                }
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public xc8(yc8 yc8Var, Context context) {
        super(context);
        this.h = yc8Var;
    }
}
