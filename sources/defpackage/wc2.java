package defpackage;

import android.view.View;
import java.util.Iterator;
public final class wc2 implements mm {
    public final byte a;
    public final Object b;

    public wc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ld2) obj).r2();
                return;
            case 1:
                Iterator it = ((cd5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                p7a p7aVar = (p7a) obj;
                if (!um5.b && p7aVar.getParent() != null) {
                    ((View) p7aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
