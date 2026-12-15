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
public abstract class wr9 {
    public static EditTextBoldCursor a(Context context, yxb yxbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        ezb.X(editTextBoldCursor, cyb.d5, yxbVar);
        editTextBoldCursor.setHintText(str);
        ezb.l(editTextBoldCursor, 34, cyb.B6, yxbVar);
        ezb.l(editTextBoldCursor, 35, cyb.F6, yxbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        ezb.F(editTextBoldCursor, cyb.e6, cyb.f6, cyb.j7, yxbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        ezb.C(editTextBoldCursor, cyb.fg, yxbVar);
        ezb.l(editTextBoldCursor, 36, cyb.gg, yxbVar);
        return editTextBoldCursor;
    }

    public static s06 b(s06 s06Var, e eVar, final ir9 ir9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        xr9 xr9Var = ir9Var.d;
        if (xr9Var != null && (textbutton = xr9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(ir9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(ir9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    ir9Var.f.r3(true);
                    k(eVar, z, new tr9(ir9Var, (byte) 2));
                }
                return null;
            }
        }
        s06Var.b(2131231753, hi6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                ir9 ir9Var2 = ir9Var;
                switch (b) {
                    case 0:
                        wr9.i(ir9Var2, z2);
                        return;
                    default:
                        wr9.h(ir9Var2, z2);
                        return;
                }
            }
        }, false);
        s06Var.b(2131232113, hi6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                ir9 ir9Var2 = ir9Var;
                switch (b) {
                    case 0:
                        wr9.i(ir9Var2, z2);
                        return;
                    default:
                        wr9.h(ir9Var2, z2);
                        return;
                }
            }
        }, false);
        s06Var.b(2131231628, hi6.M0(2131745638, null), new hy6(eVar, ir9Var, z, (byte) 19), false);
        s06Var.c0();
        return s06Var;
    }

    public static s06 c(s06 s06Var, e eVar, final Context context, final yxb yxbVar, final gr9 gr9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = gr9Var.b;
        TL_iv.pageBlockButtonRow d = gr9Var.d();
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
                e(context, yxbVar, gr9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, yxbVar, gr9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, yxbVar, gr9Var, z);
                }
                return null;
            }
        }
        s06Var.b(2131231753, hi6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                gr9 gr9Var2 = gr9Var;
                yxb yxbVar2 = yxbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        wr9.e(context2, yxbVar2, gr9Var2, z2);
                        return;
                    default:
                        wr9.d(context2, yxbVar2, gr9Var2, z2);
                        return;
                }
            }
        }, false);
        s06Var.b(2131232113, hi6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                gr9 gr9Var2 = gr9Var;
                yxb yxbVar2 = yxbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        wr9.e(context2, yxbVar2, gr9Var2, z2);
                        return;
                    default:
                        wr9.d(context2, yxbVar2, gr9Var2, z2);
                        return;
                }
            }
        }, false);
        s06Var.b(2131231628, hi6.M0(2131745638, null), new ih7(eVar, (Object) context, (Object) yxbVar, (Object) gr9Var, z, (byte) 17), false);
        s06Var.c0();
        return s06Var;
    }

    public static void d(Context context, yxb yxbVar, gr9 gr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = gr9Var.c();
        int i2 = gr9Var.b;
        TL_iv.pageBlockButtonRow d = gr9Var.d();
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
        g(context, yxbVar, gr9Var, z, hi6.M0(i, null), hi6.M0(2131745649, null), str2, new rr9(gr9Var, (byte) 2));
    }

    public static void e(Context context, yxb yxbVar, gr9 gr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = gr9Var.c();
        int i2 = gr9Var.b;
        TL_iv.pageBlockButtonRow d = gr9Var.d();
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
        g(context, yxbVar, gr9Var, z, hi6.M0(i, null), hi6.M0(2131745647, null), str2, new rr9(gr9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, yxb yxbVar, gr9 gr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = gr9Var.c();
        LinearLayout i2 = ps9.i(context, 1);
        int i3 = 0;
        i2.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = hi6.M0(2131745648, null);
        int i4 = gr9Var.b;
        TL_iv.pageBlockButtonRow d = gr9Var.d();
        if (d != null && i4 >= 0 && i4 < d.buttons.size()) {
            pageButton = d.buttons.get(i4);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = hv9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, yxbVar, M0, l);
        i2.addView(a, h3f.o(-1, 64));
        ni7 ni7Var = new ni7(a, eVar, z, gr9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        }
        if (c) {
            i = 2131745639;
        } else {
            i = 2131745643;
        }
        String M02 = hi6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(hi6.M0(2131747473, null), new ug(c, ni7Var, a, gr9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(hi6.M0(2131745646, null), new tn9(ni7Var, (byte) 5));
            String M03 = hi6.M0(2131751557, null);
            rr9 rr9Var = new rr9(gr9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = rr9Var;
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            deVar.H0 = true;
            i3 = -4;
        } else {
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i3, yxbVar);
    }

    public static void g(Context context, yxb yxbVar, gr9 gr9Var, boolean z, String str, String str2, String str3, rr9 rr9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout i = ps9.i(context, 1);
        int i2 = 0;
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = hi6.M0(2131745648, null);
        int i3 = gr9Var.b;
        TL_iv.pageBlockButtonRow d = gr9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = hv9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, yxbVar, M0, l);
        EditTextBoldCursor a2 = a(context, yxbVar, str2, str3);
        i.addView(a, h3f.o(-1, 64));
        i.addView(a2, h3f.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(hi6.M0(2131747473, null), new ed8(a, a2, rr9Var, (byte) 7));
        if (gr9Var.c()) {
            alertDialog$Builder.h(hi6.M0(2131751557, null), new rr9(gr9Var, (byte) 3));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (gr9Var.c()) {
            i2 = -3;
        }
        j(alertDialog$Builder, a, i2, yxbVar);
    }

    public static void h(ir9 ir9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        xr9 xr9Var = ir9Var.d;
        if (xr9Var != null && (textbutton = xr9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = hv9.l(ir9Var.e);
        }
        String str = l;
        ir9Var.f.r3(false);
        if (z2) {
            i = 2131745641;
        } else {
            i = 2131745645;
        }
        ir9Var.a.J(hi6.M0(i, null), hi6.M0(2131745649, null), str, false, !z, new tr9(ir9Var, (byte) 1));
    }

    public static void i(ir9 ir9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        xr9 xr9Var = ir9Var.d;
        if (xr9Var != null && (textbutton = xr9Var.a) != null) {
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
        ir9Var.f.r3(false);
        if (z2) {
            i = 2131745640;
        } else {
            i = 2131745644;
        }
        ir9Var.a.J(hi6.M0(i, null), hi6.M0(2131745647, null), str2, true, !z, new tr9(ir9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, yxb yxbVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new ei4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i != 0 && (deVar.d(i) instanceof TextView)) {
            ezb.X((TextView) deVar.d(i), cyb.k7, yxbVar);
        }
    }

    public static void k(e eVar, boolean z, vr9 vr9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        om3 om3Var = new om3(bundle);
        om3Var.E2 = new tn9(vr9Var, (byte) 4);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(om3Var, obj);
            return;
        }
        eVar.presentFragment(om3Var);
    }
}
