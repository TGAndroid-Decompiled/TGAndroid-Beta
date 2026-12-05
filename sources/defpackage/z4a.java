package defpackage;

import android.view.View;
public final class z4a implements View.OnClickListener {
    public final byte a;
    public final d5a b;

    public z4a(d5a d5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d5a d5aVar = this.b;
        switch (b) {
            case 0:
                if (d5aVar.Z == null) {
                    d5aVar.dismiss();
                    return;
                }
                return;
            default:
                d5aVar.dismiss();
                return;
        }
    }
}
