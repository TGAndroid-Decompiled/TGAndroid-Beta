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
public final class wta extends FrameLayout {
    public final qua[] a;
    public qua b;
    public qua c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final xta s;

    public wta(xta xtaVar, Context context) {
        super(context);
        this.s = xtaVar;
        this.a = new qua[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        int i2;
        qua quaVar = this.a[i];
        if (quaVar != null) {
            this.n[i] = this.h;
            quaVar.i(null);
            quaVar.setLeftDrawable((Drawable) null);
            quaVar.setDrawablePadding(bm.M(4.0f));
            byte b = this.h;
            xta xtaVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(xtaVar.p0, PorterDuff.Mode.SRC_IN));
                quaVar.i(new InsetDrawable(mutate, -bm.M(7.0f), 0, -bm.M(7.0f), 0));
                quaVar.setRightDrawableTopPadding(-bm.M(1.0f));
                quaVar.setDrawablePadding(bm.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.h == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(xtaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    quaVar.i(mutate2);
                    quaVar.setRightDrawableTopPadding(bm.M(1.0f));
                    return;
                }
                quaVar.setLeftDrawable(mutate2);
                quaVar.setLeftDrawableTopPadding(bm.M(1.0f));
            }
        }
    }

    public final qua b() {
        qua quaVar = new qua(getContext());
        quaVar.setGravity(17);
        quaVar.setTextSize(14);
        quaVar.setTextColor(this.s.q0);
        addView(quaVar, k1f.e(-2, -2, 51));
        return quaVar;
    }

    public final void c(int i) {
        qua[] quaVarArr = this.a;
        if (quaVarArr[i] != null) {
            return;
        }
        qua quaVar = new qua(getContext());
        quaVar.setGravity(17);
        quaVar.setTypeface(bm.o());
        quaVar.setTextSize(17);
        xta xtaVar = this.s;
        quaVar.setTextColor(xtaVar.p0);
        quaVar.setEmojiColor(xtaVar.p0);
        quaVar.setDrawablePadding(bm.M(4.0f));
        quaVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        quaVar.setRightDrawableTopPadding(-bm.M(1.0f));
        quaVarArr[i] = quaVar;
        if (this.h != 0) {
            a(i);
        }
        addView(quaVar, 0, k1f.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        qua quaVar = this.c;
        int i = 8;
        if (quaVar != null) {
            quaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        qua quaVar2 = this.b;
        if (quaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            quaVar2 = b();
            this.b = quaVar2;
        }
        quaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        qua quaVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        quaVar3.setVisibility(i);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, t63 t63Var) {
        int M;
        c(0);
        c(1);
        qua[] quaVarArr = this.a;
        qua quaVar = quaVarArr[0];
        qua quaVar2 = quaVarArr[1];
        quaVarArr[0] = quaVar2;
        quaVarArr[1] = quaVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        quaVar2.animate().cancel();
        quaVar2.k(charSequence);
        quaVar2.setVisibility(0);
        quaVar2.setAlpha(0.0f);
        int M2 = bm.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        quaVar2.setTranslationY(M2);
        quaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(t63Var).start();
        quaVar.animate().cancel();
        ViewPropertyAnimator alpha = quaVar.animate().alpha(0.0f);
        if (z) {
            M = -bm.M(16.0f);
        } else {
            M = bm.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(t63Var).withEndAction(new vta(quaVar, (byte) 1)).start();
        requestLayout();
    }

    public final void f() {
        xta xtaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            qua[] quaVarArr = this.a;
            int length = quaVarArr.length;
            xtaVar = this.s;
            if (i >= length) {
                break;
            }
            qua quaVar = quaVarArr[i];
            if (quaVar != null) {
                quaVar.setTextColor(xtaVar.p0);
                quaVar.setEmojiColor(xtaVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = quaVar.getLeftDrawable();
                    } else {
                        rightDrawable = quaVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(xtaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        qua quaVar2 = this.b;
        if (quaVar2 != null) {
            quaVar2.setTextColor(xtaVar.q0);
        }
        qua quaVar3 = this.c;
        if (quaVar3 != null) {
            quaVar3.setTextColor(xtaVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        qua quaVar = this.b;
        if (quaVar != null && quaVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        qua[] quaVarArr = this.a;
        for (qua quaVar2 : quaVarArr) {
            if (quaVar2 != null && quaVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = bm.M(5.0f) + (((i6 / 2) - quaVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - quaVar2.getTextHeight()) / 2;
                }
                int measuredWidth = (i5 - quaVar2.getMeasuredWidth()) / 2;
                int paddingTop = textHeight - quaVar2.getPaddingTop();
                quaVar2.layout(measuredWidth, paddingTop, quaVar2.getMeasuredWidth() + measuredWidth, quaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            qua[] quaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                qua quaVar3 = quaVarArr2[i7];
                if (quaVar3 != null && quaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - quaVar3.getTextHeight()) / 2) + i8) - bm.M(2.0f);
                    int measuredWidth2 = (i5 - quaVar3.getMeasuredWidth()) / 2;
                    quaVar3.layout(measuredWidth2, textHeight2, quaVar3.getMeasuredWidth() + measuredWidth2, quaVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != quaVarArr[0] && childAt != quaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        qua[] quaVarArr = this.a;
        for (qua quaVar : quaVarArr) {
            if (quaVar != null && quaVar.getVisibility() != 8) {
                quaVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(quaVar.getPaddingBottom() + quaVar.getPaddingTop() + bm.M(24.0f), Integer.MIN_VALUE));
            }
        }
        qua quaVar2 = this.b;
        if (quaVar2 != null && quaVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), Integer.MIN_VALUE));
        }
        qua quaVar3 = this.c;
        if (quaVar3 != null && quaVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), Integer.MIN_VALUE));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != quaVarArr[0] && childAt != quaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        qua quaVar = this.a[0];
        if (this.f != null && quaVar != null && quaVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            xta xtaVar = this.s;
            if (x >= xta.n(xtaVar) && x <= xta.o(xtaVar) && y >= 0.0f && y <= getHeight()) {
                z = true;
            } else {
                z = false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 3) {
                        return this.r;
                    }
                    this.r = false;
                    return true;
                }
                if (this.r && z) {
                    playSoundEffect(0);
                    this.f.run();
                }
                this.r = false;
                return true;
            }
            this.r = z;
            return z;
        }
        this.r = false;
        return false;
    }
}
