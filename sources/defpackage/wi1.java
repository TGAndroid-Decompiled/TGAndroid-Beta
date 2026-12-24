package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class wi1 extends FrameLayout implements h0c {
    public final k0c a;
    public final f1c b;
    public final cc6 c;
    public final int d;
    public int e;

    public wi1(int i, k0c k0cVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = k0cVar;
        f1c f1cVar = new f1c(activity, k0cVar, (byte) 1);
        this.b = f1cVar;
        f1cVar.setPadding(bm.M(6.0f), bm.M(5.0f), bm.M(6.0f), 0);
        f1cVar.setClipToPadding(false);
        f1cVar.setAdapter(new ui1(this, activity, k0cVar, i));
        cc6 cc6Var = new cc6();
        this.c = cc6Var;
        cc6Var.i1(0);
        f1cVar.setLayoutManager(cc6Var);
        addView(f1cVar, n6f.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        gk7 gk7Var = pk7.u1(this.d).H3;
        int i2 = 0;
        if (gk7Var != null) {
            ArrayList arrayList = gk7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((fk7) arrayList.get(i3)).c == i) {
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
        bm.e0(this.b, new y0(this, pk7.u1(this.d).H3, (byte) 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
