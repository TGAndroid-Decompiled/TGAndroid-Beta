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
public abstract class w13 {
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
            String k = m00.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = ue6.a0(null, null, 2131751676, str2, k);
            } else {
                str2 = ue6.a0(null, null, 2131751678, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, yd ydVar, vsb vsbVar) {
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
                    return ue6.a0(null, null, 2131751682, Integer.valueOf(fg7.s1(i).l4.Y.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = ue6.M0(2131751680, null);
                    } else {
                        a0 = ue6.a0(null, null, 2131751681, c2);
                    }
                    return gl.N2(a0, zsb.Xc, vsbVar, ydVar, false);
                case 2:
                    return ue6.a0(null, null, 2131751679, b(treeSet));
                case 3:
                    return ue6.M0(2131743303, null);
                case 4:
                case 5:
                    return ue6.M0(2131743305, null);
                case 6:
                    return ue6.M0(2131751685, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, phc phcVar, vsb vsbVar, p31 p31Var) {
        String str;
        int[] iArr;
        hv3 hv3Var;
        Object N2;
        p31 p31Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (p31Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    phcVar.a(null);
                    return;
                }
                p31Var2 = p31.b0(S);
            } else {
                p31Var2 = p31Var;
            }
            if (!TextUtils.isEmpty(lgc.p(user))) {
                r = "@" + lgc.p(user);
            } else {
                r = lgc.r(user);
            }
            p31Var2.Q(2131624012, 36, gl.M2(zsb.v0(zsb.xj, vsbVar), ue6.a0(null, null, 2131751687, r))).j();
            phcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = fg7.s1(i).l4.u0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        yx0 h = jm9.h(1, vsbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.N = linearLayout;
        ne0 ne0Var = new ne0(context);
        bc0 bc0Var = new bc0((vsb) null);
        bc0Var.q(user);
        ne0Var.g(user, bc0Var);
        ne0Var.setRoundRadius(gl.M(40.0f));
        linearLayout.addView(ne0Var, rxe.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        int i2 = zsb.G6;
        xtb.X(textView, i2, vsbVar);
        et2.q(20.0f, 1, 2131751688, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, rxe.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        xtb.X(textView2, i2, vsbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = ue6.a0(null, null, 2131751689, lgc.r(user));
        int i3 = zsb.Xc;
        textView2.setText(gl.N2(a0, i3, vsbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, rxe.t(-1, -2, 55, 16, 0, 16, 22));
        hv3 hv3Var2 = new hv3(context, ue6.M0(2131751691, null), false, false, -1, vsbVar);
        hv3Var2.d.setImeOptions(5);
        int M = gl.M(16.0f);
        int i4 = zsb.d6;
        ShapeDrawable b0 = zsb.b0(M, zsb.v0(i4, vsbVar));
        ttb M2 = xtb.M(i4);
        hv3Var2.setBackground(b0);
        xtb.j(hv3Var2, b0, M2, null, vsbVar);
        hv3Var2.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(hv3Var2, rxe.t(-1, -2, 55, 12, 0, 12, 0));
        iqb iqbVar = new iqb(context, vsbVar);
        iqbVar.setText(ue6.M0(2131751690, null));
        linearLayout.addView(iqbVar, rxe.t(-1, -2, 55, 9, 0, 9, 0));
        hv3 hv3Var3 = new hv3(context, ue6.M0(2131751686, null), false, false, 32, vsbVar);
        LinearLayout i5 = jm9.i(context, 0);
        hv3Var3.removeView(hv3Var3.d);
        xtb.A(hv3Var3.d, zsb.H6, vsbVar);
        hv3Var3.d.setPadding(0, gl.M(15.0f), gl.M(63.0f), gl.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        xtb.X(textView3, i2, vsbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, gl.M(15.0f), 0, gl.M(15.0f));
        i5.addView(textView3, rxe.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        i5.addView(hv3Var3.d, rxe.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        hv3Var3.addView(i5, rxe.c(-1.0f, -1));
        Drawable b02 = zsb.b0(gl.M(16.0f), zsb.v0(i4, vsbVar));
        ttb M3 = xtb.M(i4);
        hv3Var3.setBackground(b02);
        xtb.j(hv3Var3, b02, M3, null, vsbVar);
        hv3Var3.d.setImeOptions(6);
        hv3Var3.d.setInputType(145);
        hv3Var3.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        hv3Var3.setText(str3);
        linearLayout.addView(hv3Var3, rxe.t(-1, -2, 55, 12, 0, 12, 0));
        hv3Var2.d.setOnEditorActionListener(new j(hv3Var3, (byte) 10));
        iqb iqbVar2 = new iqb(context, vsbVar);
        linearLayout.addView(iqbVar2, rxe.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, rxe.o(-1, -2));
        o51 o51Var = new o51(vsbVar, context, true);
        o51Var.setRoundRadius(24);
        o51Var.e();
        o51Var.setColor(zsb.p1(0.1f, zsb.v0(i2, vsbVar)));
        if (o51Var.getBackground() != null) {
            Drawable background = o51Var.getBackground();
            ttb K = xtb.K(0.1f, i2);
            o51Var.setBackground(background);
            str = null;
            xtb.j(o51Var, background, K, null, vsbVar);
        } else {
            str = null;
        }
        o51Var.setText(ue6.M0(2131752562, str));
        linearLayout2.addView(o51Var, rxe.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        o51 i6 = ksb.i(24, vsbVar, context, true);
        i6.setText(ue6.M0(2131751698, null));
        linearLayout2.addView(i6, rxe.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.R0 = false;
        h.O0 = true;
        h.n = true;
        h.p0(zsb.a7);
        h.G();
        new WeakReference(h);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr2 = {-1};
        int[] iArr3 = {-1};
        int[] iArr4 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr5 = {4};
        yd ydVar = new yd(h, i, (byte) 29);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            N2 = ue6.M0(2131751683, null);
            iArr = iArr5;
            hv3Var = hv3Var2;
        } else {
            iArr = iArr5;
            hv3Var = hv3Var2;
            N2 = gl.N2(ue6.a0(null, null, 2131751677, b), i3, vsbVar, ydVar, false);
        }
        kw2 kw2Var = new kw2(iqbVar2, N2, vsbVar, (byte) 2);
        ks6 ks6Var = new ks6(iArr4, runnableArr, iArr3, i, (byte) 19);
        fw2 fw2Var = new fw2(hv3Var3, treeSet, (byte) 8);
        s13 s13Var = new s13(zArr2, iArr2, ks6Var, strArr, i6, hv3Var3, treeSet, kw2Var, iqbVar2, vsbVar, iArr4, runnableArr, iArr3, i, ydVar, h);
        kw2Var.run();
        t13 t13Var = new t13(zArr2, iArr2, hv3Var3, treeSet, strArr, s13Var, hv3Var, iArr, ks6Var, i6, z, i, user, zArr, phcVar, h, ydVar, vsbVar, iqbVar2, context);
        hv3Var3.d.addTextChangedListener(new u13(fw2Var, s13Var));
        fw2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            s13Var.run();
        }
        hv3Var3.d.setOnEditorActionListener(new j(t13Var, (byte) 11));
        o51Var.setOnClickListener(new qg(h, (byte) 5));
        i6.setEnabled(false);
        i6.setOnClickListener(new f91(t13Var, (byte) 22));
        h.setOnDismissListener(new r13(zArr2, ks6Var, zArr, phcVar, iArr2, i));
        h.show();
    }
}
