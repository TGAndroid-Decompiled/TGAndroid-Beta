package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.webkit.PermissionRequest;
import java.util.Arrays;
public final class xx0 implements oy2 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public xx0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void accept(Object obj) {
        int b;
        byte b2 = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b2) {
            case 0:
                ey0 ey0Var = (ey0) obj4;
                PermissionRequest permissionRequest = (PermissionRequest) obj3;
                String[] strArr = (String[]) obj2;
                Boolean bool = (Boolean) obj;
                if (ey0Var.a != null) {
                    ey0Var.a = null;
                    if (bool.booleanValue()) {
                        xx0 xx0Var = new xx0(ey0Var, permissionRequest, strArr, (byte) 1);
                        boolean z = my0.U0;
                        ey0Var.e.U.R(new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, xx0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                ey0 ey0Var2 = (ey0) obj4;
                PermissionRequest permissionRequest2 = (PermissionRequest) obj3;
                String[] strArr2 = (String[]) obj2;
                if (((Boolean) obj).booleanValue()) {
                    permissionRequest2.grant(new String[]{strArr2[0], strArr2[1]});
                    ey0Var2.e.U.a0 = true;
                    return;
                }
                permissionRequest2.deny();
                return;
            default:
                Path path = (Path) obj3;
                float[] fArr = (float[]) obj2;
                Canvas canvas = (Canvas) obj;
                s29 s29Var = ((v29) obj4).e;
                View pressedChildView = s29Var.getPressedChildView();
                if (pressedChildView == null) {
                    b = -1;
                } else {
                    b = s29Var.W(pressedChildView).b();
                }
                path.rewind();
                Rect selectorRect = s29Var.getSelectorRect();
                RectF rectF = cn.P;
                rectF.set(selectorRect.left, selectorRect.top, selectorRect.right, selectorRect.bottom);
                Arrays.fill(fArr, 0.0f);
                if (b == 0) {
                    Arrays.fill(fArr, 0, 4, cn.M(12.0f));
                }
                if (b == s29Var.getAdapter().b() - 1) {
                    Arrays.fill(fArr, 4, 8, cn.M(12.0f));
                }
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(path);
                return;
        }
    }
}
