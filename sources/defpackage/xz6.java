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
public final class xz6 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final rk8 b;
    public String c;
    public final jpf d;
    public final Bundle e;
    public final Bundle f;
    public ik0 g;
    public final ce9 h;
    public final ce9 i;
    public final ce9 j;
    public boolean k;

    public xz6(LaunchActivity launchActivity, rk8 rk8Var) {
        jpf jpfVar = new jpf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = rk8Var;
        x1f.f(rk8Var.N());
        this.c = "";
        this.d = jpfVar;
        this.e = new Bundle();
        this.f = new Bundle();
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        this.h = ce9Var;
        this.i = ce9Var;
        this.j = ce9Var;
    }

    public final d07 a() {
        x1f.p(!this.k);
        this.k = true;
        Object obj = d07.c;
        int intValue = ((Integer) c17.C.get()).intValue();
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
            lr5 lr5Var = (lr5) atomicReference.get();
            if (lr5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                lr5 lr5Var2 = new lr5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(lr5Var2);
                lr5Var = lr5Var2;
            }
            ik0 jl4Var = new jl4(ddVar2, lr5Var, (byte) 26);
            this.g = jl4Var;
            ddVar2 = jl4Var;
        }
        this.g = new ni2(ddVar2, (byte) 12);
        return new d07(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
