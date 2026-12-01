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
public final class xa9 {
    public final tb9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public xa9(tb9 tb9Var, boolean z) {
        this.a = tb9Var;
        this.e = z;
        tb9Var.setItemsEnterAnimator(this);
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
            tb9 tb9Var = this.a;
            if (i < size) {
                tb9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                tb9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        tb9 tb9Var = this.a;
        int childCount = tb9Var.getChildCount();
        sm4 sm4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = tb9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof sm4)) {
                sm4Var = childAt;
            }
        }
        jc9 layoutManager = tb9Var.getLayoutManager();
        if (sm4Var != null && layoutManager != null) {
            tb9Var.removeView(sm4Var);
            this.c.add(sm4Var);
            tb9Var.addView(sm4Var);
            layoutManager.L(sm4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(sm4Var, View.ALPHA, sm4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new ji8(this, sm4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        m42 m42Var = new m42(this, sm4Var, i, (byte) 3);
        this.h.add(m42Var);
        tb9Var.getViewTreeObserver().addOnPreDrawListener(m42Var);
    }
}
