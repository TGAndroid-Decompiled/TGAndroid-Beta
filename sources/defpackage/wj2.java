package defpackage;

import android.content.Context;
public abstract class wj2 extends foc {
    public vj2 x0;

    public wj2(Context context) {
        super(context);
        b(new uj2((ny8) this, (byte) 0));
    }

    public void setAdapter(vj2 vj2Var) {
        this.x0 = vj2Var;
        super.setAdapter((sz7) vj2Var);
        if (vj2Var != null) {
            x(vj2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(sz7 sz7Var) {
        if (sz7Var instanceof vj2) {
            setAdapter((vj2) sz7Var);
        } else {
            yf8.d();
        }
    }
}
