package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class yra implements View.OnClickListener {
    public final byte a;
    public final asa b;

    public yra(asa asaVar, byte b) {
        this.a = b;
        this.b = asaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.D0(!DictationAsr.M());
                asaVar.q0();
                return;
            default:
                Activity parentActivity = asaVar.getParentActivity();
                wue resourceProvider = asaVar.getResourceProvider();
                int i = ave.H6;
                t1 t1Var = new t1((byte) 13, parentActivity, false);
                t1Var.setOrientation(1);
                t1Var.addView(new vra(i, resourceProvider, parentActivity), g2i.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = ave.d5;
                textView.setTextColor(ave.u0(i2, resourceProvider));
                textView.setTypeface(pm.o());
                textView.setGravity(1);
                textView.setText(rf6.M0(2131744704, null));
                t1Var.addView(textView, g2i.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(ave.u0(ave.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(rf6.M0(2131744705, null));
                t1Var.addView(textView2, g2i.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = ave.u0(i2, resourceProvider);
                t1Var.addView(jai.a(parentActivity, resourceProvider, 2131232783, u0, rf6.M0(2131744715, null), rf6.M0(2131744714, null)), g2i.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(jai.a(parentActivity, resourceProvider, 2131232781, u0, rf6.M0(2131744711, null), rf6.M0(2131744710, null)), g2i.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(jai.a(parentActivity, resourceProvider, 2131232782, u0, rf6.M0(2131744713, null), rf6.M0(2131744712, null)), g2i.t(-1, -2, 7, 32, 0, 32, 16));
                k61 k61Var = new k61(resourceProvider, parentActivity, true);
                k61Var.setRoundRadius(24);
                k61Var.i(zxa.l2(rf6.M0(2131743301, null)), false, true);
                k61Var.setOnClickListener(new i5(r1, (byte) 3));
                t1Var.addView(k61Var, g2i.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(t1Var, g2i.e(-1, -2, 1));
                sy0 j = qp8.j(parentActivity, false, 1, resourceProvider);
                j.Q = frameLayout;
                j.V0 = (byte) 49;
                j.show();
                sy0[] sy0VarArr = {j};
                j.F(ave.b5);
                return;
        }
    }
}
