package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class yn4 implements Runnable {
    public final byte a;
    public final eo4 b;

    public yn4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b = this.a;
        eo4 eo4Var = this.b;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                ?? ky0Var = new ky0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof psa) {
                    ky0Var.h1 = (psa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout m = wt2.m(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (vl0.i1 * 5.0f));
                int i7 = xtb.n5;
                vub.X(textView, i7, null);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                int i8 = 5;
                if (pf6.a0) {
                    i = 3;
                } else {
                    i = 5;
                }
                textView.setGravity(i | 48);
                if (pf6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                m.addView(textView, tye.d(-2, -1.0f, i2 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar = new f4a(parentActivity);
                f4aVar.setDelegate(new n17(ky0Var, textView, (byte) 8));
                f4aVar.setReportChanges(true);
                m.addView(f4aVar, tye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + vl0.k1);
                vub.X(textView2, i7, null);
                op8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                if (pf6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView2.setGravity(i3 | 48);
                if (pf6.a0) {
                    i4 = 3;
                } else {
                    i4 = 5;
                }
                m.addView(textView2, tye.d(-2, -1.0f, i4 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar2 = new f4a(parentActivity);
                f4aVar2.setDelegate(new aj2(ky0Var, textView2, false, (byte) 10));
                f4aVar2.setReportChanges(true);
                m.addView(f4aVar2, tye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                vub.X(textView3, i7, null);
                op8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                if (pf6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                textView3.setGravity(i5 | 48);
                if (pf6.a0) {
                    i8 = 3;
                }
                m.addView(textView3, tye.d(-2, -1.0f, i8 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar3 = new f4a(parentActivity);
                f4aVar3.setDelegate(new if9(ky0Var, (byte) 10));
                f4aVar3.setReportChanges(true);
                m.addView(f4aVar3, tye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                m.addOnLayoutChangeListener(new ul0(f4aVar, f4aVar3, f4aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                ky0Var.N = scrollView;
                ky0Var.show();
                eo4Var.c(false);
                return;
            case 1:
                mka.J();
                Context context = eo4Var.getContext();
                if (mka.E0) {
                    i6 = 2131751575;
                } else {
                    i6 = 2131751576;
                }
                Toast.makeText(context, pf6.M0(i6, null), 0).show();
                return;
            case 2:
                ProfileActivity.m3((Activity) eo4Var.getContext(), false);
                return;
            default:
                eo4Var.n = true;
                try {
                    eo4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
