package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class x71 extends FrameLayout implements bwb {
    public final jd a;
    public final ho b;
    public final ho c;

    public x71(Context context) {
        super(context);
        jd jdVar = new jd((byte) 6, context, this);
        this.a = jdVar;
        int i = jwb.Di;
        jdVar.setBackground(awb.f(i, 24.0f));
        jdVar.setImportantForAccessibility(1);
        n7f.b(jdVar, 0.02f, 1.2f);
        if (jh6.a0) {
            TextView textView = new TextView(context);
            textView.setText(jh6.M0(2131752057, null));
            textView.setGravity(17);
            ku2.s(textView, 1, 14.0f);
            hxb.X(textView, jwb.Hi, null);
            jdVar.addView(textView, b1f.e(-2, -1, 17));
        }
        ho hoVar = new ho(true, true, true);
        this.b = hoVar;
        r63 r63Var = r63.h;
        hoVar.n(0.25f, 300L, r63Var);
        hoVar.setCallback(jdVar);
        hoVar.w(am.M(14.0f));
        hoVar.t(jh6.M0(2131752057, null), true, true);
        hoVar.b = 5;
        hoVar.x(am.o());
        int i2 = jwb.Hi;
        hoVar.u(jwb.x0(null, i2, false));
        ho hoVar2 = new ho(true, true, true);
        this.c = hoVar2;
        hoVar2.n(0.25f, 300L, r63Var);
        hoVar2.setCallback(jdVar);
        hoVar2.w(am.M(14.0f));
        hoVar2.x(am.o());
        hoVar2.u(jwb.v(jwb.x0(null, i, false), jwb.r1(0.7f, jwb.x0(null, i2, false))));
        hoVar2.t("", true, true);
        jdVar.setContentDescription(TextUtils.concat(hoVar.i, "\t", hoVar2.i));
        addView(jdVar, b1f.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = jh6.M0(2131752057, null);
        } else {
            M0 = jh6.M0(2131752009, null);
        }
        ho hoVar = this.b;
        hoVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = am.j0(j, false, false);
        }
        ho hoVar2 = this.c;
        hoVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        jd jdVar = this.a;
        jdVar.invalidate();
        jdVar.setContentDescription(TextUtils.concat(hoVar.i, "\t", hoVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Di));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        jd jdVar = this.a;
        jdVar.animate().cancel();
        ViewPropertyAnimator animate = jdVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        jdVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            ho hoVar = this.b;
            if (hoVar != null) {
                hoVar.u(jwb.x0(null, jwb.Hi, false));
            }
            ho hoVar2 = this.c;
            if (hoVar2 != null) {
                hoVar2.u(jwb.v(jwb.x0(null, jwb.Di, false), jwb.r1(0.7f, jwb.x0(null, jwb.Hi, false))));
            }
            jd jdVar = this.a;
            if (jdVar != null) {
                jdVar.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
