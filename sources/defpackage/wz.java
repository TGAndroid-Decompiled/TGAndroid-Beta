package defpackage;

import android.content.Context;
import android.view.View;
public final class wz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final k0c c;

    public wz(Context context, k0c k0cVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = k0cVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new vab(this.b, this.c).show();
                return;
            case 1:
                new vab(this.b, this.c).show();
                return;
            case 2:
                new vab(this.b, this.c).show();
                return;
            default:
                new vab(this.b, this.c).show();
                return;
        }
    }
}
