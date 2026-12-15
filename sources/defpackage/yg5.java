package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class yg5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final xg5 e;
    public final cp3 f;
    public final float h;
    public final ah5 n;

    public yg5(ah5 ah5Var, Context context, float f) {
        super(context);
        this.n = ah5Var;
        this.h = f;
        this.e = new xg5(this);
        this.f = new cp3((byte) 14);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = bm.q;
        int i3 = point.x;
        ah5 ah5Var = this.n;
        if (i3 != ah5Var.K || ah5Var.L != point.y) {
            ah5Var.K = i3;
            ah5Var.L = point.y;
            if (ah5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            ah5 ah5Var2 = ah5.f0;
            if (ah5Var2 != null) {
                ah5 ah5Var3 = this.n;
                float f = ah5Var3.M;
                float f2 = ah5Var3.N;
                float f3 = -bm.M(36.0f);
                ah5Var2.s.x = (int) go4.z(point.x - (2.0f * f3), bm.M(105.0f), f, f3);
                ah5Var2.s.y = (int) ((point.y - bm.M(105.0f)) * f2);
                ah5Var2.i();
                yg5 yg5Var = ah5Var2.a;
                if (yg5Var.getParent() != null) {
                    ah5Var2.n.updateViewLayout(yg5Var, ah5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
