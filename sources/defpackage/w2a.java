package defpackage;

import java.util.ArrayList;
public final class w2a implements Runnable {
    public final byte a = 1;
    public final c3a b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public w2a(c3a c3aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = c3aVar;
        this.c = str;
        this.d = arrayList;
        this.e = arrayList2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.d;
        String str = this.c;
        c3a c3aVar = this.b;
        switch (b) {
            case 0:
                int i = c3aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = df4.C(((k97) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        k97 k97Var = new k97(i, ((k97) arrayList2.get(i2)).k, false, false);
                        k97Var.z0 = ((k97) arrayList2.get(i2)).z0;
                        k97Var.L5(c3aVar.L, true);
                        arrayList3.add(k97Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = df4.C(((k97) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        k97 k97Var2 = new k97(i, ((k97) arrayList.get(i3)).k, false, false);
                        k97Var2.z0 = ((k97) arrayList.get(i3)).z0;
                        k97Var2.L5(c3aVar.L, true);
                        arrayList4.add(k97Var2);
                    }
                }
                ul.e3(new w2a(c3aVar, str, arrayList3, arrayList4));
                return;
            default:
                pab pabVar = c3aVar.a;
                if (str.equals(c3aVar.M)) {
                    if (c3aVar.r == 0) {
                        c3aVar.O.b(0);
                    }
                    c3aVar.e(arrayList2, arrayList, true);
                    if (c3aVar.r == 0) {
                        pabVar.e(false, true);
                        db6 db6Var = pabVar.e;
                        pabVar.d.setText(fg6.M0(2131745473, null));
                        db6Var.setVisibility(0);
                        db6Var.setText(fg6.M0(2131745480, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public w2a(c3a c3aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = c3aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
