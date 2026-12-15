package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class zi1 extends FrameLayout implements oxb {
    public final rxb a;
    public final lyb b;
    public final lb6 c;
    public final int d;
    public int e;

    public zi1(int i, rxb rxbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = rxbVar;
        lyb lybVar = new lyb(activity, rxbVar, (byte) 1);
        this.b = lybVar;
        lybVar.setPadding(bm.M(6.0f), bm.M(5.0f), bm.M(6.0f), 0);
        lybVar.setClipToPadding(false);
        lybVar.setAdapter(new xi1(this, activity, rxbVar, i));
        lb6 lb6Var = new lb6();
        this.c = lb6Var;
        lb6Var.i1(0);
        lybVar.setLayoutManager(lb6Var);
        addView(lybVar, x2f.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        yi7 yi7Var = ij7.s1(this.d).H3;
        int i2 = 0;
        if (yi7Var != null) {
            ArrayList arrayList = yi7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((xi7) arrayList.get(i3)).c == i) {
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
        bm.e0(this.b, new y0(this, ij7.s1(this.d).H3, (byte) 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
