package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class vwa implements View.OnClickListener {
    public final byte a;
    public final xwa b;

    public vwa(xwa xwaVar, byte b) {
        this.a = b;
        this.b = xwaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xwa xwaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.D0(!DictationAsr.M());
                xwaVar.r0();
                return;
            default:
                Activity parentActivity = xwaVar.getParentActivity();
                wie resourceProvider = xwaVar.getResourceProvider();
                int i = aje.H6;
                t1 t1Var = new t1((byte) 13, parentActivity, false);
                t1Var.setOrientation(1);
                t1Var.addView(new swa(i, resourceProvider, parentActivity), nqh.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = aje.d5;
                textView.setTextColor(aje.u0(i2, resourceProvider));
                textView.setTypeface(nm.o());
                textView.setGravity(1);
                textView.setText(ki6.M0(2131744739, null));
                t1Var.addView(textView, nqh.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(aje.u0(aje.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(ki6.M0(2131744740, null));
                t1Var.addView(textView2, nqh.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = aje.u0(i2, resourceProvider);
                t1Var.addView(wxh.a(parentActivity, resourceProvider, 2131232783, u0, ki6.M0(2131744750, null), ki6.M0(2131744749, null)), nqh.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(wxh.a(parentActivity, resourceProvider, 2131232781, u0, ki6.M0(2131744746, null), ki6.M0(2131744745, null)), nqh.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(wxh.a(parentActivity, resourceProvider, 2131232782, u0, ki6.M0(2131744748, null), ki6.M0(2131744747, null)), nqh.t(-1, -2, 7, 32, 0, 32, 16));
                v61 v61Var = new v61(resourceProvider, parentActivity, true);
                v61Var.setRoundRadius(24);
                v61Var.i(c3b.k2(ki6.M0(2131743337, null)), false, true);
                v61Var.setOnClickListener(new g5(r1, (byte) 3));
                t1Var.addView(v61Var, nqh.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(t1Var, nqh.e(-1, -2, 1));
                dz0 j = vs8.j(parentActivity, false, 1, resourceProvider);
                j.Q = frameLayout;
                j.V0 = (byte) 49;
                j.show();
                dz0[] dz0VarArr = {j};
                j.F(aje.b5);
                return;
        }
    }
}
