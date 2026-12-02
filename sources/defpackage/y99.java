package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class y99 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final t87 d;
    public final bw1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final fa9 x;
    public final ba9 y;

    public y99(ba9 ba9Var, Context context, e eVar, View view, boolean z, t87 t87Var, bw1 bw1Var, int i, int i2, boolean z2, float f, float f2, float f3, fa9 fa9Var) {
        super(context);
        this.y = ba9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = t87Var;
        this.e = bw1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = fa9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y99.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((aa9) arrayList.get(i)).a.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((aa9) arrayList.get(i)).a.K();
        }
    }
}
