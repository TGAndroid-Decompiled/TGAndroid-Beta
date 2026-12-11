package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class xwa implements View.OnClickListener {
    public final byte a;
    public final zwa b;

    public xwa(zwa zwaVar, byte b) {
        this.a = b;
        this.b = zwaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zwa zwaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.n0(!DictationAsr.A());
                zwaVar.j0();
                return;
            default:
                Activity parentActivity = zwaVar.getParentActivity();
                ewb resourceProvider = zwaVar.getResourceProvider();
                int i = jwb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new uwa(i, resourceProvider, parentActivity), b1f.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = jwb.j5;
                textView.setTextColor(jwb.w0(i2, resourceProvider));
                textView.setTypeface(am.o());
                textView.setGravity(1);
                textView.setText(jh6.M0(2131744862, null));
                u1Var.addView(textView, b1f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(jwb.w0(jwb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(jh6.M0(2131744863, null));
                u1Var.addView(textView2, b1f.t(-1, -2, 1, 32, 0, 32, 25));
                int w0 = jwb.w0(i2, resourceProvider);
                u1Var.addView(i8f.a(parentActivity, resourceProvider, 2131232778, w0, jh6.M0(2131744873, null), jh6.M0(2131744872, null)), b1f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(i8f.a(parentActivity, resourceProvider, 2131232776, w0, jh6.M0(2131744869, null), jh6.M0(2131744868, null)), b1f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(i8f.a(parentActivity, resourceProvider, 2131232777, w0, jh6.M0(2131744871, null), jh6.M0(2131744870, null)), b1f.t(-1, -2, 7, 32, 0, 32, 16));
                l61 l61Var = new l61(resourceProvider, parentActivity, true);
                l61Var.setRoundRadius(24);
                l61Var.i(d3b.h2(jh6.M0(2131743462, null)), false, true);
                l61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(l61Var, b1f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, b1f.e(-1, -2, 1));
                vy0 i3 = zr8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                vy0[] vy0VarArr = {i3};
                i3.H(jwb.h5);
                return;
        }
    }
}
