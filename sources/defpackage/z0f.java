package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class z0f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, pw5 pw5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new nw5(inputConnection, pw5Var);
            }
            if (ux3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new ow5(inputConnection, pw5Var);
        }
        xad.f("editorInfo must be non-null");
        return null;
    }
}
