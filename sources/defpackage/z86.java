package defpackage;

import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class z86 {
    public final byte a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public z86(LaunchActivity launchActivity, boolean z) {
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
                        String str = LaunchActivity.I1;
                        int i4 = launchActivity.H1;
                        if (!z) {
                            i3 = -1;
                        }
                        int i5 = i4 + i3;
                        launchActivity.H1 = i5;
                        sx5 sx5Var = launchActivity.y0;
                        if (sx5Var != null) {
                            if (i5 <= 0) {
                                i2 = 0;
                            }
                            sx5Var.setVisibility(i2);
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
                    q8f q8fVar = (q8f) obj;
                    if (z) {
                        i = q8fVar.b + 1;
                        q8fVar.b = i;
                    } else {
                        i = q8fVar.b - 1;
                        q8fVar.b = i;
                    }
                    if (i <= 0) {
                        z2 = false;
                    }
                    if (q8fVar.a != z2) {
                        q8fVar.a = z2;
                        Window window = (Window) ((WeakReference) ((fqf) q8fVar.c).b).get();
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

    public z86(q8f q8fVar) {
        this.d = q8fVar;
    }
}
