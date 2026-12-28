package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class z7b extends ProfileActivity {
    public final boolean q7;
    public final j8b r7;

    public z7b(j8b j8bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = j8bVar;
        this.q7 = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.q7) {
            this.r7.show();
        }
    }
}
