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
public final class y27 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final po8 b;
    public String c;
    public final dm5 d;
    public final Bundle e;
    public final Bundle f;
    public ul0 g;
    public final oh9 h;
    public final oh9 i;
    public final oh9 j;
    public boolean k;

    public y27(LaunchActivity launchActivity, po8 po8Var) {
        dm5 dm5Var = new dm5((byte) 23);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = po8Var;
        evh.f(po8Var.N());
        this.c = "";
        this.d = dm5Var;
        this.e = new Bundle();
        this.f = new Bundle();
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        this.h = oh9Var;
        this.i = oh9Var;
        this.j = oh9Var;
    }

    public final e37 a() {
        evh.q(!this.k);
        this.k = true;
        Object obj = e37.c;
        int intValue = ((Integer) d47.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        ul0 ul0Var = this.g;
        if (ul0Var == null) {
            iii iiiVar = new iii(context);
            iiiVar.a = (intValue << 1) - 1;
            j93 j93Var = new j93(iiiVar);
            this.g = j93Var;
            ul0Var = j93Var;
        }
        ul0 neVar = new ne(ul0Var, intValue, (byte) 14);
        this.g = neVar;
        if (i == 29) {
            AtomicReference atomicReference = l;
            av5 av5Var = (av5) atomicReference.get();
            if (av5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                av5 av5Var2 = new av5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(av5Var2);
                av5Var = av5Var2;
            }
            ul0 cj9Var = new cj9(neVar, av5Var, false, (byte) 6);
            this.g = cj9Var;
            neVar = cj9Var;
        }
        this.g = new fj2(neVar, (byte) 12);
        return new e37(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
