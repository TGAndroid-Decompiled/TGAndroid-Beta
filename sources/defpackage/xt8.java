package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Point;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class xt8 extends FrameLayout implements a38 {
    public final FrameLayout a;
    public final b6 b;
    public final i5b[] c;
    public final ip d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public xt8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(an.M(56.0f), 0, 0, 0);
        addView(frameLayout, tzg.e(-1, -1, 119));
        b6 b6Var = new b6(activity, (byte) 26);
        this.b = b6Var;
        b6Var.setPivotX(an.M(16.0f));
        b6Var.setPadding(an.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, tzg.e(-1, -1, 119));
        this.c = new i5b[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new i5b(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(an.o());
            this.c[i].setDrawablePadding(an.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], tzg.e(-1, -2, 19));
        }
        ip ipVar = new ip(activity, true, false, false);
        this.d = ipVar;
        ipVar.b(0.4f, 320L, d93.h);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setGravity(19);
        ipVar.setTextColor(-1);
        ipVar.setEllipsizeByGradient(true);
        ipVar.setImportantForAccessibility(1);
        ipVar.setAccessibilityLiveRegion(1);
        this.a.addView(ipVar, tzg.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        boolean z4 = this.h;
        ip ipVar = this.d;
        if (z3 != z4) {
            this.h = z3;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = an.q;
            if (point.x > point.y) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!isEmpty) {
                i = 30;
            } else {
                i = 33;
            }
            if (z2) {
                i2 = 6;
            } else {
                i2 = 0;
            }
            int M = an.M(i - i2);
            float f5 = 0.87f;
            float f6 = 0.0f;
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(ipVar, View.ALPHA, f3));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(ipVar, property, fArr));
                if (!isEmpty) {
                    f6 = an.M(-12.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(b6Var, property, f6));
                if (!isEmpty) {
                    f4 = 0.87f;
                } else {
                    f4 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(b6Var, View.SCALE_X, f4));
                if (isEmpty) {
                    f5 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(b6Var, View.SCALE_Y, f5));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(d93.h);
                this.f.start();
            } else {
                if (!isEmpty) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ipVar.setAlpha(f);
                ipVar.setTranslationY(M);
                if (!isEmpty) {
                    f6 = an.M(-12.0f);
                }
                b6Var.setTranslationY(f6);
                if (!isEmpty) {
                    f2 = 0.87f;
                } else {
                    f2 = 1.0f;
                }
                b6Var.setScaleX(f2);
                if (isEmpty) {
                    f5 = 1.0f;
                }
                b6Var.setScaleY(f5);
            }
        }
        ipVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        ipVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        int i;
        int i2;
        i5b[] i5bVarArr = this.c;
        int i3 = 0;
        TextPaint paint = i5bVarArr[0].getPaint();
        float O = an.O(0.66f);
        if (z) {
            i = 1912602624;
        } else {
            i = 0;
        }
        paint.setShadowLayer(O, 0.0f, 1.0f, i);
        TextPaint paint2 = i5bVarArr[1].getPaint();
        float O2 = an.O(0.66f);
        if (z) {
            i2 = 1912602624;
        } else {
            i2 = 0;
        }
        paint2.setShadowLayer(O2, 0.0f, 1.0f, i2);
        hp drawable = this.d.getDrawable();
        float O3 = an.O(0.66f);
        if (z) {
            i3 = 1912602624;
        }
        drawable.s(O3, 1.0f, i3);
    }

    public final void c(CharSequence charSequence) {
        boolean equals;
        i5b[] i5bVarArr = this.c;
        i5bVarArr[1].setAlpha(0.0f);
        i5bVarArr[1].setVisibility(8);
        CharSequence text = i5bVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (!equals) {
            i5b i5bVar = i5bVarArr[0];
            i5bVar.V = 0.0f;
            i5bVar.b();
        }
        i5bVarArr[0].k(charSequence);
        i5bVarArr[0].setAlpha(1.0f);
        i5bVarArr[0].setTranslationX(0.0f);
        i5bVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        boolean equals;
        int i;
        Property property;
        i5b[] i5bVarArr = this.c;
        CharSequence text = i5bVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (equals) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        i5b i5bVar = i5bVarArr[1];
        i5b i5bVar2 = i5bVarArr[0];
        i5bVar.getClass();
        i5bVar.V = i5bVar2.V;
        i5bVar.b();
        i5bVarArr[1].k(i5bVarArr[0].getText());
        i5bVarArr[1].setRightPadding((int) this.r);
        i5b i5bVar3 = i5bVarArr[0];
        i5bVar3.V = 0.0f;
        i5bVar3.b();
        i5bVarArr[0].k(charSequence);
        int M = an.M(8.0f);
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        float f = M * i;
        i5bVarArr[1].setTranslationX(0.0f);
        i5bVarArr[1].setTranslationY(0.0f);
        if (z) {
            i5bVarArr[0].setTranslationX(0.0f);
            i5bVarArr[0].setTranslationY(-f);
        } else {
            i5bVarArr[0].setTranslationX(-f);
            i5bVarArr[0].setTranslationY(0.0f);
        }
        i5bVarArr[0].setAlpha(0.0f);
        i5bVarArr[1].setAlpha(1.0f);
        i5bVarArr[0].setVisibility(0);
        i5bVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property2 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(i5bVarArr[1], property2, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(i5bVarArr[0], property2, 1.0f));
        i5b i5bVar4 = i5bVarArr[1];
        Property property3 = View.TRANSLATION_X;
        Property property4 = View.TRANSLATION_Y;
        if (z) {
            property = property4;
        } else {
            property = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(i5bVar4, property, f));
        i5b i5bVar5 = i5bVarArr[0];
        if (z) {
            property3 = property4;
        }
        arrayList.add(ObjectAnimator.ofFloat(i5bVar5, property3, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new j58(this, (byte) 22));
        this.e.setDuration(320L);
        this.e.setInterpolator(d93.h);
        this.e.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            i5b[] i5bVarArr = this.c;
            i5bVarArr[0].invalidate();
            i5bVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.r4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, an.m, i3 - i, i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = an.m;
        int i4 = this.s;
        int i5 = an.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - i3, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
