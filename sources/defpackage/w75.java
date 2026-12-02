package defpackage;

import android.view.View;
public final class w75 implements View.OnClickListener {
    public final byte a;
    public final mp7 b;

    public w75(mp7 mp7Var, byte b) {
        this.a = b;
        this.b = mp7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mp7 mp7Var = this.b;
        switch (b) {
            case 0:
                mp7Var.dismiss();
                return;
            default:
                mp7Var.dismiss();
                return;
        }
    }
}
