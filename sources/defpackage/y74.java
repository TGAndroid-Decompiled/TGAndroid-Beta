package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class y74 extends FrameLayout implements hrd {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final j94 d;

    public y74(j94 j94Var, Context context) {
        super(context);
        this.d = j94Var;
        psd psdVar = qsd.a;
        ip ipVar = new ip(getContext(), false, false, false);
        ipVar.b(0.3f, 250L, d93.h);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.o());
        int i = ord.Bi;
        krd krdVar = j94Var.d2;
        qsd.U(ipVar, i, krdVar);
        ipVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(grd.e(j94Var.x(ord.xi), 8.0f));
        frameLayout.addView(ipVar, tzg.e(-1, -2, 17));
        addView(frameLayout, tzg.c(-1.0f, -1));
        n19 n19Var = new n19(krdVar, getContext(), false);
        n19Var.setIcon(2131624327);
        addView(n19Var, tzg.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(an.M(6.0f), an.M(11.0f), an.M(6.0f), an.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + an.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int x = this.d.x(ord.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != ord.I.o())) {
                this.b = ord.I.o();
                this.a = x;
                ord.G1(frameLayout.getBackground(), x, false);
                ord.G1(frameLayout.getBackground(), grd.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
