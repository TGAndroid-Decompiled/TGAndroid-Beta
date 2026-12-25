package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.e;
public final class w63 extends j11 {
    public final boolean R1;
    public final y86 S1;
    public TLRPC.InputPeer T1;
    public final boolean U1;
    public String V1;
    public String W1;
    public SpannableStringBuilder X1;
    public jtc Y1;
    public final boolean Z1;
    public t1 a2;

    public w63(e eVar, TLRPC.Peer peer, long j, boolean z, y86 y86Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.R1 = false;
        this.t1 = 0.26f;
        this.S1 = y86Var;
        this.U1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-j));
        if (O0 != null && O0.creator) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Z1 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setText(uo6.M0(2131742901, null));
        f8c.X(textView, d7c.Bi, this.K0);
        int M = cn.M(8.0f);
        int i2 = d7c.xi;
        int u0 = d7c.u0(i2, this.K0);
        int i3 = d7c.X5;
        int p = mr2.p(d7c.v0(null, i3, false), 120);
        k3a h0 = d7c.h0(M, M, M, M, u0, p, p);
        b8c M2 = f8c.M(i2);
        b8c g = f8c.g(i3, 120);
        z6c z6cVar = this.K0;
        textView.setBackground(h0);
        f8c.j(textView, h0, M2, g, z6cVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, eff.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new te1(this, peer, (byte) 26));
        if (z2) {
            d81 d81Var = new d81(this.K0, context, false);
            d81Var.setColor(d7c.v0(null, d7c.l7, false));
            d81Var.d.x(cn.o());
            d81Var.i(uo6.M0(2131748439, null), false, true);
            d81Var.setOnClickListener(new wq0(this, context, d81Var, j, (byte) 1));
            this.b.addView(d81Var, eff.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        un9 un9Var = this.m1;
        int i4 = this.v0;
        un9Var.setPadding(i4, 0, i4, cn.M((z2 ? 52 : 0) + 72));
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        E();
        S0();
        TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = new TLMethod_phone_getGroupCallStreamRtmpUrl();
        tLMethod_phone_getGroupCallStreamRtmpUrl.peer = cq7.w1(this.a).n1(j);
        tLMethod_phone_getGroupCallStreamRtmpUrl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new ug(this, (byte) 16));
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, true, new nc2(this, (byte) 15), this.K0);
        this.Y1 = jtcVar;
        return jtcVar;
    }

    @Override
    public final void D() {
        TLRPC.InputPeer inputPeer;
        super.D();
        y86 y86Var = this.S1;
        if (y86Var != null && (inputPeer = this.T1) != null) {
            y86Var.a(inputPeer, this.U1, false, true);
        }
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131743887, null);
    }

    public w63(Context context, int i, TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, ut9 ut9Var, ab3 ab3Var) {
        int i2;
        TLRPC.Chat O0;
        w63 j11Var = new j11(context, (e) null, false, false, (z6c) ab3Var);
        j11Var.R1 = true;
        j11Var.t1 = 0.126f;
        j11Var.S1 = null;
        j11Var.U1 = false;
        long m = im3.m(tLMethod_phone_getGroupCallStreamRtmpUrl.peer);
        boolean z = ut9Var != null && (m >= 0 || ((O0 = cq7.w1(i).O0(Long.valueOf(-m))) != null && O0.creator));
        if (ut9Var != null) {
            j11Var.Z1 = true;
            d81 d81Var = new d81(ab3Var, context, true);
            d81Var.i(uo6.M0(2131748441, null), false, true);
            j11Var.b.addView(d81Var, eff.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            d81Var.setOnClickListener(new x91(j11Var, ut9Var, d81Var));
            if (z) {
                d81 d81Var2 = new d81(ab3Var, context, false);
                d81Var2.setColor(d7c.v0(null, d7c.l7, false));
                d81Var2.d.x(cn.o());
                d81Var2.i(uo6.M0(2131748439, null), false, true);
                j11Var = this;
                d81Var2.setOnClickListener(new xf(this, context, i, ab3Var, d81Var2, tLMethod_phone_getGroupCallStreamRtmpUrl, (byte) 3));
                j11Var.b.addView(d81Var2, eff.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        j11Var.m1.setItemAnimator(rh3Var);
        un9 un9Var = j11Var.m1;
        int i3 = j11Var.v0;
        if (j11Var.Z1) {
            i2 = cn.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        un9Var.setPadding(i3, 0, i3, i2);
        j11Var.E();
        j11Var.S0();
        j11Var.V1 = groupcallstreamrtmpurl.url;
        j11Var.W1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j11Var.W1);
        j11Var.X1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        j11Var.X1.setSpan(new w5c(obj, 0), 0, j11Var.X1.length(), 0);
        j11Var.Y1.O(false);
    }
}
