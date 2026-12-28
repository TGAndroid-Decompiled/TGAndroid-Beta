package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
public abstract class y8a extends kf9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final x8a k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final v9a n3;

    public y8a(v9a v9aVar, Context context) {
        super(context, null);
        this.n3 = v9aVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new x8a(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(nm.M(4.0f));
        cke.l(this, 20, aje.c6, this.r2);
    }

    @Override
    public final boolean O0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y8a.O0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y8a.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        if (ep5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override
    public final void n1() {
        if (ep5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v9a v9aVar = this.n3;
        if (this == v9aVar.l0) {
            v9aVar.Z0.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v9a v9aVar = this.n3;
        if (this == v9aVar.l0) {
            v9aVar.Z0.J();
        }
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ep5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
