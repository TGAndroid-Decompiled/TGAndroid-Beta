package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class wm9 implements View.OnLayoutChangeListener {
    public final zn9 a;
    public final ArrayList b;
    public final boolean c;
    public final xm9 d;
    public final c97 e;

    public wm9(c97 c97Var, zn9 zn9Var, ArrayList arrayList, boolean z, xm9 xm9Var) {
        this.e = c97Var;
        this.a = zn9Var;
        this.b = arrayList;
        this.c = z;
        this.d = xm9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        c97 c97Var = this.e;
        HashMap hashMap = (HashMap) c97Var.k;
        un9 un9Var = (un9) c97Var.e;
        un9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        un9Var.I0();
        int childCount = un9Var.getChildCount();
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
            View childAt = un9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof ww5) {
                ((ww5) childAt).b(true, false);
            }
            zn9 zn9Var = this.a;
            if (zn9Var != null && (zn9Var.b || c97Var.c)) {
                un9Var.getClass();
                long c = zn9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof ww5) {
                        ((ww5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    tkf tkfVar = (tkf) c97Var.i;
                    if (tkfVar != null) {
                        tkfVar.d(view2);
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
                un9Var.addView(view3);
                ((bi6) c97Var.f).L(view3);
            }
            if (view3 instanceof ww5) {
                ((ww5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        tkf tkfVar2 = (tkf) c97Var.i;
        if (tkfVar2 != null) {
            tkfVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = un9Var.getHeight() - i9;
                height = i13 - un9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = un9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) c97Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) c97Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        c97Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new m32(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) c97Var.g).addListener(new fg8(this, arrayList2, (byte) 8));
        long j = 300;
        if (c97Var.d) {
            if (z) {
                ((ValueAnimator) c97Var.g).setDuration(150L);
                ((ValueAnimator) c97Var.g).setInterpolator(k93.g);
            } else {
                long measuredHeight = ((i18 / un9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) c97Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) c97Var.g).setInterpolator(k93.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / un9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) c97Var.g).setDuration(min);
            ((ValueAnimator) c97Var.g).setInterpolator(k93.h);
        }
        ((ValueAnimator) c97Var.g).start();
    }
}
