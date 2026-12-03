package defpackage;

import android.view.View;
public final class z7a implements View.OnClickListener {
    public final byte a;
    public final d8a b;

    public z7a(d8a d8aVar, byte b) {
        this.a = b;
        this.b = d8aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d8a d8aVar = this.b;
        switch (b) {
            case 0:
                d8aVar.V1.clear();
                d8aVar.P1.d.b(true);
                d8aVar.d1(true, false);
                return;
            default:
                d8aVar.Y0(false);
                return;
        }
    }
}
