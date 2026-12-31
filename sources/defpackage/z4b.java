package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z4b extends sy0 {
    public final xp8 k1;
    public boolean l1;
    public final boolean m1;
    public ak3 n1;
    public final jva o1;

    public z4b(Context context, float f, int i, wue wueVar) {
        super(1, wueVar, context, false);
        this.o1 = new jva(this, (byte) 14);
        this.m1 = i;
        vz4 vz4Var = new vz4(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = pm.M(80.0f);
        int i2 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.v0(null, i2, false));
        xve M2 = bwe.M(i2);
        imageView.setBackground(I);
        bwe.j(imageView, I, M2, null, null);
        imageView.setImageResource(2131231626);
        vz4Var.addView(imageView, g2i.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        vz4Var.addView(linearLayout, g2i.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        os2.t(textView, 1, 20.0f);
        qp8.y(textView, ave.A6, wueVar, null, 2131744296);
        linearLayout.addView(textView, g2i.r(-2, -2, 1));
        kpa kpaVar = new kpa(getContext());
        kpaVar.setTextSize(14);
        kpaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        kpaVar.setMaxLines(100);
        bwe.W(kpaVar, ave.s6, wueVar);
        if (zhf.h(this.a).p()) {
            kpaVar.l(rf6.M0(2131744301, null), false);
        } else {
            kpaVar.l(rf6.M0(2131744297, null), false);
        }
        linearLayout.addView(kpaVar, g2i.t(-2, -2, 1, 36, 10, 36, 0));
        b10 b10Var = new b10(this, getContext());
        ((ImageView) b10Var.d).setImageResource(2131232395);
        ((TextView) b10Var.b).setText(rf6.M0(2131748953, null));
        ((TextView) b10Var.c).setText(rf6.M0(2131748952, null));
        linearLayout.addView(b10Var, g2i.t(-1, -2, 0, 0, 20, 0, 0));
        b10 b10Var2 = new b10(this, getContext());
        ((ImageView) b10Var2.d).setImageResource(2131232394);
        ((TextView) b10Var2.b).setText(rf6.M0(2131748960, null));
        ((TextView) b10Var2.c).setText(rf6.M0(2131748959, null));
        linearLayout.addView(b10Var2, g2i.t(-1, -2, 0, 0, 10, 0, 0));
        xp8 xp8Var = new xp8(pm.M(8.0f), wueVar, context, true);
        this.k1 = xp8Var;
        xp8Var.P = false;
        xp8Var.r.getDrawable().E = false;
        xp8Var.setIcon(2131624327);
        u8i.a(xp8Var);
        s8d f2 = zhf.h(this.a).f();
        if (!f2.premium) {
            xp8Var.setIcon(2131624327);
            xp8Var.b(rf6.M0(2131743264, null), new nea(this, (byte) 15), false);
        } else {
            z0(false);
        }
        linearLayout.addView(xp8Var, g2i.t(-1, 48, 80, 14, 24, 14, 16));
        this.Q = vz4Var;
        xp8Var.setOnClickListener(new q73(this, f2, i, wueVar));
    }

    public static void y0() {
        j41 Y;
        e R = LaunchActivity.R();
        if (R.getLastStoryViewer() != null) {
            Y = new j41(R.getLastStoryViewer().s, R.getLastStoryViewer().H);
        } else {
            Y = j41.Y();
        }
        if (Y != null) {
            String M0 = rf6.M0(2131744299, null);
            String M02 = rf6.M0(2131744298, null);
            y31 y31Var = new y31(Y.X(), Y.c);
            y31Var.a.setImageResource(2131232408);
            y31Var.b.setText(M0);
            TextView textView = y31Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(y31Var, 5000).j();
        }
    }

    public final void z0(boolean z) {
        b0d b0dVar = gg7.w1(this.a).S1().B;
        xp8 xp8Var = this.k1;
        if (b0dVar != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < b0dVar.active_until_date) {
                this.l1 = true;
                xp8Var.c(rf6.M0(2131744300, null), true, z);
                bwe.U(xp8Var.r, ave.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = b0dVar.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                xp8Var.c(rf6.a0("AvailableIn", null, 2131753714, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                vp8 vp8Var = xp8Var.r;
                xve g = bwe.g(ave.Bi, 125);
                bwe.m(vp8Var, g.a, -1, 1, g.d, null);
                jva jvaVar = this.o1;
                pm.r(jvaVar);
                pm.i3(jvaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.m1;
        if (!z2) {
            xp8Var.c(rf6.M0(2131751069, null), true, z);
        } else if (z2) {
            xp8Var.c(rf6.M0(2131751068, null), true, z);
        }
        bwe.U(xp8Var.r, ave.Bi, null);
    }
}
