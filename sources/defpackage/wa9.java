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
public final class wa9 {
    public final rb9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public wa9(rb9 rb9Var, boolean z) {
        this.a = rb9Var;
        this.e = z;
        rb9Var.setItemsEnterAnimator(this);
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
            rb9 rb9Var = this.a;
            if (i < size) {
                rb9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                rb9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        rb9 rb9Var = this.a;
        int childCount = rb9Var.getChildCount();
        zm4 zm4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = rb9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof zm4)) {
                zm4Var = childAt;
            }
        }
        cc9 layoutManager = rb9Var.getLayoutManager();
        if (zm4Var != null && layoutManager != null) {
            rb9Var.removeView(zm4Var);
            this.c.add(zm4Var);
            rb9Var.addView(zm4Var);
            layoutManager.L(zm4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(zm4Var, View.ALPHA, zm4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new j68(this, zm4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        v32 v32Var = new v32(this, zm4Var, i, (byte) 3);
        this.h.add(v32Var);
        rb9Var.getViewTreeObserver().addOnPreDrawListener(v32Var);
    }
}
