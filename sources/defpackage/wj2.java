package defpackage;

import android.content.Context;
public abstract class wj2 extends vpc {
    public vj2 x0;

    public wj2(Context context) {
        super(context);
        b(new uj2((wz8) this, (byte) 0));
    }

    public void setAdapter(vj2 vj2Var) {
        this.x0 = vj2Var;
        super.setAdapter((a18) vj2Var);
        if (vj2Var != null) {
            x(vj2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(a18 a18Var) {
        if (a18Var instanceof vj2) {
            setAdapter((vj2) a18Var);
        } else {
            ab8.i();
        }
    }
}
