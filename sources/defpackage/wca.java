package defpackage;

import android.view.View;
public final class wca implements View.OnLongClickListener {
    public final byte a;
    public final ykb b;
    public final jb1 c;

    public wca(jb1 jb1Var, ykb ykbVar, byte b) {
        this.a = b;
        this.c = jb1Var;
        this.b = ykbVar;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ykb ykbVar = this.b;
        jb1 jb1Var = this.c;
        switch (b) {
            case 0:
                jb1Var.y0(ykbVar.country);
                return true;
            default:
                jb1Var.y0(ykbVar.country);
                return true;
        }
    }
}
