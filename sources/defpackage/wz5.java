package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class wz5 extends sy0 {
    public static final int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final bsb n1;
    public final iqb o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public j41 r1;

    public wz5(android.content.Context r29, org.telegram.tgnet.TLObject r30, java.lang.String r31, org.telegram.ui.ActionBar.e r32, defpackage.wue r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz5.<init>(android.content.Context, org.telegram.tgnet.TLObject, java.lang.String, org.telegram.ui.ActionBar.e, wue):void");
    }

    public static CharSequence y0(TextView textView, bsb bsbVar, int i) {
        String str = bsbVar.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), pm.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, j41 j41Var, boolean z) {
        String M0;
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (j41Var == null) {
            j41Var = j41.b0(eVar);
        }
        z31 z31Var = new z31(context, eVar.getResourceProvider());
        z31Var.a.f(2131624304, 28, 28, null);
        z31Var.b.setText(rf6.M0(2131745690, null));
        if (z) {
            M0 = rf6.M0(2131745700, null);
        } else {
            M0 = rf6.M0(2131745696, null);
        }
        z31Var.c.setText(M0);
        j41Var.b(z31Var, 2750).j();
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.I0 == this.k1 && (u0 = ave.u0(ave.X5, this.K0)) != this.I0) {
                E(u0);
                this.k1 = this.I0;
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
