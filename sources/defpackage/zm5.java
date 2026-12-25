package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class zm5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final ym5 e;
    public final vs3 f;
    public final float h;
    public final bn5 n;

    public zm5(bn5 bn5Var, Context context, float f) {
        super(context);
        this.n = bn5Var;
        this.h = f;
        this.e = new ym5(this);
        this.f = new vs3((byte) 14);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = cn.q;
        int i3 = point.x;
        bn5 bn5Var = this.n;
        if (i3 != bn5Var.N || bn5Var.O != point.y) {
            bn5Var.N = i3;
            bn5Var.O = point.y;
            if (bn5Var.P < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            bn5 bn5Var2 = bn5.i0;
            if (bn5Var2 != null) {
                bn5 bn5Var3 = this.n;
                float f = bn5Var3.P;
                float f2 = bn5Var3.Q;
                float f3 = -cn.M(36.0f);
                bn5Var2.s.x = (int) pl4.z(point.x - (2.0f * f3), cn.M(105.0f), f, f3);
                bn5Var2.s.y = (int) ((point.y - cn.M(105.0f)) * f2);
                bn5Var2.i();
                zm5 zm5Var = bn5Var2.a;
                if (zm5Var.getParent() != null) {
                    bn5Var2.n.updateViewLayout(zm5Var, bn5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
