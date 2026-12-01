package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;
public final class wj0 implements DialogInterface.OnClickListener {
    public final byte a = 1;
    public final Object b;

    public wj0(xj0 xj0Var) {
        this.b = new WeakReference(xj0Var);
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((xj0) weakReference.get()).e(true);
                    return;
                }
                return;
            default:
                ((ak4) obj).D0.e(true);
                return;
        }
    }

    public wj0(ak4 ak4Var) {
        this.b = ak4Var;
    }
}
