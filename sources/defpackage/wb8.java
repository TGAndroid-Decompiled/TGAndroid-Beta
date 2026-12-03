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
public final class wb8 extends ly0 {
    public final TextView h1;
    public final o79 i1;
    public final l79 j1;
    public final h96 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public wb8(Context context, ng5 ng5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        I(wtb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i2, this.H0), 1, -1);
        qub M = uub.M(i2);
        stb stbVar = this.H0;
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, stbVar);
        uub.s(imageView, wtb.Aj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new ov7(this, (byte) 9));
        int M2 = pl.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, sye.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        h96 h96Var = new h96(context, ng5Var, this, true, z);
        this.k1 = h96Var;
        h96Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.i1 = imageView2;
        l79 l79Var = new l79(2131624189, pl.M(90.0f), pl.M(90.0f), false, null);
        this.j1 = l79Var;
        l79Var.L(42);
        imageView2.setAnimation(l79Var);
        h96Var.d(0, null, false);
        h96Var.b(true);
        h96Var.setDelegate(new i48(this, (byte) 2));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131748895, null));
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        uub.X(textView, wtb.G6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748653;
        } else {
            i = 2131748654;
        }
        textView2.setText(qf6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        uub.X(textView2, wtb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(qf6.M0(2131748438, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(pl.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = wtb.Fi;
        uub.X(textView3, i3, null);
        int M3 = pl.M(8.0f);
        int o = mo2.o(wtb.w0(null, i3, false), 120);
        fg0 i0 = wtb.i0(M3, M3, M3, M3, 0, o, o);
        qub g = uub.g(i3, 120);
        textView3.setBackground(i0);
        uub.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new vz4(this, chatFull, ng5Var, (byte) 15));
        linearLayout.addView((View) imageView2, sye.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, sye.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, sye.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(h96Var, sye.o(-1, -2));
        linearLayout.addView(textView3, sye.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = ah7.s1(ygc.t0).M0(Long.valueOf(j));
        if (M0 != null && oe2.t0(M0)) {
            h96Var.setLink("https://t.me/" + oe2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            h96Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            y0(false);
            imageView2.setBackground(wtb.K(pl.M(90.0f), wtb.w0(null, i3, z2)));
            int M4 = pl.M(8.0f);
            int o2 = mo2.o(wtb.w0(null, i3, z2), 120);
            textView3.setBackground(wtb.i0(M4, M4, M4, M4, 0, o2, o2));
            int w0 = wtb.w0(null, wtb.Ji, z2);
            l79Var.M(w0, "Top");
            l79Var.M(w0, "Bottom");
            l79Var.M(w0, "Center");
            h96Var.f();
            int w02 = wtb.w0(null, wtb.h5, z2);
            this.p1 = w02;
            o0(w02);
            this.o1 = w0;
        }
        z2 = false;
        imageView2.setBackground(wtb.K(pl.M(90.0f), wtb.w0(null, i3, z2)));
        int M42 = pl.M(8.0f);
        int o22 = mo2.o(wtb.w0(null, i3, z2), 120);
        textView3.setBackground(wtb.i0(M42, M42, M42, M42, 0, o22, o22));
        int w03 = wtb.w0(null, wtb.Ji, z2);
        l79Var.M(w03, "Top");
        l79Var.M(w03, "Bottom");
        l79Var.M(w03, "Center");
        h96Var.f();
        int w022 = wtb.w0(null, wtb.h5, z2);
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
                wtb.A1(wtb.w0(null, wtb.Fi, false), o79Var.getBackground());
            }
            int o = mo2.o(wtb.w0(null, wtb.Fi, false), 120);
            TextView textView = this.h1;
            if (textView != null && o != this.q1) {
                this.q1 = o;
                wtb.F1(textView.getBackground(), o, true);
            }
            int w0 = wtb.w0(null, wtb.Ji, false);
            l79 l79Var = this.j1;
            if (l79Var != null && w0 != this.o1) {
                this.o1 = w0;
                l79Var.M(w0, "Top");
                l79Var.M(w0, "Bottom");
                l79Var.M(w0, "Center");
            }
            int w02 = wtb.w0(null, wtb.h5, false);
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
        pl.f3(new v58(this, (byte) 8), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.n6));
        hashSet.add(Integer.valueOf(wtb.Ji));
    }

    public final void y0(boolean z) {
        if (this.m1) {
            return;
        }
        this.m1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = ah7.s1(this.a).j1(-this.l1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new r91((byte) 9, this, z));
    }

    public final void z0(TLRPC.ChatFull chatFull, ng5 ng5Var) {
        do6 do6Var = new do6(chatFull.id, 0, 0L);
        do6Var.m0(chatFull, chatFull.exported_invite);
        ng5Var.presentFragment(do6Var);
        super.dismiss();
    }
}
