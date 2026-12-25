package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class yof {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            bhc.a(view, charSequence);
            return;
        }
        dhc dhcVar = dhc.w;
        if (dhcVar != null && dhcVar.a == view) {
            dhc.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            dhc dhcVar2 = dhc.x;
            if (dhcVar2 != null && dhcVar2.a == view) {
                dhcVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new dhc(view, charSequence);
    }
}
