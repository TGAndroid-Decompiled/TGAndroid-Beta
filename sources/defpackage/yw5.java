package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class yw5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public sg5 c;
    public boolean d;
    public final zw5 e;

    public yw5(zw5 zw5Var, Context context) {
        super(context);
        this.e = zw5Var;
        this.b = new ArrayList();
    }

    public final void a(sg5 sg5Var, boolean z) {
        this.d = true;
        zw5 zw5Var = this.e;
        zw5Var.Y1.k(sg5Var.getUid(), sg5Var);
        AnimatorSet animatorSet = zw5Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            zw5Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            zw5Var.W1 = animatorSet2;
            animatorSet2.addListener(new xw5(this, (byte) 1));
            zw5Var.W1.setDuration(150L);
            zw5Var.W1.setInterpolator(t43.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(sg5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(sg5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(sg5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(sg5Var);
    }

    public final void b(sg5 sg5Var) {
        this.d = false;
        zw5 zw5Var = this.e;
        zw5Var.Y1.l(sg5Var.getUid());
        sg5Var.setOnClickListener(null);
        AnimatorSet animatorSet = zw5Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            zw5Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        zw5Var.W1 = animatorSet2;
        animatorSet2.addListener(new w5(this, sg5Var, (byte) 29));
        zw5Var.W1.setDuration(150L);
        this.c = sg5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, View.ALPHA, 1.0f, 0.0f));
        requestLayout();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        int d;
        int i3;
        rc9 N;
        AnimatorSet animatorSet;
        je jeVar;
        int i4;
        zw5 zw5Var = this.e;
        je jeVar2 = zw5Var.O1;
        u98 u98Var = zw5Var.m1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - pm.M(26.0f);
        int M2 = pm.M(10.0f);
        int M3 = pm.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof sg5)) {
                jeVar = jeVar2;
            } else {
                jeVar = jeVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = dd8.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = dd8.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = pm.M(13.0f) + i6;
                if (!this.a) {
                    sg5 sg5Var = this.c;
                    if (childAt == sg5Var) {
                        childAt.setTranslationX(pm.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (sg5Var != null) {
                        float f = M4;
                        if (childAt.getTranslationX() != f) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_X, f));
                        } else {
                            i4 = 1;
                        }
                        float f2 = M2;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i4];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_Y, fArr));
                        }
                    } else {
                        childAt.setTranslationX(M4);
                        childAt.setTranslationY(M2);
                    }
                }
                if (childAt != this.c) {
                    i6 = dd8.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = dd8.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            jeVar2 = jeVar;
        }
        je jeVar3 = jeVar2;
        int M5 = pm.M(42.0f) + M3;
        final int M6 = pm.M(42.0f) + M2;
        if (zw5Var.f2 != null) {
            if (zw5Var.Z1) {
                d = Math.min(zw5Var.l2, M6);
            } else {
                d = 0;
            }
        } else {
            d = c50.d(52.0f, Math.min(zw5Var.l2, M6), 0);
        }
        int i8 = zw5Var.n2;
        if (zw5Var.f2 == null && zw5Var.Y1.m() > 0) {
            i3 = pm.M(56.0f);
        } else {
            i3 = 0;
        }
        zw5Var.n2 = i3;
        if (d != zw5Var.h2 || i8 != i3) {
            zw5Var.h2 = d;
            if (u98Var.getAdapter() != null && u98Var.getAdapter().b() > 0 && (N = u98Var.N(0)) != null) {
                u98Var.getAdapter().g(0);
                zw5Var.K1.g1(0, N.a.getTop() - u98Var.getPaddingTop());
                if (u98Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new vf0(this, (byte) 5));
                    ofFloat.setDuration(u98Var.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(zw5Var.l2, M6);
        int i9 = zw5Var.d2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new nb4(this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > zw5Var.l2) {
                pm.h3(new Runnable(this) {
                    public final yw5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        yw5 yw5Var = this.b;
                        switch (b) {
                            case 0:
                                zw5 zw5Var2 = yw5Var.e;
                                zw5Var2.O1.smoothScrollTo(0, i10 - zw5Var2.l2);
                                return;
                            default:
                                zw5 zw5Var3 = yw5Var.e;
                                zw5Var3.O1.smoothScrollTo(0, i10 - zw5Var3.l2);
                                return;
                        }
                    }
                });
            }
        } else if (jeVar3.getMeasuredHeight() + jeVar3.getScrollY() > M6) {
            pm.h3(new Runnable(this) {
                public final yw5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    yw5 yw5Var = this.b;
                    switch (b) {
                        case 0:
                            zw5 zw5Var2 = yw5Var.e;
                            zw5Var2.O1.smoothScrollTo(0, i10 - zw5Var2.l2);
                            return;
                        default:
                            zw5 zw5Var3 = yw5Var.e;
                            zw5Var3.O1.smoothScrollTo(0, i10 - zw5Var3.l2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = zw5Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            zw5Var.W1.addListener(new xw5(this, (byte) 0));
            zw5Var.W1.start();
            this.a = true;
        }
        if (zw5Var.W1 == null) {
            zw5Var.d2 = min;
            zw5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        u98Var.setTranslationY(0.0f);
    }
}
