package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class wh0 implements v7f {
    public final byte a;
    public final Object b;

    public wh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((e) obj).getSimpleMenuOverlay();
            case 1:
                return ((v22) obj).n0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).x());
            case 3:
                return ((nu5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((nx3) obj).x());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            case 6:
                return ((kz9) obj).N;
            default:
                return ((cof) obj).Q0();
        }
    }
}
