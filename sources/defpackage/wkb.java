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
public final class wkb extends h01 {
    public final r09 k1;
    public boolean l1;
    public final boolean m1;
    public so3 n1;
    public final gab o1;

    public wkb(Context context, float f, int i, z6c z6cVar) {
        super(1, z6cVar, context, false);
        this.o1 = new gab(this, (byte) 14);
        this.m1 = i;
        o65 o65Var = new o65(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = cn.M(80.0f);
        int i2 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.v0(null, i2, false));
        b8c M2 = f8c.M(i2);
        imageView.setBackground(I);
        f8c.j(imageView, I, M2, null, null);
        imageView.setImageResource(2131231626);
        o65Var.addView(imageView, eff.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        o65Var.addView(linearLayout, eff.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        yw2.t(textView, 1, 20.0f);
        k09.y(textView, d7c.A6, z6cVar, null, 2131744331);
        linearLayout.addView(textView, eff.r(-2, -2, 1));
        q4b q4bVar = new q4b(getContext());
        q4bVar.setTextSize(14);
        q4bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        q4bVar.setMaxLines(100);
        f8c.W(q4bVar, d7c.s6, z6cVar);
        if (yuc.h(this.a).p()) {
            q4bVar.l(uo6.M0(2131744336, null), false);
        } else {
            q4bVar.l(uo6.M0(2131744332, null), false);
        }
        linearLayout.addView(q4bVar, eff.t(-2, -2, 1, 36, 10, 36, 0));
        db1 db1Var = new db1(this, getContext());
        ((ImageView) db1Var.d).setImageResource(2131232395);
        ((TextView) db1Var.b).setText(uo6.M0(2131748953, null));
        ((TextView) db1Var.c).setText(uo6.M0(2131748952, null));
        linearLayout.addView(db1Var, eff.t(-1, -2, 0, 0, 20, 0, 0));
        db1 db1Var2 = new db1(this, getContext());
        ((ImageView) db1Var2.d).setImageResource(2131232394);
        ((TextView) db1Var2.b).setText(uo6.M0(2131748960, null));
        ((TextView) db1Var2.c).setText(uo6.M0(2131748959, null));
        linearLayout.addView(db1Var2, eff.t(-1, -2, 0, 0, 10, 0, 0));
        r09 r09Var = new r09(cn.M(8.0f), z6cVar, context, true);
        this.k1 = r09Var;
        r09Var.P = false;
        r09Var.r.getDrawable().E = false;
        r09Var.setIcon(2131624327);
        slf.a(r09Var);
        TLRPC.User f2 = yuc.h(this.a).f();
        if (!f2.premium) {
            r09Var.setIcon(2131624327);
            r09Var.b(uo6.M0(2131743300, null), new usa(this, (byte) 15), false);
        } else {
            A0(false);
        }
        linearLayout.addView(r09Var, eff.t(-1, 48, 80, 14, 24, 14, 16));
        this.Q = o65Var;
        r09Var.setOnClickListener(new hc3(this, f2, i, z6cVar));
    }

    public static void z0() {
        b61 Y;
        e R = LaunchActivity.R();
        if (R.getLastStoryViewer() != null) {
            Y = new b61(R.getLastStoryViewer().s, R.getLastStoryViewer().H);
        } else {
            Y = b61.Y();
        }
        if (Y != null) {
            String M0 = uo6.M0(2131744334, null);
            String M02 = uo6.M0(2131744333, null);
            q51 q51Var = new q51(Y.X(), Y.c);
            q51Var.a.setImageResource(2131232408);
            q51Var.b.setText(M0);
            TextView textView = q51Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(q51Var, 5000).j();
        }
    }

    public final void A0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = cq7.w1(this.a).S1().B;
        r09 r09Var = this.k1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.l1 = true;
                r09Var.c(uo6.M0(2131744335, null), true, z);
                f8c.U(r09Var.r, d7c.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                r09Var.c(uo6.a0("AvailableIn", null, 2131753714, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                p09 p09Var = r09Var.r;
                b8c g = f8c.g(d7c.Bi, 125);
                f8c.m(p09Var, g.a, -1, 1, g.d, null);
                gab gabVar = this.o1;
                cn.r(gabVar);
                cn.h3(gabVar, 1000L);
                return;
            }
        }
        boolean z2 = this.m1;
        if (!z2) {
            r09Var.c(uo6.M0(2131751069, null), true, z);
        } else if (z2) {
            r09Var.c(uo6.M0(2131751068, null), true, z);
        }
        f8c.U(r09Var.r, d7c.Bi, null);
    }
}
