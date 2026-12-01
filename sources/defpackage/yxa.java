package defpackage;

import android.view.View;
public final class yxa implements View.OnClickListener {
    public final byte a;
    public final wza b;

    public yxa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.Y1();
                return;
            case 1:
                wzaVar.onBackPressed();
                return;
            case 2:
                wzaVar.O1(false);
                return;
            case 3:
                wzaVar.a2();
                return;
            case 4:
                wzaVar.onBackPressed();
                return;
            default:
                wzaVar.S1();
                return;
        }
    }
}
