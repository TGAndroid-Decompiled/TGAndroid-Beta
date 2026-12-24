package defpackage;

import android.view.View;
public final class x2b implements View.OnClickListener {
    public final byte a;
    public final o6b b;
    public final int c;

    public x2b(o6b o6bVar, int i, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.Q2 = i2;
                w4b w4bVar = o6bVar.Q1;
                int currentPosition = w4bVar.getCurrentPosition();
                if (i2 > o6bVar.v1()) {
                    i = 1;
                }
                w4bVar.E(currentPosition + i);
                return;
            case 1:
                o6bVar.Q2 = i2;
                w4b w4bVar2 = o6bVar.Q1;
                int currentPosition2 = w4bVar2.getCurrentPosition();
                if (i2 > o6bVar.v1()) {
                    i = 1;
                }
                w4bVar2.E(currentPosition2 + i);
                return;
            case 2:
                o6bVar.Q2 = i2;
                w4b w4bVar3 = o6bVar.Q1;
                int currentPosition3 = w4bVar3.getCurrentPosition();
                if (i2 > o6bVar.v1()) {
                    i = 1;
                }
                w4bVar3.E(currentPosition3 + i);
                return;
            default:
                o6bVar.Q2 = i2;
                w4b w4bVar4 = o6bVar.Q1;
                int currentPosition4 = w4bVar4.getCurrentPosition();
                if (i2 > o6bVar.v1()) {
                    i = 1;
                }
                w4bVar4.E(currentPosition4 + i);
                return;
        }
    }
}
