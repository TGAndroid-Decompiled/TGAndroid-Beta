package defpackage;

import android.view.View;
public final class zwa implements View.OnClickListener {
    public final byte a;
    public final p0b b;
    public final int c;

    public zwa(p0b p0bVar, int i, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.L2 = i2;
                yya yyaVar = p0bVar.Q1;
                int currentPosition = yyaVar.getCurrentPosition();
                if (i2 > p0bVar.r1()) {
                    i = 1;
                }
                yyaVar.D(currentPosition + i);
                return;
            case 1:
                p0bVar.L2 = i2;
                yya yyaVar2 = p0bVar.Q1;
                int currentPosition2 = yyaVar2.getCurrentPosition();
                if (i2 > p0bVar.r1()) {
                    i = 1;
                }
                yyaVar2.D(currentPosition2 + i);
                return;
            case 2:
                p0bVar.L2 = i2;
                yya yyaVar3 = p0bVar.Q1;
                int currentPosition3 = yyaVar3.getCurrentPosition();
                if (i2 > p0bVar.r1()) {
                    i = 1;
                }
                yyaVar3.D(currentPosition3 + i);
                return;
            default:
                p0bVar.L2 = i2;
                yya yyaVar4 = p0bVar.Q1;
                int currentPosition4 = yyaVar4.getCurrentPosition();
                if (i2 > p0bVar.r1()) {
                    i = 1;
                }
                yyaVar4.D(currentPosition4 + i);
                return;
        }
    }
}
