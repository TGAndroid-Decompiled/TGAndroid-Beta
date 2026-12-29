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
public final class zbb extends dz0 {
    public final uu8 k1;
    public boolean l1;
    public final boolean m1;
    public ql3 n1;
    public final qwa o1;

    public zbb(Context context, float f, int i, ule uleVar) {
        super(1, uleVar, context, false);
        this.o1 = new qwa(this, (byte) 17);
        this.m1 = i;
        l25 l25Var = new l25(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = nm.M(80.0f);
        int i2 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.v0(null, i2, false));
        wme M2 = ane.M(i2);
        imageView.setBackground(I);
        ane.j(imageView, I, M2, null, null);
        imageView.setImageResource(2131231626);
        l25Var.addView(imageView, euh.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        l25Var.addView(linearLayout, euh.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        eu2.t(textView, 1, 20.0f);
        nu8.y(textView, yle.A6, uleVar, null, 2131744298);
        linearLayout.addView(textView, euh.r(-2, -2, 1));
        bwa bwaVar = new bwa(getContext());
        bwaVar.setTextSize(14);
        bwaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        bwaVar.setMaxLines(100);
        ane.W(bwaVar, yle.s6, uleVar);
        if (t9f.h(this.a).p()) {
            bwaVar.l(fj6.M0(2131744303, null), false);
        } else {
            bwaVar.l(fj6.M0(2131744299, null), false);
        }
        linearLayout.addView(bwaVar, euh.t(-2, -2, 1, 36, 10, 36, 0));
        v91 v91Var = new v91(this, getContext());
        ((ImageView) v91Var.d).setImageResource(2131232395);
        ((TextView) v91Var.b).setText(fj6.M0(2131748953, null));
        ((TextView) v91Var.c).setText(fj6.M0(2131748952, null));
        linearLayout.addView(v91Var, euh.t(-1, -2, 0, 0, 20, 0, 0));
        v91 v91Var2 = new v91(this, getContext());
        ((ImageView) v91Var2.d).setImageResource(2131232394);
        ((TextView) v91Var2.b).setText(fj6.M0(2131748960, null));
        ((TextView) v91Var2.c).setText(fj6.M0(2131748959, null));
        linearLayout.addView(v91Var2, euh.t(-1, -2, 0, 0, 10, 0, 0));
        uu8 uu8Var = new uu8(nm.M(8.0f), uleVar, context, true);
        this.k1 = uu8Var;
        uu8Var.P = false;
        uu8Var.r.getDrawable().E = false;
        uu8Var.setIcon(2131624327);
        u0i.a(uu8Var);
        k2d f2 = t9f.h(this.a).f();
        if (!f2.premium) {
            uu8Var.setIcon(2131624327);
            uu8Var.b(fj6.M0(2131743266, null), new yka(this, (byte) 15), false);
        } else {
            A0(false);
        }
        linearLayout.addView(uu8Var, euh.t(-1, 48, 80, 14, 24, 14, 16));
        this.Q = l25Var;
        uu8Var.setOnClickListener(new f93(this, f2, i, uleVar));
    }

    public static void z0() {
        v41 Y;
        e R = LaunchActivity.R();
        if (R.getLastStoryViewer() != null) {
            Y = new v41(R.getLastStoryViewer().s, R.getLastStoryViewer().H);
        } else {
            Y = v41.Y();
        }
        if (Y != null) {
            String M0 = fj6.M0(2131744301, null);
            String M02 = fj6.M0(2131744300, null);
            k41 k41Var = new k41(Y.X(), Y.c);
            k41Var.a.setImageResource(2131232408);
            k41Var.b.setText(M0);
            TextView textView = k41Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(k41Var, 5000).j();
        }
    }

    public final void A0(boolean z) {
        ouc oucVar = mk7.w1(this.a).S1().B;
        uu8 uu8Var = this.k1;
        if (oucVar != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < oucVar.active_until_date) {
                this.l1 = true;
                uu8Var.c(fj6.M0(2131744302, null), true, z);
                ane.U(uu8Var.r, yle.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = oucVar.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                uu8Var.c(fj6.a0("AvailableIn", null, 2131753714, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                su8 su8Var = uu8Var.r;
                wme g = ane.g(yle.Bi, 125);
                ane.m(su8Var, g.a, -1, 1, g.d, null);
                qwa qwaVar = this.o1;
                nm.r(qwaVar);
                nm.i3(qwaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.m1;
        if (!z2) {
            uu8Var.c(fj6.M0(2131751069, null), true, z);
        } else if (z2) {
            uu8Var.c(fj6.M0(2131751068, null), true, z);
        }
        ane.U(uu8Var.r, yle.Bi, null);
    }
}
