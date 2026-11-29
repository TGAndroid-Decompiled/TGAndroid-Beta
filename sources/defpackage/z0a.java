package defpackage;

import android.view.View;
public final class z0a implements View.OnClickListener {
    public final byte a;
    public final d1a b;

    public z0a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                if (d1aVar.Z == null) {
                    d1aVar.dismiss();
                    return;
                }
                return;
            default:
                d1aVar.dismiss();
                return;
        }
    }
}
