package defpackage;

import android.content.Context;
import android.view.View;
public final class wy implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final vsb c;

    public wy(Context context, vsb vsbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = vsbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new z3b(this.b, this.c).show();
                return;
            case 1:
                new z3b(this.b, this.c).show();
                return;
            case 2:
                new z3b(this.b, this.c).show();
                return;
            default:
                new z3b(this.b, this.c).show();
                return;
        }
    }
}
