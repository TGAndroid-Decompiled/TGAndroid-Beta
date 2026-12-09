package defpackage;

import android.content.Context;
import android.view.View;
public final class vz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final iwb c;

    public vz(Context context, iwb iwbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = iwbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new o7b(this.b, this.c).show();
                return;
            case 1:
                new o7b(this.b, this.c).show();
                return;
            case 2:
                new o7b(this.b, this.c).show();
                return;
            default:
                new o7b(this.b, this.c).show();
                return;
        }
    }
}
