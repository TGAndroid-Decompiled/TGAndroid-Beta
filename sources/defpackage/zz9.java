package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class zz9 {
    public final yz9 a;

    public zz9(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new xz9(nestedScrollView);
        } else {
            this.a = new wgf((byte) 25);
        }
    }
}
