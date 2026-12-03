package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class z86 implements View.OnClickListener {
    public final byte a;
    public final f96 b;

    public z86(f96 f96Var, byte b) {
        this.a = b;
        this.b = f96Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        byte b = this.a;
        f96 f96Var = this.b;
        switch (b) {
            case 0:
                f96Var.r.h();
                return;
            case 1:
                m8 m8Var = f96Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                f96Var.r.b();
                return;
            case 2:
                f96 f96Var2 = this.b;
                String str = f96Var2.b;
                if (str != null && str.endsWith("?direct")) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = f96Var2.getContext();
                String M0 = of6.M0(2131748916, null);
                String str2 = f96Var2.b;
                String str3 = f96Var2.K;
                if (str3 == null) {
                    if (f96Var2.I) {
                        if (z) {
                            i = 2131746221;
                        } else {
                            i = 2131746222;
                        }
                    } else {
                        i = 2131746219;
                    }
                    str3 = of6.M0(i, null);
                }
                c96 c96Var = new c96(f96Var2, context, M0, str2, str3);
                f96Var2.F = c96Var;
                c96Var.y0();
                f96Var2.F.show();
                m8 m8Var2 = f96Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    return;
                }
                return;
            default:
                m8 m8Var3 = f96Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = f96Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = of6.M0(2131745737, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M02;
                    pdVar.U = of6.M0(2131745740, null);
                    alertDialog$Builder.j(of6.M0(2131745738, null), new y86(f96Var, (byte) 1));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    TextView textView = (TextView) pdVar.c(-1);
                    if (textView != null) {
                        uub.X(textView, wtb.q7, null);
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
