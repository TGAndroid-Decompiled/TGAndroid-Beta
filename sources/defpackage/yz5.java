package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class yz5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final a06 b;

    public yz5(a06 a06Var) {
        this.b = a06Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        zf9 U;
        if (this.a) {
            a06 a06Var = this.b;
            View m = a06Var.m(motionEvent);
            xz5 xz5Var = a06Var.y;
            if (m != null && (U = a06Var.I.U(m)) != null) {
                RecyclerView recyclerView = a06Var.I;
                int f = xz5Var.f(recyclerView, U);
                WeakHashMap weakHashMap = qpc.a;
                if ((xz5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = a06Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        a06Var.d = x;
                        a06Var.e = y;
                        a06Var.r = 0.0f;
                        a06Var.n = 0.0f;
                        if (xz5Var.l()) {
                            a06Var.q(U, 2);
                        }
                    }
                }
            }
        }
    }
}
