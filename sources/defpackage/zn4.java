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
public final class zn4 implements Runnable {
    public final byte a;
    public final fo4 b;

    public zn4(fo4 fo4Var, byte b) {
        this.a = b;
        this.b = fo4Var;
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
        fo4 fo4Var = this.b;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                ?? ly0Var = new ly0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof psa) {
                    ly0Var.h1 = (psa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout l = zt2.l(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (wl0.i1 * 5.0f));
                int i7 = wtb.n5;
                uub.X(textView, i7, null);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                int i8 = 5;
                if (qf6.a0) {
                    i = 3;
                } else {
                    i = 5;
                }
                textView.setGravity(i | 48);
                if (qf6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                l.addView(textView, sye.d(-2, -1.0f, i2 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar = new f4a(parentActivity);
                f4aVar.setDelegate(new o17(ly0Var, textView, (byte) 8));
                f4aVar.setReportChanges(true);
                l.addView(f4aVar, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + wl0.k1);
                uub.X(textView2, i7, null);
                op8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                if (qf6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView2.setGravity(i3 | 48);
                if (qf6.a0) {
                    i4 = 3;
                } else {
                    i4 = 5;
                }
                l.addView(textView2, sye.d(-2, -1.0f, i4 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar2 = new f4a(parentActivity);
                f4aVar2.setDelegate(new bj2(ly0Var, textView2, false, (byte) 10));
                f4aVar2.setReportChanges(true);
                l.addView(f4aVar2, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                uub.X(textView3, i7, null);
                op8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                if (qf6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                textView3.setGravity(i5 | 48);
                if (qf6.a0) {
                    i8 = 3;
                }
                l.addView(textView3, sye.d(-2, -1.0f, i8 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar3 = new f4a(parentActivity);
                f4aVar3.setDelegate(new if9(ly0Var, (byte) 10));
                f4aVar3.setReportChanges(true);
                l.addView(f4aVar3, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                l.addOnLayoutChangeListener(new vl0(f4aVar, f4aVar3, f4aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                ly0Var.N = scrollView;
                ly0Var.show();
                fo4Var.c(false);
                return;
            case 1:
                mka.J();
                Context context = fo4Var.getContext();
                if (mka.E0) {
                    i6 = 2131751575;
                } else {
                    i6 = 2131751576;
                }
                Toast.makeText(context, qf6.M0(i6, null), 0).show();
                return;
            case 2:
                ProfileActivity.m3((Activity) fo4Var.getContext(), false);
                return;
            default:
                fo4Var.n = true;
                try {
                    fo4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
