package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class zd9 implements View.OnLayoutChangeListener {
    public final df9 a;
    public final ArrayList b;
    public final boolean c;
    public final ae9 d;
    public final n17 e;

    public zd9(n17 n17Var, df9 df9Var, ArrayList arrayList, boolean z, ae9 ae9Var) {
        this.e = n17Var;
        this.a = df9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ae9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        n17 n17Var = this.e;
        HashMap hashMap = (HashMap) n17Var.k;
        ye9 ye9Var = (ye9) n17Var.e;
        ye9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        ye9Var.G0();
        int childCount = ye9Var.getChildCount();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.b;
            if (i11 >= childCount) {
                break;
            }
            View childAt = ye9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof bq5) {
                ((bq5) childAt).b(true, false);
            }
            df9 df9Var = this.a;
            if (df9Var != null && (df9Var.b || n17Var.c)) {
                ye9Var.getClass();
                long c = df9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof bq5) {
                        ((bq5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    k6f k6fVar = (k6f) n17Var.i;
                    if (k6fVar != null) {
                        k6fVar.d(view2);
                    }
                    int top = childAt.getTop() - view2.getTop();
                    if (top != 0) {
                        i14 = top;
                    }
                    z = true;
                }
            }
            i11++;
        }
        hashMap.clear();
        int size = arrayList.size();
        int i15 = 0;
        int i16 = 0;
        int i17 = Integer.MAX_VALUE;
        while (i16 < size) {
            Object obj = arrayList.get(i16);
            i16++;
            View view3 = (View) obj;
            int bottom = view3.getBottom();
            int top2 = view3.getTop();
            if (bottom > i15) {
                i15 = bottom;
            }
            if (top2 < i17) {
                i17 = top2;
            }
            if (view3.getParent() == null) {
                ye9Var.addView(view3);
                ((pa6) n17Var.f).L(view3);
            }
            if (view3 instanceof bq5) {
                ((bq5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        k6f k6fVar2 = (k6f) n17Var.i;
        if (k6fVar2 != null) {
            k6fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = ye9Var.getHeight() - i9;
                height = i13 - ye9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = ye9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) n17Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) n17Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        n17Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) n17Var.g).addListener(new hj8(this, arrayList2, (byte) 7));
        long j = 300;
        if (n17Var.d) {
            if (z) {
                ((ValueAnimator) n17Var.g).setDuration(150L);
                ((ValueAnimator) n17Var.g).setInterpolator(r63.g);
            } else {
                long measuredHeight = ((i18 / ye9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) n17Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) n17Var.g).setInterpolator(r63.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / ye9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) n17Var.g).setDuration(min);
            ((ValueAnimator) n17Var.g).setInterpolator(r63.h);
        }
        ((ValueAnimator) n17Var.g).start();
    }
}
