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
public final class zn9 {
    public final uo9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public zn9(uo9 uo9Var, boolean z) {
        this.a = uo9Var;
        this.e = z;
        uo9Var.setItemsEnterAnimator(this);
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
            uo9 uo9Var = this.a;
            if (i < size) {
                uo9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                uo9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        uo9 uo9Var = this.a;
        int childCount = uo9Var.getChildCount();
        pt4 pt4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = uo9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof pt4)) {
                pt4Var = childAt;
            }
        }
        gp9 layoutManager = uo9Var.getLayoutManager();
        if (pt4Var != null && layoutManager != null) {
            uo9Var.removeView(pt4Var);
            this.c.add(pt4Var);
            uo9Var.addView(pt4Var);
            layoutManager.L(pt4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(pt4Var, View.ALPHA, pt4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new fh8(this, pt4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        d72 d72Var = new d72(this, pt4Var, i, (byte) 3);
        this.h.add(d72Var);
        uo9Var.getViewTreeObserver().addOnPreDrawListener(d72Var);
    }
}
