package defpackage;

import android.view.View;
import java.util.Iterator;
public final class yc2 implements kn {
    public final byte a;
    public final Object b;

    public yc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pd2) obj).B2();
                return;
            case 1:
                Iterator it = ((dg5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                aba abaVar = (aba) obj;
                if (!gp5.b && abaVar.getParent() != null) {
                    ((View) abaVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
