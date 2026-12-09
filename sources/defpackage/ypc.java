package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class ypc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static iy2 b(View view, iy2 iy2Var) {
        ContentInfo e = iy2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return iy2Var;
        }
        return new iy2(new gy2(performReceiveContent));
    }
}
