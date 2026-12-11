package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class vye {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, sv5 sv5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new qv5(inputConnection, sv5Var);
            }
            if (ex3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new rv5(inputConnection, sv5Var);
        }
        t8d.i("editorInfo must be non-null");
        return null;
    }
}
