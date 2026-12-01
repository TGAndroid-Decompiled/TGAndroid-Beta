package defpackage;

import java.util.ArrayList;
public final class yp4 implements su2 {
    public final byte a;
    public final Object b;

    public yp4(pu2 pu2Var, qu2 qu2Var) {
        this.a = (byte) 3;
        this.b = qu2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                zp4 zp4Var = (zp4) obj;
                if (zp4Var == null) {
                    zp4Var = new zp4(-3);
                }
                ((u07) this.b).O(zp4Var);
                return;
            case 1:
                zp4 zp4Var2 = (zp4) obj;
                synchronized (aq4.c) {
                    uqa uqaVar = aq4.d;
                    ArrayList arrayList = (ArrayList) uqaVar.get((String) this.b);
                    if (arrayList != null) {
                        uqaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((su2) arrayList.get(i)).accept(zp4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((mi0) ((ng0) this.b).b).b((ri0) obj, arrayList2);
                return;
            default:
                ((qu2) this.b).d((ri0) obj);
                return;
        }
    }

    public yp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
