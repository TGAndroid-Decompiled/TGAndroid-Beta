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
public abstract class xy9 {
    public static EditTextBoldCursor a(Context context, f6c f6cVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        m7c.X(editTextBoldCursor, j6c.d5, f6cVar);
        editTextBoldCursor.setHintText(str);
        m7c.l(editTextBoldCursor, 34, j6c.B6, f6cVar);
        m7c.l(editTextBoldCursor, 35, j6c.F6, f6cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        m7c.F(editTextBoldCursor, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        m7c.C(editTextBoldCursor, j6c.fg, f6cVar);
        m7c.l(editTextBoldCursor, 36, j6c.gg, f6cVar);
        return editTextBoldCursor;
    }

    public static y56 b(y56 y56Var, e eVar, final jy9 jy9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        yy9 yy9Var = jy9Var.d;
        if (yy9Var != null && (textbutton = yy9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(jy9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(jy9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    jy9Var.f.r3(true);
                    k(eVar, z, new uy9(jy9Var, (byte) 2));
                }
                return null;
            }
        }
        y56Var.b(2131231757, on6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                jy9 jy9Var2 = jy9Var;
                switch (b) {
                    case 0:
                        xy9.i(jy9Var2, z2);
                        return;
                    default:
                        xy9.h(jy9Var2, z2);
                        return;
                }
            }
        }, false);
        y56Var.b(2131232117, on6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                jy9 jy9Var2 = jy9Var;
                switch (b) {
                    case 0:
                        xy9.i(jy9Var2, z2);
                        return;
                    default:
                        xy9.h(jy9Var2, z2);
                        return;
                }
            }
        }, false);
        y56Var.b(2131231630, on6.M0(2131745602, null), new w37(eVar, jy9Var, z, (byte) 20), false);
        y56Var.c0();
        return y56Var;
    }

    public static y56 c(y56 y56Var, e eVar, final Context context, final f6c f6cVar, final hy9 hy9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = hy9Var.b;
        TL_iv.pageBlockButtonRow d = hy9Var.d();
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
                e(context, f6cVar, hy9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, f6cVar, hy9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, f6cVar, hy9Var, z);
                }
                return null;
            }
        }
        y56Var.b(2131231757, on6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                hy9 hy9Var2 = hy9Var;
                f6c f6cVar2 = f6cVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        xy9.e(context2, f6cVar2, hy9Var2, z2);
                        return;
                    default:
                        xy9.d(context2, f6cVar2, hy9Var2, z2);
                        return;
                }
            }
        }, false);
        y56Var.b(2131232117, on6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                hy9 hy9Var2 = hy9Var;
                f6c f6cVar2 = f6cVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        xy9.e(context2, f6cVar2, hy9Var2, z2);
                        return;
                    default:
                        xy9.d(context2, f6cVar2, hy9Var2, z2);
                        return;
                }
            }
        }, false);
        y56Var.b(2131231630, on6.M0(2131745602, null), new bn7(eVar, (Object) context, (Object) f6cVar, (Object) hy9Var, z, (byte) 17), false);
        y56Var.c0();
        return y56Var;
    }

    public static void d(Context context, f6c f6cVar, hy9 hy9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = hy9Var.c();
        int i2 = hy9Var.b;
        TL_iv.pageBlockButtonRow d = hy9Var.d();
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
            i = 2131745605;
        } else {
            i = 2131745609;
        }
        g(context, f6cVar, hy9Var, z, on6.M0(i, null), on6.M0(2131745613, null), str2, new sy9(hy9Var, (byte) 2));
    }

    public static void e(Context context, f6c f6cVar, hy9 hy9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = hy9Var.c();
        int i2 = hy9Var.b;
        TL_iv.pageBlockButtonRow d = hy9Var.d();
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
            i = 2131745604;
        } else {
            i = 2131745608;
        }
        g(context, f6cVar, hy9Var, z, on6.M0(i, null), on6.M0(2131745611, null), str2, new sy9(hy9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, f6c f6cVar, hy9 hy9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = hy9Var.c();
        LinearLayout k = le9.k(context, 1);
        int i2 = 0;
        k.setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
        String M0 = on6.M0(2131745612, null);
        int i3 = hy9Var.b;
        TL_iv.pageBlockButtonRow d = hy9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = i2a.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, f6cVar, M0, l);
        k.addView(a, zdf.o(-1, 64));
        ho7 ho7Var = new ho7(a, eVar, z, hy9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        }
        if (c) {
            i = 2131745603;
        } else {
            i = 2131745607;
        }
        String M02 = on6.M0(i, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M02;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(on6.M0(2131747437, null), new vg(c, ho7Var, a, hy9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(on6.M0(2131745610, null), new dp9(ho7Var, (byte) 7));
            String M03 = on6.M0(2131751557, null);
            sy9 sy9Var = new sy9(hy9Var, (byte) 1);
            eeVar.t0 = M03;
            eeVar.u0 = sy9Var;
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            eeVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i2, f6cVar);
    }

    public static void g(Context context, f6c f6cVar, hy9 hy9Var, boolean z, String str, String str2, String str3, sy9 sy9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout k = le9.k(context, 1);
        int i = 0;
        k.setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
        String M0 = on6.M0(2131745612, null);
        int i2 = hy9Var.b;
        TL_iv.pageBlockButtonRow d = hy9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = i2a.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, f6cVar, M0, l);
        EditTextBoldCursor a2 = a(context, f6cVar, str2, str3);
        k.addView(a, zdf.o(-1, 64));
        k.addView(a2, zdf.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        }
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(on6.M0(2131747437, null), new xj8(a, a2, sy9Var, (byte) 7));
        if (hy9Var.c()) {
            alertDialog$Builder.h(on6.M0(2131751557, null), new sy9(hy9Var, (byte) 3));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (hy9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, f6cVar);
    }

    public static void h(jy9 jy9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        yy9 yy9Var = jy9Var.d;
        if (yy9Var != null && (textbutton = yy9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = i2a.l(jy9Var.e);
        }
        String str = l;
        jy9Var.f.r3(false);
        if (z2) {
            i = 2131745605;
        } else {
            i = 2131745609;
        }
        jy9Var.a.J(on6.M0(i, null), on6.M0(2131745613, null), str, false, !z, new uy9(jy9Var, (byte) 1));
    }

    public static void i(jy9 jy9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        yy9 yy9Var = jy9Var.d;
        if (yy9Var != null && (textbutton = yy9Var.a) != null) {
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
        jy9Var.f.r3(false);
        if (z2) {
            i = 2131745604;
        } else {
            i = 2131745608;
        }
        jy9Var.a.J(on6.M0(i, null), on6.M0(2131745611, null), str2, true, !z, new uy9(jy9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, f6c f6cVar) {
        ee eeVar = alertDialog$Builder.a;
        eeVar.setOnShowListener(new ul4(editTextBoldCursor, (byte) 1));
        eeVar.r(250L);
        if (i != 0 && (eeVar.d(i) instanceof TextView)) {
            m7c.X((TextView) eeVar.d(i), j6c.k7, f6cVar);
        }
    }

    public static void k(e eVar, boolean z, wy9 wy9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        bp3 bp3Var = new bp3(bundle);
        bp3Var.H2 = new dp9(wy9Var, (byte) 6);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(bp3Var, obj);
            return;
        }
        eVar.presentFragment(bp3Var);
    }
}
