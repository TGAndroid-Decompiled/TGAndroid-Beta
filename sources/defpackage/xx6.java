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
public final class xx6 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final fi8 b;
    public String c;
    public final pmf d;
    public final Bundle e;
    public final Bundle f;
    public xj0 g;
    public final rb9 h;
    public final rb9 i;
    public final rb9 j;
    public boolean k;

    public xx6(LaunchActivity launchActivity, fi8 fi8Var) {
        pmf pmfVar = new pmf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = fi8Var;
        yye.f(fi8Var.N());
        this.c = "";
        this.d = pmfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        this.h = rb9Var;
        this.i = rb9Var;
        this.j = rb9Var;
    }

    public final dy6 a() {
        yye.p(!this.k);
        this.k = true;
        Object obj = dy6.c;
        int intValue = ((Integer) cz6.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        xj0 xj0Var = this.g;
        if (xj0Var == null) {
            dd ddVar = new dd(context, (byte) 5);
            ddVar.b = (intValue << 1) - 1;
            s73 s73Var = new s73(ddVar);
            this.g = s73Var;
            xj0Var = s73Var;
        }
        xj0 ddVar2 = new dd(xj0Var, intValue, (byte) 15);
        this.g = ddVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            kp5 kp5Var = (kp5) atomicReference.get();
            if (kp5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                kp5 kp5Var2 = new kp5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(kp5Var2);
                kp5Var = kp5Var2;
            }
            xj0 vn4Var = new vn4(ddVar2, kp5Var, (byte) 24);
            this.g = vn4Var;
            ddVar2 = vn4Var;
        }
        this.g = new th2(ddVar2, (byte) 12);
        return new dy6(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
