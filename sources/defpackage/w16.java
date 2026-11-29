package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class w16 implements vk3, fe {
    public final int a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public w16(g52 g52Var, kv0 kv0Var, int i, p39 p39Var, TextView textView, rfc rfcVar) {
        this.b = g52Var;
        this.c = kv0Var;
        this.a = i;
        this.d = p39Var;
        this.e = textView;
        this.f = rfcVar;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str2 = (String) this.d;
        final String str3 = (String) this.e;
        final bl3 bl3Var2 = (bl3) this.f;
        String str4 = LaunchActivity.C1;
        final long j = ((mh7) arrayList.get(0)).a;
        final TLRPC.Chat N0 = ye7.t1(launchActivity.P).N0(Long.valueOf(-j));
        final int i3 = this.a;
        if (N0 != null && (N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
            ye7.t1(i3).I(N0, user, new me7() {
                @Override
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str5) {
                    String str6 = LaunchActivity.C1;
                    hm.c3(new s26(LaunchActivity.this, str2, tL_chatAdminRights2, z3, str3, i3, N0, bl3Var2, user, j, str5));
                }
            });
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = nd6.M0(2131754456, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            if (N0 == null) {
                str = "";
            } else {
                str = N0.title;
            }
            ieVar.U = hm.S2(nd6.a0("AddMembersAlertNamesText", null, 2131754392, nec.r(user), str));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder.j(nd6.M0(2131754456, null), new fe() {
                @Override
                public final void v(ie ieVar2, int i4) {
                    String str5 = LaunchActivity.C1;
                    Bundle l = ht2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    zv1 zv1Var = new zv1(l);
                    int i5 = i3;
                    op7.f(i5).k(op7.s, new Object[0]);
                    ye7.t1(i5).k(j2, user, str3, zv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(zv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        }
        return true;
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        int i2;
        g52 g52Var = (g52) this.b;
        kv0 kv0Var = (kv0) this.c;
        p39 p39Var = (p39) this.d;
        TextView textView = (TextView) this.e;
        rfc rfcVar = (rfc) this.f;
        String obj = g52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            q39 f = q39.f(this.a);
            if (p39Var == null) {
                i2 = -1;
            } else {
                i2 = p39Var.a;
            }
            p39 d = f.d(obj);
            if (d != null && d.a != i2) {
                hm.z3(g52Var);
                textView.setText(nd6.M0(2131752611, null));
                kv0Var.a(Boolean.TRUE);
                return;
            }
            rfcVar.a(obj);
            ieVar.dismiss();
            return;
        }
        hm.z3(g52Var);
        kv0Var.a(Boolean.FALSE);
    }

    public w16(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, bl3 bl3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = bl3Var;
    }
}
