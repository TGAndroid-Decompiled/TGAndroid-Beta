package defpackage;

import java.util.ArrayList;
public final class yca implements Runnable {
    public final byte a = 1;
    public final gda b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public yca(gda gdaVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = gdaVar;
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
        gda gdaVar = this.b;
        switch (b) {
            case 0:
                int i = gdaVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = mk4.D(((qh7) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        qh7 qh7Var = new qh7(i, ((qh7) arrayList2.get(i2)).k, false, false);
                        qh7Var.z0 = ((qh7) arrayList2.get(i2)).z0;
                        qh7Var.Y5(gdaVar.O, true);
                        arrayList3.add(qh7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = mk4.D(((qh7) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        qh7 qh7Var2 = new qh7(i, ((qh7) arrayList.get(i3)).k, false, false);
                        qh7Var2.z0 = ((qh7) arrayList.get(i3)).z0;
                        qh7Var2.Y5(gdaVar.O, true);
                        arrayList4.add(qh7Var2);
                    }
                }
                cn.g3(new yca(gdaVar, str, arrayList3, arrayList4));
                return;
            default:
                plb plbVar = gdaVar.a;
                if (str.equals(gdaVar.P)) {
                    if (gdaVar.r == 0) {
                        gdaVar.R.b(0);
                    }
                    gdaVar.e(arrayList2, arrayList, true);
                    if (gdaVar.r == 0) {
                        plbVar.e(false, true);
                        tj6 tj6Var = plbVar.e;
                        plbVar.d.setText(uo6.M0(2131745362, null));
                        tj6Var.setVisibility(0);
                        tj6Var.setText(uo6.M0(2131745369, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public yca(gda gdaVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = gdaVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
