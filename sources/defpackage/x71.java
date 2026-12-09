package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class x71 extends FrameLayout implements fwb {
    public final kd a;
    public final ho b;
    public final ho c;

    public x71(Context context) {
        super(context);
        kd kdVar = new kd((byte) 6, context, this);
        this.a = kdVar;
        int i = nwb.Di;
        kdVar.setBackground(ewb.f(i, 24.0f));
        kdVar.setImportantForAccessibility(1);
        w7f.b(kdVar, 0.02f, 1.2f);
        if (kh6.a0) {
            TextView textView = new TextView(context);
            textView.setText(kh6.M0(2131752056, null));
            textView.setGravity(17);
            lu2.s(textView, 1, 14.0f);
            lxb.X(textView, nwb.Hi, null);
            kdVar.addView(textView, k1f.e(-2, -1, 17));
        }
        ho hoVar = new ho(true, true, true);
        this.b = hoVar;
        t63 t63Var = t63.h;
        hoVar.n(0.25f, 300L, t63Var);
        hoVar.setCallback(kdVar);
        hoVar.w(bm.M(14.0f));
        hoVar.t(kh6.M0(2131752056, null), true, true);
        hoVar.b = 5;
        hoVar.x(bm.o());
        int i2 = nwb.Hi;
        hoVar.u(nwb.x0(null, i2, false));
        ho hoVar2 = new ho(true, true, true);
        this.c = hoVar2;
        hoVar2.n(0.25f, 300L, t63Var);
        hoVar2.setCallback(kdVar);
        hoVar2.w(bm.M(14.0f));
        hoVar2.x(bm.o());
        hoVar2.u(nwb.v(nwb.x0(null, i, false), nwb.r1(0.7f, nwb.x0(null, i2, false))));
        hoVar2.t("", true, true);
        kdVar.setContentDescription(TextUtils.concat(hoVar.i, "\t", hoVar2.i));
        addView(kdVar, k1f.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = kh6.M0(2131752056, null);
        } else {
            M0 = kh6.M0(2131752008, null);
        }
        ho hoVar = this.b;
        hoVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = bm.j0(j, false, false);
        }
        ho hoVar2 = this.c;
        hoVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        kd kdVar = this.a;
        kdVar.invalidate();
        kdVar.setContentDescription(TextUtils.concat(hoVar.i, "\t", hoVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Di));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        kd kdVar = this.a;
        kdVar.animate().cancel();
        ViewPropertyAnimator animate = kdVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        kdVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            ho hoVar = this.b;
            if (hoVar != null) {
                hoVar.u(nwb.x0(null, nwb.Hi, false));
            }
            ho hoVar2 = this.c;
            if (hoVar2 != null) {
                hoVar2.u(nwb.v(nwb.x0(null, nwb.Di, false), nwb.r1(0.7f, nwb.x0(null, nwb.Hi, false))));
            }
            kd kdVar = this.a;
            if (kdVar != null) {
                kdVar.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
