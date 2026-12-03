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
public final class y7b extends ky0 {
    public final tp8 h1;
    public boolean i1;
    public final boolean j1;
    public fk3 k1;
    public final eoa l1;

    public y7b(Context context, float f, int i, rtb rtbVar) {
        super(1, rtbVar, context, false);
        this.l1 = new eoa(this, (byte) 20);
        this.j1 = i;
        x7b x7bVar = new x7b(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = ol.M(80.0f);
        int i2 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.w0(null, i2, false));
        qub M2 = uub.M(i2);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        x7bVar.addView(imageView, sye.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        x7bVar.addView(linearLayout, sye.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        wt2.t(textView, 1, 20.0f);
        np8.x(textView, wtb.G6, rtbVar, null, 2131744521);
        linearLayout.addView(textView, sye.r(-2, -2, 1));
        tra traVar = new tra(getContext());
        traVar.setTextSize(14);
        traVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        traVar.setMaxLines(100);
        uub.W(traVar, wtb.y6, rtbVar);
        if (xgc.h(this.a).p()) {
            traVar.l(of6.M0(2131744526, null), false);
        } else {
            traVar.l(of6.M0(2131744522, null), false);
        }
        linearLayout.addView(traVar, sye.t(-2, -2, 1, 36, 10, 36, 0));
        a91 a91Var = new a91(this, getContext());
        ((ImageView) a91Var.d).setImageResource(2131232388);
        ((TextView) a91Var.b).setText(of6.M0(2131749057, null));
        ((TextView) a91Var.c).setText(of6.M0(2131749056, null));
        linearLayout.addView(a91Var, sye.t(-1, -2, 0, 0, 20, 0, 0));
        a91 a91Var2 = new a91(this, getContext());
        ((ImageView) a91Var2.d).setImageResource(2131232387);
        ((TextView) a91Var2.b).setText(of6.M0(2131749064, null));
        ((TextView) a91Var2.c).setText(of6.M0(2131749063, null));
        linearLayout.addView(a91Var2, sye.t(-1, -2, 0, 0, 10, 0, 0));
        tp8 tp8Var = new tp8(ol.M(8.0f), rtbVar, context, true);
        this.h1 = tp8Var;
        tp8Var.K = false;
        tp8Var.h.getDrawable().E = false;
        tp8Var.setIcon(2131624312);
        d5f.a(tp8Var);
        TLRPC.User f2 = xgc.h(this.a).f();
        if (!f2.premium) {
            tp8Var.setIcon(2131624312);
            tp8Var.b(of6.M0(2131743492, null), new fya(this, (byte) 6), false);
        } else {
            z0(false);
        }
        linearLayout.addView(tp8Var, sye.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = x7bVar;
        tp8Var.setOnClickListener(new d93(this, f2, i, rtbVar));
    }

    public static void y0() {
        b41 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new b41(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = b41.Y();
        }
        if (Y != null) {
            String M0 = of6.M0(2131744524, null);
            String M02 = of6.M0(2131744523, null);
            p31 p31Var = new p31(Y.X(), Y.c);
            p31Var.a.setImageResource(2131232401);
            p31Var.b.setText(M0);
            TextView textView = p31Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(p31Var, 5000).j();
        }
    }

    public final void z0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = yg7.s1(this.a).O1().B;
        tp8 tp8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                tp8Var.c(of6.M0(2131744525, null), true, z);
                uub.U(tp8Var.h, wtb.Ji, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                tp8Var.c(of6.a0("AvailableIn", null, 2131753745, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                rp8 rp8Var = tp8Var.h;
                qub g = uub.g(wtb.Ji, 125);
                uub.m(rp8Var, g.a, -1, 1, g.d, null);
                eoa eoaVar = this.l1;
                ol.r(eoaVar);
                ol.e3(eoaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            tp8Var.c(of6.M0(2131751103, null), true, z);
        } else if (z2) {
            tp8Var.c(of6.M0(2131751102, null), true, z);
        }
        uub.U(tp8Var.h, wtb.Ji, null);
    }
}
