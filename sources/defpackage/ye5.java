package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class ye5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final xe5 e;
    public final no3 f;
    public final float h;
    public final af5 n;

    public ye5(af5 af5Var, Context context, float f) {
        super(context);
        this.n = af5Var;
        this.h = f;
        this.e = new xe5(this);
        this.f = new no3((byte) 15);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = ul.q;
        int i3 = point.x;
        af5 af5Var = this.n;
        if (i3 != af5Var.K || af5Var.L != point.y) {
            af5Var.K = i3;
            af5Var.L = point.y;
            if (af5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            af5 af5Var2 = af5.f0;
            if (af5Var2 != null) {
                af5 af5Var3 = this.n;
                float f = af5Var3.M;
                float f2 = af5Var3.N;
                float f3 = -ul.M(36.0f);
                af5Var2.s.x = (int) xg4.A(point.x - (2.0f * f3), ul.M(105.0f), f, f3);
                af5Var2.s.y = (int) ((point.y - ul.M(105.0f)) * f2);
                af5Var2.i();
                ye5 ye5Var = af5Var2.a;
                if (ye5Var.getParent() != null) {
                    af5Var2.n.updateViewLayout(ye5Var, af5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
