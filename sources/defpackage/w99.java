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
public final class w99 {
    public final ra9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public w99(ra9 ra9Var, boolean z) {
        this.a = ra9Var;
        this.e = z;
        ra9Var.setItemsEnterAnimator(this);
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
            ra9 ra9Var = this.a;
            if (i < size) {
                ra9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                ra9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        ra9 ra9Var = this.a;
        int childCount = ra9Var.getChildCount();
        ul4 ul4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ra9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof ul4)) {
                ul4Var = childAt;
            }
        }
        fb9 layoutManager = ra9Var.getLayoutManager();
        if (ul4Var != null && layoutManager != null) {
            ra9Var.removeView(ul4Var);
            this.c.add(ul4Var);
            ra9Var.addView(ul4Var);
            layoutManager.L(ul4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(ul4Var, View.ALPHA, ul4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new fh8(this, ul4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        w32 w32Var = new w32(this, ul4Var, i, (byte) 3);
        this.h.add(w32Var);
        ra9Var.getViewTreeObserver().addOnPreDrawListener(w32Var);
    }
}
