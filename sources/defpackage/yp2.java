package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class yp2 extends FrameLayout {
    public a a;
    public final xz1 b;
    public final FrameLayout c;
    public qec d;
    public boolean e;
    public final aq2 f;

    public yp2(aq2 aq2Var, Context context) {
        super(context);
        this.f = aq2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, rxe.e(-1, -1, 119));
        xz1 xz1Var = new xz1(getContext());
        this.b = xz1Var;
        xz1Var.setupColorKey(zsb.a7);
        xz1Var.setFadeZoneBottom(gl.M(72.0f) + gl.n);
        xz1Var.setFadeHeightBottom(gl.M(24.0f));
        xz1Var.setFadeZoneTop(gl.M(64.0f) + gl.m);
        xz1Var.a.b(-gl.M(20.0f), false);
        frameLayout.addView(xz1Var, rxe.g());
    }

    public final void a() {
        this.d.j(new tp2(this, (byte) 1));
        xp2 xp2Var = new xp2(this);
        xp2Var.n(350L);
        xp2Var.o(q53.h);
        xp2Var.C = false;
        xp2Var.m = false;
        this.d.setItemAnimator(xp2Var);
    }

    public float b() {
        float f = gl.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            vc9 U = this.d.U(childAt);
            if (U != null) {
                cdc G = this.d.g3.G(U.b());
                if (G != null && G.d != 99) {
                    f = Math.min(childAt.getY() + this.c.getPaddingTop(), f);
                }
            }
        }
        return f;
    }

    public void c() {
        float b = b();
        a aVar = this.a;
        if (aVar != null) {
            aVar.setTranslationY(Math.max(gl.m, b));
        }
    }
}
