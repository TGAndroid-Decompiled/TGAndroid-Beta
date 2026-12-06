package defpackage;

import android.view.View;
public final class zr0 implements View.OnClickListener {
    public final byte a;
    public final js0 b;

    public zr0(js0 js0Var, byte b) {
        this.a = b;
        this.b = js0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        js0 js0Var = this.b;
        switch (b) {
            case 0:
                lna lnaVar = js0Var.a0;
                idb idbVar = js0Var.a;
                if (idbVar == null) {
                    str = "";
                } else {
                    str = idbVar.E;
                }
                lnaVar.a(str);
                return;
            default:
                js0Var.a0.b(js0Var.a.E);
                return;
        }
    }
}
