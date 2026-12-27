package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class ww3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public lm2 f;
    public vtb h;
    public vw3 n;
    public urb r;
    public tw3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        vtb vtbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || a41.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = an.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 113);
            }
        } else if (!this.c && this.r != null) {
            if (this.w != null) {
                if (i >= 30) {
                    getContext().getContentResolver().delete(this.w, null);
                    this.w = null;
                } else if (i < 29) {
                    try {
                        new File(this.w.toString()).delete();
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            vw3 vw3Var = this.n;
            if (vw3Var != null) {
                vw3Var.a();
                this.n = null;
            }
            tw3 tw3Var = this.s;
            if (tw3Var != null) {
                tw3Var.a(true);
                this.s = null;
            }
            if (vtbVar != null) {
                this.e = true;
                vtbVar.a(new qw3(this, (byte) 0));
            }
            d();
            if (vtbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        urb urbVar;
        if (this.e && (urbVar = this.r) != null) {
            this.e = false;
            if (urbVar.D()) {
                this.d = true;
                vw3 vw3Var = new vw3(getContext());
                this.n = vw3Var;
                vw3Var.setOnCancelListener(new qw3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = an.t0(false);
                this.s = new tw3(this.a, this.r, t0, new rw3(this, t0, (byte) 0), new sw3(this, (byte) 0), new qw3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = an.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, qo6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new rw3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        vw3 vw3Var = this.n;
        if (vw3Var != null) {
            vw3Var.a();
            this.n = null;
        }
        vw3 vw3Var2 = new vw3(getContext());
        this.n = vw3Var2;
        vw3Var2.b(2131624012, 3500, str);
        this.b.addView(this.n);
    }

    public final void d() {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        boolean z4 = this.x;
        boolean z5 = this.c;
        boolean z6 = false;
        if (z5 && !this.d) {
            z = true;
        } else {
            z = false;
        }
        if (z4 != z) {
            if (z5 && !this.d) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.x = z3;
            if (z3) {
                an.R3(this, this.f);
            } else {
                an.Q3(this, 2131231751);
            }
        }
        boolean z7 = this.y;
        if (this.c && this.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z7 != z2) {
            clearAnimation();
            ViewPropertyAnimator animate = animate();
            if (this.c && this.d) {
                z6 = true;
            }
            this.y = z6;
            if (z6) {
                f = 0.4f;
            } else {
                f = 1.0f;
            }
            animate.alpha(f).start();
        }
    }

    public void setEntry(urb urbVar) {
        this.w = null;
        this.r = urbVar;
        tw3 tw3Var = this.s;
        if (tw3Var != null) {
            tw3Var.a(true);
            this.s = null;
        }
        vw3 vw3Var = this.n;
        if (vw3Var != null) {
            vw3Var.a();
            this.n = null;
        }
        if (urbVar == null) {
            this.c = false;
            d();
        }
    }
}
