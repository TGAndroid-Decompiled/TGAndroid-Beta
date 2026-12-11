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
public abstract class xue {
    public static so4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        so4 so4Var = a;
        if (so4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new no4(frameLayout, (byte) 2);
                frameLayout.F = new ArrayList();
                qo4 qo4Var = new qo4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                dd3 dd3Var = new dd3(launchActivity, qo4Var);
                ((GestureDetector) dd3Var.b).setIsLongpressEnabled(false);
                f6a f6aVar = new f6a(frameLayout, launchActivity, dd3Var, (byte) 15);
                frameLayout.a = f6aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                hxb.s(imageView, jwb.O9, null, PorterDuff.Mode.SRC_IN);
                f6aVar.addView(imageView);
                f6aVar.setVisibility(8);
                frameLayout.addView(f6aVar, b1f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(jh6.M0(2131751605, null));
                textView.setTypeface(am.o());
                textView.setPadding(am.M(24.0f), am.M(19.0f), am.M(24.0f), am.M(19.0f));
                linearLayout.addView(textView, b1f.o(-1, -2));
                ye9 ye9Var = new ye9(launchActivity, null);
                frameLayout.E = ye9Var;
                ye9Var.setLayoutManager(new pa6());
                ye9Var.setAdapter(new t82((so4) frameLayout, launchActivity));
                ye9Var.setOnItemClickListener(new lk4(frameLayout, (byte) 1));
                linearLayout.addView(ye9Var, b1f.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, b1f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                so4 so4Var2 = a;
                so4Var2.a.setVisibility(0);
                zxa zxaVar = new zxa(new eo4(0.0f));
                zxaVar.m = kq1.l(1000.0f, 750.0f, 0.75f);
                zxaVar.b(new p20(so4Var2, (byte) 4));
                zxaVar.h();
            } else {
                so4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                uma.s1 = z;
                uma.x();
            }
        }
    }
}
