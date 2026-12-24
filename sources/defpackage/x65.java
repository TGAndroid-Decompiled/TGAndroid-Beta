package defpackage;

import android.view.View;
public final class x65 implements View.OnClickListener {
    public final byte a;
    public final z65 b;

    public x65(z65 z65Var, byte b) {
        this.a = b;
        this.b = z65Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        z65 z65Var = this.b;
        switch (b) {
            case 0:
                z65Var.c(null);
                return;
            default:
                z65Var.d();
                return;
        }
    }
}
