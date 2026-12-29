package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class y54 extends e {
    @Override
    public final View createView(Context context) {
        uwa uwaVar = new uwa(context, null);
        this.fragmentView = uwaVar;
        return uwaVar;
    }
}
