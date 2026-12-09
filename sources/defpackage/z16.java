package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class z16 extends vy0 {
    public static final int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public m41 o1;

    public z16(android.content.Context r33, org.telegram.tgnet.TLObject r34, java.lang.String r35, org.telegram.ui.ActionBar.e r36, defpackage.iwb r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z16.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, iwb):void");
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), bm.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, m41 m41Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (m41Var == null) {
            m41Var = m41.b0(eVar);
        }
        b41 b41Var = new b41(context, eVar.getResourceProvider());
        b41Var.a.f(2131624290, 28, 28, null);
        b41Var.b.setText(kh6.M0(2131745825, null));
        if (z) {
            M0 = kh6.M0(2131745835, null);
        } else {
            M0 = kh6.M0(2131745831, null);
        }
        b41Var.c.setText(M0);
        m41Var.b(b41Var, 2750).j();
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.F0 == this.h1 && (w0 = nwb.w0(nwb.d6, this.H0)) != this.F0) {
                H(w0);
                this.h1 = this.F0;
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
