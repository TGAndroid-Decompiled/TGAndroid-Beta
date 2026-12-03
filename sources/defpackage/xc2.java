package defpackage;

import android.view.View;
import java.util.Iterator;
public final class xc2 implements mm {
    public final byte a;
    public final Object b;

    public xc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((md2) obj).r2();
                return;
            case 1:
                Iterator it = ((uc5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                h6a h6aVar = (h6a) obj;
                if (!nm5.b && h6aVar.getParent() != null) {
                    ((View) h6aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
