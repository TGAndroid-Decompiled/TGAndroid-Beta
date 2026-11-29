package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class y13 {
    public static boolean a(String str, String str2) {
        if (str.length() >= str2.length() && str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length())) {
            return true;
        }
        return false;
    }

    public static String b(TreeSet treeSet) {
        ArrayList arrayList = new ArrayList(treeSet.size());
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!"gay".equalsIgnoreCase(str)) {
                arrayList.add(str);
            }
        }
        Collections.sort(arrayList);
        String str2 = "";
        for (int i = 0; i < arrayList.size(); i++) {
            String k = b10.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = nd6.a0(null, null, 2131751652, str2, k);
            } else {
                str2 = nd6.a0(null, null, 2131751654, str2, k);
            }
        }
        return str2;
    }

    public static String c(String str, TreeSet treeSet) {
        String str2 = null;
        if (a(str, "bot")) {
            return null;
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (!TextUtils.isEmpty(str3) && a(str, str3) && (str2 == null || str3.length() > str2.length())) {
                str2 = str3;
            }
        }
        return str2;
    }

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, ze zeVar, wqb wqbVar) {
        String a0;
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            upperCase.getClass();
            char c = 65535;
            switch (upperCase.hashCode()) {
                case -1970758171:
                    if (upperCase.equals("OWNER_USERNAMES_LIMIT_EXCEEDED")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1470066023:
                    if (upperCase.equals("PREMIUM_ACCOUNT_REQUIRED")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1089285943:
                    if (upperCase.equals("ADDITIONAL_USERNAME_SUFFIX_MISSING")) {
                        c = 2;
                        break;
                    }
                    break;
                case 288843630:
                    if (upperCase.equals("USERNAME_INVALID")) {
                        c = 3;
                        break;
                    }
                    break;
                case 460390132:
                    if (upperCase.equals("USERNAME_PURCHASE_AVAILABLE")) {
                        c = 4;
                        break;
                    }
                    break;
                case 533175271:
                    if (upperCase.equals("USERNAME_OCCUPIED")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1110046033:
                    if (upperCase.equals("BOT_USERNAMES_LIMIT_EXCEEDED")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return nd6.a0(null, null, 2131751658, Integer.valueOf(ye7.t1(i).m4.Y.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = nd6.M0(2131751656, null);
                    } else {
                        a0 = nd6.a0(null, null, 2131751657, c2);
                    }
                    return hm.M2(a0, brb.Xc, wqbVar, zeVar, false);
                case 2:
                    return nd6.a0(null, null, 2131751655, b(treeSet));
                case 3:
                    return nd6.M0(2131743279, null);
                case 4:
                case 5:
                    return nd6.M0(2131743281, null);
                case 6:
                    return nd6.M0(2131751661, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, rfc rfcVar, wqb wqbVar, d41 d41Var) {
        String str;
        int[] iArr;
        iv3 iv3Var;
        Object M2;
        d41 d41Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (d41Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    rfcVar.a(null);
                    return;
                }
                d41Var2 = d41.b0(S);
            } else {
                d41Var2 = d41Var;
            }
            if (!TextUtils.isEmpty(nec.p(user))) {
                r = "@" + nec.p(user);
            } else {
                r = nec.r(user);
            }
            d41Var2.Q(2131624012, 36, hm.L2(brb.v0(brb.xj, wqbVar), nd6.a0(null, null, 2131751663, r))).j();
            rfcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = ye7.t1(i).m4.u0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        my0 h = mk9.h(1, wqbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.O = linearLayout;
        df0 df0Var = new df0(context);
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.q(user);
        df0Var.g(user, rc0Var);
        df0Var.setRoundRadius(hm.L(40.0f));
        linearLayout.addView(df0Var, dve.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        int i2 = brb.G6;
        asb.X(textView, i2, wqbVar);
        ht2.r(20.0f, 1, 2131751664, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, dve.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        asb.X(textView2, i2, wqbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = nd6.a0(null, null, 2131751665, nec.r(user));
        int i3 = brb.Xc;
        textView2.setText(hm.M2(a0, i3, wqbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, dve.t(-1, -2, 55, 16, 0, 16, 22));
        iv3 iv3Var2 = new iv3(context, nd6.M0(2131751667, null), false, false, -1, wqbVar);
        iv3Var2.d.setImeOptions(5);
        int L = hm.L(16.0f);
        int i4 = brb.d6;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i4, wqbVar));
        wrb M = asb.M(i4);
        iv3Var2.setBackground(b0);
        asb.j(iv3Var2, b0, M, null, wqbVar);
        iv3Var2.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(iv3Var2, dve.t(-1, -2, 55, 12, 0, 12, 0));
        job jobVar = new job(context, wqbVar);
        jobVar.setText(nd6.M0(2131751666, null));
        linearLayout.addView(jobVar, dve.t(-1, -2, 55, 9, 0, 9, 0));
        iv3 iv3Var3 = new iv3(context, nd6.M0(2131751662, null), false, false, 32, wqbVar);
        LinearLayout j = mk9.j(context, 0);
        iv3Var3.removeView(iv3Var3.d);
        asb.A(iv3Var3.d, brb.H6, wqbVar);
        iv3Var3.d.setPadding(0, hm.L(15.0f), hm.L(63.0f), hm.L(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        asb.X(textView3, i2, wqbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, hm.L(15.0f), 0, hm.L(15.0f));
        j.addView(textView3, dve.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(iv3Var3.d, dve.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        iv3Var3.addView(j, dve.c(-1.0f, -1));
        Drawable b02 = brb.b0(hm.L(16.0f), brb.v0(i4, wqbVar));
        wrb M3 = asb.M(i4);
        iv3Var3.setBackground(b02);
        asb.j(iv3Var3, b02, M3, null, wqbVar);
        iv3Var3.d.setImeOptions(6);
        iv3Var3.d.setInputType(145);
        iv3Var3.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        iv3Var3.setText(str3);
        linearLayout.addView(iv3Var3, dve.t(-1, -2, 55, 12, 0, 12, 0));
        iv3Var2.d.setOnEditorActionListener(new j(iv3Var3, (byte) 11));
        job jobVar2 = new job(context, wqbVar);
        linearLayout.addView(jobVar2, dve.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, dve.o(-1, -2));
        c61 c61Var = new c61(wqbVar, context, true);
        c61Var.setRoundRadius(24);
        c61Var.e();
        c61Var.setColor(brb.p1(0.1f, brb.v0(i2, wqbVar)));
        if (c61Var.getBackground() != null) {
            Drawable background = c61Var.getBackground();
            wrb K = asb.K(0.1f, i2);
            c61Var.setBackground(background);
            str = null;
            asb.j(c61Var, background, K, null, wqbVar);
        } else {
            str = null;
        }
        c61Var.setText(nd6.M0(2131752538, str));
        linearLayout2.addView(c61Var, dve.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        c61 i5 = yqb.i(24, wqbVar, context, true);
        i5.setText(nd6.M0(2131751674, null));
        linearLayout2.addView(i5, dve.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.T0 = false;
        h.Q0 = true;
        h.r = true;
        h.u0(brb.a7);
        h.J();
        new WeakReference(h);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr2 = {-1};
        int[] iArr3 = {-1};
        int[] iArr4 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr5 = {4};
        ze zeVar = new ze(h, i, (byte) 29);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            M2 = nd6.M0(2131751659, null);
            iArr = iArr5;
            iv3Var = iv3Var2;
        } else {
            iArr = iArr5;
            iv3Var = iv3Var2;
            M2 = hm.M2(nd6.a0(null, null, 2131751653, b), i3, wqbVar, zeVar, false);
        }
        iw2 iw2Var = new iw2(jobVar2, M2, wqbVar, (byte) 3);
        er6 er6Var = new er6(iArr4, runnableArr, iArr3, i, (byte) 19);
        hw2 hw2Var = new hw2(iv3Var3, treeSet, (byte) 10);
        u13 u13Var = new u13(zArr2, iArr2, er6Var, strArr, i5, iv3Var3, treeSet, iw2Var, jobVar2, wqbVar, iArr4, runnableArr, iArr3, i, zeVar, h);
        iw2Var.run();
        v13 v13Var = new v13(zArr2, iArr2, iv3Var3, treeSet, strArr, u13Var, iv3Var, iArr, er6Var, i5, z, i, user, zArr, rfcVar, h, zeVar, wqbVar, jobVar2, context);
        iv3Var3.d.addTextChangedListener(new w13(hw2Var, u13Var));
        hw2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            u13Var.run();
        }
        iv3Var3.d.setOnEditorActionListener(new j(v13Var, (byte) 12));
        c61Var.setOnClickListener(new rh(h, (byte) 5));
        i5.setEnabled(false);
        i5.setOnClickListener(new l81(v13Var, (byte) 23));
        h.setOnDismissListener(new t13(zArr2, er6Var, zArr, rfcVar, iArr2, i));
        h.show();
    }
}
