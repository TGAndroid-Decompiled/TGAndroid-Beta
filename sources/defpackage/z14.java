package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class z14 extends h3f {
    public final a24 e;

    public z14(a24 a24Var, String str) {
        super(str, (she) null);
        this.e = a24Var;
    }

    @Override
    public final void onClick(View view) {
        a24 a24Var = this.e;
        e24 e24Var = a24Var.y;
        Pattern pattern = e24.O1;
        gj7 w1 = gj7.w1(e24Var.a);
        String url = getURL();
        e24 e24Var2 = a24Var.y;
        w1.O3(url, e24Var2.l1, 1, null);
        e24Var2.C0();
        e24Var2.dismiss();
    }
}
