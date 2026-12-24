package defpackage;

import java.util.ArrayList;
public final class yda implements Runnable {
    public final byte a = 1;
    public final gea b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public yda(gea geaVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = geaVar;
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
        gea geaVar = this.b;
        switch (b) {
            case 0:
                int i = geaVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = ok4.D(((fi7) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        fi7 fi7Var = new fi7(i, ((fi7) arrayList2.get(i2)).k, false, false);
                        fi7Var.z0 = ((fi7) arrayList2.get(i2)).z0;
                        fi7Var.Y5(geaVar.O, true);
                        arrayList3.add(fi7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = ok4.D(((fi7) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        fi7 fi7Var2 = new fi7(i, ((fi7) arrayList.get(i3)).k, false, false);
                        fi7Var2.z0 = ((fi7) arrayList.get(i3)).z0;
                        fi7Var2.Y5(geaVar.O, true);
                        arrayList4.add(fi7Var2);
                    }
                }
                cn.g3(new yda(geaVar, str, arrayList3, arrayList4));
                return;
            default:
                omb ombVar = geaVar.a;
                if (str.equals(geaVar.P)) {
                    if (geaVar.r == 0) {
                        geaVar.R.b(0);
                    }
                    geaVar.e(arrayList2, arrayList, true);
                    if (geaVar.r == 0) {
                        ombVar.e(false, true);
                        vj6 vj6Var = ombVar.e;
                        ombVar.d.setText(xo6.M0(2131745359, null));
                        vj6Var.setVisibility(0);
                        vj6Var.setText(xo6.M0(2131745366, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public yda(gea geaVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = geaVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
