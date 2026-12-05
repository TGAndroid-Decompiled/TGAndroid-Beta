package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class xz6 extends ue9 {
    public r07 A;
    public final c07 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public xz6(c07 c07Var, View view) {
        super(view);
        this.B = c07Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        e07 e07Var = c07Var.x;
        this.z = z1f.c(e07Var.E);
        z1f.i(e07Var.E, progressBar);
    }
}
