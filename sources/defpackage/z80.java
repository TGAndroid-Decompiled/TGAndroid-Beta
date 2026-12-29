package defpackage;

import android.view.View;
public final class z80 implements View.OnClickListener {
    public final byte a;
    public final lt8 b;

    public z80(lt8 lt8Var, byte b) {
        this.a = b;
        this.b = lt8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lt8 lt8Var = this.b;
        switch (b) {
            case 0:
                lt8Var.b(true);
                return;
            case 1:
                lt8Var.b(true);
                return;
            case 2:
                lt8Var.b(true);
                return;
            case 3:
                lt8Var.b(true);
                return;
            default:
                lt8Var.b(true);
                return;
        }
    }
}
