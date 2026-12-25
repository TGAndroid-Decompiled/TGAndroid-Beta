package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
public abstract class zha extends un9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final yha k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final xia n3;

    public zha(xia xiaVar, Context context) {
        super(context, null);
        this.n3 = xiaVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new yha(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(cn.M(4.0f));
        f8c.l(this, 20, d7c.c6, this.r2);
    }

    @Override
    public final boolean O0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zha.O0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zha.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        if (yu5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override
    public final void n1() {
        if (yu5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xia xiaVar = this.n3;
        if (this == xiaVar.l0) {
            xiaVar.Z0.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xia xiaVar = this.n3;
        if (this == xiaVar.l0) {
            xiaVar.Z0.J();
        }
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (yu5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
