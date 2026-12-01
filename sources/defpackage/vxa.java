package defpackage;

import android.view.View;
public final class vxa implements View.OnClickListener {
    public final byte a;
    public final tza b;

    public vxa(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.Y1();
                return;
            case 1:
                tzaVar.onBackPressed();
                return;
            case 2:
                tzaVar.O1(false);
                return;
            case 3:
                tzaVar.a2();
                return;
            case 4:
                tzaVar.onBackPressed();
                return;
            default:
                tzaVar.S1();
                return;
        }
    }
}
