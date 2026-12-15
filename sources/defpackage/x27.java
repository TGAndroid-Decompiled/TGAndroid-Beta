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
public final class x27 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final yo8 b;
    public String c;
    public final uuf d;
    public final Bundle e;
    public final Bundle f;
    public il0 g;
    public final ji9 h;
    public final ji9 i;
    public final ji9 j;
    public boolean k;

    public x27(LaunchActivity launchActivity, yo8 yo8Var) {
        uuf uufVar = new uuf((byte) 21);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = yo8Var;
        m7f.f(yo8Var.N());
        this.c = "";
        this.d = uufVar;
        this.e = new Bundle();
        this.f = new Bundle();
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        this.h = ji9Var;
        this.i = ji9Var;
        this.j = ji9Var;
    }

    public final d37 a() {
        m7f.p(!this.k);
        this.k = true;
        Object obj = d37.c;
        int intValue = ((Integer) e47.C.get()).intValue();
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
            vu5 vu5Var = (vu5) atomicReference.get();
            if (vu5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                vu5 vu5Var2 = new vu5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(vu5Var2);
                vu5Var = vu5Var2;
            }
            il0 yt4Var = new yt4(qdVar2, vu5Var, (byte) 29);
            this.g = yt4Var;
            qdVar2 = yt4Var;
        }
        this.g = new vj2(qdVar2, (byte) 11);
        return new d37(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
