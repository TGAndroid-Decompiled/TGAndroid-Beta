package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class vz5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public ij5 c;
    public boolean d;
    public final wz5 e;

    public vz5(wz5 wz5Var, Context context) {
        super(context);
        this.e = wz5Var;
        this.b = new ArrayList();
    }

    public final void a(ij5 ij5Var, boolean z) {
        this.d = true;
        wz5 wz5Var = this.e;
        wz5Var.V1.k(ij5Var.getUid(), ij5Var);
        AnimatorSet animatorSet = wz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            wz5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            wz5Var.T1 = animatorSet2;
            animatorSet2.addListener(new uz5(this, (byte) 1));
            wz5Var.T1.setDuration(150L);
            wz5Var.T1.setInterpolator(f73.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(ij5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ij5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ij5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(ij5Var);
    }

    public final void b(ij5 ij5Var) {
        this.d = false;
        wz5 wz5Var = this.e;
        wz5Var.V1.l(ij5Var.getUid());
        ij5Var.setOnClickListener(null);
        AnimatorSet animatorSet = wz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            wz5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        wz5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, ij5Var, (byte) 29));
        wz5Var.T1.setDuration(150L);
        this.c = ij5Var;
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
        eh9 M;
        AnimatorSet animatorSet;
        jd jdVar;
        int i4;
        wz5 wz5Var = this.e;
        jd jdVar2 = wz5Var.L1;
        wc9 wc9Var = wz5Var.j1;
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
            if (!(childAt instanceof ij5)) {
                jdVar = jdVar2;
            } else {
                jdVar = jdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M2) {
                    M3 = ps9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M2) {
                    M4 = ps9.v(8.0f, childAt.getMeasuredHeight(), M4);
                    i7 = 0;
                }
                int M5 = bm.M(13.0f) + i6;
                if (!this.a) {
                    ij5 ij5Var = this.c;
                    if (childAt == ij5Var) {
                        childAt.setTranslationX(bm.M(13.0f) + i7);
                        childAt.setTranslationY(M4);
                    } else if (ij5Var != null) {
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
                    i6 = ps9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = ps9.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            jdVar2 = jdVar;
        }
        jd jdVar3 = jdVar2;
        int M6 = bm.M(42.0f) + M4;
        final int M7 = bm.M(42.0f) + M3;
        if (wz5Var.c2 != null) {
            if (wz5Var.W1) {
                d = Math.min(wz5Var.i2, M7);
            } else {
                d = 0;
            }
        } else {
            d = o40.d(52.0f, Math.min(wz5Var.i2, M7), 0);
        }
        int i8 = wz5Var.k2;
        if (wz5Var.c2 == null && wz5Var.V1.m() > 0) {
            i3 = bm.M(56.0f);
        } else {
            i3 = 0;
        }
        wz5Var.k2 = i3;
        if (d != wz5Var.e2 || i8 != i3) {
            wz5Var.e2 = d;
            if (wc9Var.getAdapter() != null && wc9Var.getAdapter().b() > 0 && (M = wc9Var.M(0)) != null) {
                wc9Var.getAdapter().g(0);
                wz5Var.H1.g1(0, M.a.getTop() - wc9Var.getPaddingTop());
                if (wc9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new lf0(this, (byte) 6));
                    ofFloat.setDuration(wc9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(wz5Var.i2, M7);
        int i9 = wz5Var.a2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new md4(this, (byte) 23));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M7 > wz5Var.i2) {
                bm.f3(new Runnable(this) {
                    public final vz5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M7;
                        vz5 vz5Var = this.b;
                        switch (b) {
                            case 0:
                                wz5 wz5Var2 = vz5Var.e;
                                wz5Var2.L1.smoothScrollTo(0, i10 - wz5Var2.i2);
                                return;
                            default:
                                wz5 wz5Var3 = vz5Var.e;
                                wz5Var3.L1.smoothScrollTo(0, i10 - wz5Var3.i2);
                                return;
                        }
                    }
                });
            }
        } else if (jdVar3.getMeasuredHeight() + jdVar3.getScrollY() > M7) {
            bm.f3(new Runnable(this) {
                public final vz5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M7;
                    vz5 vz5Var = this.b;
                    switch (b) {
                        case 0:
                            wz5 wz5Var2 = vz5Var.e;
                            wz5Var2.L1.smoothScrollTo(0, i10 - wz5Var2.i2);
                            return;
                        default:
                            wz5 wz5Var3 = vz5Var.e;
                            wz5Var3.L1.smoothScrollTo(0, i10 - wz5Var3.i2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = wz5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            wz5Var.T1.addListener(new uz5(this, (byte) 0));
            wz5Var.T1.start();
            this.a = true;
        }
        if (wz5Var.T1 == null) {
            wz5Var.a2 = min;
            wz5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M7, M6));
        wc9Var.setTranslationY(0.0f);
    }
}
