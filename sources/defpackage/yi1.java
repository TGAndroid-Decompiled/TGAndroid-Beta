package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class yi1 extends FrameLayout implements fwb {
    public final iwb a;
    public final dxb b;
    public final ra6 c;
    public final int d;
    public int e;

    public yi1(int i, iwb iwbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = iwbVar;
        dxb dxbVar = new dxb(activity, iwbVar, (byte) 1);
        this.b = dxbVar;
        dxbVar.setPadding(bm.M(6.0f), bm.M(5.0f), bm.M(6.0f), 0);
        dxbVar.setClipToPadding(false);
        dxbVar.setAdapter(new wi1(this, activity, iwbVar, i));
        ra6 ra6Var = new ra6();
        this.c = ra6Var;
        ra6Var.i1(0);
        dxbVar.setLayoutManager(ra6Var);
        addView(dxbVar, k1f.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        oi7 oi7Var = xi7.s1(this.d).H3;
        int i2 = 0;
        if (oi7Var != null) {
            ArrayList arrayList = oi7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((ni7) arrayList.get(i3)).c == i) {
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
        bm.e0(this.b, new y0(this, xi7.s1(this.d).H3, (byte) 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
