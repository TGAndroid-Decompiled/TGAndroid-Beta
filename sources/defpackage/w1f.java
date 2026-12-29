package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class w1f extends h2f {
    public final Runnable f2;

    public w1f(Activity activity, String str, String str2, CharSequence charSequence, ArrayList arrayList, g8c g8cVar, int i, boolean z, Runnable runnable) {
        super(activity, str, str2, charSequence, arrayList, g8cVar, i, z, null);
        this.f2 = runnable;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.f2.run();
    }
}
