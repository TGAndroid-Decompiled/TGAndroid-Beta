package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class wb8 extends ky0 {
    public final TextView h1;
    public final o79 i1;
    public final l79 j1;
    public final g96 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public wb8(Context context, mg5 mg5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        I(xtb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i2, this.H0), 1, -1);
        rub M = vub.M(i2);
        stb stbVar = this.H0;
        imageView.setBackground(f0);
        vub.j(imageView, f0, null, M, stbVar);
        vub.s(imageView, xtb.Aj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new ov7(this, (byte) 9));
        int M2 = ol.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, tye.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        g96 g96Var = new g96(context, mg5Var, this, true, z);
        this.k1 = g96Var;
        g96Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.i1 = imageView2;
        l79 l79Var = new l79(2131624189, ol.M(90.0f), ol.M(90.0f), false, null);
        this.j1 = l79Var;
        l79Var.K(42);
        imageView2.setAnimation(l79Var);
        g96Var.d(0, null, false);
        g96Var.b(true);
        g96Var.setDelegate(new i48(this, (byte) 2));
        TextView textView = new TextView(context);
        textView.setText(pf6.M0(2131748895, null));
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        vub.X(textView, xtb.G6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748653;
        } else {
            i = 2131748654;
        }
        textView2.setText(pf6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        vub.X(textView2, xtb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(pf6.M0(2131748438, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(ol.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = xtb.Fi;
        vub.X(textView3, i3, null);
        int M3 = ol.M(8.0f);
        int o = lo2.o(xtb.w0(null, i3, false), 120);
        eg0 i0 = xtb.i0(M3, M3, M3, M3, 0, o, o);
        rub g = vub.g(i3, 120);
        textView3.setBackground(i0);
        vub.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new uz4(this, chatFull, mg5Var, (byte) 15));
        linearLayout.addView((View) imageView2, tye.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, tye.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, tye.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(g96Var, tye.o(-1, -2));
        linearLayout.addView(textView3, tye.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = zg7.s1(ygc.t0).M0(Long.valueOf(j));
        if (M0 != null && ne2.t0(M0)) {
            g96Var.setLink("https://t.me/" + ne2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            g96Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            y0(false);
            imageView2.setBackground(xtb.K(ol.M(90.0f), xtb.w0(null, i3, z2)));
            int M4 = ol.M(8.0f);
            int o2 = lo2.o(xtb.w0(null, i3, z2), 120);
            textView3.setBackground(xtb.i0(M4, M4, M4, M4, 0, o2, o2));
            int w0 = xtb.w0(null, xtb.Ji, z2);
            l79Var.L(w0, "Top");
            l79Var.L(w0, "Bottom");
            l79Var.L(w0, "Center");
            g96Var.f();
            int w02 = xtb.w0(null, xtb.h5, z2);
            this.p1 = w02;
            o0(w02);
            this.o1 = w0;
        }
        z2 = false;
        imageView2.setBackground(xtb.K(ol.M(90.0f), xtb.w0(null, i3, z2)));
        int M42 = ol.M(8.0f);
        int o22 = lo2.o(xtb.w0(null, i3, z2), 120);
        textView3.setBackground(xtb.i0(M42, M42, M42, M42, 0, o22, o22));
        int w03 = xtb.w0(null, xtb.Ji, z2);
        l79Var.L(w03, "Top");
        l79Var.L(w03, "Bottom");
        l79Var.L(w03, "Center");
        g96Var.f();
        int w022 = xtb.w0(null, xtb.h5, z2);
        this.p1 = w022;
        o0(w022);
        this.o1 = w03;
    }

    @Override
    public final ArrayList P() {
        return new ArrayList();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            o79 o79Var = this.i1;
            if (o79Var != null) {
                xtb.A1(xtb.w0(null, xtb.Fi, false), o79Var.getBackground());
            }
            int o = lo2.o(xtb.w0(null, xtb.Fi, false), 120);
            TextView textView = this.h1;
            if (textView != null && o != this.q1) {
                this.q1 = o;
                xtb.F1(textView.getBackground(), o, true);
            }
            int w0 = xtb.w0(null, xtb.Ji, false);
            l79 l79Var = this.j1;
            if (l79Var != null && w0 != this.o1) {
                this.o1 = w0;
                l79Var.L(w0, "Top");
                l79Var.L(w0, "Bottom");
                l79Var.L(w0, "Center");
            }
            int w02 = xtb.w0(null, xtb.h5, false);
            if (w02 != this.p1) {
                this.p1 = w02;
                o0(w02);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        ol.e3(new v58(this, (byte) 8), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.n6));
        hashSet.add(Integer.valueOf(xtb.Ji));
    }

    public final void y0(boolean z) {
        if (this.m1) {
            return;
        }
        this.m1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = zg7.s1(this.a).j1(-this.l1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new q91((byte) 9, this, z));
    }

    public final void z0(TLRPC.ChatFull chatFull, mg5 mg5Var) {
        co6 co6Var = new co6(chatFull.id, 0, 0L);
        co6Var.m0(chatFull, chatFull.exported_invite);
        mg5Var.presentFragment(co6Var);
        super.dismiss();
    }
}
