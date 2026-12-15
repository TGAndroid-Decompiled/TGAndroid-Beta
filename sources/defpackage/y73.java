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
public final class y73 extends FrameLayout implements xxb {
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
    public final z73 x;

    public y73(z73 z73Var, Context context) {
        super(context);
        this.x = z73Var;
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
        Drawable mutate = context.getDrawable(2131232699).mutate();
        this.a = mutate;
        int M = bm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = eyb.Ee;
        ayb aybVar = z73Var.t;
        gzb.x(this, mutate, i, aybVar, PorterDuff.Mode.MULTIPLY);
        if (z73Var.z == 2) {
            paint.setColor(hp2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(eyb.u0(eyb.A8, aybVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y73.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        z73 z73Var = this.x;
        kd9 kd9Var = z73Var.n;
        if (z73Var.z != 1 && (kd9Var == null || kd9Var.getDelegate() == null || !kd9Var.getDelegate().y())) {
            return;
        }
        z73Var.m.g0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y73.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            z73 z73Var = this.x;
            if (z73Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(eyb.u0(eyb.A8, z73Var.t));
                invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
