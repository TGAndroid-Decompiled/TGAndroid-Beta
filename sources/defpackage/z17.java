package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.LaunchActivity;
public final class z17 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final un8 b;
    public String c;
    public final psf d;
    public final Bundle e;
    public final Bundle f;
    public il0 g;
    public final dh9 h;
    public final dh9 i;
    public final dh9 j;
    public boolean k;

    public z17(LaunchActivity launchActivity, un8 un8Var) {
        psf psfVar = new psf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = un8Var;
        g5f.f(un8Var.N());
        this.c = "";
        this.d = psfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        this.h = dh9Var;
        this.i = dh9Var;
        this.j = dh9Var;
    }

    public final f27 a() {
        g5f.p(!this.k);
        this.k = true;
        Object obj = f27.c;
        int intValue = ((Integer) e37.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        il0 il0Var = this.g;
        if (il0Var == null) {
            pd pdVar = new pd(context, (byte) 5);
            pdVar.b = (intValue << 1) - 1;
            q93 q93Var = new q93(pdVar);
            this.g = q93Var;
            il0Var = q93Var;
        }
        il0 pdVar2 = new pd(il0Var, intValue, (byte) 14);
        this.g = pdVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            xt5 xt5Var = (xt5) atomicReference.get();
            if (xt5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                xt5 xt5Var2 = new xt5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(xt5Var2);
                xt5Var = xt5Var2;
            }
            il0 it4Var = new it4(pdVar2, xt5Var, (byte) 29);
            this.g = it4Var;
            pdVar2 = it4Var;
        }
        this.g = new jj2(pdVar2, (byte) 11);
        return new f27(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
