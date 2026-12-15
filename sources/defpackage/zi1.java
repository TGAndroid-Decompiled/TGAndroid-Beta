package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class zi1 extends FrameLayout implements zxb {
    public final cyb a;
    public final wyb b;
    public final qb6 c;
    public final int d;
    public int e;

    public zi1(int i, cyb cybVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = cybVar;
        wyb wybVar = new wyb(activity, cybVar, (byte) 1);
        this.b = wybVar;
        wybVar.setPadding(bm.M(6.0f), bm.M(5.0f), bm.M(6.0f), 0);
        wybVar.setClipToPadding(false);
        wybVar.setAdapter(new xi1(this, activity, cybVar, i));
        qb6 qb6Var = new qb6();
        this.c = qb6Var;
        qb6Var.i1(0);
        wybVar.setLayoutManager(qb6Var);
        addView(wybVar, l3f.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        ej7 ej7Var = oj7.s1(this.d).H3;
        int i2 = 0;
        if (ej7Var != null) {
            ArrayList arrayList = ej7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((dj7) arrayList.get(i3)).c == i) {
                    i2 = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (i2 != this.e) {
            this.e = i2;
            if (!z) {
                this.c.g1(i2, (bm.q.x - bm.M(56.0f)) / 2);
            }
            bm.e0(this.b, new va((byte) 1, this, z));
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            ViewParent parent = getParent();
            boolean z = true;
            if (!canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                z = false;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        bm.e0(this.b, new y0(this, oj7.s1(this.d).H3, (byte) 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
