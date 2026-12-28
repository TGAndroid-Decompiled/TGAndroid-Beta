package defpackage;

import java.util.ArrayList;
public final class x3a implements Runnable {
    public final byte a = 1;
    public final e4a b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public x3a(e4a e4aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = e4aVar;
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
        e4a e4aVar = this.b;
        switch (b) {
            case 0:
                int i = e4aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = og4.D(((xa7) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        xa7 xa7Var = new xa7(i, ((xa7) arrayList2.get(i2)).k, false, false);
                        xa7Var.z0 = ((xa7) arrayList2.get(i2)).z0;
                        xa7Var.Z5(e4aVar.O, true);
                        arrayList3.add(xa7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = og4.D(((xa7) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        xa7 xa7Var2 = new xa7(i, ((xa7) arrayList.get(i3)).k, false, false);
                        xa7Var2.z0 = ((xa7) arrayList.get(i3)).z0;
                        xa7Var2.Z5(e4aVar.O, true);
                        arrayList4.add(xa7Var2);
                    }
                }
                nm.h3(new x3a(e4aVar, str, arrayList3, arrayList4));
                return;
            default:
                zab zabVar = e4aVar.a;
                if (str.equals(e4aVar.P)) {
                    if (e4aVar.r == 0) {
                        e4aVar.R.b(0);
                    }
                    e4aVar.e(arrayList2, arrayList, true);
                    if (e4aVar.r == 0) {
                        zabVar.e(false, true);
                        kd6 kd6Var = zabVar.e;
                        zabVar.d.setText(ki6.M0(2131745362, null));
                        kd6Var.setVisibility(0);
                        kd6Var.setText(ki6.M0(2131745369, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public x3a(e4a e4aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = e4aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
