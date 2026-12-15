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
public final class w51 extends vjc implements ov7 {
    public static de e;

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

    public static void h0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, ayb aybVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof nwa) && ((nwa) Q.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, aybVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, aybVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = ii6.M0(2131752674, null);
        de deVar = alertDialog$Builder2.a;
        deVar.S = M0;
        t51 t51Var = new t51(activity, aybVar);
        qy6.d0(i).O(bm.G0(), true);
        t51Var.setInputType(49153);
        t51Var.setTextSize(1, 18.0f);
        t51Var.setText(tL_businessChatLink.title);
        int i2 = eyb.d5;
        gzb.X(t51Var, i2, aybVar);
        gzb.l(t51Var, 34, eyb.Gi, aybVar);
        gzb.l(t51Var, 30, eyb.He, null);
        t51Var.setHintText(ii6.M0(2131752676, null));
        t51Var.setSingleLine(true);
        t51Var.setFocusable(true);
        gzb.F(t51Var, eyb.e6, eyb.f6, eyb.j7, aybVar);
        t51Var.setImeOptions(6);
        t51Var.setBackgroundDrawable(null);
        t51Var.setPadding(0, 0, bm.M(42.0f), 0);
        LinearLayout k = zu2.k(activity, 1);
        TextView textView = new TextView(activity);
        gzb.X(textView, i2, aybVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ii6.M0(2131752675, null));
        k.addView(textView, j3f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        k.addView(t51Var, j3f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(k);
        deVar.a = bm.M(292.0f);
        t51Var.setOnEditorActionListener(new vf(t51Var, i, tL_businessChatLink, deVarArr, view, (byte) 1));
        alertDialog$Builder2.j(ii6.M0(2131751313, null), new wf(t51Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(ii6.M0(2131752564, null), new ao0((byte) 14));
        if (z) {
            e = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(view, (byte) 0));
            e.setOnShowListener(new ch(t51Var, (byte) 2));
            e.r(250L);
        } else {
            deVar.P = new y0(view, t51Var, (byte) 12);
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o1(t51Var, (byte) 9));
            deVarArr[0].setOnShowListener(new s51(view, t51Var, (byte) 0));
            deVarArr[0].show();
        }
        deVarArr[0].k0 = false;
        t51Var.setSelection(t51Var.getText().length());
    }

    @Override
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        String a0;
        String M0 = ii6.M0(2131752685, null);
        String M02 = ii6.M0(2131752678, null);
        iic iicVar = new iic(2);
        iicVar.m = M0;
        iicVar.p = M02;
        iicVar.k = 2131623940;
        arrayList.add(iicVar);
        tjcVar.V();
        a61 d = a61.d(this.currentAccount);
        if (d.b.size() < mj7.s1(d.a).n4.v2.f()) {
            iic c = iic.c(1, 2131231848, ii6.M0(2131752684, null));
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
            iic iicVar2 = new iic(29);
            iicVar2.H = obj2;
            arrayList.add(iicVar2);
        }
        tjcVar.U();
        TLRPC.User f = glc.h(this.currentAccount).f();
        String l = o40.l(new StringBuilder(), mj7.s1(this.currentAccount).P2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = tlc.p(f);
        if (p != null) {
            arrayList3.add(l.concat(p));
        }
        ArrayList v = by2.r(this.currentAccount).v(6);
        ArrayList v2 = by2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (e0(v) != 1 || e0(v2) != 2)) {
            StringBuilder m = o40.m(l, "+");
            m.append(f.phone);
            arrayList3.add(m.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = ii6.a0(null, null, 2131752679, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = ii6.a0(null, null, 2131752680, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    pj pjVar = new pj(o40.j("https://", str), (xwb) null);
                    pjVar.f = this;
                    spannableString.setSpan(pjVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(iic.E(spannableString));
        }
    }

    @Override
    public final CharSequence b0() {
        return ii6.M0(2131752685, null);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(ii6.M0(2131752685, null));
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.h3.r = false;
        return this.fragmentView;
    }

    @Override
    public final boolean d0(iic iicVar, View view) {
        if (iicVar.a == 29) {
            Object obj = iicVar.H;
            if (obj instanceof v51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((v51) obj).a;
                t06 K = t06.K(this, view);
                K.b(2131232113, ii6.M0(2131751726, null), new ct0(tL_businessChatLink, (byte) 13), false);
                K.b(2131232373, ii6.M0(2131748643, null), new Runnable(this) {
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
                                String M0 = ii6.M0(2131752682, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = ii6.M0(2131752683, null);
                                alertDialog$Builder.j(ii6.M0(2131745963, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                w51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    gzb.X(textView, eyb.k7, w51Var.getResourceProvider());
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
                K.b(2131232126, ii6.M0(2131745920, null), new Runnable(this) {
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
                                String M0 = ii6.M0(2131752682, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = ii6.M0(2131752683, null);
                                alertDialog$Builder.j(ii6.M0(2131745963, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                w51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    gzb.X(textView, eyb.k7, w51Var.getResourceProvider());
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
                K.b(2131232118, ii6.M0(2131751557, null), new Runnable(this) {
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
                                String M0 = ii6.M0(2131752682, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = ii6.M0(2131752683, null);
                                alertDialog$Builder.j(ii6.M0(2131745963, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                w51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    gzb.X(textView, eyb.k7, w51Var.getResourceProvider());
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
                K.Z(this.a.b1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tjc tjcVar;
        if (i != sv7.L1 && i != sv7.m0) {
            if (i == sv7.M1) {
                Bundle j = e37.j(6, "chatMode");
                j.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new gw1(j));
                return;
            } else if (i == sv7.N1) {
                a61.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        za zaVar = this.a;
        if (zaVar != null && (tjcVar = zaVar.h3) != null) {
            tjcVar.O(true);
        }
    }

    public final void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        h0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final void g0(TL_account.TL_businessChatLink tL_businessChatLink) {
        a61.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        de deVar = e;
        if (deVar != null && deVar.isShowing()) {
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
        getNotificationCenter().b(this, sv7.L1);
        getNotificationCenter().b(this, sv7.M1);
        getNotificationCenter().b(this, sv7.N1);
        getNotificationCenter().b(this, sv7.m0);
        a61 d = a61.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        by2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, sv7.L1);
        getNotificationCenter().n(this, sv7.M1);
        getNotificationCenter().n(this, sv7.N1);
        getNotificationCenter().n(this, sv7.m0);
        e41.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
