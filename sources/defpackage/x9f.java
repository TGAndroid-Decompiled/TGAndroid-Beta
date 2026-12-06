package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class x9f {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            g5c.a(view, charSequence);
            return;
        }
        i5c i5cVar = i5c.w;
        if (i5cVar != null && i5cVar.a == view) {
            i5c.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            i5c i5cVar2 = i5c.x;
            if (i5cVar2 != null && i5cVar2.a == view) {
                i5cVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new i5c(view, charSequence);
    }
}
