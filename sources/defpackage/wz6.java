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
public final class wz6 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final pk8 b;
    public String c;
    public final gpf d;
    public final Bundle e;
    public final Bundle f;
    public ik0 g;
    public final zd9 h;
    public final zd9 i;
    public final zd9 j;
    public boolean k;

    public wz6(LaunchActivity launchActivity, pk8 pk8Var) {
        gpf gpfVar = new gpf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = pk8Var;
        u1f.f(pk8Var.N());
        this.c = "";
        this.d = gpfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        mr5 mr5Var = or5.b;
        zd9 zd9Var = zd9.e;
        this.h = zd9Var;
        this.i = zd9Var;
        this.j = zd9Var;
    }

    public final c07 a() {
        u1f.p(!this.k);
        this.k = true;
        Object obj = c07.c;
        int intValue = ((Integer) b17.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        ik0 ik0Var = this.g;
        if (ik0Var == null) {
            dd ddVar = new dd(context, (byte) 5);
            ddVar.b = (intValue << 1) - 1;
            p83 p83Var = new p83(ddVar);
            this.g = p83Var;
            ik0Var = p83Var;
        }
        ik0 ddVar2 = new dd(ik0Var, intValue, (byte) 15);
        this.g = ddVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            kr5 kr5Var = (kr5) atomicReference.get();
            if (kr5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                kr5 kr5Var2 = new kr5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(kr5Var2);
                kr5Var = kr5Var2;
            }
            ik0 jl4Var = new jl4(ddVar2, kr5Var, (byte) 26);
            this.g = jl4Var;
            ddVar2 = jl4Var;
        }
        this.g = new ni2(ddVar2, (byte) 12);
        return new c07(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
