package defpackage;

import android.view.View;
import java.util.Iterator;
public final class xc2 implements kn {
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
                ((od2) obj).z2();
                return;
            case 1:
                Iterator it = ((bg5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                f9a f9aVar = (f9a) obj;
                if (!ep5.b && f9aVar.getParent() != null) {
                    ((View) f9aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
