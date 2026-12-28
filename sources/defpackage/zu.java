package defpackage;

import android.net.Uri;
import org.telegram.ui.l;
public final class zu implements v7f {
    public final l a;
    public final String b;
    public final boolean[] c;
    public final ev d;

    public zu(l lVar, String str, boolean[] zArr, ev evVar) {
        this.a = lVar;
        this.b = str;
        this.c = zArr;
        this.d = evVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!e21.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        l lVar = this.a;
        ev evVar = this.d;
        if (evVar != null) {
            evVar.c = new og2(lVar, evVar, (byte) 27);
        } else {
            ay ayVar = lVar.O;
            if (ayVar != null) {
                ayVar.a(true);
            }
        }
        e21.t(lVar.P, Uri.parse(str), true, true, false, evVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
