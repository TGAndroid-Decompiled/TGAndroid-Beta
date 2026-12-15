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
public final class ybb extends vy0 {
    public final ft8 h1;
    public boolean i1;
    public final boolean j1;
    public bl3 k1;
    public final u8b l1;

    public ybb(Context context, float f, int i, rxb rxbVar) {
        super(1, rxbVar, context, false);
        this.l1 = new u8b(this, (byte) 3);
        this.j1 = i;
        e15 e15Var = new e15(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = bm.M(80.0f);
        int i2 = vxb.xi;
        ShapeDrawable H = vxb.H(M, vxb.v0(null, i2, false));
        tyb M2 = xyb.M(i2);
        imageView.setBackground(H);
        xyb.j(imageView, H, M2, null, null);
        imageView.setImageResource(2131231623);
        e15Var.addView(imageView, x2f.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        e15Var.addView(linearLayout, x2f.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        zu2.r(textView, 1, 20.0f);
        zs8.y(textView, vxb.A6, rxbVar, null, 2131744438);
        linearLayout.addView(textView, x2f.r(-2, -2, 1));
        sva svaVar = new sva(getContext());
        svaVar.setTextSize(14);
        svaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        svaVar.setMaxLines(100);
        xyb.W(svaVar, vxb.s6, rxbVar);
        if (wkc.h(this.a).p()) {
            svaVar.l(fi6.M0(2131744443, null), false);
        } else {
            svaVar.l(fi6.M0(2131744439, null), false);
        }
        linearLayout.addView(svaVar, x2f.t(-2, -2, 1, 36, 10, 36, 0));
        p91 p91Var = new p91(this, getContext());
        ((ImageView) p91Var.d).setImageResource(2131232390);
        ((TextView) p91Var.b).setText(fi6.M0(2131749032, null));
        ((TextView) p91Var.c).setText(fi6.M0(2131749031, null));
        linearLayout.addView(p91Var, x2f.t(-1, -2, 0, 0, 20, 0, 0));
        p91 p91Var2 = new p91(this, getContext());
        ((ImageView) p91Var2.d).setImageResource(2131232389);
        ((TextView) p91Var2.b).setText(fi6.M0(2131749039, null));
        ((TextView) p91Var2.c).setText(fi6.M0(2131749038, null));
        linearLayout.addView(p91Var2, x2f.t(-1, -2, 0, 0, 10, 0, 0));
        ft8 ft8Var = new ft8(bm.M(8.0f), rxbVar, context, true);
        this.h1 = ft8Var;
        ft8Var.K = false;
        ft8Var.h.getDrawable().E = false;
        ft8Var.setIcon(2131624313);
        h9f.a(ft8Var);
        TLRPC.User f2 = wkc.h(this.a).f();
        if (!f2.premium) {
            ft8Var.setIcon(2131624313);
            ft8Var.b(fi6.M0(2131743409, null), new jra(this, (byte) 11), false);
        } else {
            z0(false);
        }
        linearLayout.addView(ft8Var, x2f.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = e15Var;
        ft8Var.setOnClickListener(new z93(this, f2, i, rxbVar));
    }

    public static void y0() {
        m41 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new m41(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = m41.Y();
        }
        if (Y != null) {
            String M0 = fi6.M0(2131744441, null);
            String M02 = fi6.M0(2131744440, null);
            a41 a41Var = new a41(Y.X(), Y.c);
            a41Var.a.setImageResource(2131232403);
            a41Var.b.setText(M0);
            TextView textView = a41Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(a41Var, 5000).j();
        }
    }

    public final void z0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ij7.s1(this.a).O1().B;
        ft8 ft8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                ft8Var.c(fi6.M0(2131744442, null), true, z);
                xyb.U(ft8Var.h, vxb.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                ft8Var.c(fi6.a0("AvailableIn", null, 2131753746, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                dt8 dt8Var = ft8Var.h;
                tyb g = xyb.g(vxb.Bi, 125);
                xyb.m(dt8Var, g.a, -1, 1, g.d, null);
                u8b u8bVar = this.l1;
                bm.r(u8bVar);
                bm.g3(u8bVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            ft8Var.c(fi6.M0(2131751105, null), true, z);
        } else if (z2) {
            ft8Var.c(fi6.M0(2131751104, null), true, z);
        }
        xyb.U(ft8Var.h, vxb.Bi, null);
    }
}
