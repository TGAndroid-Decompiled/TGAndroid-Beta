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
public abstract class zr9 {
    public static EditTextBoldCursor a(Context context, cyb cybVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        izb.X(editTextBoldCursor, gyb.d5, cybVar);
        editTextBoldCursor.setHintText(str);
        izb.l(editTextBoldCursor, 34, gyb.B6, cybVar);
        izb.l(editTextBoldCursor, 35, gyb.F6, cybVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        izb.F(editTextBoldCursor, gyb.e6, gyb.f6, gyb.j7, cybVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        izb.C(editTextBoldCursor, gyb.fg, cybVar);
        izb.l(editTextBoldCursor, 36, gyb.gg, cybVar);
        return editTextBoldCursor;
    }

    public static v06 b(v06 v06Var, e eVar, final lr9 lr9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        as9 as9Var = lr9Var.d;
        if (as9Var != null && (textbutton = as9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(lr9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(lr9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    lr9Var.f.r3(true);
                    k(eVar, z, new wr9(lr9Var, (byte) 2));
                }
                return null;
            }
        }
        v06Var.b(2131231753, ki6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                lr9 lr9Var2 = lr9Var;
                switch (b) {
                    case 0:
                        zr9.i(lr9Var2, z2);
                        return;
                    default:
                        zr9.h(lr9Var2, z2);
                        return;
                }
            }
        }, false);
        v06Var.b(2131232113, ki6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                lr9 lr9Var2 = lr9Var;
                switch (b) {
                    case 0:
                        zr9.i(lr9Var2, z2);
                        return;
                    default:
                        zr9.h(lr9Var2, z2);
                        return;
                }
            }
        }, false);
        v06Var.b(2131231628, ki6.M0(2131745638, null), new ky6(eVar, lr9Var, z, (byte) 19), false);
        v06Var.c0();
        return v06Var;
    }

    public static v06 c(v06 v06Var, e eVar, final Context context, final cyb cybVar, final jr9 jr9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = jr9Var.b;
        TL_iv.pageBlockButtonRow d = jr9Var.d();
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
                e(context, cybVar, jr9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, cybVar, jr9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, cybVar, jr9Var, z);
                }
                return null;
            }
        }
        v06Var.b(2131231753, ki6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                jr9 jr9Var2 = jr9Var;
                cyb cybVar2 = cybVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        zr9.e(context2, cybVar2, jr9Var2, z2);
                        return;
                    default:
                        zr9.d(context2, cybVar2, jr9Var2, z2);
                        return;
                }
            }
        }, false);
        v06Var.b(2131232113, ki6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                jr9 jr9Var2 = jr9Var;
                cyb cybVar2 = cybVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        zr9.e(context2, cybVar2, jr9Var2, z2);
                        return;
                    default:
                        zr9.d(context2, cybVar2, jr9Var2, z2);
                        return;
                }
            }
        }, false);
        v06Var.b(2131231628, ki6.M0(2131745638, null), new lh7(eVar, (Object) context, (Object) cybVar, (Object) jr9Var, z, (byte) 17), false);
        v06Var.c0();
        return v06Var;
    }

    public static void d(Context context, cyb cybVar, jr9 jr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = jr9Var.c();
        int i2 = jr9Var.b;
        TL_iv.pageBlockButtonRow d = jr9Var.d();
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
            i = 2131745641;
        } else {
            i = 2131745645;
        }
        g(context, cybVar, jr9Var, z, ki6.M0(i, null), ki6.M0(2131745649, null), str2, new ur9(jr9Var, (byte) 2));
    }

    public static void e(Context context, cyb cybVar, jr9 jr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = jr9Var.c();
        int i2 = jr9Var.b;
        TL_iv.pageBlockButtonRow d = jr9Var.d();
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
            i = 2131745640;
        } else {
            i = 2131745644;
        }
        g(context, cybVar, jr9Var, z, ki6.M0(i, null), ki6.M0(2131745647, null), str2, new ur9(jr9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, cyb cybVar, jr9 jr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = jr9Var.c();
        LinearLayout i2 = ss9.i(context, 1);
        int i3 = 0;
        i2.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = ki6.M0(2131745648, null);
        int i4 = jr9Var.b;
        TL_iv.pageBlockButtonRow d = jr9Var.d();
        if (d != null && i4 >= 0 && i4 < d.buttons.size()) {
            pageButton = d.buttons.get(i4);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = lv9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, cybVar, M0, l);
        i2.addView(a, l3f.o(-1, 64));
        qi7 qi7Var = new qi7(a, eVar, z, jr9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
        }
        if (c) {
            i = 2131745639;
        } else {
            i = 2131745643;
        }
        String M02 = ki6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(ki6.M0(2131747473, null), new ug(c, qi7Var, a, jr9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ki6.M0(2131745646, null), new wn9(qi7Var, (byte) 5));
            String M03 = ki6.M0(2131751557, null);
            ur9 ur9Var = new ur9(jr9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = ur9Var;
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            deVar.H0 = true;
            i3 = -4;
        } else {
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i3, cybVar);
    }

    public static void g(Context context, cyb cybVar, jr9 jr9Var, boolean z, String str, String str2, String str3, ur9 ur9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout i = ss9.i(context, 1);
        int i2 = 0;
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = ki6.M0(2131745648, null);
        int i3 = jr9Var.b;
        TL_iv.pageBlockButtonRow d = jr9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = lv9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, cybVar, M0, l);
        EditTextBoldCursor a2 = a(context, cybVar, str2, str3);
        i.addView(a, l3f.o(-1, 64));
        i.addView(a2, l3f.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ki6.M0(2131747473, null), new hd8(a, a2, ur9Var, (byte) 7));
        if (jr9Var.c()) {
            alertDialog$Builder.h(ki6.M0(2131751557, null), new ur9(jr9Var, (byte) 3));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (jr9Var.c()) {
            i2 = -3;
        }
        j(alertDialog$Builder, a, i2, cybVar);
    }

    public static void h(lr9 lr9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        as9 as9Var = lr9Var.d;
        if (as9Var != null && (textbutton = as9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = lv9.l(lr9Var.e);
        }
        String str = l;
        lr9Var.f.r3(false);
        if (z2) {
            i = 2131745641;
        } else {
            i = 2131745645;
        }
        lr9Var.a.J(ki6.M0(i, null), ki6.M0(2131745649, null), str, false, !z, new wr9(lr9Var, (byte) 1));
    }

    public static void i(lr9 lr9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        as9 as9Var = lr9Var.d;
        if (as9Var != null && (textbutton = as9Var.a) != null) {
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
        lr9Var.f.r3(false);
        if (z2) {
            i = 2131745640;
        } else {
            i = 2131745644;
        }
        lr9Var.a.J(ki6.M0(i, null), ki6.M0(2131745647, null), str2, true, !z, new wr9(lr9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, cyb cybVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new fi4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i != 0 && (deVar.d(i) instanceof TextView)) {
            izb.X((TextView) deVar.d(i), gyb.k7, cybVar);
        }
    }

    public static void k(e eVar, boolean z, yr9 yr9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        om3 om3Var = new om3(bundle);
        om3Var.E2 = new wn9(yr9Var, (byte) 4);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(om3Var, obj);
            return;
        }
        eVar.presentFragment(om3Var);
    }
}
