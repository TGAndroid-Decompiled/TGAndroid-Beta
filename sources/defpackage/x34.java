package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class x34 extends e {
    @Override
    public final View createView(Context context) {
        rpa rpaVar = new rpa(context, null);
        this.fragmentView = rpaVar;
        return rpaVar;
    }
}
