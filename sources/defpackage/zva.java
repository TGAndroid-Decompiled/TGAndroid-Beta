package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Dictation.DictationAsr;
public final class zva implements View.OnClickListener {
    public final byte a;
    public final bwa b;

    public zva(bwa bwaVar, byte b) {
        this.a = b;
        this.b = bwaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bwa bwaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.n0(!DictationAsr.A());
                bwaVar.i0();
                return;
            default:
                Activity parentActivity = bwaVar.getParentActivity();
                hvb resourceProvider = bwaVar.getResourceProvider();
                int i = lvb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new wva(i, resourceProvider, parentActivity), j0f.t(-1, 120, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = lvb.j5;
                textView.setTextColor(lvb.v0(i2, resourceProvider));
                textView.setTypeface(pl.o());
                textView.setGravity(1);
                textView.setText(ag6.M0(2131744884, null));
                u1Var.addView(textView, j0f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(lvb.v0(lvb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(ag6.M0(2131744885, null));
                u1Var.addView(textView2, j0f.t(-1, -2, 1, 32, 0, 32, 25));
                int v0 = lvb.v0(i2, resourceProvider);
                u1Var.addView(q7f.a(parentActivity, resourceProvider, 2131232775, v0, ag6.M0(2131744895, null), ag6.M0(2131744894, null)), j0f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(q7f.a(parentActivity, resourceProvider, 2131232773, v0, ag6.M0(2131744891, null), ag6.M0(2131744890, null)), j0f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(q7f.a(parentActivity, resourceProvider, 2131232774, v0, ag6.M0(2131744893, null), ag6.M0(2131744892, null)), j0f.t(-1, -2, 7, 32, 0, 32, 16));
                b61 b61Var = new b61(resourceProvider, parentActivity, true);
                b61Var.setRoundRadius(24);
                b61Var.i(d2b.f2(ag6.M0(2131743484, null)), false, true);
                b61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(b61Var, j0f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, j0f.e(-1, -2, 1));
                ly0 i3 = xq8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                ly0[] ly0VarArr = {i3};
                i3.H(lvb.h5);
                return;
        }
    }
}
