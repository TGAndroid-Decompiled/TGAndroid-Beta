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
public class zf9 extends d01 {
    public final Bitmap k1;
    public final TextView l1;
    public final TextView m1;
    public final TextView n1;
    public final int o1;
    public final tj9 p1;
    public boolean q1;
    public int r1;

    public zf9(Context context, String str, String str2, String str3, boolean z) {
        super(1, (krd) null, context, false);
        Bitmap bitmap;
        D();
        this.R = str;
        this.S = true;
        x61 x61Var = new x61(context, (byte) 5);
        x61Var.setScaleType(ImageView.ScaleType.FIT_XY);
        x61Var.setOutlineProvider(new sk((byte) 10));
        x61Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, an.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.k1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(da4.a, nb4.M);
            hashMap.put(da4.c, 0);
            rnd rndVar = new rnd((byte) 0);
            bitmap = rndVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.o1 = rndVar.e;
        } catch (Exception e) {
            mk4.g(e, true);
            bitmap = null;
        }
        this.k1 = bitmap;
        x61Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.p1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        yf9 yf9Var = new yf9(this, context, x61Var);
        yf9Var.addView(x61Var, tzg.c(-1.0f, -1));
        yf9Var.addView((View) imageView, tzg.e(60, 60, 17));
        linearLayout.addView(yf9Var, tzg.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.l1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, tzg.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        textView2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setText(qo6.M0(2131745004, null));
        textView2.setOnClickListener(new n69(this, context, (byte) 4));
        linearLayout.addView(textView2, tzg.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.n1 = textView3;
            textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(qo6.M0(2131745014, null));
            textView3.setOnClickListener(new n69(str2, context, (byte) 5));
            linearLayout.addView(textView3, tzg.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.Q = scrollView;
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int i = ord.Bi;
            int i2 = ord.xi;
            int u0 = (ord.u0(i2, this.K0) * 17) + (ord.u0(i, this.K0) * 31);
            int i3 = ord.zi;
            int u02 = (ord.u0(i3, this.K0) * 13) + u0;
            int i4 = ord.c6;
            int u03 = (ord.u0(i4, this.K0) * 7) + u02;
            int i5 = ord.s6;
            int u04 = (ord.u0(i5, this.K0) * 5) + u03;
            int i6 = ord.A6;
            int u05 = (ord.u0(i6, this.K0) * 3) + u04;
            int i7 = ord.b5;
            int u06 = u05 + ord.u0(i7, this.K0);
            if (this.q1 && u06 == this.r1) {
                return;
            }
            this.q1 = true;
            this.r1 = u06;
            TextView textView = this.m1;
            if (textView != null) {
                textView.setTextColor(ord.u0(i, this.K0));
                ord.G1(textView.getBackground(), ord.u0(i2, this.K0), false);
                ord.G1(textView.getBackground(), ord.u0(i3, this.K0), true);
            }
            TextView textView2 = this.n1;
            if (textView2 != null) {
                textView2.setTextColor(ord.u0(i2, this.K0));
                ord.G1(textView2.getBackground(), gr2.p(ord.u0(i2, this.K0), Math.min(255, Color.alpha(ord.u0(i4, this.K0)) << 1)), true);
            }
            TextView textView3 = this.l1;
            if (textView3 != null) {
                textView3.setTextColor(ord.u0(i5, this.K0));
            }
            vz0 vz0Var = this.n0;
            if (vz0Var != null) {
                vz0Var.setTextColor(ord.u0(i6, this.K0));
            }
            p0(ord.u0(i7, this.K0));
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = ord.u0(ord.Bi, this.K0);
        TextView textView = this.m1;
        textView.setTextColor(u0);
        int M = an.M(24.0f);
        int i = ord.xi;
        int u02 = ord.u0(i, this.K0);
        int u03 = ord.u0(ord.zi, this.K0);
        textView.setBackground(ord.h0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.n1;
        if (textView2 != null) {
            textView2.setTextColor(ord.u0(i, this.K0));
            textView2.setBackground(ord.d0(gr2.p(ord.u0(i, this.K0), Math.min(255, Color.alpha(ord.u0(ord.c6, this.K0)) << 1)), 7, -1));
        }
        int i2 = ord.s6;
        int u04 = ord.u0(i2, this.K0);
        TextView textView3 = this.l1;
        textView3.setTextColor(u04);
        textView3.setTextColor(ord.u0(i2, this.K0));
        vz0 vz0Var = this.n0;
        if (vz0Var != null) {
            vz0Var.setTextColor(ord.u0(ord.A6, this.K0));
        }
        p0(ord.u0(ord.b5, this.K0));
    }

    public final void z0() {
        tj9 tj9Var = this.p1;
        tj9Var.setAutoRepeat(true);
        tj9Var.f(2131624187, 60, 60, null);
        tj9Var.d();
    }
}
