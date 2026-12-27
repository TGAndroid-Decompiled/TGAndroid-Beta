package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class x7b implements View.OnClickListener {
    public final byte a;
    public final z7b b;

    public x7b(z7b z7bVar, byte b) {
        this.a = b;
        this.b = z7bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        z7b z7bVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.D0(!DictationAsr.M());
                z7bVar.r0();
                return;
            default:
                Activity parentActivity = z7bVar.getParentActivity();
                krd resourceProvider = z7bVar.getResourceProvider();
                int i = ord.H6;
                t1 t1Var = new t1((byte) 10, parentActivity, false);
                t1Var.setOrientation(1);
                t1Var.addView(new u7b(i, resourceProvider, parentActivity), tzg.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = ord.d5;
                textView.setTextColor(ord.u0(i2, resourceProvider));
                textView.setTypeface(an.o());
                textView.setGravity(1);
                textView.setText(qo6.M0(2131744739, null));
                t1Var.addView(textView, tzg.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(ord.u0(ord.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(qo6.M0(2131744740, null));
                t1Var.addView(textView2, tzg.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = ord.u0(i2, resourceProvider);
                t1Var.addView(f7h.a(parentActivity, resourceProvider, 2131232783, u0, qo6.M0(2131744750, null), qo6.M0(2131744749, null)), tzg.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(f7h.a(parentActivity, resourceProvider, 2131232781, u0, qo6.M0(2131744746, null), qo6.M0(2131744745, null)), tzg.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(f7h.a(parentActivity, resourceProvider, 2131232782, u0, qo6.M0(2131744748, null), qo6.M0(2131744747, null)), tzg.t(-1, -2, 7, 32, 0, 32, 16));
                z71 z71Var = new z71(resourceProvider, parentActivity, true);
                z71Var.setRoundRadius(24);
                z71Var.i(geb.k2(qo6.M0(2131743337, null)), false, true);
                z71Var.setOnClickListener(new g5(r1, (byte) 3));
                t1Var.addView(z71Var, tzg.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(t1Var, tzg.e(-1, -2, 1));
                d01 j = g19.j(parentActivity, false, 1, resourceProvider);
                j.Q = frameLayout;
                j.V0 = (byte) 49;
                j.show();
                d01[] d01VarArr = {j};
                j.G(ord.b5);
                return;
        }
    }
}
