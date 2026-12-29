package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class x66 implements um3, re {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public x66(c61 c61Var, bw0 bw0Var, int i, ib9 ib9Var, TextView textView, ubf ubfVar) {
        this.b = c61Var;
        this.c = bw0Var;
        this.a = i;
        this.d = ib9Var;
        this.e = textView;
        this.f = ubfVar;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final k2d k2dVar = (k2d) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final an3 an3Var2 = (an3) this.f;
        String str4 = LaunchActivity.I1;
        final long j = ((bn7) arrayList.get(0)).a;
        final bxb O0 = mk7.w1(launchActivity.S).O0(Long.valueOf(-j));
        final int i3 = this.a;
        if (O0 != null && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            mk7.w1(i3).I(O0, k2dVar, new ak7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.I1;
                    nm.h3(new v76(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, O0, an3Var2, k2dVar, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = fj6.M0(2131754456, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            zeVar.X = nm.X2(fj6.a0("AddMembersAlertNamesText", null, 2131754392, faf.r(k2dVar), str));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder.j(fj6.M0(2131754456, null), new re() {
                @Override
                public final void u(ze zeVar2, int i4) {
                    String str5 = LaunchActivity.I1;
                    Bundle m = eu2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    yv1 yv1Var = new yv1(m);
                    int i5 = i3;
                    ex7.f(i5).k(ex7.s, new Object[0]);
                    mk7.w1(i5).k(j2, k2dVar, str3, yv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(yv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final void u(ze zeVar, int i) {
        int i2;
        c61 c61Var = (c61) this.b;
        bw0 bw0Var = (bw0) this.c;
        ib9 ib9Var = (ib9) this.d;
        TextView textView = (TextView) this.e;
        ubf ubfVar = (ubf) this.f;
        String obj = c61Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            jb9 f = jb9.f(this.a);
            if (ib9Var == null) {
                i2 = -1;
            } else {
                i2 = ib9Var.a;
            }
            ib9 d = f.d(obj);
            if (d != null && d.a != i2) {
                nm.E3(c61Var);
                textView.setText(fj6.M0(2131752605, null));
                bw0Var.a(Boolean.TRUE);
                return;
            }
            ubfVar.a(obj);
            zeVar.dismiss();
            return;
        }
        nm.E3(c61Var);
        bw0Var.a(Boolean.FALSE);
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }

    public x66(LaunchActivity launchActivity, int i, k2d k2dVar, String str, String str2, an3 an3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = k2dVar;
        this.d = str;
        this.e = str2;
        this.f = an3Var;
    }
}
