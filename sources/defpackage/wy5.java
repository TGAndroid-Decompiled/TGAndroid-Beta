package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class wy5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final yy5 b;

    public wy5(yy5 yy5Var) {
        this.b = yy5Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        ef9 U;
        if (this.a) {
            yy5 yy5Var = this.b;
            View m = yy5Var.m(motionEvent);
            vy5 vy5Var = yy5Var.y;
            if (m != null && (U = yy5Var.I.U(m)) != null) {
                RecyclerView recyclerView = yy5Var.I;
                int f = vy5Var.f(recyclerView, U);
                WeakHashMap weakHashMap = gpc.a;
                if ((vy5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = yy5Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        yy5Var.d = x;
                        yy5Var.e = y;
                        yy5Var.r = 0.0f;
                        yy5Var.n = 0.0f;
                        if (vy5Var.l()) {
                            yy5Var.q(U, 2);
                        }
                    }
                }
            }
        }
    }
}
