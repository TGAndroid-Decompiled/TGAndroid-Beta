package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class w06 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final y06 b;

    public w06(y06 y06Var) {
        this.b = y06Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        eh9 V;
        if (this.a) {
            y06 y06Var = this.b;
            View m = y06Var.m(motionEvent);
            v06 v06Var = y06Var.y;
            if (m != null && (V = y06Var.I.V(m)) != null) {
                RecyclerView recyclerView = y06Var.I;
                int f = v06Var.f(recyclerView, V);
                WeakHashMap weakHashMap = rrc.a;
                if ((v06Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = y06Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        y06Var.d = x;
                        y06Var.e = y;
                        y06Var.r = 0.0f;
                        y06Var.n = 0.0f;
                        if (v06Var.l()) {
                            y06Var.q(V, 2);
                        }
                    }
                }
            }
        }
    }
}
