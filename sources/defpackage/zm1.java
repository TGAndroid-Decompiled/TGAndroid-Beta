package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zm1 implements Runnable {
    public final byte a = 1;
    public final wu1 b;
    public final gg7 c;
    public final CharSequence d;
    public final boolean e;

    public zm1(wu1 wu1Var, gg7 gg7Var, CharSequence charSequence, boolean z) {
        this.b = wu1Var;
        this.c = gg7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.M9(this.d, this.c, this.e);
                return;
            default:
                wu1 wu1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var.Na, wu1Var.getParentActivity());
                String M0 = rf6.M0(2131689472, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                String M02 = rf6.M0(2131747363, null);
                gg7 gg7Var = this.c;
                alertDialog$Builder.j(M02, new th(wu1Var, gg7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                bfVar.X = rf6.M0(2131745214, null);
                wu1Var.showDialog(bfVar);
                gg7Var.E2 = 0;
                gg7.g1().edit().putInt("secretWebpage2", gg7Var.E2).commit();
                return;
        }
    }

    public zm1(wu1 wu1Var, CharSequence charSequence, gg7 gg7Var, boolean z) {
        this.b = wu1Var;
        this.d = charSequence;
        this.c = gg7Var;
        this.e = z;
    }
}
