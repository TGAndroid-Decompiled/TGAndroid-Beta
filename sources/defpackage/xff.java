package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class xff {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            nac.a(view, charSequence);
            return;
        }
        pac pacVar = pac.w;
        if (pacVar != null && pacVar.a == view) {
            pac.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            pac pacVar2 = pac.x;
            if (pacVar2 != null && pacVar2.a == view) {
                pacVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new pac(view, charSequence);
    }
}
