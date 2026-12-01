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
                str2 = ve6.a0(null, null, 2131751676, str2, k);
            } else {
                str2 = ve6.a0(null, null, 2131751678, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, yd ydVar, ysb ysbVar) {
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
                    return ve6.a0(null, null, 2131751682, Integer.valueOf(fg7.s1(i).l4.Y.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = ve6.M0(2131751680, null);
                    } else {
                        a0 = ve6.a0(null, null, 2131751681, c2);
                    }
                    return gl.N2(a0, ctb.Xc, ysbVar, ydVar, false);
                case 2:
                    return ve6.a0(null, null, 2131751679, b(treeSet));
                case 3:
                    return ve6.M0(2131743303, null);
                case 4:
                case 5:
                    return ve6.M0(2131743305, null);
                case 6:
                    return ve6.M0(2131751685, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, shc shcVar, ysb ysbVar, p31 p31Var) {
        String str;
        int[] iArr;
        iv3 iv3Var;
        Object N2;
        p31 p31Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (p31Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    shcVar.a(null);
                    return;
                }
                p31Var2 = p31.b0(S);
            } else {
                p31Var2 = p31Var;
            }
            if (!TextUtils.isEmpty(ogc.p(user))) {
                r = "@" + ogc.p(user);
            } else {
                r = ogc.r(user);
            }
            p31Var2.Q(2131624012, 36, gl.M2(ctb.v0(ctb.xj, ysbVar), ve6.a0(null, null, 2131751687, r))).j();
            shcVar.a(null);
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
        yx0 h = mm9.h(1, ysbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.N = linearLayout;
        ne0 ne0Var = new ne0(context);
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.q(user);
        ne0Var.g(user, bc0Var);
        ne0Var.setRoundRadius(gl.M(40.0f));
        linearLayout.addView(ne0Var, uxe.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        int i2 = ctb.G6;
        aub.X(textView, i2, ysbVar);
        et2.q(20.0f, 1, 2131751688, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, uxe.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        aub.X(textView2, i2, ysbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = ve6.a0(null, null, 2131751689, ogc.r(user));
        int i3 = ctb.Xc;
        textView2.setText(gl.N2(a0, i3, ysbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, uxe.t(-1, -2, 55, 16, 0, 16, 22));
        iv3 iv3Var2 = new iv3(context, ve6.M0(2131751691, null), false, false, -1, ysbVar);
        iv3Var2.d.setImeOptions(5);
        int M = gl.M(16.0f);
        int i4 = ctb.d6;
        ShapeDrawable b0 = ctb.b0(M, ctb.v0(i4, ysbVar));
        wtb M2 = aub.M(i4);
        iv3Var2.setBackground(b0);
        aub.j(iv3Var2, b0, M2, null, ysbVar);
        iv3Var2.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(iv3Var2, uxe.t(-1, -2, 55, 12, 0, 12, 0));
        lqb lqbVar = new lqb(context, ysbVar);
        lqbVar.setText(ve6.M0(2131751690, null));
        linearLayout.addView(lqbVar, uxe.t(-1, -2, 55, 9, 0, 9, 0));
        iv3 iv3Var3 = new iv3(context, ve6.M0(2131751686, null), false, false, 32, ysbVar);
        LinearLayout i5 = mm9.i(context, 0);
        iv3Var3.removeView(iv3Var3.d);
        aub.A(iv3Var3.d, ctb.H6, ysbVar);
        iv3Var3.d.setPadding(0, gl.M(15.0f), gl.M(63.0f), gl.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        aub.X(textView3, i2, ysbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, gl.M(15.0f), 0, gl.M(15.0f));
        i5.addView(textView3, uxe.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        i5.addView(iv3Var3.d, uxe.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        iv3Var3.addView(i5, uxe.c(-1.0f, -1));
        Drawable b02 = ctb.b0(gl.M(16.0f), ctb.v0(i4, ysbVar));
        wtb M3 = aub.M(i4);
        iv3Var3.setBackground(b02);
        aub.j(iv3Var3, b02, M3, null, ysbVar);
        iv3Var3.d.setImeOptions(6);
        iv3Var3.d.setInputType(145);
        iv3Var3.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        iv3Var3.setText(str3);
        linearLayout.addView(iv3Var3, uxe.t(-1, -2, 55, 12, 0, 12, 0));
        iv3Var2.d.setOnEditorActionListener(new j(iv3Var3, (byte) 10));
        lqb lqbVar2 = new lqb(context, ysbVar);
        linearLayout.addView(lqbVar2, uxe.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, uxe.o(-1, -2));
        o51 o51Var = new o51(ysbVar, context, true);
        o51Var.setRoundRadius(24);
        o51Var.e();
        o51Var.setColor(ctb.p1(0.1f, ctb.v0(i2, ysbVar)));
        if (o51Var.getBackground() != null) {
            Drawable background = o51Var.getBackground();
            wtb K = aub.K(0.1f, i2);
            o51Var.setBackground(background);
            str = null;
            aub.j(o51Var, background, K, null, ysbVar);
        } else {
            str = null;
        }
        o51Var.setText(ve6.M0(2131752562, str));
        linearLayout2.addView(o51Var, uxe.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        o51 i6 = nsb.i(24, ysbVar, context, true);
        i6.setText(ve6.M0(2131751698, null));
        linearLayout2.addView(i6, uxe.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.R0 = false;
        h.O0 = true;
        h.n = true;
        h.p0(ctb.a7);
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
            N2 = ve6.M0(2131751683, null);
            iArr = iArr5;
            iv3Var = iv3Var2;
        } else {
            iArr = iArr5;
            iv3Var = iv3Var2;
            N2 = gl.N2(ve6.a0(null, null, 2131751677, b), i3, ysbVar, ydVar, false);
        }
        kw2 kw2Var = new kw2(lqbVar2, N2, ysbVar, (byte) 2);
        ls6 ls6Var = new ls6(iArr4, runnableArr, iArr3, i, (byte) 19);
        fw2 fw2Var = new fw2(iv3Var3, treeSet, (byte) 8);
        s13 s13Var = new s13(zArr2, iArr2, ls6Var, strArr, i6, iv3Var3, treeSet, kw2Var, lqbVar2, ysbVar, iArr4, runnableArr, iArr3, i, ydVar, h);
        kw2Var.run();
        t13 t13Var = new t13(zArr2, iArr2, iv3Var3, treeSet, strArr, s13Var, iv3Var, iArr, ls6Var, i6, z, i, user, zArr, shcVar, h, ydVar, ysbVar, lqbVar2, context);
        iv3Var3.d.addTextChangedListener(new u13(fw2Var, s13Var));
        fw2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            s13Var.run();
        }
        iv3Var3.d.setOnEditorActionListener(new j(t13Var, (byte) 11));
        o51Var.setOnClickListener(new qg(h, (byte) 5));
        i6.setEnabled(false);
        i6.setOnClickListener(new f91(t13Var, (byte) 22));
        h.setOnDismissListener(new r13(zArr2, ls6Var, zArr, shcVar, iArr2, i));
        h.show();
    }
}
