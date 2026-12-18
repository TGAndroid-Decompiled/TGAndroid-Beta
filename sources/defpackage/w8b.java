package defpackage;

import android.view.View;
public final class w8b implements View.OnClickListener {
    public final byte a;
    public final pcb b;
    public final int c;

    public w8b(pcb pcbVar, int i, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.T2 = i2;
                wab wabVar = pcbVar.T1;
                int currentPosition = wabVar.getCurrentPosition();
                if (i2 > pcbVar.t1()) {
                    i = 1;
                }
                wabVar.E(currentPosition + i);
                return;
            case 1:
                pcbVar.T2 = i2;
                wab wabVar2 = pcbVar.T1;
                int currentPosition2 = wabVar2.getCurrentPosition();
                if (i2 > pcbVar.t1()) {
                    i = 1;
                }
                wabVar2.E(currentPosition2 + i);
                return;
            case 2:
                pcbVar.T2 = i2;
                wab wabVar3 = pcbVar.T1;
                int currentPosition3 = wabVar3.getCurrentPosition();
                if (i2 > pcbVar.t1()) {
                    i = 1;
                }
                wabVar3.E(currentPosition3 + i);
                return;
            default:
                pcbVar.T2 = i2;
                wab wabVar4 = pcbVar.T1;
                int currentPosition4 = wabVar4.getCurrentPosition();
                if (i2 > pcbVar.t1()) {
                    i = 1;
                }
                wabVar4.E(currentPosition4 + i);
                return;
        }
    }
}
