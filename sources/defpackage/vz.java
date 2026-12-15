package defpackage;

import android.content.Context;
import android.view.View;
public final class vz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final cyb c;

    public vz(Context context, cyb cybVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = cybVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new c9b(this.b, this.c).show();
                return;
            case 1:
                new c9b(this.b, this.c).show();
                return;
            case 2:
                new c9b(this.b, this.c).show();
                return;
            default:
                new c9b(this.b, this.c).show();
                return;
        }
    }
}
