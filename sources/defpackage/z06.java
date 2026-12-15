package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class z06 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final b16 b;

    public z06(b16 b16Var) {
        this.b = b16Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        hh9 V;
        if (this.a) {
            b16 b16Var = this.b;
            View m = b16Var.m(motionEvent);
            y06 y06Var = b16Var.y;
            if (m != null && (V = b16Var.I.V(m)) != null) {
                RecyclerView recyclerView = b16Var.I;
                int f = y06Var.f(recyclerView, V);
                WeakHashMap weakHashMap = vrc.a;
                if ((y06Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = b16Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        b16Var.d = x;
                        b16Var.e = y;
                        b16Var.r = 0.0f;
                        b16Var.n = 0.0f;
                        if (y06Var.l()) {
                            b16Var.q(V, 2);
                        }
                    }
                }
            }
        }
    }
}
