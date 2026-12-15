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
public final class z27 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final ap8 b;
    public String c;
    public final wuf d;
    public final Bundle e;
    public final Bundle f;
    public il0 g;
    public final li9 h;
    public final li9 i;
    public final li9 j;
    public boolean k;

    public z27(LaunchActivity launchActivity, ap8 ap8Var) {
        wuf wufVar = new wuf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = ap8Var;
        o7f.f(ap8Var.N());
        this.c = "";
        this.d = wufVar;
        this.e = new Bundle();
        this.f = new Bundle();
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        this.h = li9Var;
        this.i = li9Var;
        this.j = li9Var;
    }

    public final f37 a() {
        o7f.p(!this.k);
        this.k = true;
        Object obj = f37.c;
        int intValue = ((Integer) g47.C.get()).intValue();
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
            xu5 xu5Var = (xu5) atomicReference.get();
            if (xu5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                xu5 xu5Var2 = new xu5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(xu5Var2);
                xu5Var = xu5Var2;
            }
            il0 yt4Var = new yt4(qdVar2, xu5Var, (byte) 29);
            this.g = yt4Var;
            qdVar2 = yt4Var;
        }
        this.g = new vj2(qdVar2, (byte) 11);
        return new f37(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
