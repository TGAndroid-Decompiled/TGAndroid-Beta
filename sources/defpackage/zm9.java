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
public final class zm9 {
    public final un9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public zm9(un9 un9Var, boolean z) {
        this.a = un9Var;
        this.e = z;
        un9Var.setItemsEnterAnimator(this);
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
            un9 un9Var = this.a;
            if (i < size) {
                un9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                un9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        un9 un9Var = this.a;
        int childCount = un9Var.getChildCount();
        nt4 nt4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = un9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof nt4)) {
                nt4Var = childAt;
            }
        }
        go9 layoutManager = un9Var.getLayoutManager();
        if (nt4Var != null && layoutManager != null) {
            un9Var.removeView(nt4Var);
            this.c.add(nt4Var);
            un9Var.addView(nt4Var);
            layoutManager.L(nt4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(nt4Var, View.ALPHA, nt4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new fg8(this, nt4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        b72 b72Var = new b72(this, nt4Var, i, (byte) 3);
        this.h.add(b72Var);
        un9Var.getViewTreeObserver().addOnPreDrawListener(b72Var);
    }
}
