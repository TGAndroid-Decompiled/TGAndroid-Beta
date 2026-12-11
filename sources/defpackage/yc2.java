package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class yc2 extends FrameLayout implements bwb {
    public final f6a a;
    public final RadialProgressView b;
    public final ewb c;
    public float d;
    public int e;

    public yc2(Context context, ewb ewbVar) {
        super(context);
        int i;
        this.c = ewbVar;
        f6a f6aVar = new f6a(this, context);
        this.a = f6aVar;
        f6aVar.setWillNotDraw(false);
        addView(f6aVar, b1f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, ewbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(am.M(28.0f));
        if (jwb.i1(ewbVar)) {
            i = jwb.Ka;
        } else {
            i = jwb.Zc;
        }
        radialProgressView.setProgressColor(jwb.w0(i, ewbVar));
        f6aVar.addView(radialProgressView, b1f.e(32, 32, 17));
    }

    public final void a(float f, int i) {
        if (this.d != f) {
            invalidate();
        }
        this.d = f;
        this.e = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(44.0f), 1073741824));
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
        ewb ewbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (jwb.i1(ewbVar)) {
                i = jwb.Ka;
            } else {
                i = jwb.Zc;
            }
            radialProgressView.setProgressColor(jwb.w0(i, ewbVar));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
