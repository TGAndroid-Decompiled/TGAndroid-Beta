package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class x54 extends e {
    @Override
    public final View createView(Context context) {
        zua zuaVar = new zua(context, null);
        this.fragmentView = zuaVar;
        return zuaVar;
    }
}
