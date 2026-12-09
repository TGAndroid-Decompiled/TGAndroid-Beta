package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class wa6 implements View.OnClickListener {
    public final byte a;
    public final cb6 b;

    public wa6(cb6 cb6Var, byte b) {
        this.a = b;
        this.b = cb6Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        byte b = this.a;
        cb6 cb6Var = this.b;
        switch (b) {
            case 0:
                cb6Var.r.f();
                return;
            case 1:
                o8 o8Var = cb6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                cb6Var.r.a();
                return;
            case 2:
                cb6 cb6Var2 = this.b;
                String str = cb6Var2.b;
                if (str != null && str.endsWith("?direct")) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = cb6Var2.getContext();
                String M0 = kh6.M0(2131748908, null);
                String str2 = cb6Var2.b;
                String str3 = cb6Var2.K;
                if (str3 == null) {
                    if (cb6Var2.I) {
                        if (z) {
                            i = 2131746173;
                        } else {
                            i = 2131746174;
                        }
                    } else {
                        i = 2131746171;
                    }
                    str3 = kh6.M0(i, null);
                }
                za6 za6Var = new za6(cb6Var2, context, M0, str2, str3);
                cb6Var2.F = za6Var;
                za6Var.y0();
                cb6Var2.F.show();
                o8 o8Var2 = cb6Var2.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                    return;
                }
                return;
            default:
                o8 o8Var3 = cb6Var.s;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                e eVar = cb6Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = kh6.M0(2131745686, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = kh6.M0(2131745689, null);
                    alertDialog$Builder.j(kh6.M0(2131745687, null), new va6(cb6Var, (byte) 1));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        lxb.X(textView, nwb.q7, null);
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
