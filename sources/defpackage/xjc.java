package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class xjc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static kw2 b(View view, kw2 kw2Var) {
        ContentInfo e = kw2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return kw2Var;
        }
        return new kw2(new iw2(performReceiveContent));
    }
}
