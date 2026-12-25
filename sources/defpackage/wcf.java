package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class wcf {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, q26 q26Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new o26(inputConnection, q26Var);
            }
            if (t14.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new p26(inputConnection, q26Var);
        }
        pod.j("editorInfo must be non-null");
        return null;
    }
}
