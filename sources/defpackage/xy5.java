package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xy5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public li5 c;
    public boolean d;
    public final yy5 e;

    public xy5(yy5 yy5Var, Context context) {
        super(context);
        this.e = yy5Var;
        this.b = new ArrayList();
    }

    public final void a(li5 li5Var, boolean z) {
        this.d = true;
        yy5 yy5Var = this.e;
        yy5Var.V1.k(li5Var.getUid(), li5Var);
        AnimatorSet animatorSet = yy5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            yy5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            yy5Var.T1 = animatorSet2;
            animatorSet2.addListener(new wy5(this, (byte) 1));
            yy5Var.T1.setDuration(150L);
            yy5Var.T1.setInterpolator(r63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(li5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(li5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(li5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(li5Var);
    }

    public final void b(li5 li5Var) {
        this.d = false;
        yy5 yy5Var = this.e;
        yy5Var.V1.l(li5Var.getUid());
        li5Var.setOnClickListener(null);
        AnimatorSet animatorSet = yy5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            yy5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        yy5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, li5Var, (byte) 28));
        yy5Var.T1.setDuration(150L);
        this.c = li5Var;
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
        zf9 L;
        AnimatorSet animatorSet;
        id idVar;
        int i4;
        yy5 yy5Var = this.e;
        id idVar2 = yy5Var.L1;
        k3a k3aVar = yy5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - am.M(26.0f);
        int M2 = am.M(10.0f);
        int M3 = am.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof li5)) {
                idVar = idVar2;
            } else {
                idVar = idVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = gp9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = gp9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = am.M(13.0f) + i6;
                if (!this.a) {
                    li5 li5Var = this.c;
                    if (childAt == li5Var) {
                        childAt.setTranslationX(am.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (li5Var != null) {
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
                    i6 = gp9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = gp9.w(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            idVar2 = idVar;
        }
        id idVar3 = idVar2;
        int M5 = am.M(42.0f) + M3;
        final int M6 = am.M(42.0f) + M2;
        if (yy5Var.c2 != null) {
            if (yy5Var.W1) {
                d = Math.min(yy5Var.i2, M6);
            } else {
                d = 0;
            }
        } else {
            d = j10.d(52.0f, Math.min(yy5Var.i2, M6), 0);
        }
        int i8 = yy5Var.k2;
        if (yy5Var.c2 == null && yy5Var.V1.m() > 0) {
            i3 = am.M(56.0f);
        } else {
            i3 = 0;
        }
        yy5Var.k2 = i3;
        if (d != yy5Var.e2 || i8 != i3) {
            yy5Var.e2 = d;
            if (k3aVar.getAdapter() != null && k3aVar.getAdapter().b() > 0 && (L = k3aVar.L(0)) != null) {
                k3aVar.getAdapter().g(0);
                yy5Var.H1.g1(0, L.a.getTop() - k3aVar.getPaddingTop());
                if (k3aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new kf0(this, (byte) 6));
                    ofFloat.setDuration(k3aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(yy5Var.i2, M6);
        int i9 = yy5Var.a2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new wc4(this, (byte) 23));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > yy5Var.i2) {
                am.f3(new Runnable(this) {
                    public final xy5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        xy5 xy5Var = this.b;
                        switch (b) {
                            case 0:
                                yy5 yy5Var2 = xy5Var.e;
                                yy5Var2.L1.smoothScrollTo(0, i10 - yy5Var2.i2);
                                return;
                            default:
                                yy5 yy5Var3 = xy5Var.e;
                                yy5Var3.L1.smoothScrollTo(0, i10 - yy5Var3.i2);
                                return;
                        }
                    }
                });
            }
        } else if (idVar3.getMeasuredHeight() + idVar3.getScrollY() > M6) {
            am.f3(new Runnable(this) {
                public final xy5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    xy5 xy5Var = this.b;
                    switch (b) {
                        case 0:
                            yy5 yy5Var2 = xy5Var.e;
                            yy5Var2.L1.smoothScrollTo(0, i10 - yy5Var2.i2);
                            return;
                        default:
                            yy5 yy5Var3 = xy5Var.e;
                            yy5Var3.L1.smoothScrollTo(0, i10 - yy5Var3.i2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = yy5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            yy5Var.T1.addListener(new wy5(this, (byte) 0));
            yy5Var.T1.start();
            this.a = true;
        }
        if (yy5Var.T1 == null) {
            yy5Var.a2 = min;
            yy5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        k3aVar.setTranslationY(0.0f);
    }
}
