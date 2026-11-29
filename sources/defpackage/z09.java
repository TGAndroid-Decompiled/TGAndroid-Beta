package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.HashMap;
public class z09 extends my0 {
    public final Bitmap l1;
    public final TextView m1;
    public final TextView n1;
    public final TextView o1;
    public final int p1;
    public final t49 q1;
    public boolean r1;
    public int s1;

    public z09(Context context, String str, String str2, String str3, boolean z) {
        super(1, (wqb) null, context, false);
        Bitmap bitmap;
        J();
        this.P = str;
        this.Q = true;
        d51 d51Var = new d51(context, (byte) 4);
        d51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        d51Var.setOutlineProvider(new yj((byte) 12));
        d51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, hm.L(16.0f), 0, 0);
        Bitmap bitmap2 = this.l1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(n44.a, w54.M);
            hashMap.put(n44.c, 0);
            fnb fnbVar = new fnb((byte) 0);
            bitmap = fnbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.p1 = fnbVar.e;
        } catch (Exception e) {
            fd4.g(e, true);
            bitmap = null;
        }
        this.l1 = bitmap;
        d51Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        j28 j28Var = new j28(this, context, d51Var);
        j28Var.addView(d51Var, dve.c(-1.0f, -1));
        j28Var.addView((View) imageView, dve.e(60, 60, 17));
        linearLayout.addView(j28Var, dve.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.m1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, dve.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.n1 = textView2;
        textView2.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        textView2.setText(nd6.M0(2131745144, null));
        textView2.setOnClickListener(new y09(this, context, (byte) 0));
        linearLayout.addView(textView2, dve.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.o1 = textView3;
            textView3.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(nd6.M0(2131745154, null));
            textView3.setOnClickListener(new y09(str2, context, (byte) 1));
            linearLayout.addView(textView3, dve.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.O = scrollView;
    }

    public final void E0() {
        t49 t49Var = this.q1;
        t49Var.setAutoRepeat(true);
        t49Var.f(2131624167, 60, 60, null);
        t49Var.d();
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            int i = brb.Ji;
            int i2 = brb.Fi;
            int v0 = (brb.v0(i2, this.J0) * 17) + (brb.v0(i, this.J0) * 31);
            int i3 = brb.Hi;
            int v02 = (brb.v0(i3, this.J0) * 13) + v0;
            int i4 = brb.i6;
            int v03 = (brb.v0(i4, this.J0) * 7) + v02;
            int i5 = brb.y6;
            int v04 = (brb.v0(i5, this.J0) * 5) + v03;
            int i6 = brb.G6;
            int v05 = (brb.v0(i6, this.J0) * 3) + v04;
            int i7 = brb.h5;
            int v06 = v05 + brb.v0(i7, this.J0);
            if (this.r1 && v06 == this.s1) {
                return;
            }
            this.r1 = true;
            this.s1 = v06;
            TextView textView = this.n1;
            if (textView != null) {
                textView.setTextColor(brb.v0(i, this.J0));
                brb.F1(textView.getBackground(), brb.v0(i2, this.J0), false);
                brb.F1(textView.getBackground(), brb.v0(i3, this.J0), true);
            }
            TextView textView2 = this.o1;
            if (textView2 != null) {
                textView2.setTextColor(brb.v0(i2, this.J0));
                brb.F1(textView2.getBackground(), co2.p(brb.v0(i2, this.J0), Math.min(255, Color.alpha(brb.v0(i4, this.J0)) << 1)), true);
            }
            TextView textView3 = this.m1;
            if (textView3 != null) {
                textView3.setTextColor(brb.v0(i5, this.J0));
            }
            ey0 ey0Var = this.m0;
            if (ey0Var != null) {
                ey0Var.setTextColor(brb.v0(i6, this.J0));
            }
            t0(brb.v0(i7, this.J0));
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void updateColors() {
        int v0 = brb.v0(brb.Ji, this.J0);
        TextView textView = this.n1;
        textView.setTextColor(v0);
        int L = hm.L(24.0f);
        int i = brb.Fi;
        int v02 = brb.v0(i, this.J0);
        int v03 = brb.v0(brb.Hi, this.J0);
        textView.setBackground(brb.i0(L, L, L, L, v02, v03, v03));
        TextView textView2 = this.o1;
        if (textView2 != null) {
            textView2.setTextColor(brb.v0(i, this.J0));
            textView2.setBackground(brb.f0(co2.p(brb.v0(i, this.J0), Math.min(255, Color.alpha(brb.v0(brb.i6, this.J0)) << 1)), 7, -1));
        }
        int i2 = brb.y6;
        int v04 = brb.v0(i2, this.J0);
        TextView textView3 = this.m1;
        textView3.setTextColor(v04);
        textView3.setTextColor(brb.v0(i2, this.J0));
        ey0 ey0Var = this.m0;
        if (ey0Var != null) {
            ey0Var.setTextColor(brb.v0(brb.G6, this.J0));
        }
        t0(brb.v0(brb.h5, this.J0));
    }
}
