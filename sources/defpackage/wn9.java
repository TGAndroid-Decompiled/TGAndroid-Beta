package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class wn9 implements View.OnLayoutChangeListener {
    public final zo9 a;
    public final ArrayList b;
    public final boolean c;
    public final xn9 d;
    public final r97 e;

    public wn9(r97 r97Var, zo9 zo9Var, ArrayList arrayList, boolean z, xn9 xn9Var) {
        this.e = r97Var;
        this.a = zo9Var;
        this.b = arrayList;
        this.c = z;
        this.d = xn9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        r97 r97Var = this.e;
        HashMap hashMap = (HashMap) r97Var.k;
        uo9 uo9Var = (uo9) r97Var.e;
        uo9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        uo9Var.I0();
        int childCount = uo9Var.getChildCount();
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
            View childAt = uo9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof ax5) {
                ((ax5) childAt).b(true, false);
            }
            zo9 zo9Var = this.a;
            if (zo9Var != null && (zo9Var.b || r97Var.c)) {
                uo9Var.getClass();
                long c = zo9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof ax5) {
                        ((ax5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    bmf bmfVar = (bmf) r97Var.i;
                    if (bmfVar != null) {
                        bmfVar.d(view2);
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
                uo9Var.addView(view3);
                ((di6) r97Var.f).L(view3);
            }
            if (view3 instanceof ax5) {
                ((ax5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        bmf bmfVar2 = (bmf) r97Var.i;
        if (bmfVar2 != null) {
            bmfVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = uo9Var.getHeight() - i9;
                height = i13 - uo9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = uo9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) r97Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) r97Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        r97Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new o32(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) r97Var.g).addListener(new fh8(this, arrayList2, (byte) 8));
        long j = 300;
        if (r97Var.d) {
            if (z) {
                ((ValueAnimator) r97Var.g).setDuration(150L);
                ((ValueAnimator) r97Var.g).setInterpolator(m93.g);
            } else {
                long measuredHeight = ((i18 / uo9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) r97Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) r97Var.g).setInterpolator(m93.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / uo9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) r97Var.g).setDuration(min);
            ((ValueAnimator) r97Var.g).setInterpolator(m93.h);
        }
        ((ValueAnimator) r97Var.g).start();
    }
}
