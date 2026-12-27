package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.HashSet;
public final class w93 extends FrameLayout implements hrd {
    public final Drawable a;
    public final Rect b;
    public final Paint c;
    public final int[] d;
    public final HashMap e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    private final Path w;
    public final x93 x;

    public w93(x93 x93Var, Context context) {
        super(context);
        this.x = x93Var;
        Rect rect = new Rect();
        this.b = rect;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new int[4];
        this.e = new HashMap();
        this.f = 0.0f;
        this.h = 0.0f;
        this.n = 1.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.w = new Path();
        Drawable mutate = context.getDrawable(2131232704).mutate();
        this.a = mutate;
        int M = an.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = ord.Ee;
        krd krdVar = x93Var.t;
        qsd.x(this, mutate, i, krdVar, PorterDuff.Mode.MULTIPLY);
        if (x93Var.z == 2) {
            paint.setColor(gr2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(ord.u0(ord.A8, krdVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w93.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        x93 x93Var = this.x;
        vl9 vl9Var = x93Var.n;
        if (x93Var.z != 1 && (vl9Var == null || vl9Var.getDelegate() == null || !vl9Var.getDelegate().F0())) {
            return;
        }
        x93Var.m.j0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w93.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            x93 x93Var = this.x;
            if (x93Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(ord.u0(ord.A8, x93Var.t));
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
