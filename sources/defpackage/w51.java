package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w51 extends thc implements nu7 {
    public static ce e;

    public static int e0(ArrayList arrayList) {
        boolean z = true;
        boolean z2 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) arrayList.get(i);
            if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowChatParticipants)) {
                if (!(privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants)) {
                    if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowUsers)) {
                        if (!(privacyRule instanceof TLRPC.TL_privacyValueDisallowUsers)) {
                            if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowPremium) && z) {
                                if (privacyRule instanceof TLRPC.TL_privacyValueAllowAll) {
                                    z = false;
                                } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowAll) {
                                    z = true;
                                } else {
                                    z = true;
                                }
                            }
                        }
                    }
                }
                z2 = true;
            }
        }
        if (!z || (z && z2)) {
            return 0;
        }
        if (z) {
            return 2;
        }
        return 1;
    }

    public static void h0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, ewb ewbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e Q = LaunchActivity.Q();
        Activity X = am.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof bva) && ((bva) Q.getFragmentView()).J() > am.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ce[] ceVarArr = new ce[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = jh6.M0(2131752674, null);
        ce ceVar = alertDialog$Builder2.a;
        ceVar.S = M0;
        t51 t51Var = new t51(activity, ewbVar);
        rx6.d0(i).O(am.G0(), true);
        t51Var.setInputType(49153);
        t51Var.setTextSize(1, 18.0f);
        t51Var.setText(tL_businessChatLink.title);
        int i2 = jwb.j5;
        hxb.X(t51Var, i2, ewbVar);
        hxb.l(t51Var, 34, jwb.Mi, ewbVar);
        hxb.l(t51Var, 30, jwb.Ne, null);
        t51Var.setHintText(jh6.M0(2131752676, null));
        t51Var.setSingleLine(true);
        t51Var.setFocusable(true);
        hxb.F(t51Var, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        t51Var.setImeOptions(6);
        t51Var.setBackgroundDrawable(null);
        t51Var.setPadding(0, 0, am.M(42.0f), 0);
        LinearLayout l = ku2.l(activity, 1);
        TextView textView = new TextView(activity);
        hxb.X(textView, i2, ewbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(jh6.M0(2131752675, null));
        l.addView(textView, b1f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(t51Var, b1f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(l);
        ceVar.a = am.M(292.0f);
        t51Var.setOnEditorActionListener(new uf(t51Var, i, tL_businessChatLink, ceVarArr, view, (byte) 1));
        alertDialog$Builder2.j(jh6.M0(2131751313, null), new vf(t51Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(jh6.M0(2131752564, null), new ao0((byte) 14));
        if (z) {
            e = ceVar;
            ceVarArr[0] = ceVar;
            ceVar.setOnDismissListener(new r51(view, (byte) 0));
            e.setOnShowListener(new bh(t51Var, (byte) 2));
            e.r(250L);
        } else {
            ceVar.P = new y0(view, t51Var, (byte) 12);
            ceVarArr[0] = ceVar;
            ceVar.setOnDismissListener(new o1(t51Var, (byte) 9));
            ceVarArr[0].setOnShowListener(new s51(view, t51Var, (byte) 0));
            ceVarArr[0].show();
        }
        ceVarArr[0].k0 = false;
        t51Var.setSelection(t51Var.getText().length());
    }

    @Override
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        String a0;
        String M0 = jh6.M0(2131752685, null);
        String M02 = jh6.M0(2131752678, null);
        ggc ggcVar = new ggc(2);
        ggcVar.m = M0;
        ggcVar.p = M02;
        ggcVar.k = 2131623940;
        arrayList.add(ggcVar);
        rhcVar.V();
        a61 d = a61.d(this.currentAccount);
        if (d.b.size() < li7.s1(d.a).n4.w2.f()) {
            ggc c = ggc.c(1, 2131231848, jh6.M0(2131752684, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = a61.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ?? obj2 = new Object();
            obj2.a = (TL_account.TL_businessChatLink) obj;
            ggc ggcVar2 = new ggc(29);
            ggcVar2.H = obj2;
            arrayList.add(ggcVar2);
        }
        rhcVar.U();
        TLRPC.User f = djc.h(this.currentAccount).f();
        String k = j10.k(new StringBuilder(), li7.s1(this.currentAccount).P2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = rjc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = px2.r(this.currentAccount).v(6);
        ArrayList v2 = px2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (e0(v) != 1 || e0(v2) != 2)) {
            StringBuilder l = j10.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = jh6.a0(null, null, 2131752679, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = jh6.a0(null, null, 2131752680, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    oj ojVar = new oj(j10.i("https://", str), (bvb) null);
                    ojVar.f = this;
                    spannableString.setSpan(ojVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(ggc.D(spannableString));
        }
    }

    @Override
    public final CharSequence b0() {
        return jh6.M0(2131752685, null);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(jh6.M0(2131752685, null));
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.h3.r = false;
        return this.fragmentView;
    }

    @Override
    public final boolean d0(ggc ggcVar, View view) {
        if (ggcVar.a == 29) {
            Object obj = ggcVar.H;
            if (obj instanceof v51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((v51) obj).a;
                uz5 K = uz5.K(this, view);
                K.b(2131232113, jh6.M0(2131751726, null), new ct0(tL_businessChatLink, (byte) 13), false);
                K.b(2131232373, jh6.M0(2131748652, null), new Runnable(this) {
                    public final w51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        w51 w51Var = this.b;
                        switch (b) {
                            case 0:
                                w51Var.f0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w51Var.getResourceProvider(), w51Var.getParentActivity());
                                String M0 = jh6.M0(2131752682, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = jh6.M0(2131752683, null);
                                alertDialog$Builder.j(jh6.M0(2131745979, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                w51Var.showDialog(ceVar);
                                TextView textView = (TextView) ceVar.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, w51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(w51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                w51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232126, jh6.M0(2131745936, null), new Runnable(this) {
                    public final w51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        w51 w51Var = this.b;
                        switch (b) {
                            case 0:
                                w51Var.f0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w51Var.getResourceProvider(), w51Var.getParentActivity());
                                String M0 = jh6.M0(2131752682, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = jh6.M0(2131752683, null);
                                alertDialog$Builder.j(jh6.M0(2131745979, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                w51Var.showDialog(ceVar);
                                TextView textView = (TextView) ceVar.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, w51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(w51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                w51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232118, jh6.M0(2131751557, null), new Runnable(this) {
                    public final w51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        w51 w51Var = this.b;
                        switch (b) {
                            case 0:
                                w51Var.f0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w51Var.getResourceProvider(), w51Var.getParentActivity());
                                String M0 = jh6.M0(2131752682, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = jh6.M0(2131752683, null);
                                alertDialog$Builder.j(jh6.M0(2131745979, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                w51Var.showDialog(ceVar);
                                TextView textView = (TextView) ceVar.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, w51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(w51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                w51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, true);
                K.Z(this.a.a1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rhc rhcVar;
        if (i != ru7.L1 && i != ru7.m0) {
            if (i == ru7.M1) {
                Bundle j = xz6.j(6, "chatMode");
                j.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new hw1(j));
                return;
            } else if (i == ru7.N1) {
                a61.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        ya yaVar = this.a;
        if (yaVar != null && (rhcVar = yaVar.h3) != null) {
            rhcVar.O(true);
        }
    }

    public final void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        h0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final void g0(TL_account.TL_businessChatLink tL_businessChatLink) {
        a61.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ce ceVar = e;
        if (ceVar != null && ceVar.isShowing()) {
            if (z) {
                e.dismiss();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ru7.L1);
        getNotificationCenter().b(this, ru7.M1);
        getNotificationCenter().b(this, ru7.N1);
        getNotificationCenter().b(this, ru7.m0);
        a61 d = a61.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        px2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ru7.L1);
        getNotificationCenter().n(this, ru7.M1);
        getNotificationCenter().n(this, ru7.N1);
        getNotificationCenter().n(this, ru7.m0);
        e41.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
