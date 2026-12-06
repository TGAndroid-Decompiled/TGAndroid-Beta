package defpackage;

import java.util.ArrayList;
public final class z96 implements vj, td, mua {
    public final byte a;
    public final ja6 b;

    public z96(ja6 ja6Var, byte b) {
        this.a = b;
        this.b = ja6Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    @Override
    public final void j(int i) {
        byte b = this.a;
        ja6 ja6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = ja6Var.P;
                if (i < arrayList.size()) {
                    ja6Var.x.setText(fg6.s(ja6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                ja6Var.x.setText("");
                return;
            default:
                ja6Var.G.clearFocus();
                ja6Var.O = true;
                ArrayList arrayList2 = ja6Var.R;
                int size = arrayList2.size();
                ea6 ea6Var = ja6Var.G;
                if (i < size) {
                    ea6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    ea6Var.setText("");
                }
                ja6Var.O = false;
                return;
        }
    }

    @Override
    public final void n() {
        byte b = this.a;
    }

    @Override
    public final void r(wd wdVar, int i) {
        ja6 ja6Var = this.b;
        ja6Var.T.a(ja6Var.e);
        ja6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
