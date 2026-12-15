package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class w17 extends hh9 {
    public p27 A;
    public final b27 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public w17(b27 b27Var, View view) {
        super(view);
        this.B = b27Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        d27 d27Var = b27Var.x;
        this.z = x4f.c(d27Var.E);
        x4f.i(d27Var.E, progressBar);
    }
}
