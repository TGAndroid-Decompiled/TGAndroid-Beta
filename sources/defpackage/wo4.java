package defpackage;

import java.util.ArrayList;
public final class wo4 implements yt2 {
    public final byte a;
    public final Object b;

    public wo4(vt2 vt2Var, wt2 wt2Var) {
        this.a = (byte) 3;
        this.b = wt2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                xo4 xo4Var = (xo4) obj;
                if (xo4Var == null) {
                    xo4Var = new xo4(-3);
                }
                ((uy6) this.b).F(xo4Var);
                return;
            case 1:
                xo4 xo4Var2 = (xo4) obj;
                synchronized (yo4.c) {
                    goa goaVar = yo4.d;
                    ArrayList arrayList = (ArrayList) goaVar.get((String) this.b);
                    if (arrayList != null) {
                        goaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((yt2) arrayList.get(i)).accept(xo4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((ci0) ((tg0) this.b).b).b((gi0) obj, arrayList2);
                return;
            default:
                ((wt2) this.b).e((gi0) obj);
                return;
        }
    }

    public wo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
