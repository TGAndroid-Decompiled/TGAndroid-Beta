package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class zy5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public mi5 c;
    public boolean d;
    public final az5 e;

    public zy5(az5 az5Var, Context context) {
        super(context);
        this.e = az5Var;
        this.b = new ArrayList();
    }

    public final void a(mi5 mi5Var, boolean z) {
        this.d = true;
        az5 az5Var = this.e;
        az5Var.V1.k(mi5Var.getUid(), mi5Var);
        AnimatorSet animatorSet = az5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            az5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            az5Var.T1 = animatorSet2;
            animatorSet2.addListener(new yy5(this, (byte) 1));
            az5Var.T1.setDuration(150L);
            az5Var.T1.setInterpolator(t63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(mi5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(mi5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(mi5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(mi5Var);
    }

    public final void b(mi5 mi5Var) {
        this.d = false;
        az5 az5Var = this.e;
        az5Var.V1.l(mi5Var.getUid());
        mi5Var.setOnClickListener(null);
        AnimatorSet animatorSet = az5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            az5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        az5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, mi5Var, (byte) 28));
        az5Var.T1.setDuration(150L);
        this.c = mi5Var;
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
        ig9 L;
        AnimatorSet animatorSet;
        jd jdVar;
        int i4;
        az5 az5Var = this.e;
        jd jdVar2 = az5Var.L1;
        t3a t3aVar = az5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - bm.M(26.0f);
        int M2 = bm.M(10.0f);
        int M3 = bm.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof mi5)) {
                jdVar = jdVar2;
            } else {
                jdVar = jdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = op9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = op9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = bm.M(13.0f) + i6;
                if (!this.a) {
                    mi5 mi5Var = this.c;
                    if (childAt == mi5Var) {
                        childAt.setTranslationX(bm.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (mi5Var != null) {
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
                    i6 = op9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = op9.w(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            jdVar2 = jdVar;
        }
        jd jdVar3 = jdVar2;
        int M5 = bm.M(42.0f) + M3;
        final int M6 = bm.M(42.0f) + M2;
        if (az5Var.c2 != null) {
            if (az5Var.W1) {
                d = Math.min(az5Var.i2, M6);
            } else {
                d = 0;
            }
        } else {
            d = k10.d(52.0f, Math.min(az5Var.i2, M6), 0);
        }
        int i8 = az5Var.k2;
        if (az5Var.c2 == null && az5Var.V1.m() > 0) {
            i3 = bm.M(56.0f);
        } else {
            i3 = 0;
        }
        az5Var.k2 = i3;
        if (d != az5Var.e2 || i8 != i3) {
            az5Var.e2 = d;
            if (t3aVar.getAdapter() != null && t3aVar.getAdapter().b() > 0 && (L = t3aVar.L(0)) != null) {
                t3aVar.getAdapter().g(0);
                az5Var.H1.g1(0, L.a.getTop() - t3aVar.getPaddingTop());
                if (t3aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new kf0(this, (byte) 6));
                    ofFloat.setDuration(t3aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(az5Var.i2, M6);
        int i9 = az5Var.a2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new gc4(this, (byte) 25));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > az5Var.i2) {
                bm.f3(new Runnable(this) {
                    public final zy5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        zy5 zy5Var = this.b;
                        switch (b) {
                            case 0:
                                az5 az5Var2 = zy5Var.e;
                                az5Var2.L1.smoothScrollTo(0, i10 - az5Var2.i2);
                                return;
                            default:
                                az5 az5Var3 = zy5Var.e;
                                az5Var3.L1.smoothScrollTo(0, i10 - az5Var3.i2);
                                return;
                        }
                    }
                });
            }
        } else if (jdVar3.getMeasuredHeight() + jdVar3.getScrollY() > M6) {
            bm.f3(new Runnable(this) {
                public final zy5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    zy5 zy5Var = this.b;
                    switch (b) {
                        case 0:
                            az5 az5Var2 = zy5Var.e;
                            az5Var2.L1.smoothScrollTo(0, i10 - az5Var2.i2);
                            return;
                        default:
                            az5 az5Var3 = zy5Var.e;
                            az5Var3.L1.smoothScrollTo(0, i10 - az5Var3.i2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = az5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            az5Var.T1.addListener(new yy5(this, (byte) 0));
            az5Var.T1.start();
            this.a = true;
        }
        if (az5Var.T1 == null) {
            az5Var.a2 = min;
            az5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        t3aVar.setTranslationY(0.0f);
    }
}
