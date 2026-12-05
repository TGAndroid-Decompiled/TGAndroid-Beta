package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class xoc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static yx2 b(View view, yx2 yx2Var) {
        ContentInfo e = yx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return yx2Var;
        }
        return new yx2(new wx2(performReceiveContent));
    }
}
