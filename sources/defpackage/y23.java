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
public abstract class y23 {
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
            String k = j10.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = jh6.a0(null, null, 2131751678, str2, k);
            } else {
                str2 = jh6.a0(null, null, 2131751680, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, t23 t23Var, ewb ewbVar) {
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
                    return jh6.a0(null, null, 2131751684, Integer.valueOf(li7.s1(i).n4.a0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = jh6.M0(2131751682, null);
                    } else {
                        a0 = jh6.a0(null, null, 2131751683, c2);
                    }
                    return am.P2(a0, jwb.Xc, ewbVar, t23Var, false);
                case 2:
                    return jh6.a0(null, null, 2131751681, b(treeSet));
                case 3:
                    return jh6.M0(2131743230, null);
                case 4:
                case 5:
                    return jh6.M0(2131743232, null);
                case 6:
                    return jh6.M0(2131751687, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, xkc xkcVar, ewb ewbVar, m41 m41Var) {
        String str;
        boolean[] zArr;
        CharSequence P2;
        m41 m41Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (m41Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    xkcVar.a(null);
                    return;
                }
                m41Var2 = m41.b0(S);
            } else {
                m41Var2 = m41Var;
            }
            if (!TextUtils.isEmpty(rjc.p(user))) {
                r = "@" + rjc.p(user);
            } else {
                r = rjc.r(user);
            }
            m41Var2.Q(2131624012, 36, am.O2(jwb.w0(jwb.vj, ewbVar), jh6.a0(null, null, 2131751689, r))).j();
            xkcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = li7.s1(i).n4.v0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        vy0 h = gp9.h(1, ewbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.N = linearLayout;
        lf0 lf0Var = new lf0(context);
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.q(user);
        lf0Var.g(user, zc0Var);
        lf0Var.setRoundRadius(am.M(40.0f));
        linearLayout.addView(lf0Var, b1f.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(am.o());
        int i2 = jwb.G6;
        hxb.X(textView, i2, ewbVar);
        ku2.q(20.0f, 1, 2131751690, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, b1f.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        hxb.X(textView2, i2, ewbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = jh6.a0(null, null, 2131751691, rjc.r(user));
        int i3 = jwb.Xc;
        textView2.setText(am.P2(a0, i3, ewbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, b1f.t(-1, -2, 55, 16, 0, 16, 22));
        jw3 jw3Var = new jw3(context, jh6.M0(2131751693, null), false, false, -1, ewbVar);
        jw3Var.d.setImeOptions(5);
        int M = am.M(16.0f);
        int i4 = jwb.d6;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i4, ewbVar));
        dxb M2 = hxb.M(i4);
        jw3Var.setBackground(b0);
        hxb.j(jw3Var, b0, M2, null, ewbVar);
        jw3Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(jw3Var, b1f.t(-1, -2, 55, 12, 0, 12, 0));
        rtb rtbVar = new rtb(context, ewbVar);
        rtbVar.setText(jh6.M0(2131751692, null));
        linearLayout.addView(rtbVar, b1f.t(-1, -2, 55, 9, 0, 9, 0));
        jw3 jw3Var2 = new jw3(context, jh6.M0(2131751688, null), false, false, 32, ewbVar);
        LinearLayout j = gp9.j(context, 0);
        jw3Var2.removeView(jw3Var2.d);
        hxb.A(jw3Var2.d, jwb.H6, ewbVar);
        jw3Var2.d.setPadding(0, am.M(15.0f), am.M(63.0f), am.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        hxb.X(textView3, i2, ewbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, am.M(15.0f), 0, am.M(15.0f));
        j.addView(textView3, b1f.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(jw3Var2.d, b1f.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        jw3Var2.addView(j, b1f.c(-1.0f, -1));
        Drawable b02 = jwb.b0(am.M(16.0f), jwb.w0(i4, ewbVar));
        dxb M3 = hxb.M(i4);
        jw3Var2.setBackground(b02);
        hxb.j(jw3Var2, b02, M3, null, ewbVar);
        jw3Var2.d.setImeOptions(6);
        jw3Var2.d.setInputType(145);
        jw3Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        jw3Var2.setText(str3);
        linearLayout.addView(jw3Var2, b1f.t(-1, -2, 55, 12, 0, 12, 0));
        jw3Var.d.setOnEditorActionListener(new t6(jw3Var2, (byte) 10));
        rtb rtbVar2 = new rtb(context, ewbVar);
        linearLayout.addView(rtbVar2, b1f.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, b1f.o(-1, -2));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        l61Var.setColor(jwb.r1(0.1f, jwb.w0(i2, ewbVar)));
        if (l61Var.getBackground() != null) {
            Drawable background = l61Var.getBackground();
            dxb K = hxb.K(0.1f, i2);
            l61Var.setBackground(background);
            str = null;
            hxb.j(l61Var, background, K, null, ewbVar);
        } else {
            str = null;
        }
        l61Var.setText(jh6.M0(2131752564, str));
        linearLayout2.addView(l61Var, b1f.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        l61 i5 = gwb.i(24, ewbVar, context, true);
        i5.setText(jh6.M0(2131751700, null));
        linearLayout2.addView(i5, b1f.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.R0 = false;
        h.O0 = true;
        h.n = true;
        h.p0(jwb.a7);
        h.F();
        new WeakReference(h);
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr4 = {4};
        t23 t23Var = new t23(h, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            P2 = jh6.M0(2131751685, null);
            zArr = zArr2;
        } else {
            zArr = zArr2;
            P2 = am.P2(jh6.a0(null, null, 2131751679, b), i3, ewbVar, t23Var, false);
        }
        d13 d13Var = new d13(rtbVar2, P2, ewbVar, (byte) 1);
        ou6 ou6Var = new ou6(iArr3, runnableArr, iArr2, i, (byte) 19);
        gx2 gx2Var = new gx2(jw3Var2, treeSet, (byte) 9);
        u23 u23Var = new u23(zArr3, iArr, ou6Var, strArr, i5, jw3Var2, treeSet, d13Var, rtbVar2, ewbVar, iArr3, runnableArr, iArr2, i, t23Var, h);
        d13Var.run();
        boolean[] zArr4 = zArr;
        v23 v23Var = new v23(zArr3, iArr, jw3Var2, treeSet, strArr, u23Var, jw3Var, iArr4, ou6Var, i5, z, i, user, zArr4, xkcVar, h, t23Var, ewbVar, rtbVar2, context);
        jw3Var2.d.addTextChangedListener(new w23(gx2Var, u23Var));
        gx2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            u23Var.run();
        }
        jw3Var2.d.setOnEditorActionListener(new t6(v23Var, (byte) 11));
        l61Var.setOnClickListener(new kh(h, (byte) 5));
        i5.setEnabled(false);
        i5.setOnClickListener(new u81(v23Var, (byte) 23));
        h.setOnDismissListener(new s23(zArr3, ou6Var, zArr4, xkcVar, iArr, i));
        h.show();
    }
}
