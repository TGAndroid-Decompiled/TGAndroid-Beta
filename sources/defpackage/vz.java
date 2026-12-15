package defpackage;

import android.content.Context;
import android.view.View;
public final class vz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final rxb c;

    public vz(Context context, rxb rxbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = rxbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new w8b(this.b, this.c).show();
                return;
            case 1:
                new w8b(this.b, this.c).show();
                return;
            case 2:
                new w8b(this.b, this.c).show();
                return;
            default:
                new w8b(this.b, this.c).show();
                return;
        }
    }
}
