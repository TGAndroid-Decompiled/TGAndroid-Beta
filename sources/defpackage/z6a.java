package defpackage;

import android.view.View;
public final class z6a implements View.OnClickListener {
    public final byte a;
    public final d7a b;

    public z6a(d7a d7aVar, byte b) {
        this.a = b;
        this.b = d7aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d7a d7aVar = this.b;
        switch (b) {
            case 0:
                if (d7aVar.Z == null) {
                    d7aVar.dismiss();
                    return;
                }
                return;
            default:
                d7aVar.dismiss();
                return;
        }
    }
}
