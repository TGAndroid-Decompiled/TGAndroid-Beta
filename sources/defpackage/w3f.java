package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class w3f {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            n0c.a(view, charSequence);
            return;
        }
        p0c p0cVar = p0c.w;
        if (p0cVar != null && p0cVar.a == view) {
            p0c.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            p0c p0cVar2 = p0c.x;
            if (p0cVar2 != null && p0cVar2.a == view) {
                p0cVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new p0c(view, charSequence);
    }
}
