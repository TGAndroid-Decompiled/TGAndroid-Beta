package defpackage;

import android.view.View;
public final class xya implements View.OnClickListener {
    public final byte a;
    public final m2b b;
    public final int c;

    public xya(m2b m2bVar, int i, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.L2 = i2;
                v0b v0bVar = m2bVar.Q1;
                int currentPosition = v0bVar.getCurrentPosition();
                if (i2 > m2bVar.r1()) {
                    i = 1;
                }
                v0bVar.E(currentPosition + i);
                return;
            case 1:
                m2bVar.L2 = i2;
                v0b v0bVar2 = m2bVar.Q1;
                int currentPosition2 = v0bVar2.getCurrentPosition();
                if (i2 > m2bVar.r1()) {
                    i = 1;
                }
                v0bVar2.E(currentPosition2 + i);
                return;
            case 2:
                m2bVar.L2 = i2;
                v0b v0bVar3 = m2bVar.Q1;
                int currentPosition3 = v0bVar3.getCurrentPosition();
                if (i2 > m2bVar.r1()) {
                    i = 1;
                }
                v0bVar3.E(currentPosition3 + i);
                return;
            default:
                m2bVar.L2 = i2;
                v0b v0bVar4 = m2bVar.Q1;
                int currentPosition4 = v0bVar4.getCurrentPosition();
                if (i2 > m2bVar.r1()) {
                    i = 1;
                }
                v0bVar4.E(currentPosition4 + i);
                return;
        }
    }
}
