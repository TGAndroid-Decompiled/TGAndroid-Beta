package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class wc6 implements yp3, we {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public wc6(p72 p72Var, fx0 fx0Var, int i, uh9 uh9Var, TextView textView, cxc cxcVar) {
        this.b = p72Var;
        this.c = fx0Var;
        this.a = i;
        this.d = uh9Var;
        this.e = textView;
        this.f = cxcVar;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final eq3 eq3Var2 = (eq3) this.f;
        String str4 = LaunchActivity.I1;
        final long j = ((ps7) arrayList.get(0)).a;
        final TLRPC.Chat O0 = cq7.w1(launchActivity.S).O0(Long.valueOf(-j));
        final int i3 = this.a;
        if (O0 != null && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            cq7.w1(i3).I(O0, user, new qp7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.I1;
                    cn.g3(new rd6(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, O0, eq3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = uo6.M0(2131754456, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            efVar.X = cn.W2(uo6.a0("AddMembersAlertNamesText", null, 2131754392, lvc.r(user), str));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            alertDialog$Builder.j(uo6.M0(2131754456, null), new we() {
                @Override
                public final void y(ef efVar2, int i4) {
                    String str5 = LaunchActivity.I1;
                    Bundle m = yw2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    wx1 wx1Var = new wx1(m);
                    int i5 = i3;
                    v28.f(i5).k(v28.s, new Object[0]);
                    cq7.w1(i5).k(j2, user, str3, wx1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(wx1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        int i2;
        p72 p72Var = (p72) this.b;
        fx0 fx0Var = (fx0) this.c;
        uh9 uh9Var = (uh9) this.d;
        TextView textView = (TextView) this.e;
        cxc cxcVar = (cxc) this.f;
        String obj = p72Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            vh9 f = vh9.f(this.a);
            if (uh9Var == null) {
                i2 = -1;
            } else {
                i2 = uh9Var.a;
            }
            uh9 d = f.d(obj);
            if (d != null && d.a != i2) {
                cn.D3(p72Var);
                textView.setText(uo6.M0(2131752605, null));
                fx0Var.a(Boolean.TRUE);
                return;
            }
            cxcVar.a(obj);
            efVar.dismiss();
            return;
        }
        cn.D3(p72Var);
        fx0Var.a(Boolean.FALSE);
    }

    public wc6(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, eq3 eq3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = eq3Var;
    }
}
