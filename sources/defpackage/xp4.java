package defpackage;

import java.util.ArrayList;
public final class xp4 implements su2 {
    public final byte a;
    public final Object b;

    public xp4(pu2 pu2Var, qu2 qu2Var) {
        this.a = (byte) 3;
        this.b = qu2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                yp4 yp4Var = (yp4) obj;
                if (yp4Var == null) {
                    yp4Var = new yp4(-3);
                }
                ((t07) this.b).O(yp4Var);
                return;
            case 1:
                yp4 yp4Var2 = (yp4) obj;
                synchronized (zp4.c) {
                    vqa vqaVar = zp4.d;
                    ArrayList arrayList = (ArrayList) vqaVar.get((String) this.b);
                    if (arrayList != null) {
                        vqaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((su2) arrayList.get(i)).accept(yp4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((mi0) ((ng0) this.b).b).f((ri0) obj, arrayList2);
                return;
            default:
                ((qu2) this.b).d((ri0) obj);
                return;
        }
    }

    public xp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
