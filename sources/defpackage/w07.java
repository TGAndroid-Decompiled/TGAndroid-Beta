package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class w07 extends zf9 {
    public p17 A;
    public final b17 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public w07(b17 b17Var, View view) {
        super(view);
        this.B = b17Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        d17 d17Var = b17Var.x;
        this.z = p2f.c(d17Var.E);
        p2f.i(d17Var.E, progressBar);
    }
}
