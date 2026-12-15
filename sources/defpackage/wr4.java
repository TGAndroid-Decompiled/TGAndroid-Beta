package defpackage;

import java.util.ArrayList;
public final class wr4 implements fw2 {
    public final byte a;
    public final Object b;

    public wr4(cw2 cw2Var, dw2 dw2Var) {
        this.a = (byte) 3;
        this.b = dw2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                xr4 xr4Var = (xr4) obj;
                if (xr4Var == null) {
                    xr4Var = new xr4(-3);
                }
                ((x37) this.b).M(xr4Var);
                return;
            case 1:
                xr4 xr4Var2 = (xr4) obj;
                synchronized (yr4.c) {
                    ova ovaVar = yr4.d;
                    ArrayList arrayList = (ArrayList) ovaVar.get((String) this.b);
                    if (arrayList != null) {
                        ovaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((fw2) arrayList.get(i)).accept(xr4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((lj0) ((mh0) this.b).b).b((qj0) obj, arrayList2);
                return;
            default:
                ((dw2) this.b).d((qj0) obj);
                return;
        }
    }

    public wr4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
