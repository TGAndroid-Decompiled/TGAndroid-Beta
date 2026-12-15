package defpackage;

import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class w86 {
    public final byte a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public w86(LaunchActivity launchActivity, boolean z) {
        this.d = new WeakReference(launchActivity);
    }

    public final void a() {
        switch (this.a) {
            case 0:
                b(false);
                this.c = true;
                return;
            default:
                b(false);
                this.c = true;
                return;
        }
    }

    public final void b(boolean z) {
        int i;
        byte b = this.a;
        int i2 = 8;
        Object obj = this.d;
        int i3 = 1;
        boolean z2 = true;
        switch (b) {
            case 0:
                if (this.b != z && !this.c) {
                    this.b = z;
                    LaunchActivity launchActivity = (LaunchActivity) ((WeakReference) obj).get();
                    if (launchActivity != null) {
                        String str = LaunchActivity.D1;
                        int i4 = launchActivity.C1;
                        if (!z) {
                            i3 = -1;
                        }
                        int i5 = i4 + i3;
                        launchActivity.C1 = i5;
                        v86 v86Var = launchActivity.v0;
                        if (v86Var != null) {
                            if (i5 <= 0) {
                                i2 = 0;
                            }
                            v86Var.setVisibility(i2);
                        }
                        launchActivity.getWindow();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    pnc pncVar = (pnc) obj;
                    if (z) {
                        i = pncVar.b + 1;
                        pncVar.b = i;
                    } else {
                        i = pncVar.b - 1;
                        pncVar.b = i;
                    }
                    if (i <= 0) {
                        z2 = false;
                    }
                    if (pncVar.a != z2) {
                        pncVar.a = z2;
                        Window window = (Window) ((WeakReference) ((h3c) pncVar.c).b).get();
                        if (window != null) {
                            View decorView = window.getDecorView();
                            if (!z2) {
                                i2 = 0;
                            }
                            decorView.setVisibility(i2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public w86(pnc pncVar) {
        this.d = pncVar;
    }
}
