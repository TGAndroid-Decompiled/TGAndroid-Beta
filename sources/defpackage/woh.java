package defpackage;

import android.graphics.PorterDuff;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public abstract class woh {
    public static dq4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        dq4 dq4Var = a;
        if (dq4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new yp4(frameLayout, (byte) 2);
                frameLayout.I = new ArrayList();
                bq4 bq4Var = new bq4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                cf3 cf3Var = new cf3(launchActivity, bq4Var);
                ((GestureDetector) cf3Var.b).setIsLongpressEnabled(false);
                p8a p8aVar = new p8a(frameLayout, launchActivity, cf3Var, (byte) 16);
                frameLayout.a = p8aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231042);
                ane.s(imageView, yle.I9, null, PorterDuff.Mode.SRC_IN);
                p8aVar.addView(imageView);
                p8aVar.setVisibility(8);
                frameLayout.addView(p8aVar, euh.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(fj6.M0(2131751569, null));
                textView.setTypeface(nm.o());
                textView.setPadding(nm.M(24.0f), nm.M(19.0f), nm.M(24.0f), nm.M(19.0f));
                linearLayout.addView(textView, euh.o(-1, -2));
                ch9 ch9Var = new ch9(launchActivity, null);
                frameLayout.H = ch9Var;
                ch9Var.setLayoutManager(new xb6());
                ch9Var.setAdapter(new n82(frameLayout, launchActivity, false, (byte) 7));
                ch9Var.setOnItemClickListener(new el4(frameLayout, (byte) 2));
                linearLayout.addView(ch9Var, euh.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, euh.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.y0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                dq4 dq4Var2 = a;
                dq4Var2.a.setVisibility(0);
                sza szaVar = new sza(new pp4(0.0f));
                szaVar.m = oq1.k(1000.0f, 750.0f, 0.75f);
                szaVar.b(new j30(dq4Var2, (byte) 4));
                szaVar.h();
            } else {
                dq4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                apa.t1 = z;
                apa.z();
            }
        }
    }
}
