package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class yo1 implements View.OnClickListener {
    public final byte a;
    public final dy5 b;

    public yo1(dy5 dy5Var, sc scVar) {
        this.a = (byte) 1;
        this.b = dy5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dy5 dy5Var = this.b;
        switch (b) {
            case 0:
                dy5Var.s();
                return;
            case 1:
                if (dy5Var.O) {
                    dy5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                dy5Var.s();
                return;
            default:
                dy5Var.s();
                return;
        }
    }

    public yo1(dy5 dy5Var, byte b) {
        this.a = b;
        this.b = dy5Var;
    }
}
