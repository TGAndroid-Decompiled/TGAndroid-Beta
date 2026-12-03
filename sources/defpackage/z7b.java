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
public final class z7b extends ly0 {
    public final up8 h1;
    public boolean i1;
    public final boolean j1;
    public gk3 k1;
    public final doa l1;

    public z7b(Context context, float f, int i, stb stbVar) {
        super(1, stbVar, context, false);
        this.l1 = new doa(this, (byte) 21);
        this.j1 = i;
        y7b y7bVar = new y7b(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = pl.M(80.0f);
        int i2 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.w0(null, i2, false));
        qub M2 = uub.M(i2);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        y7bVar.addView(imageView, sye.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        y7bVar.addView(linearLayout, sye.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        zt2.s(textView, 1, 20.0f);
        op8.x(textView, wtb.G6, stbVar, null, 2131744519);
        linearLayout.addView(textView, sye.r(-2, -2, 1));
        ura uraVar = new ura(getContext());
        uraVar.setTextSize(14);
        uraVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        uraVar.setMaxLines(100);
        uub.W(uraVar, wtb.y6, stbVar);
        if (ygc.h(this.a).p()) {
            uraVar.l(qf6.M0(2131744524, null), false);
        } else {
            uraVar.l(qf6.M0(2131744520, null), false);
        }
        linearLayout.addView(uraVar, sye.t(-2, -2, 1, 36, 10, 36, 0));
        b91 b91Var = new b91(this, getContext());
        ((ImageView) b91Var.d).setImageResource(2131232388);
        ((TextView) b91Var.b).setText(qf6.M0(2131749057, null));
        ((TextView) b91Var.c).setText(qf6.M0(2131749056, null));
        linearLayout.addView(b91Var, sye.t(-1, -2, 0, 0, 20, 0, 0));
        b91 b91Var2 = new b91(this, getContext());
        ((ImageView) b91Var2.d).setImageResource(2131232387);
        ((TextView) b91Var2.b).setText(qf6.M0(2131749064, null));
        ((TextView) b91Var2.c).setText(qf6.M0(2131749063, null));
        linearLayout.addView(b91Var2, sye.t(-1, -2, 0, 0, 10, 0, 0));
        up8 up8Var = new up8(pl.M(8.0f), stbVar, context, true);
        this.h1 = up8Var;
        up8Var.K = false;
        up8Var.h.getDrawable().E = false;
        up8Var.setIcon(2131624312);
        d5f.a(up8Var);
        TLRPC.User f2 = ygc.h(this.a).f();
        if (!f2.premium) {
            up8Var.setIcon(2131624312);
            up8Var.b(qf6.M0(2131743490, null), new gya(this, (byte) 6), false);
        } else {
            z0(false);
        }
        linearLayout.addView(up8Var, sye.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = y7bVar;
        up8Var.setOnClickListener(new e93(this, f2, i, stbVar));
    }

    public static void y0() {
        c41 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new c41(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = c41.Y();
        }
        if (Y != null) {
            String M0 = qf6.M0(2131744522, null);
            String M02 = qf6.M0(2131744521, null);
            q31 q31Var = new q31(Y.X(), Y.c);
            q31Var.a.setImageResource(2131232401);
            q31Var.b.setText(M0);
            TextView textView = q31Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(q31Var, 5000).j();
        }
    }

    public final void z0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ah7.s1(this.a).O1().B;
        up8 up8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                up8Var.c(qf6.M0(2131744523, null), true, z);
                uub.U(up8Var.h, wtb.Ji, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                up8Var.c(qf6.a0("AvailableIn", null, 2131753745, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                sp8 sp8Var = up8Var.h;
                qub g = uub.g(wtb.Ji, 125);
                uub.m(sp8Var, g.a, -1, 1, g.d, null);
                doa doaVar = this.l1;
                pl.r(doaVar);
                pl.f3(doaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            up8Var.c(qf6.M0(2131751103, null), true, z);
        } else if (z2) {
            up8Var.c(qf6.M0(2131751102, null), true, z);
        }
        uub.U(up8Var.h, wtb.Ji, null);
    }
}
