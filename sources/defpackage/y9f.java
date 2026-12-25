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
public abstract class y9f {
    public static fu4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        fu4 fu4Var = a;
        if (fu4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new au4(frameLayout, (byte) 2);
                frameLayout.I = new ArrayList();
                du4 du4Var = new du4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                jo4 jo4Var = new jo4(launchActivity, du4Var);
                ((GestureDetector) jo4Var.b).setIsLongpressEnabled(false);
                xfa xfaVar = new xfa(frameLayout, launchActivity, jo4Var, (byte) 15);
                frameLayout.a = xfaVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231042);
                f8c.s(imageView, d7c.I9, null, PorterDuff.Mode.SRC_IN);
                xfaVar.addView(imageView);
                xfaVar.setVisibility(8);
                frameLayout.addView(xfaVar, eff.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(uo6.M0(2131751569, null));
                textView.setTypeface(cn.o());
                textView.setPadding(cn.M(24.0f), cn.M(19.0f), cn.M(24.0f), cn.M(19.0f));
                linearLayout.addView(textView, eff.o(-1, -2));
                un9 un9Var = new un9(launchActivity, null);
                frameLayout.H = un9Var;
                un9Var.setLayoutManager(new bi6());
                un9Var.setAdapter(new ra2((fu4) frameLayout, launchActivity));
                un9Var.setOnItemClickListener(new cp4(frameLayout, (byte) 2));
                linearLayout.addView(un9Var, eff.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, eff.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.y0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                fu4 fu4Var2 = a;
                fu4Var2.a.setVisibility(0);
                h8b h8bVar = new h8b(new rt4(0.0f));
                h8bVar.m = bs1.k(1000.0f, 750.0f, 0.75f);
                h8bVar.b(new a40(fu4Var2, (byte) 4));
                h8bVar.h();
            } else {
                fu4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                xwa.t1 = z;
                xwa.z();
            }
        }
    }
}
