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
public class z19 extends nx0 {
    public final Bitmap l1;
    public final TextView m1;
    public final TextView n1;
    public final TextView o1;
    public final int p1;
    public final s59 q1;
    public boolean r1;
    public int s1;

    public z19(Context context, String str, String str2, String str3, boolean z) {
        super(1, (trb) null, context, false);
        Bitmap bitmap;
        J();
        this.P = str;
        this.Q = true;
        e41 e41Var = new e41(context, (byte) 4);
        e41Var.setScaleType(ImageView.ScaleType.FIT_XY);
        e41Var.setOutlineProvider(new yi((byte) 12));
        e41Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, hl.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.l1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(u34.a, d54.M);
            hashMap.put(u34.c, 0);
            bob bobVar = new bob((byte) 0);
            bitmap = bobVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.p1 = bobVar.e;
        } catch (Exception e) {
            ed4.g(e, true);
            bitmap = null;
        }
        this.l1 = bitmap;
        e41Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        g38 g38Var = new g38(this, context, e41Var);
        g38Var.addView(e41Var, rwe.c(-1.0f, -1));
        g38Var.addView((View) imageView, rwe.e(60, 60, 17));
        linearLayout.addView(g38Var, rwe.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.m1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, rwe.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.n1 = textView2;
        textView2.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        textView2.setText(xd6.M0(2131745168, null));
        textView2.setOnClickListener(new b19(this, context, (byte) 1));
        linearLayout.addView(textView2, rwe.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.o1 = textView3;
            textView3.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(xd6.M0(2131745178, null));
            textView3.setOnClickListener(new b19(str2, context, (byte) 2));
            linearLayout.addView(textView3, rwe.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.O = scrollView;
    }

    public final void E0() {
        s59 s59Var = this.q1;
        s59Var.setAutoRepeat(true);
        s59Var.f(2131624169, 60, 60, null);
        s59Var.d();
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            int i = xrb.Ji;
            int i2 = xrb.Fi;
            int v0 = (xrb.v0(i2, this.J0) * 17) + (xrb.v0(i, this.J0) * 31);
            int i3 = xrb.Hi;
            int v02 = (xrb.v0(i3, this.J0) * 13) + v0;
            int i4 = xrb.i6;
            int v03 = (xrb.v0(i4, this.J0) * 7) + v02;
            int i5 = xrb.y6;
            int v04 = (xrb.v0(i5, this.J0) * 5) + v03;
            int i6 = xrb.G6;
            int v05 = (xrb.v0(i6, this.J0) * 3) + v04;
            int i7 = xrb.h5;
            int v06 = v05 + xrb.v0(i7, this.J0);
            if (this.r1 && v06 == this.s1) {
                return;
            }
            this.r1 = true;
            this.s1 = v06;
            TextView textView = this.n1;
            if (textView != null) {
                textView.setTextColor(xrb.v0(i, this.J0));
                xrb.F1(textView.getBackground(), xrb.v0(i2, this.J0), false);
                xrb.F1(textView.getBackground(), xrb.v0(i3, this.J0), true);
            }
            TextView textView2 = this.o1;
            if (textView2 != null) {
                textView2.setTextColor(xrb.v0(i2, this.J0));
                xrb.F1(textView2.getBackground(), fn2.o(xrb.v0(i2, this.J0), Math.min(255, Color.alpha(xrb.v0(i4, this.J0)) << 1)), true);
            }
            TextView textView3 = this.m1;
            if (textView3 != null) {
                textView3.setTextColor(xrb.v0(i5, this.J0));
            }
            fx0 fx0Var = this.m0;
            if (fx0Var != null) {
                fx0Var.setTextColor(xrb.v0(i6, this.J0));
            }
            t0(xrb.v0(i7, this.J0));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void updateColors() {
        int v0 = xrb.v0(xrb.Ji, this.J0);
        TextView textView = this.n1;
        textView.setTextColor(v0);
        int M = hl.M(24.0f);
        int i = xrb.Fi;
        int v02 = xrb.v0(i, this.J0);
        int v03 = xrb.v0(xrb.Hi, this.J0);
        textView.setBackground(xrb.i0(M, M, M, M, v02, v03, v03));
        TextView textView2 = this.o1;
        if (textView2 != null) {
            textView2.setTextColor(xrb.v0(i, this.J0));
            textView2.setBackground(xrb.f0(fn2.o(xrb.v0(i, this.J0), Math.min(255, Color.alpha(xrb.v0(xrb.i6, this.J0)) << 1)), 7, -1));
        }
        int i2 = xrb.y6;
        int v04 = xrb.v0(i2, this.J0);
        TextView textView3 = this.m1;
        textView3.setTextColor(v04);
        textView3.setTextColor(xrb.v0(i2, this.J0));
        fx0 fx0Var = this.m0;
        if (fx0Var != null) {
            fx0Var.setTextColor(xrb.v0(xrb.G6, this.J0));
        }
        t0(xrb.v0(xrb.h5, this.J0));
    }
}
