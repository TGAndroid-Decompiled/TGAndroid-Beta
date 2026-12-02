package defpackage;

import android.content.Context;
public abstract class wj2 extends goc {
    public vj2 x0;

    public wj2(Context context) {
        super(context);
        b(new uj2((oy8) this, (byte) 0));
    }

    public void setAdapter(vj2 vj2Var) {
        this.x0 = vj2Var;
        super.setAdapter((tz7) vj2Var);
        if (vj2Var != null) {
            x(vj2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(tz7 tz7Var) {
        if (tz7Var instanceof vj2) {
            setAdapter((vj2) tz7Var);
        } else {
            zf8.d();
        }
    }
}
