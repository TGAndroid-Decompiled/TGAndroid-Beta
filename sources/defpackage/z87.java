package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class z87 extends vp9 {
    public t97 A;
    public final e97 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public z87(e97 e97Var, View view) {
        super(view);
        this.B = e97Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        g97 g97Var = e97Var.x;
        this.z = aif.c(g97Var.H);
        aif.i(g97Var.H, progressBar);
    }
}
