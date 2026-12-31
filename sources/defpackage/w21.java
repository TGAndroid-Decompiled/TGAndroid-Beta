package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class w21 extends Dialog {
    public final v21 a;
    public final WindowManager.LayoutParams b;

    public w21(Context context, k00 k00Var) {
        super(context);
        pm.T(getWindow());
        v21 v21Var = new v21(this, context);
        this.a = v21Var;
        setContentView(v21Var, new ViewGroup.LayoutParams(-1, -1));
        uf0 uf0Var = new uf0(this, (byte) 20);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(v21Var, uf0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            v21Var.setSystemUiVisibility(1792);
        } else {
            v21Var.setSystemUiVisibility(1280);
        }
        v21Var.setTag(2131296353, new pz(k00Var, (byte) 4));
        try {
            Window window = getWindow();
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            this.b = attributes;
            attributes.width = -1;
            attributes.height = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.format = -3;
            attributes.flags = ((attributes.flags & (-3)) | (-1946091240)) & (-1025);
            if (i >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
            pm.n3(this, pm.B(ave.v0(null, ave.U6, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static v21 a(Context context) {
        return new w21(context, null).a;
    }

    @Override
    public final void show() {
        if (!pm.O1(getContext())) {
            return;
        }
        super.show();
    }
}
