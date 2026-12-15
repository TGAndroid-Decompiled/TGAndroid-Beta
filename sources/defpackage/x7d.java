package defpackage;

import java.util.ArrayList;
public final class x7d implements qmc {
    public final byte a;
    public final Object b;

    public x7d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        kjc kjcVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                a8d a8dVar = (a8d) obj2;
                a8dVar.r = ((ArrayList) obj).size();
                za zaVar = a8dVar.a;
                if (zaVar != null && (kjcVar = zaVar.h3) != null && zaVar.H) {
                    kjcVar.O(true);
                    return;
                }
                return;
            default:
                mdd mddVar = (mdd) obj2;
                if (((c46) obj) == c46.d && ((b = mddVar.s) == 2 || b == 3)) {
                    mddVar.s = (byte) 1;
                }
                mddVar.h.run();
                return;
        }
    }
}
