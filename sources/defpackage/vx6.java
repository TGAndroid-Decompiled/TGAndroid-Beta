package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class vx6 extends ub9 {
    public oy6 A;
    public final ay6 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public vx6(ay6 ay6Var, View view) {
        super(view);
        this.B = ay6Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        cy6 cy6Var = ay6Var.x;
        this.z = hye.c(cy6Var.E);
        hye.i(cy6Var.E, progressBar);
    }
}
