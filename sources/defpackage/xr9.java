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
public abstract class xr9 {
    public static EditTextBoldCursor a(Context context, ayb aybVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        gzb.X(editTextBoldCursor, eyb.d5, aybVar);
        editTextBoldCursor.setHintText(str);
        gzb.l(editTextBoldCursor, 34, eyb.B6, aybVar);
        gzb.l(editTextBoldCursor, 35, eyb.F6, aybVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        gzb.F(editTextBoldCursor, eyb.e6, eyb.f6, eyb.j7, aybVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        gzb.C(editTextBoldCursor, eyb.fg, aybVar);
        gzb.l(editTextBoldCursor, 36, eyb.gg, aybVar);
        return editTextBoldCursor;
    }

    public static t06 b(t06 t06Var, e eVar, final jr9 jr9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        yr9 yr9Var = jr9Var.d;
        if (yr9Var != null && (textbutton = yr9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(jr9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(jr9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    jr9Var.f.r3(true);
                    k(eVar, z, new ur9(jr9Var, (byte) 2));
                }
                return null;
            }
        }
        t06Var.b(2131231753, ii6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                jr9 jr9Var2 = jr9Var;
                switch (b) {
                    case 0:
                        xr9.i(jr9Var2, z2);
                        return;
                    default:
                        xr9.h(jr9Var2, z2);
                        return;
                }
            }
        }, false);
        t06Var.b(2131232113, ii6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                jr9 jr9Var2 = jr9Var;
                switch (b) {
                    case 0:
                        xr9.i(jr9Var2, z2);
                        return;
                    default:
                        xr9.h(jr9Var2, z2);
                        return;
                }
            }
        }, false);
        t06Var.b(2131231628, ii6.M0(2131745638, null), new iy6(eVar, jr9Var, z, (byte) 19), false);
        t06Var.c0();
        return t06Var;
    }

    public static t06 c(t06 t06Var, e eVar, final Context context, final ayb aybVar, final hr9 hr9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = hr9Var.b;
        TL_iv.pageBlockButtonRow d = hr9Var.d();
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
                e(context, aybVar, hr9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, aybVar, hr9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, aybVar, hr9Var, z);
                }
                return null;
            }
        }
        t06Var.b(2131231753, ii6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                hr9 hr9Var2 = hr9Var;
                ayb aybVar2 = aybVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        xr9.e(context2, aybVar2, hr9Var2, z2);
                        return;
                    default:
                        xr9.d(context2, aybVar2, hr9Var2, z2);
                        return;
                }
            }
        }, false);
        t06Var.b(2131232113, ii6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                hr9 hr9Var2 = hr9Var;
                ayb aybVar2 = aybVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        xr9.e(context2, aybVar2, hr9Var2, z2);
                        return;
                    default:
                        xr9.d(context2, aybVar2, hr9Var2, z2);
                        return;
                }
            }
        }, false);
        t06Var.b(2131231628, ii6.M0(2131745638, null), new jh7(eVar, (Object) context, (Object) aybVar, (Object) hr9Var, z, (byte) 17), false);
        t06Var.c0();
        return t06Var;
    }

    public static void d(Context context, ayb aybVar, hr9 hr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = hr9Var.c();
        int i2 = hr9Var.b;
        TL_iv.pageBlockButtonRow d = hr9Var.d();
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
        g(context, aybVar, hr9Var, z, ii6.M0(i, null), ii6.M0(2131745649, null), str2, new sr9(hr9Var, (byte) 2));
    }

    public static void e(Context context, ayb aybVar, hr9 hr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = hr9Var.c();
        int i2 = hr9Var.b;
        TL_iv.pageBlockButtonRow d = hr9Var.d();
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
        g(context, aybVar, hr9Var, z, ii6.M0(i, null), ii6.M0(2131745647, null), str2, new sr9(hr9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, ayb aybVar, hr9 hr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = hr9Var.c();
        LinearLayout i2 = qs9.i(context, 1);
        int i3 = 0;
        i2.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = ii6.M0(2131745648, null);
        int i4 = hr9Var.b;
        TL_iv.pageBlockButtonRow d = hr9Var.d();
        if (d != null && i4 >= 0 && i4 < d.buttons.size()) {
            pageButton = d.buttons.get(i4);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = iv9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, aybVar, M0, l);
        i2.addView(a, j3f.o(-1, 64));
        oi7 oi7Var = new oi7(a, eVar, z, hr9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        }
        if (c) {
            i = 2131745639;
        } else {
            i = 2131745643;
        }
        String M02 = ii6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(ii6.M0(2131747473, null), new ug(c, oi7Var, a, hr9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ii6.M0(2131745646, null), new un9(oi7Var, (byte) 5));
            String M03 = ii6.M0(2131751557, null);
            sr9 sr9Var = new sr9(hr9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = sr9Var;
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            deVar.H0 = true;
            i3 = -4;
        } else {
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i3, aybVar);
    }

    public static void g(Context context, ayb aybVar, hr9 hr9Var, boolean z, String str, String str2, String str3, sr9 sr9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout i = qs9.i(context, 1);
        int i2 = 0;
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = ii6.M0(2131745648, null);
        int i3 = hr9Var.b;
        TL_iv.pageBlockButtonRow d = hr9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = iv9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, aybVar, M0, l);
        EditTextBoldCursor a2 = a(context, aybVar, str2, str3);
        i.addView(a, j3f.o(-1, 64));
        i.addView(a2, j3f.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ii6.M0(2131747473, null), new fd8(a, a2, sr9Var, (byte) 7));
        if (hr9Var.c()) {
            alertDialog$Builder.h(ii6.M0(2131751557, null), new sr9(hr9Var, (byte) 3));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (hr9Var.c()) {
            i2 = -3;
        }
        j(alertDialog$Builder, a, i2, aybVar);
    }

    public static void h(jr9 jr9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        yr9 yr9Var = jr9Var.d;
        if (yr9Var != null && (textbutton = yr9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = iv9.l(jr9Var.e);
        }
        String str = l;
        jr9Var.f.r3(false);
        if (z2) {
            i = 2131745641;
        } else {
            i = 2131745645;
        }
        jr9Var.a.J(ii6.M0(i, null), ii6.M0(2131745649, null), str, false, !z, new ur9(jr9Var, (byte) 1));
    }

    public static void i(jr9 jr9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        yr9 yr9Var = jr9Var.d;
        if (yr9Var != null && (textbutton = yr9Var.a) != null) {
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
        jr9Var.f.r3(false);
        if (z2) {
            i = 2131745640;
        } else {
            i = 2131745644;
        }
        jr9Var.a.J(ii6.M0(i, null), ii6.M0(2131745647, null), str2, true, !z, new ur9(jr9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, ayb aybVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new fi4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i != 0 && (deVar.d(i) instanceof TextView)) {
            gzb.X((TextView) deVar.d(i), eyb.k7, aybVar);
        }
    }

    public static void k(e eVar, boolean z, wr9 wr9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        om3 om3Var = new om3(bundle);
        om3Var.E2 = new un9(wr9Var, (byte) 4);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(om3Var, obj);
            return;
        }
        eVar.presentFragment(om3Var);
    }
}
