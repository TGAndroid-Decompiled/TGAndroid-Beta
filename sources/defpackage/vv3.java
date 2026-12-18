package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class vv3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public ql2 f;
    public asb h;
    public uv3 n;
    public aqb r;
    public sv3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        asb asbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || g31.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = cm.X(getContext());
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
                        pj4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            uv3 uv3Var = this.n;
            if (uv3Var != null) {
                uv3Var.a();
                this.n = null;
            }
            sv3 sv3Var = this.s;
            if (sv3Var != null) {
                sv3Var.a(true);
                this.s = null;
            }
            if (asbVar != null) {
                this.e = true;
                asbVar.a(new pv3(this, (byte) 0));
            }
            d();
            if (asbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        aqb aqbVar;
        if (this.e && (aqbVar = this.r) != null) {
            this.e = false;
            if (aqbVar.D()) {
                this.d = true;
                uv3 uv3Var = new uv3(getContext());
                this.n = uv3Var;
                uv3Var.setOnCancelListener(new pv3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = cm.t0(false);
                this.s = new sv3(this.a, this.r, t0, new qv3(this, t0, (byte) 0), new rv3(this, (byte) 0), new pv3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = cm.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, on6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new qv3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        uv3 uv3Var = this.n;
        if (uv3Var != null) {
            uv3Var.a();
            this.n = null;
        }
        uv3 uv3Var2 = new uv3(getContext());
        this.n = uv3Var2;
        uv3Var2.b(2131624012, 3500, str);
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
                cm.P3(this, this.f);
            } else {
                cm.O3(this, 2131231750);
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

    public void setEntry(aqb aqbVar) {
        this.w = null;
        this.r = aqbVar;
        sv3 sv3Var = this.s;
        if (sv3Var != null) {
            sv3Var.a(true);
            this.s = null;
        }
        uv3 uv3Var = this.n;
        if (uv3Var != null) {
            uv3Var.a();
            this.n = null;
        }
        if (aqbVar == null) {
            this.c = false;
            d();
        }
    }
}
