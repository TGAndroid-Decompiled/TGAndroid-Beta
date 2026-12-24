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
public final class ydb extends ry0 {
    public final cv8 h1;
    public boolean i1;
    public final boolean j1;
    public bl3 k1;
    public final mcb l1;

    public ydb(Context context, float f, int i, k0c k0cVar) {
        super(1, k0cVar, context, false);
        this.l1 = new mcb(this, (byte) 1);
        this.j1 = i;
        q15 q15Var = new q15(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = bm.M(80.0f);
        int i2 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.v0(null, i2, false));
        n1c M2 = r1c.M(i2);
        imageView.setBackground(I);
        r1c.j(imageView, I, M2, null, null);
        imageView.setImageResource(2131231625);
        q15Var.addView(imageView, n6f.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        q15Var.addView(linearLayout, n6f.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        xu2.r(textView, 1, 20.0f);
        vu8.y(textView, p0c.A6, k0cVar, null, 2131744359);
        linearLayout.addView(textView, n6f.r(-2, -2, 1));
        xxa xxaVar = new xxa(getContext());
        xxaVar.setTextSize(14);
        xxaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        xxaVar.setMaxLines(100);
        r1c.W(xxaVar, p0c.s6, k0cVar);
        if (znc.h(this.a).p()) {
            xxaVar.l(wi6.M0(2131744364, null), false);
        } else {
            xxaVar.l(wi6.M0(2131744360, null), false);
        }
        linearLayout.addView(xxaVar, n6f.t(-2, -2, 1, 36, 10, 36, 0));
        m91 m91Var = new m91(this, getContext());
        ((ImageView) m91Var.d).setImageResource(2131232394);
        ((TextView) m91Var.b).setText(wi6.M0(2131748983, null));
        ((TextView) m91Var.c).setText(wi6.M0(2131748982, null));
        linearLayout.addView(m91Var, n6f.t(-1, -2, 0, 0, 20, 0, 0));
        m91 m91Var2 = new m91(this, getContext());
        ((ImageView) m91Var2.d).setImageResource(2131232393);
        ((TextView) m91Var2.b).setText(wi6.M0(2131748990, null));
        ((TextView) m91Var2.c).setText(wi6.M0(2131748989, null));
        linearLayout.addView(m91Var2, n6f.t(-1, -2, 0, 0, 10, 0, 0));
        cv8 cv8Var = new cv8(bm.M(8.0f), k0cVar, context, true);
        this.h1 = cv8Var;
        cv8Var.M = false;
        cv8Var.r.getDrawable().E = false;
        cv8Var.setIcon(2131624314);
        bdf.a(cv8Var);
        TLRPC.User f2 = znc.h(this.a).f();
        if (!f2.premium) {
            cv8Var.setIcon(2131624314);
            cv8Var.b(wi6.M0(2131743328, null), new wsa(this, (byte) 13), false);
        } else {
            A0(false);
        }
        linearLayout.addView(cv8Var, n6f.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = q15Var;
        cv8Var.setOnClickListener(new u93(this, f2, i, k0cVar));
    }

    public static void z0() {
        j41 Y;
        e R = LaunchActivity.R();
        if (R.getLastStoryViewer() != null) {
            Y = new j41(R.getLastStoryViewer().s, R.getLastStoryViewer().E);
        } else {
            Y = j41.Y();
        }
        if (Y != null) {
            String M0 = wi6.M0(2131744362, null);
            String M02 = wi6.M0(2131744361, null);
            x31 x31Var = new x31(Y.X(), Y.c);
            x31Var.a.setImageResource(2131232407);
            x31Var.b.setText(M0);
            TextView textView = x31Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(x31Var, 5000).j();
        }
    }

    public final void A0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pk7.u1(this.a).Q1().B;
        cv8 cv8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                cv8Var.c(wi6.M0(2131744363, null), true, z);
                r1c.U(cv8Var.r, p0c.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                cv8Var.c(wi6.a0("AvailableIn", null, 2131753746, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                av8 av8Var = cv8Var.r;
                n1c g = r1c.g(p0c.Bi, 125);
                r1c.m(av8Var, g.a, -1, 1, g.d, null);
                mcb mcbVar = this.l1;
                bm.r(mcbVar);
                bm.h3(mcbVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            cv8Var.c(wi6.M0(2131751102, null), true, z);
        } else if (z2) {
            cv8Var.c(wi6.M0(2131751101, null), true, z);
        }
        r1c.U(cv8Var.r, p0c.Bi, null);
    }
}
