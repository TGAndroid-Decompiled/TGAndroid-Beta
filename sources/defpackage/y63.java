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
public final class y63 extends k11 {
    public final boolean R1;
    public final b96 S1;
    public TLRPC.InputPeer T1;
    public final boolean U1;
    public String V1;
    public String W1;
    public SpannableStringBuilder X1;
    public suc Y1;
    public final boolean Z1;
    public t1 a2;

    public y63(e eVar, TLRPC.Peer peer, long j, boolean z, b96 b96Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.R1 = false;
        this.t1 = 0.26f;
        this.S1 = b96Var;
        this.U1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(-j));
        if (N0 != null && N0.creator) {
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
        textView.setText(xo6.M0(2131742898, null));
        n9c.X(textView, l8c.Bi, this.K0);
        int M = cn.M(8.0f);
        int i2 = l8c.xi;
        int u0 = l8c.u0(i2, this.K0);
        int i3 = l8c.X5;
        int p = or2.p(l8c.v0(null, i3, false), 120);
        l4a h0 = l8c.h0(M, M, M, M, u0, p, p);
        j9c M2 = n9c.M(i2);
        j9c g = n9c.g(i3, 120);
        h8c h8cVar = this.K0;
        textView.setBackground(h0);
        n9c.j(textView, h0, M2, g, h8cVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, mgf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new ve1(this, peer, (byte) 26));
        if (z2) {
            f81 f81Var = new f81(this.K0, context, false);
            f81Var.setColor(l8c.v0(null, l8c.l7, false));
            f81Var.d.x(cn.o());
            f81Var.i(xo6.M0(2131748436, null), false, true);
            f81Var.setOnClickListener(new xq0(this, context, f81Var, j, (byte) 1));
            this.b.addView(f81Var, mgf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        uo9 uo9Var = this.m1;
        int i4 = this.v0;
        uo9Var.setPadding(i4, 0, i4, cn.M((z2 ? 52 : 0) + 72));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        E();
        S0();
        TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = new TLMethod_phone_getGroupCallStreamRtmpUrl();
        tLMethod_phone_getGroupCallStreamRtmpUrl.peer = pq7.v1(this.a).m1(j);
        tLMethod_phone_getGroupCallStreamRtmpUrl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new ug(this, (byte) 16));
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, true, new pc2(this, (byte) 15), this.K0);
        this.Y1 = sucVar;
        return sucVar;
    }

    @Override
    public final void D() {
        TLRPC.InputPeer inputPeer;
        super.D();
        b96 b96Var = this.S1;
        if (b96Var != null && (inputPeer = this.T1) != null) {
            b96Var.a(inputPeer, this.U1, false, true);
        }
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131743884, null);
    }

    public y63(Context context, int i, TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, vh9 vh9Var, cb3 cb3Var) {
        int i2;
        TLRPC.Chat N0;
        y63 k11Var = new k11(context, (e) null, false, false, (h8c) cb3Var);
        k11Var.R1 = true;
        k11Var.t1 = 0.126f;
        k11Var.S1 = null;
        k11Var.U1 = false;
        long m = km3.m(tLMethod_phone_getGroupCallStreamRtmpUrl.peer);
        boolean z = vh9Var != null && (m >= 0 || ((N0 = pq7.v1(i).N0(Long.valueOf(-m))) != null && N0.creator));
        if (vh9Var != null) {
            k11Var.Z1 = true;
            f81 f81Var = new f81(cb3Var, context, true);
            f81Var.i(xo6.M0(2131748438, null), false, true);
            k11Var.b.addView(f81Var, mgf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            f81Var.setOnClickListener(new z91(k11Var, vh9Var, f81Var));
            if (z) {
                f81 f81Var2 = new f81(cb3Var, context, false);
                f81Var2.setColor(l8c.v0(null, l8c.l7, false));
                f81Var2.d.x(cn.o());
                f81Var2.i(xo6.M0(2131748436, null), false, true);
                k11Var = this;
                f81Var2.setOnClickListener(new xf(this, context, i, cb3Var, f81Var2, tLMethod_phone_getGroupCallStreamRtmpUrl, (byte) 3));
                k11Var.b.addView(f81Var2, mgf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        k11Var.m1.setItemAnimator(th3Var);
        uo9 uo9Var = k11Var.m1;
        int i3 = k11Var.v0;
        if (k11Var.Z1) {
            i2 = cn.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        uo9Var.setPadding(i3, 0, i3, i2);
        k11Var.E();
        k11Var.S0();
        k11Var.V1 = groupcallstreamrtmpurl.url;
        k11Var.W1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k11Var.W1);
        k11Var.X1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        k11Var.X1.setSpan(new d7c(obj, 0), 0, k11Var.X1.length(), 0);
        k11Var.Y1.O(false);
    }
}
