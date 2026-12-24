package defpackage;

import android.content.Context;
public abstract class xm2 extends j5d {
    public wm2 A0;

    public xm2(Context context) {
        super(context);
        b(new vm2((pa9) this, (byte) 0));
    }

    public void setAdapter(wm2 wm2Var) {
        this.A0 = wm2Var;
        super.setAdapter((mb8) wm2Var);
        if (wm2Var != null) {
            x(wm2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(mb8 mb8Var) {
        if (mb8Var instanceof wm2) {
            setAdapter((wm2) mb8Var);
        } else {
            qf8.d();
        }
    }
}
