package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class z27 extends cj9 {
    public s37 A;
    public final e37 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public z27(e37 e37Var, View view) {
        super(view);
        this.B = e37Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        g37 g37Var = e37Var.x;
        this.z = e8f.c(g37Var.E);
        e8f.i(g37Var.E, progressBar);
    }
}
