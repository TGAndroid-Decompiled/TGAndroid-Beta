package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xh extends jdc {
    public final AlertDialog$Builder e;

    public xh(String str, AlertDialog$Builder alertDialog$Builder) {
        super(str, (urb) null);
        this.e = alertDialog$Builder;
    }

    @Override
    public final void onClick(View view) {
        this.e.a.M0.run();
        super.onClick(view);
    }
}
