package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class wq9 {
    public static EditTextBoldCursor a(Context context, iwb iwbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        lxb.X(editTextBoldCursor, nwb.j5, iwbVar);
        editTextBoldCursor.setHintText(str);
        lxb.l(editTextBoldCursor, 34, nwb.H6, iwbVar);
        lxb.l(editTextBoldCursor, 35, nwb.L6, iwbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        lxb.F(editTextBoldCursor, nwb.k6, nwb.l6, nwb.p7, iwbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        lxb.C(editTextBoldCursor, nwb.lg, iwbVar);
        lxb.l(editTextBoldCursor, 36, nwb.mg, iwbVar);
        return editTextBoldCursor;
    }

    public static wz5 b(wz5 wz5Var, e eVar, final iq9 iq9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        xq9 xq9Var = iq9Var.d;
        if (xq9Var != null && (textbutton = xq9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(iq9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(iq9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    iq9Var.f.r3(true);
                    k(eVar, z, new tq9(iq9Var, (byte) 2));
                }
                return null;
            }
        }
        wz5Var.b(2131231753, kh6.M0(2131752184, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                iq9 iq9Var2 = iq9Var;
                switch (b) {
                    case 0:
                        wq9.i(iq9Var2, z2);
                        return;
                    default:
                        wq9.h(iq9Var2, z2);
                        return;
                }
            }
        }, false);
        wz5Var.b(2131232113, kh6.M0(2131751725, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                iq9 iq9Var2 = iq9Var;
                switch (b) {
                    case 0:
                        wq9.i(iq9Var2, z2);
                        return;
                    default:
                        wq9.h(iq9Var2, z2);
                        return;
                }
            }
        }, false);
        wz5Var.b(2131231628, kh6.M0(2131745662, null), new ox6(eVar, iq9Var, z, (byte) 20), false);
        wz5Var.c0();
        return wz5Var;
    }

    public static wz5 c(wz5 wz5Var, e eVar, final Context context, final iwb iwbVar, final gq9 gq9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = gq9Var.b;
        TL_iv.pageBlockButtonRow d = gq9Var.d();
        if (d != null && i >= 0 && i < d.buttons.size()) {
            pageButton = d.buttons.get(i);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            inlineButtonType = null;
        } else {
            inlineButtonType = pageButton.type;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                e(context, iwbVar, gq9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, iwbVar, gq9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, iwbVar, gq9Var, z);
                }
                return null;
            }
        }
        wz5Var.b(2131231753, kh6.M0(2131752184, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                gq9 gq9Var2 = gq9Var;
                iwb iwbVar2 = iwbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        wq9.e(context2, iwbVar2, gq9Var2, z2);
                        return;
                    default:
                        wq9.d(context2, iwbVar2, gq9Var2, z2);
                        return;
                }
            }
        }, false);
        wz5Var.b(2131232113, kh6.M0(2131751725, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                gq9 gq9Var2 = gq9Var;
                iwb iwbVar2 = iwbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        wq9.e(context2, iwbVar2, gq9Var2, z2);
                        return;
                    default:
                        wq9.d(context2, iwbVar2, gq9Var2, z2);
                        return;
                }
            }
        }, false);
        wz5Var.b(2131231628, kh6.M0(2131745662, null), new vg7(eVar, (Object) context, (Object) iwbVar, (Object) gq9Var, z, (byte) 17), false);
        wz5Var.c0();
        return wz5Var;
    }

    public static void d(Context context, iwb iwbVar, gq9 gq9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = gq9Var.c();
        int i2 = gq9Var.b;
        TL_iv.pageBlockButtonRow d = gq9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            inlineButtonType = null;
        } else {
            inlineButtonType = pageButton.type;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            str = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            str = "";
        }
        String str2 = str;
        if (c) {
            i = 2131745665;
        } else {
            i = 2131745669;
        }
        g(context, iwbVar, gq9Var, z, kh6.M0(i, null), kh6.M0(2131745673, null), str2, new rq9(gq9Var, (byte) 2));
    }

    public static void e(Context context, iwb iwbVar, gq9 gq9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = gq9Var.c();
        int i2 = gq9Var.b;
        TL_iv.pageBlockButtonRow d = gq9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            inlineButtonType = null;
        } else {
            inlineButtonType = pageButton.type;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            str = ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url;
        } else {
            str = "http://";
        }
        String str2 = str;
        if (c) {
            i = 2131745664;
        } else {
            i = 2131745668;
        }
        g(context, iwbVar, gq9Var, z, kh6.M0(i, null), kh6.M0(2131745671, null), str2, new rq9(gq9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, iwb iwbVar, gq9 gq9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = gq9Var.c();
        LinearLayout j = op9.j(context, 1);
        int i2 = 0;
        j.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = kh6.M0(2131745672, null);
        int i3 = gq9Var.b;
        TL_iv.pageBlockButtonRow d = gq9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = hu9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, iwbVar, M0, l);
        j.addView(a, k1f.o(-1, 64));
        nh7 nh7Var = new nh7(a, eVar, z, gq9Var, (byte) 13);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        }
        if (c) {
            i = 2131745663;
        } else {
            i = 2131745667;
        }
        String M02 = kh6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(kh6.M0(2131747497, null), new ug(c, nh7Var, a, gq9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(kh6.M0(2131745670, null), new qj9(nh7Var, (byte) 6));
            String M03 = kh6.M0(2131751556, null);
            rq9 rq9Var = new rq9(gq9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = rq9Var;
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            deVar.H0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        }
        j(alertDialog$Builder, a, i2, iwbVar);
    }

    public static void g(Context context, iwb iwbVar, gq9 gq9Var, boolean z, String str, String str2, String str3, rq9 rq9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = op9.j(context, 1);
        int i = 0;
        j.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = kh6.M0(2131745672, null);
        int i2 = gq9Var.b;
        TL_iv.pageBlockButtonRow d = gq9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = hu9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, iwbVar, M0, l);
        EditTextBoldCursor a2 = a(context, iwbVar, str2, str3);
        j.addView(a, k1f.o(-1, 64));
        j.addView(a2, k1f.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(kh6.M0(2131747497, null), new ic8(a, a2, rq9Var, (byte) 7));
        if (gq9Var.c()) {
            alertDialog$Builder.h(kh6.M0(2131751556, null), new rq9(gq9Var, (byte) 3));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        } else {
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (gq9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, iwbVar);
    }

    public static void h(iq9 iq9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        xq9 xq9Var = iq9Var.d;
        if (xq9Var != null && (textbutton = xq9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = hu9.l(iq9Var.e);
        }
        String str = l;
        iq9Var.f.r3(false);
        if (z2) {
            i = 2131745665;
        } else {
            i = 2131745669;
        }
        iq9Var.a.J(kh6.M0(i, null), kh6.M0(2131745673, null), str, false, !z, new tq9(iq9Var, (byte) 1));
    }

    public static void i(iq9 iq9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        xq9 xq9Var = iq9Var.d;
        if (xq9Var != null && (textbutton = xq9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        if (z2) {
            str = ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url;
        } else {
            str = "http://";
        }
        String str2 = str;
        iq9Var.f.r3(false);
        if (z2) {
            i = 2131745664;
        } else {
            i = 2131745668;
        }
        iq9Var.a.J(kh6.M0(i, null), kh6.M0(2131745671, null), str2, true, !z, new tq9(iq9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, iwb iwbVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new qh4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i != 0 && (deVar.d(i) instanceof TextView)) {
            lxb.X((TextView) deVar.d(i), nwb.q7, iwbVar);
        }
    }

    public static void k(e eVar, boolean z, vq9 vq9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        bm3 bm3Var = new bm3(bundle);
        bm3Var.E2 = new qj9(vq9Var, (byte) 5);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(bm3Var, obj);
            return;
        }
        eVar.presentFragment(bm3Var);
    }
}
