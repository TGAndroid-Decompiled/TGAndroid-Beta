package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class z99 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final u87 d;
    public final cw1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final ga9 x;
    public final ca9 y;

    public z99(ca9 ca9Var, Context context, e eVar, View view, boolean z, u87 u87Var, cw1 cw1Var, int i, int i2, boolean z2, float f, float f2, float f3, ga9 ga9Var) {
        super(context);
        this.y = ca9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = u87Var;
        this.e = cw1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = ga9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z99.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((ba9) arrayList.get(i)).a.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((ba9) arrayList.get(i)).a.K();
        }
    }
}
