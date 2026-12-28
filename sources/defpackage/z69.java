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
public class z69 extends dz0 {
    public final Bitmap k1;
    public final TextView l1;
    public final TextView m1;
    public final TextView n1;
    public final int o1;
    public final sa9 p1;
    public boolean q1;
    public int r1;

    public z69(Context context, String str, String str2, String str3, boolean z) {
        super(1, (wie) null, context, false);
        Bitmap bitmap;
        D();
        this.R = str;
        this.S = true;
        u51 u51Var = new u51(context, (byte) 5);
        u51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        u51Var.setOutlineProvider(new hk((byte) 11));
        u51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, nm.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.k1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(n64.a, x74.M);
            hashMap.put(n64.c, 0);
            efe efeVar = new efe((byte) 0);
            bitmap = efeVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.o1 = efeVar.e;
        } catch (Exception e) {
            tg4.g(e, true);
            bitmap = null;
        }
        this.k1 = bitmap;
        u51Var.setImageBitmap(bitmap);
        ?? imageView = new ImageView(context);
        this.p1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        y69 y69Var = new y69(this, context, u51Var);
        y69Var.addView(u51Var, nqh.c(-1.0f, -1));
        y69Var.addView((View) imageView, nqh.e(60, 60, 17));
        linearLayout.addView(y69Var, nqh.t(220, 220, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.l1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, nqh.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        textView2.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setText(ki6.M0(2131745004, null));
        textView2.setOnClickListener(new zx8(this, context, (byte) 4));
        linearLayout.addView(textView2, nqh.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.n1 = textView3;
            textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(ki6.M0(2131745014, null));
            textView3.setOnClickListener(new zx8(str2, context, (byte) 5));
            linearLayout.addView(textView3, nqh.t(-1, 48, 80, 16, 3, 16, 16));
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
            int i = aje.Bi;
            int i2 = aje.xi;
            int u0 = (aje.u0(i2, this.K0) * 17) + (aje.u0(i, this.K0) * 31);
            int i3 = aje.zi;
            int u02 = (aje.u0(i3, this.K0) * 13) + u0;
            int i4 = aje.c6;
            int u03 = (aje.u0(i4, this.K0) * 7) + u02;
            int i5 = aje.s6;
            int u04 = (aje.u0(i5, this.K0) * 5) + u03;
            int i6 = aje.A6;
            int u05 = (aje.u0(i6, this.K0) * 3) + u04;
            int i7 = aje.b5;
            int u06 = u05 + aje.u0(i7, this.K0);
            if (this.q1 && u06 == this.r1) {
                return;
            }
            this.q1 = true;
            this.r1 = u06;
            TextView textView = this.m1;
            if (textView != null) {
                textView.setTextColor(aje.u0(i, this.K0));
                aje.G1(textView.getBackground(), aje.u0(i2, this.K0), false);
                aje.G1(textView.getBackground(), aje.u0(i3, this.K0), true);
            }
            TextView textView2 = this.n1;
            if (textView2 != null) {
                textView2.setTextColor(aje.u0(i2, this.K0));
                aje.G1(textView2.getBackground(), ro2.p(aje.u0(i2, this.K0), Math.min(255, Color.alpha(aje.u0(i4, this.K0)) << 1)), true);
            }
            TextView textView3 = this.l1;
            if (textView3 != null) {
                textView3.setTextColor(aje.u0(i5, this.K0));
            }
            vy0 vy0Var = this.n0;
            if (vy0Var != null) {
                vy0Var.setTextColor(aje.u0(i6, this.K0));
            }
            p0(aje.u0(i7, this.K0));
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = aje.u0(aje.Bi, this.K0);
        TextView textView = this.m1;
        textView.setTextColor(u0);
        int M = nm.M(24.0f);
        int i = aje.xi;
        int u02 = aje.u0(i, this.K0);
        int u03 = aje.u0(aje.zi, this.K0);
        textView.setBackground(aje.h0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.n1;
        if (textView2 != null) {
            textView2.setTextColor(aje.u0(i, this.K0));
            textView2.setBackground(aje.d0(ro2.p(aje.u0(i, this.K0), Math.min(255, Color.alpha(aje.u0(aje.c6, this.K0)) << 1)), 7, -1));
        }
        int i2 = aje.s6;
        int u04 = aje.u0(i2, this.K0);
        TextView textView3 = this.l1;
        textView3.setTextColor(u04);
        textView3.setTextColor(aje.u0(i2, this.K0));
        vy0 vy0Var = this.n0;
        if (vy0Var != null) {
            vy0Var.setTextColor(aje.u0(aje.A6, this.K0));
        }
        p0(aje.u0(aje.b5, this.K0));
    }

    public final void z0() {
        sa9 sa9Var = this.p1;
        sa9Var.setAutoRepeat(true);
        sa9Var.f(2131624187, 60, 60, null);
        sa9Var.d();
    }
}
