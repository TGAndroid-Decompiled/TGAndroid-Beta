package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class w44 extends e {
    @Override
    public final View createView(Context context) {
        psa psaVar = new psa(context, null);
        this.fragmentView = psaVar;
        return psaVar;
    }
}
