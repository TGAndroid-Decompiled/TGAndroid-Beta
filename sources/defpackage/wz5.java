package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wz5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public jj5 c;
    public boolean d;
    public final xz5 e;

    public wz5(xz5 xz5Var, Context context) {
        super(context);
        this.e = xz5Var;
        this.b = new ArrayList();
    }

    public final void a(jj5 jj5Var, boolean z) {
        this.d = true;
        xz5 xz5Var = this.e;
        xz5Var.V1.k(jj5Var.getUid(), jj5Var);
        AnimatorSet animatorSet = xz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            xz5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            xz5Var.T1 = animatorSet2;
            animatorSet2.addListener(new vz5(this, (byte) 1));
            xz5Var.T1.setDuration(150L);
            xz5Var.T1.setInterpolator(f73.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(jj5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(jj5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(jj5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(jj5Var);
    }

    public final void b(jj5 jj5Var) {
        this.d = false;
        xz5 xz5Var = this.e;
        xz5Var.V1.l(jj5Var.getUid());
        jj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = xz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            xz5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        xz5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, jj5Var, (byte) 29));
        xz5Var.T1.setDuration(150L);
        this.c = jj5Var;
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
        fh9 M;
        AnimatorSet animatorSet;
        jd jdVar;
        int i4;
        xz5 xz5Var = this.e;
        jd jdVar2 = xz5Var.L1;
        xc9 xc9Var = xz5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M2 = size - bm.M(26.0f);
        int M3 = bm.M(10.0f);
        int M4 = bm.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof jj5)) {
                jdVar = jdVar2;
            } else {
                jdVar = jdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M2) {
                    M3 = qs9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M2) {
                    M4 = qs9.v(8.0f, childAt.getMeasuredHeight(), M4);
                    i7 = 0;
                }
                int M5 = bm.M(13.0f) + i6;
                if (!this.a) {
                    jj5 jj5Var = this.c;
                    if (childAt == jj5Var) {
                        childAt.setTranslationX(bm.M(13.0f) + i7);
                        childAt.setTranslationY(M4);
                    } else if (jj5Var != null) {
                        float f = M5;
                        if (childAt.getTranslationX() != f) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_X, f));
                        } else {
                            i4 = 1;
                        }
                        float f2 = M3;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i4];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_Y, fArr));
                        }
                    } else {
                        childAt.setTranslationX(M5);
                        childAt.setTranslationY(M3);
                    }
                }
                if (childAt != this.c) {
                    i6 = qs9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = qs9.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            jdVar2 = jdVar;
        }
        jd jdVar3 = jdVar2;
        int M6 = bm.M(42.0f) + M4;
        final int M7 = bm.M(42.0f) + M3;
        if (xz5Var.c2 != null) {
            if (xz5Var.W1) {
                d = Math.min(xz5Var.i2, M7);
            } else {
                d = 0;
            }
        } else {
            d = o40.d(52.0f, Math.min(xz5Var.i2, M7), 0);
        }
        int i8 = xz5Var.k2;
        if (xz5Var.c2 == null && xz5Var.V1.m() > 0) {
            i3 = bm.M(56.0f);
        } else {
            i3 = 0;
        }
        xz5Var.k2 = i3;
        if (d != xz5Var.e2 || i8 != i3) {
            xz5Var.e2 = d;
            if (xc9Var.getAdapter() != null && xc9Var.getAdapter().b() > 0 && (M = xc9Var.M(0)) != null) {
                xc9Var.getAdapter().g(0);
                xz5Var.H1.g1(0, M.a.getTop() - xc9Var.getPaddingTop());
                if (xc9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new lf0(this, (byte) 6));
                    ofFloat.setDuration(xc9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(xz5Var.i2, M7);
        int i9 = xz5Var.a2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new nd4(this, (byte) 23));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M7 > xz5Var.i2) {
                bm.f3(new Runnable(this) {
                    public final wz5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M7;
                        wz5 wz5Var = this.b;
                        switch (b) {
                            case 0:
                                xz5 xz5Var2 = wz5Var.e;
                                xz5Var2.L1.smoothScrollTo(0, i10 - xz5Var2.i2);
                                return;
                            default:
                                xz5 xz5Var3 = wz5Var.e;
                                xz5Var3.L1.smoothScrollTo(0, i10 - xz5Var3.i2);
                                return;
                        }
                    }
                });
            }
        } else if (jdVar3.getMeasuredHeight() + jdVar3.getScrollY() > M7) {
            bm.f3(new Runnable(this) {
                public final wz5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M7;
                    wz5 wz5Var = this.b;
                    switch (b) {
                        case 0:
                            xz5 xz5Var2 = wz5Var.e;
                            xz5Var2.L1.smoothScrollTo(0, i10 - xz5Var2.i2);
                            return;
                        default:
                            xz5 xz5Var3 = wz5Var.e;
                            xz5Var3.L1.smoothScrollTo(0, i10 - xz5Var3.i2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = xz5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            xz5Var.T1.addListener(new vz5(this, (byte) 0));
            xz5Var.T1.start();
            this.a = true;
        }
        if (xz5Var.T1 == null) {
            xz5Var.a2 = min;
            xz5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M7, M6));
        xc9Var.setTranslationY(0.0f);
    }
}
