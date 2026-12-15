package defpackage;

import android.view.View;
public final class z0b implements View.OnClickListener {
    public final byte a;
    public final s4b b;
    public final int c;

    public z0b(s4b s4bVar, int i, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.P2 = i2;
                z2b z2bVar = s4bVar.Q1;
                int currentPosition = z2bVar.getCurrentPosition();
                if (i2 > s4bVar.s1()) {
                    i = 1;
                }
                z2bVar.E(currentPosition + i);
                return;
            case 1:
                s4bVar.P2 = i2;
                z2b z2bVar2 = s4bVar.Q1;
                int currentPosition2 = z2bVar2.getCurrentPosition();
                if (i2 > s4bVar.s1()) {
                    i = 1;
                }
                z2bVar2.E(currentPosition2 + i);
                return;
            case 2:
                s4bVar.P2 = i2;
                z2b z2bVar3 = s4bVar.Q1;
                int currentPosition3 = z2bVar3.getCurrentPosition();
                if (i2 > s4bVar.s1()) {
                    i = 1;
                }
                z2bVar3.E(currentPosition3 + i);
                return;
            default:
                s4bVar.P2 = i2;
                z2b z2bVar4 = s4bVar.Q1;
                int currentPosition4 = z2bVar4.getCurrentPosition();
                if (i2 > s4bVar.s1()) {
                    i = 1;
                }
                z2bVar4.E(currentPosition4 + i);
                return;
        }
    }
}
