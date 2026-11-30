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
public final class yy6 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final nj8 b;
    public String c;
    public final hof d;
    public final Bundle e;
    public final Bundle f;
    public xj0 g;
    public final yc9 h;
    public final yc9 i;
    public final yc9 j;
    public boolean k;

    public yy6(LaunchActivity launchActivity, nj8 nj8Var) {
        hof hofVar = new hof((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = nj8Var;
        u0f.f(nj8Var.N());
        this.c = "";
        this.d = hofVar;
        this.e = new Bundle();
        this.f = new Bundle();
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        this.h = yc9Var;
        this.i = yc9Var;
        this.j = yc9Var;
    }

    public final ez6 a() {
        u0f.p(!this.k);
        this.k = true;
        Object obj = ez6.c;
        int intValue = ((Integer) d07.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        xj0 xj0Var = this.g;
        if (xj0Var == null) {
            ed edVar = new ed(context, (byte) 5);
            edVar.b = (intValue << 1) - 1;
            v73 v73Var = new v73(edVar);
            this.g = v73Var;
            xj0Var = v73Var;
        }
        xj0 edVar2 = new ed(xj0Var, intValue, (byte) 15);
        this.g = edVar2;
        if (i == 29) {
            AtomicReference atomicReference = l;
            oq5 oq5Var = (oq5) atomicReference.get();
            if (oq5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                oq5 oq5Var2 = new oq5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(oq5Var2);
                oq5Var = oq5Var2;
            }
            xj0 ao4Var = new ao4(edVar2, oq5Var, (byte) 24);
            this.g = ao4Var;
            edVar2 = ao4Var;
        }
        this.g = new uh2(edVar2, (byte) 12);
        return new ez6(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
