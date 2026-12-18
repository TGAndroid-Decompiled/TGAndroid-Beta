package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class wl5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final vl5 e;
    public final ur3 f;
    public final float h;
    public final yl5 n;

    public wl5(yl5 yl5Var, Context context, float f) {
        super(context);
        this.n = yl5Var;
        this.h = f;
        this.e = new vl5(this);
        this.f = new ur3((byte) 14);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = cm.q;
        int i3 = point.x;
        yl5 yl5Var = this.n;
        if (i3 != yl5Var.N || yl5Var.O != point.y) {
            yl5Var.N = i3;
            yl5Var.O = point.y;
            if (yl5Var.P < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            yl5 yl5Var2 = yl5.i0;
            if (yl5Var2 != null) {
                yl5 yl5Var3 = this.n;
                float f = yl5Var3.P;
                float f2 = yl5Var3.Q;
                float f3 = -cm.M(36.0f);
                yl5Var2.s.x = (int) nk4.z(point.x - (2.0f * f3), cm.M(105.0f), f, f3);
                yl5Var2.s.y = (int) ((point.y - cm.M(105.0f)) * f2);
                yl5Var2.i();
                wl5 wl5Var = yl5Var2.a;
                if (wl5Var.getParent() != null) {
                    yl5Var2.n.updateViewLayout(wl5Var, yl5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
