package defpackage;

import android.view.View;
public final class x2a implements View.OnClickListener {
    public final byte a;
    public final b3a b;

    public x2a(b3a b3aVar, byte b) {
        this.a = b;
        this.b = b3aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        b3a b3aVar = this.b;
        switch (b) {
            case 0:
                if (b3aVar.Z == null) {
                    b3aVar.dismiss();
                    return;
                }
                return;
            default:
                b3aVar.dismiss();
                return;
        }
    }
}
