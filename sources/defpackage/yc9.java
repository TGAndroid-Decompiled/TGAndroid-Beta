package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class yc9 {
    public final td9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public yc9(td9 td9Var, boolean z) {
        this.a = td9Var;
        this.e = z;
        td9Var.setItemsEnterAnimator(this);
    }

    public final void a() {
        ArrayList arrayList = this.g;
        int i = 0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                ((AnimatorSet) arrayList2.get(i2)).end();
                ((AnimatorSet) arrayList2.get(i2)).cancel();
            }
        }
        arrayList.clear();
        while (true) {
            ArrayList arrayList3 = this.h;
            int size = arrayList3.size();
            td9 td9Var = this.a;
            if (i < size) {
                td9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                td9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        td9 td9Var = this.a;
        int childCount = td9Var.getChildCount();
        vn4 vn4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = td9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof vn4)) {
                vn4Var = childAt;
            }
        }
        fe9 layoutManager = td9Var.getLayoutManager();
        if (vn4Var != null && layoutManager != null) {
            td9Var.removeView(vn4Var);
            this.c.add(vn4Var);
            td9Var.addView(vn4Var);
            layoutManager.L(vn4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(vn4Var, View.ALPHA, vn4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new ik8(this, vn4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        z42 z42Var = new z42(this, vn4Var, i, (byte) 3);
        this.h.add(z42Var);
        td9Var.getViewTreeObserver().addOnPreDrawListener(z42Var);
    }
}
