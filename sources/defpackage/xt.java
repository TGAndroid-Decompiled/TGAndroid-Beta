package defpackage;

import android.text.TextUtils;
import org.telegram.ui.o;
public final class xt implements Runnable {
    public final byte a;
    public final o b;
    public final String c;

    public xt(o oVar, String str, byte b) {
        this.a = b;
        this.b = oVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        o oVar = this.b;
        switch (b) {
            case 0:
                bu0 bu0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                bu0Var.setText(str);
                bu0 bu0Var2 = oVar.i0.c0;
                bu0Var2.setSelection(bu0Var2.getText().length());
                ul.G3(oVar.i0.c0);
                return;
            default:
                q11.o(oVar.M, str, false, null);
                return;
        }
    }
}
