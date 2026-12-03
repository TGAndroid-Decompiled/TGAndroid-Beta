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
public final class xn4 implements Runnable {
    public final byte a;
    public final do4 b;

    public xn4(do4 do4Var, byte b) {
        this.a = b;
        this.b = do4Var;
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
        do4 do4Var = this.b;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                ?? ky0Var = new ky0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof osa) {
                    ky0Var.h1 = (osa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout m = wt2.m(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (vl0.i1 * 5.0f));
                int i7 = wtb.n5;
                uub.X(textView, i7, null);
                np8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                int i8 = 5;
                if (of6.a0) {
                    i = 3;
                } else {
                    i = 5;
                }
                textView.setGravity(i | 48);
                if (of6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                m.addView(textView, sye.d(-2, -1.0f, i2 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                e4a e4aVar = new e4a(parentActivity);
                e4aVar.setDelegate(new m17(ky0Var, textView, (byte) 8));
                e4aVar.setReportChanges(true);
                m.addView(e4aVar, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + vl0.k1);
                uub.X(textView2, i7, null);
                np8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                if (of6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView2.setGravity(i3 | 48);
                if (of6.a0) {
                    i4 = 3;
                } else {
                    i4 = 5;
                }
                m.addView(textView2, sye.d(-2, -1.0f, i4 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                e4a e4aVar2 = new e4a(parentActivity);
                e4aVar2.setDelegate(new aj2(ky0Var, textView2, false, (byte) 10));
                e4aVar2.setReportChanges(true);
                m.addView(e4aVar2, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                uub.X(textView3, i7, null);
                np8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                if (of6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                textView3.setGravity(i5 | 48);
                if (of6.a0) {
                    i8 = 3;
                }
                m.addView(textView3, sye.d(-2, -1.0f, i8 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                e4a e4aVar3 = new e4a(parentActivity);
                e4aVar3.setDelegate(new hf9(ky0Var, (byte) 10));
                e4aVar3.setReportChanges(true);
                m.addView(e4aVar3, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                m.addOnLayoutChangeListener(new ul0(e4aVar, e4aVar3, e4aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                ky0Var.N = scrollView;
                ky0Var.show();
                do4Var.c(false);
                return;
            case 1:
                lka.J();
                Context context = do4Var.getContext();
                if (lka.E0) {
                    i6 = 2131751575;
                } else {
                    i6 = 2131751576;
                }
                Toast.makeText(context, of6.M0(i6, null), 0).show();
                return;
            case 2:
                ProfileActivity.m3((Activity) do4Var.getContext(), false);
                return;
            default:
                do4Var.n = true;
                try {
                    do4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
