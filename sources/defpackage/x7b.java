package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
public class x7b extends ih0 {
    public final Matrix H1;
    public final float[] I1;
    Path J1;
    public boolean[] K1;
    public float[] L1;

    public x7b(Context context) {
        super(context, null);
        this.H1 = new Matrix();
        this.I1 = new float[2];
        this.J1 = new Path();
        this.A0 = true;
        this.B0 = true;
        this.e = false;
    }

    @Override
    public y7b h(vm1 vm1Var) {
        return new y7b(vm1Var);
    }

    public final int M(float f, float f2) {
        RectF rectF = this.L0;
        float centerX = rectF.centerX();
        float centerY = rectF.centerY() + cm.M(16.0f);
        if (f >= centerX) {
            if (f2 <= centerY) {
                return 0;
            }
            if (f2 >= centerY) {
                return 1;
            }
        }
        if (f < centerX && f2 >= centerY) {
            return 2;
        }
        return 3;
    }

    @Override
    public float getMinDistance() {
        return 0.1f;
    }

    @Override
    public void k(android.graphics.Canvas r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7b.k(android.graphics.Canvas):void");
    }

    @Override
    public void n(android.graphics.Canvas r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7b.n(android.graphics.Canvas):void");
    }

    @Override
    public void onDraw(Canvas canvas) {
        F();
        k(canvas);
        i(canvas);
        ArrayList arrayList = this.b;
        this.q0 = arrayList.size();
        int i = 0;
        while (true) {
            this.r0 = i;
            int i2 = this.r0;
            if (i2 < this.q0) {
                l(canvas, (zm1) arrayList.get(i2));
                p(canvas, (zm1) arrayList.get(this.r0));
                i = this.r0 + 1;
            } else {
                j(canvas);
                m(canvas);
                o(canvas);
                super.onDraw(canvas);
                return;
            }
        }
    }

    @Override
    public void q(defpackage.zlc r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7b.q(zlc):void");
    }

    @Override
    public final long r(int i, int i2) {
        return 100L;
    }
}
