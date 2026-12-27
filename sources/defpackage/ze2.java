package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class ze2 extends FrameLayout implements hrd {
    public final pga a;
    public final RadialProgressView b;
    public final krd c;
    public final gra d;
    public float e;
    public int f;

    public ze2(Context context, krd krdVar) {
        super(context);
        int i;
        this.c = krdVar;
        this.d = new gra(krdVar);
        pga pgaVar = new pga(this, context);
        this.a = pgaVar;
        pgaVar.setWillNotDraw(false);
        addView(pgaVar, tzg.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, krdVar);
        this.b = radialProgressView;
        radialProgressView.setSize(an.M(28.0f));
        if (ord.h1(krdVar)) {
            i = ord.Ea;
        } else {
            i = ord.Tc;
        }
        radialProgressView.setProgressColor(ord.u0(i, krdVar));
        pgaVar.addView(radialProgressView, tzg.e(32, 32, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(44.0f), 1073741824));
    }

    public void setProgressVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        this.a.setVisibility(i);
    }

    @Override
    public final void updateColors() {
        int i;
        krd krdVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (ord.h1(krdVar)) {
                i = ord.Ea;
            } else {
                i = ord.Tc;
            }
            radialProgressView.setProgressColor(ord.u0(i, krdVar));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
