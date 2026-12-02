package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;
public final class ww extends URLSpan {
    public final byte a;
    public final xw b;

    public ww(xw xwVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = xwVar;
    }

    @Override
    public final void onClick(View view) {
        hu huVar;
        byte b = this.a;
        xw xwVar = this.b;
        switch (b) {
            case 0:
                o oVar = xwVar.c;
                String url = getURL();
                oa6 oa6Var = oVar.b;
                nw nwVar = oVar.d;
                HashSet hashSet = o.d1;
                if (oa6Var == null) {
                    huVar = null;
                } else {
                    huVar = new hu(oVar, nwVar, oa6Var);
                }
                oVar.O(url, null, huVar);
                return;
            default:
                xwVar.c.O(getURL(), null, null);
                return;
        }
    }
}
