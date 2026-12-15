package defpackage;

import android.view.View;
public final class w0b implements View.OnClickListener {
    public final byte a;
    public final p4b b;
    public final int c;

    public w0b(p4b p4bVar, int i, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.P2 = i2;
                w2b w2bVar = p4bVar.Q1;
                int currentPosition = w2bVar.getCurrentPosition();
                if (i2 > p4bVar.s1()) {
                    i = 1;
                }
                w2bVar.E(currentPosition + i);
                return;
            case 1:
                p4bVar.P2 = i2;
                w2b w2bVar2 = p4bVar.Q1;
                int currentPosition2 = w2bVar2.getCurrentPosition();
                if (i2 > p4bVar.s1()) {
                    i = 1;
                }
                w2bVar2.E(currentPosition2 + i);
                return;
            case 2:
                p4bVar.P2 = i2;
                w2b w2bVar3 = p4bVar.Q1;
                int currentPosition3 = w2bVar3.getCurrentPosition();
                if (i2 > p4bVar.s1()) {
                    i = 1;
                }
                w2bVar3.E(currentPosition3 + i);
                return;
            default:
                p4bVar.P2 = i2;
                w2b w2bVar4 = p4bVar.Q1;
                int currentPosition4 = w2bVar4.getCurrentPosition();
                if (i2 > p4bVar.s1()) {
                    i = 1;
                }
                w2bVar4.E(currentPosition4 + i);
                return;
        }
    }
}
