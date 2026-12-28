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
public abstract class zq9 {
    public static EditTextBoldCursor a(Context context, wie wieVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        cke.X(editTextBoldCursor, aje.d5, wieVar);
        editTextBoldCursor.setHintText(str);
        cke.l(editTextBoldCursor, 34, aje.B6, wieVar);
        cke.l(editTextBoldCursor, 35, aje.F6, wieVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        cke.F(editTextBoldCursor, aje.e6, aje.f6, aje.j7, wieVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        cke.C(editTextBoldCursor, aje.fg, wieVar);
        cke.l(editTextBoldCursor, 36, aje.gg, wieVar);
        return editTextBoldCursor;
    }

    public static g16 b(g16 g16Var, e eVar, final lq9 lq9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        ar9 ar9Var = lq9Var.d;
        if (ar9Var != null && (textbutton = ar9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(lq9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(lq9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    lq9Var.f.t3(true);
                    k(eVar, z, new wq9(lq9Var, (byte) 2));
                }
                return null;
            }
        }
        g16Var.b(2131231758, ki6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                lq9 lq9Var2 = lq9Var;
                switch (b) {
                    case 0:
                        zq9.i(lq9Var2, z2);
                        return;
                    default:
                        zq9.h(lq9Var2, z2);
                        return;
                }
            }
        }, false);
        g16Var.b(2131232118, ki6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                lq9 lq9Var2 = lq9Var;
                switch (b) {
                    case 0:
                        zq9.i(lq9Var2, z2);
                        return;
                    default:
                        zq9.h(lq9Var2, z2);
                        return;
                }
            }
        }, false);
        g16Var.b(2131231631, ki6.M0(2131745560, null), new dy6(eVar, lq9Var, z, (byte) 20), false);
        g16Var.c0();
        return g16Var;
    }

    public static g16 c(g16 g16Var, e eVar, final Context context, final wie wieVar, final jq9 jq9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = jq9Var.b;
        TL_iv.pageBlockButtonRow d = jq9Var.d();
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
                e(context, wieVar, jq9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, wieVar, jq9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, wieVar, jq9Var, z);
                }
                return null;
            }
        }
        g16Var.b(2131231758, ki6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                jq9 jq9Var2 = jq9Var;
                wie wieVar2 = wieVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        zq9.e(context2, wieVar2, jq9Var2, z2);
                        return;
                    default:
                        zq9.d(context2, wieVar2, jq9Var2, z2);
                        return;
                }
            }
        }, false);
        g16Var.b(2131232118, ki6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                jq9 jq9Var2 = jq9Var;
                wie wieVar2 = wieVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        zq9.e(context2, wieVar2, jq9Var2, z2);
                        return;
                    default:
                        zq9.d(context2, wieVar2, jq9Var2, z2);
                        return;
                }
            }
        }, false);
        g16Var.b(2131231631, ki6.M0(2131745560, null), new gh7(eVar, (Object) context, (Object) wieVar, (Object) jq9Var, z, (byte) 17), false);
        g16Var.c0();
        return g16Var;
    }

    public static void d(Context context, wie wieVar, jq9 jq9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = jq9Var.c();
        int i2 = jq9Var.b;
        TL_iv.pageBlockButtonRow d = jq9Var.d();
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
            i = 2131745563;
        } else {
            i = 2131745567;
        }
        g(context, wieVar, jq9Var, z, ki6.M0(i, null), ki6.M0(2131745571, null), str2, new uq9(jq9Var, (byte) 2));
    }

    public static void e(Context context, wie wieVar, jq9 jq9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = jq9Var.c();
        int i2 = jq9Var.b;
        TL_iv.pageBlockButtonRow d = jq9Var.d();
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
            i = 2131745562;
        } else {
            i = 2131745566;
        }
        g(context, wieVar, jq9Var, z, ki6.M0(i, null), ki6.M0(2131745569, null), str2, new uq9(jq9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, wie wieVar, jq9 jq9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = jq9Var.c();
        LinearLayout j = g59.j(context, 1);
        int i2 = 0;
        j.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        String M0 = ki6.M0(2131745570, null);
        int i3 = jq9Var.b;
        TL_iv.pageBlockButtonRow d = jq9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = ju9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, wieVar, M0, l);
        j.addView(a, nqh.o(-1, 64));
        ki7 ki7Var = new ki7(a, eVar, z, jq9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        }
        if (c) {
            i = 2131745561;
        } else {
            i = 2131745565;
        }
        String M02 = ki6.M0(i, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(ki6.M0(2131747396, null), new rh(c, ki7Var, a, jq9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ki6.M0(2131745568, null), new tb9(ki7Var, (byte) 9));
            String M03 = ki6.M0(2131751521, null);
            uq9 uq9Var = new uq9(jq9Var, (byte) 1);
            zeVar.t0 = M03;
            zeVar.u0 = uq9Var;
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            zeVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i2, wieVar);
    }

    public static void g(Context context, wie wieVar, jq9 jq9Var, boolean z, String str, String str2, String str3, uq9 uq9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = g59.j(context, 1);
        int i = 0;
        j.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        String M0 = ki6.M0(2131745570, null);
        int i2 = jq9Var.b;
        TL_iv.pageBlockButtonRow d = jq9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = ju9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, wieVar, M0, l);
        EditTextBoldCursor a2 = a(context, wieVar, str2, str3);
        j.addView(a, nqh.o(-1, 64));
        j.addView(a2, nqh.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        }
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(ki6.M0(2131747396, null), new bd8(a, a2, uq9Var, (byte) 7));
        if (jq9Var.c()) {
            alertDialog$Builder.h(ki6.M0(2131751521, null), new uq9(jq9Var, (byte) 3));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (jq9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, wieVar);
    }

    public static void h(lq9 lq9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        ar9 ar9Var = lq9Var.d;
        if (ar9Var != null && (textbutton = ar9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = ju9.l(lq9Var.e);
        }
        String str = l;
        lq9Var.f.t3(false);
        if (z2) {
            i = 2131745563;
        } else {
            i = 2131745567;
        }
        lq9Var.a.J(ki6.M0(i, null), ki6.M0(2131745571, null), str, false, !z, new wq9(lq9Var, (byte) 1));
    }

    public static void i(lq9 lq9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        ar9 ar9Var = lq9Var.d;
        if (ar9Var != null && (textbutton = ar9Var.a) != null) {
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
        lq9Var.f.t3(false);
        if (z2) {
            i = 2131745562;
        } else {
            i = 2131745566;
        }
        lq9Var.a.J(ki6.M0(i, null), ki6.M0(2131745569, null), str2, true, !z, new wq9(lq9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, wie wieVar) {
        ze zeVar = alertDialog$Builder.a;
        zeVar.setOnShowListener(new zi4(editTextBoldCursor, (byte) 1));
        zeVar.r(250L);
        if (i != 0 && (zeVar.d(i) instanceof TextView)) {
            cke.X((TextView) zeVar.d(i), aje.k7, wieVar);
        }
    }

    public static void k(e eVar, boolean z, yq9 yq9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        zm3 zm3Var = new zm3(bundle);
        zm3Var.H2 = new tb9(yq9Var, (byte) 8);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(zm3Var, obj);
            return;
        }
        eVar.presentFragment(zm3Var);
    }
}
