package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class zb8 extends FrameLayout {
    public final byte a = 0;
    public int b;
    public Object c;
    public View d;
    public View e;
    public Object f;
    public final Object h;

    public zb8(eoa eoaVar, Context context) {
        super(context);
        this.h = eoaVar;
        this.c = new yoa[2];
        setClipChildren(false);
    }

    public final yoa a() {
        yoa yoaVar = new yoa(getContext());
        yoaVar.setGravity(17);
        yoaVar.setTextSize(14);
        yoaVar.setTextColor(((eoa) this.h).l0);
        addView(yoaVar, dve.e(-2, -2, 51));
        return yoaVar;
    }

    public final void b(int i) {
        eoa eoaVar = (eoa) this.h;
        yoa[] yoaVarArr = (yoa[]) this.c;
        if (yoaVarArr[i] != null) {
            return;
        }
        yoa yoaVar = new yoa(getContext());
        yoaVar.setGravity(17);
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(17);
        yoaVar.setTextColor(eoaVar.k0);
        yoaVar.setEmojiColor(eoaVar.k0);
        yoaVar.setDrawablePadding(hm.L(4.0f));
        yoaVar.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        yoaVar.setRightDrawableTopPadding(-hm.L(1.0f));
        yoaVarArr[i] = yoaVar;
        addView(yoaVar, 0, dve.e(-2, -2, 51));
    }

    public final void c(CharSequence charSequence) {
        this.f = charSequence;
        yoa yoaVar = (yoa) this.e;
        int i = 8;
        if (yoaVar != null) {
            yoaVar.animate().cancel();
            ((yoa) this.e).setVisibility(8);
        }
        yoa yoaVar2 = (yoa) this.d;
        if (yoaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            yoaVar2 = a();
            this.d = yoaVar2;
        }
        yoaVar2.animate().cancel();
        ((yoa) this.d).setAlpha(1.0f);
        ((yoa) this.d).setTranslationY(0.0f);
        ((yoa) this.d).k(charSequence);
        yoa yoaVar3 = (yoa) this.d;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        yoaVar3.setVisibility(i);
        requestLayout();
    }

    public final void d() {
        yoa[] yoaVarArr;
        eoa eoaVar = (eoa) this.h;
        for (yoa yoaVar : (yoa[]) this.c) {
            if (yoaVar != null) {
                yoaVar.setTextColor(eoaVar.k0);
                yoaVar.setEmojiColor(eoaVar.k0);
            }
        }
        yoa yoaVar2 = (yoa) this.d;
        if (yoaVar2 != null) {
            yoaVar2.setTextColor(eoaVar.l0);
        }
        yoa yoaVar3 = (yoa) this.e;
        if (yoaVar3 != null) {
            yoaVar3.setTextColor(eoaVar.l0);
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
                yoa yoaVar = (yoa) this.d;
                if (yoaVar != null && yoaVar.getVisibility() != 8) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yoa[] yoaVarArr = (yoa[]) this.c;
                for (yoa yoaVar2 : yoaVarArr) {
                    if (yoaVar2 != null && yoaVar2.getVisibility() != 8) {
                        if (z2) {
                            textHeight = hm.L(5.0f) + (((i6 / 2) - yoaVar2.getTextHeight()) / 2);
                        } else {
                            textHeight = (i6 - yoaVar2.getTextHeight()) / 2;
                        }
                        int measuredWidth = (i5 - yoaVar2.getMeasuredWidth()) / 2;
                        int paddingTop = textHeight - yoaVar2.getPaddingTop();
                        yoaVar2.layout(measuredWidth, paddingTop, yoaVar2.getMeasuredWidth() + measuredWidth, yoaVar2.getMeasuredHeight() + paddingTop);
                    }
                }
                if (z2) {
                    yoa[] yoaVarArr2 = {(yoa) this.d, (yoa) this.e};
                    for (int i7 = 0; i7 < 2; i7++) {
                        yoa yoaVar3 = yoaVarArr2[i7];
                        if (yoaVar3 != null && yoaVar3.getVisibility() != 8) {
                            int i8 = i6 / 2;
                            int textHeight2 = (((i8 - yoaVar3.getTextHeight()) / 2) + i8) - hm.L(2.0f);
                            int measuredWidth2 = (i5 - yoaVar3.getMeasuredWidth()) / 2;
                            yoaVar3.layout(measuredWidth2, textHeight2, yoaVar3.getMeasuredWidth() + measuredWidth2, yoaVar3.getTextHeight() + textHeight2);
                        }
                    }
                }
                int childCount = getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = getChildAt(i9);
                    if (childAt != yoaVarArr[0] && childAt != yoaVarArr[1] && childAt != ((yoa) this.d) && childAt != ((yoa) this.e) && childAt.getVisibility() != 8) {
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
                yoa[] yoaVarArr = (yoa[]) this.c;
                for (yoa yoaVar : yoaVarArr) {
                    if (yoaVar != null && yoaVar.getVisibility() != 8) {
                        yoaVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(yoaVar.getPaddingBottom() + yoaVar.getPaddingTop() + hm.L(24.0f), Integer.MIN_VALUE));
                    }
                }
                yoa yoaVar2 = (yoa) this.d;
                if (yoaVar2 != null && yoaVar2.getVisibility() != 8) {
                    ((yoa) this.d).measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), Integer.MIN_VALUE));
                }
                yoa yoaVar3 = (yoa) this.e;
                if (yoaVar3 != null && yoaVar3.getVisibility() != 8) {
                    ((yoa) this.e).measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), Integer.MIN_VALUE));
                }
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt != yoaVarArr[0] && childAt != yoaVarArr[1] && childAt != ((yoa) this.d) && childAt != ((yoa) this.e) && childAt.getVisibility() != 8) {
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
        zb8 zb8Var;
        switch (this.a) {
            case 0:
                super.setTranslationX(f);
                ac8 ac8Var = (ac8) this.h;
                zb8[] zb8VarArr = ac8Var.n;
                if (ac8Var.s && (zb8Var = zb8VarArr[0]) == this) {
                    ac8Var.h.i(Math.abs(zb8Var.getTranslationX()) / zb8VarArr[0].getMeasuredWidth(), zb8VarArr[1].b);
                    return;
                }
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public zb8(ac8 ac8Var, Context context) {
        super(context);
        this.h = ac8Var;
    }
}
