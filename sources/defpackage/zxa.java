package defpackage;

import android.view.View;
public final class zxa implements View.OnClickListener {
    public final byte a;
    public final xza b;

    public zxa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.Y1();
                return;
            case 1:
                xzaVar.onBackPressed();
                return;
            case 2:
                xzaVar.O1(false);
                return;
            case 3:
                xzaVar.a2();
                return;
            case 4:
                xzaVar.onBackPressed();
                return;
            default:
                xzaVar.S1();
                return;
        }
    }
}
