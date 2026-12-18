package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xjb extends jz0 {
    public final d09 k1;
    public boolean l1;
    public final boolean m1;
    public pn3 n1;
    public final ibb o1;

    public xjb(Context context, float f, int i, f6c f6cVar) {
        super(1, f6cVar, context, false);
        this.o1 = new ibb(this, (byte) 9);
        this.m1 = i;
        k55 k55Var = new k55(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = cm.M(80.0f);
        int i2 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.v0(null, i2, false));
        i7c M2 = m7c.M(i2);
        imageView.setBackground(H);
        m7c.j(imageView, H, M2, null, null);
        imageView.setImageResource(2131231625);
        k55Var.addView(imageView, zdf.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        k55Var.addView(linearLayout, zdf.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        xv2.t(textView, 1, 20.0f);
        wz8.y(textView, j6c.A6, f6cVar, null, 2131744402);
        linearLayout.addView(textView, zdf.r(-2, -2, 1));
        t3b t3bVar = new t3b(getContext());
        t3bVar.setTextSize(14);
        t3bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        t3bVar.setMaxLines(100);
        m7c.W(t3bVar, j6c.s6, f6cVar);
        if (ztc.h(this.a).p()) {
            t3bVar.l(on6.M0(2131744407, null), false);
        } else {
            t3bVar.l(on6.M0(2131744403, null), false);
        }
        linearLayout.addView(t3bVar, zdf.t(-2, -2, 1, 36, 10, 36, 0));
        ga1 ga1Var = new ga1(this, getContext());
        ((ImageView) ga1Var.d).setImageResource(2131232394);
        ((TextView) ga1Var.b).setText(on6.M0(2131748996, null));
        ((TextView) ga1Var.c).setText(on6.M0(2131748995, null));
        linearLayout.addView(ga1Var, zdf.t(-1, -2, 0, 0, 20, 0, 0));
        ga1 ga1Var2 = new ga1(this, getContext());
        ((ImageView) ga1Var2.d).setImageResource(2131232393);
        ((TextView) ga1Var2.b).setText(on6.M0(2131749003, null));
        ((TextView) ga1Var2.c).setText(on6.M0(2131749002, null));
        linearLayout.addView(ga1Var2, zdf.t(-1, -2, 0, 0, 10, 0, 0));
        d09 d09Var = new d09(cm.M(8.0f), f6cVar, context, true);
        this.k1 = d09Var;
        d09Var.P = false;
        d09Var.r.getDrawable().E = false;
        d09Var.setIcon(2131624326);
        nkf.a(d09Var);
        TLRPC.User f2 = ztc.h(this.a).f();
        if (!f2.premium) {
            d09Var.setIcon(2131624326);
            d09Var.b(on6.M0(2131743373, null), new wya(this, (byte) 12), false);
        } else {
            y0(false);
        }
        linearLayout.addView(d09Var, zdf.t(-1, 48, 80, 14, 24, 14, 16));
        this.Q = k55Var;
        d09Var.setOnClickListener(new fb3(this, f2, i, f6cVar));
    }

    public static void x0() {
        d51 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new d51(Q.getLastStoryViewer().s, Q.getLastStoryViewer().H);
        } else {
            Y = d51.Y();
        }
        if (Y != null) {
            String M0 = on6.M0(2131744405, null);
            String M02 = on6.M0(2131744404, null);
            s41 s41Var = new s41(Y.X(), Y.c);
            s41Var.a.setImageResource(2131232407);
            s41Var.b.setText(M0);
            TextView textView = s41Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(s41Var, 5000).j();
        }
    }

    public final void y0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ep7.s1(this.a).O1().B;
        d09 d09Var = this.k1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.l1 = true;
                d09Var.c(on6.M0(2131744406, null), true, z);
                m7c.U(d09Var.r, j6c.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                d09Var.c(on6.a0("AvailableIn", null, 2131753746, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                b09 b09Var = d09Var.r;
                i7c g = m7c.g(j6c.Bi, 125);
                m7c.m(b09Var, g.a, -1, 1, g.d, null);
                ibb ibbVar = this.o1;
                cm.r(ibbVar);
                cm.g3(ibbVar, 1000L);
                return;
            }
        }
        boolean z2 = this.m1;
        if (!z2) {
            d09Var.c(on6.M0(2131751105, null), true, z);
        } else if (z2) {
            d09Var.c(on6.M0(2131751104, null), true, z);
        }
        m7c.U(d09Var.r, j6c.Bi, null);
    }
}
