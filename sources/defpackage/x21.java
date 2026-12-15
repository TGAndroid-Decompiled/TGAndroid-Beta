package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class x21 extends Dialog {
    public final w21 a;
    public final WindowManager.LayoutParams b;

    public x21(Context context, zz zzVar) {
        super(context);
        bm.T(getWindow());
        w21 w21Var = new w21(this, context);
        this.a = w21Var;
        setContentView(w21Var, new ViewGroup.LayoutParams(-1, -1));
        mh0 mh0Var = new mh0(this, (byte) 18);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(w21Var, mh0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            w21Var.setSystemUiVisibility(1792);
        } else {
            w21Var.setSystemUiVisibility(1280);
        }
        w21Var.setTag(2131296353, new dz(zzVar, (byte) 3));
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
            bm.l3(this, bm.B(cyb.v0(null, cyb.U6, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static w21 a(Context context) {
        return new x21(context, null).a;
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
    }
}
