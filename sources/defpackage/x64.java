package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class x64 extends FrameLayout implements c6c {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final i84 d;

    public x64(i84 i84Var, Context context) {
        super(context);
        this.d = i84Var;
        l7c l7cVar = m7c.a;
        ko koVar = new ko(getContext(), false, false, false);
        koVar.b(0.3f, 250L, i83.h);
        koVar.setTextSize(cm.M(14.0f));
        koVar.setTypeface(cm.o());
        int i = j6c.Bi;
        f6c f6cVar = i84Var.d2;
        m7c.U(koVar, i, f6cVar);
        koVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(b6c.e(i84Var.x(j6c.xi), 8.0f));
        frameLayout.addView(koVar, zdf.e(-1, -2, 17));
        addView(frameLayout, zdf.c(-1.0f, -1));
        d09 d09Var = new d09(f6cVar, getContext(), false);
        d09Var.setIcon(2131624326);
        addView(d09Var, zdf.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(cm.M(6.0f), cm.M(11.0f), cm.M(6.0f), cm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + cm.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int x = this.d.x(j6c.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != j6c.I.o())) {
                this.b = j6c.I.o();
                this.a = x;
                j6c.F1(frameLayout.getBackground(), x, false);
                j6c.F1(frameLayout.getBackground(), b6c.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
