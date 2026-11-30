package defpackage;

import android.view.View;
public final class y1a implements View.OnClickListener {
    public final byte a;
    public final c2a b;

    public y1a(c2a c2aVar, byte b) {
        this.a = b;
        this.b = c2aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        c2a c2aVar = this.b;
        switch (b) {
            case 0:
                if (c2aVar.Z == null) {
                    c2aVar.dismiss();
                    return;
                }
                return;
            default:
                c2aVar.dismiss();
                return;
        }
    }
}
