package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class x69 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final y57 d;
    public final cv1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final e79 x;
    public final a79 y;

    public x69(a79 a79Var, Context context, e eVar, View view, boolean z, y57 y57Var, cv1 cv1Var, int i, int i2, boolean z2, float f, float f2, float f3, e79 e79Var) {
        super(context);
        this.y = a79Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = y57Var;
        this.e = cv1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = e79Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x69.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((z69) arrayList.get(i)).a.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((z69) arrayList.get(i)).a.K();
        }
    }
}
