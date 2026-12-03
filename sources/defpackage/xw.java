package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;
public final class xw extends URLSpan {
    public final byte a;
    public final yw b;

    public xw(yw ywVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = ywVar;
    }

    @Override
    public final void onClick(View view) {
        iu iuVar;
        byte b = this.a;
        yw ywVar = this.b;
        switch (b) {
            case 0:
                o oVar = ywVar.c;
                String url = getURL();
                pa6 pa6Var = oVar.b;
                ow owVar = oVar.d;
                HashSet hashSet = o.d1;
                if (pa6Var == null) {
                    iuVar = null;
                } else {
                    iuVar = new iu(oVar, owVar, pa6Var);
                }
                oVar.O(url, null, iuVar);
                return;
            default:
                ywVar.c.O(getURL(), null, null);
                return;
        }
    }
}
