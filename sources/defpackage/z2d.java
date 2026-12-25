package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class z2d {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static x03 b(View view, x03 x03Var) {
        ContentInfo e = x03Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return x03Var;
        }
        return new x03(new v03(performReceiveContent));
    }
}
