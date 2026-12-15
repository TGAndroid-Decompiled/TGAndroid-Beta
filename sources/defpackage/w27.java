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
public final class w27 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final xo8 b;
    public String c;
    public final suf d;
    public final Bundle e;
    public final Bundle f;
    public il0 g;
    public final ii9 h;
    public final ii9 i;
    public final ii9 j;
    public boolean k;

    public w27(LaunchActivity launchActivity, xo8 xo8Var) {
        suf sufVar = new suf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = xo8Var;
        k7f.f(xo8Var.N());
        this.c = "";
        this.d = sufVar;
        this.e = new Bundle();
        this.f = new Bundle();
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        this.h = ii9Var;
        this.i = ii9Var;
        this.j = ii9Var;
    }

    public final c37 a() {
        k7f.p(!this.k);
        this.k = true;
        Object obj = c37.c;
        int intValue = ((Integer) d47.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        il0 il0Var = this.g;
        if (il0Var == null) {
            qd qdVar = new qd(context, (byte) 5);
            qdVar.b = (intValue << 1) - 1;
            ea3 ea3Var = new ea3(qdVar);
            this.g = ea3Var;
            il0Var = ea3Var;
        }
        il0 qdVar2 = new qd(il0Var, intValue, (byte) 14);
        this.g = qdVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            uu5 uu5Var = (uu5) atomicReference.get();
            if (uu5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                uu5 uu5Var2 = new uu5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(uu5Var2);
                uu5Var = uu5Var2;
            }
            il0 xt4Var = new xt4(qdVar2, uu5Var, (byte) 29);
            this.g = xt4Var;
            qdVar2 = xt4Var;
        }
        this.g = new vj2(qdVar2, (byte) 11);
        return new c37(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
