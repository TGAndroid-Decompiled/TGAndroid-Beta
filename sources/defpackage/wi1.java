package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class wi1 extends FrameLayout implements bwb {
    public final ewb a;
    public final zwb b;
    public final pa6 c;
    public final int d;
    public int e;

    public wi1(int i, ewb ewbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = ewbVar;
        zwb zwbVar = new zwb(activity, ewbVar, (byte) 1);
        this.b = zwbVar;
        zwbVar.setPadding(am.M(6.0f), am.M(5.0f), am.M(6.0f), 0);
        zwbVar.setClipToPadding(false);
        zwbVar.setAdapter(new ui1(this, activity, ewbVar, i));
        pa6 pa6Var = new pa6();
        this.c = pa6Var;
        pa6Var.i1(0);
        zwbVar.setLayoutManager(pa6Var);
        addView(zwbVar, b1f.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        bi7 bi7Var = li7.s1(this.d).H3;
        int i2 = 0;
        if (bi7Var != null) {
            ArrayList arrayList = bi7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((ai7) arrayList.get(i3)).c == i) {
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
                this.c.g1(i2, (am.q.x - am.M(56.0f)) / 2);
            }
            am.e0(this.b, new ua((byte) 1, this, z));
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
        am.e0(this.b, new y0(this, li7.s1(this.d).H3, (byte) 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
