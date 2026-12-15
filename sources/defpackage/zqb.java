package defpackage;

import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.app.RemoteAction;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.provider.Settings;
import android.util.Rational;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class zqb {
    public final bf3 a;
    public LaunchActivity b;
    public crb c;
    public t86 d;
    public gn8 e;
    public gn8 f;
    public hn8 g;
    public View h;
    public boolean i;
    public boolean j;
    public c37 k;
    public String n;
    public boolean o;
    public boolean q;
    public String r;
    public boolean u;
    public final RectF l = new RectF();
    public final int[] m = new int[2];
    public final Rect p = new Rect();
    public final StringBuilder s = new StringBuilder();
    public final ArrayList t = new ArrayList();
    public final uk v = new uk(this, (byte) 13);

    public zqb(bf3 bf3Var) {
        this.a = bf3Var;
    }

    public final void a(gn8 gn8Var) {
        PictureInPictureParams b = b(gn8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        bm.t3(this.b, b);
    }

    public final PictureInPictureParams b(gn8 gn8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = al.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int U0 = gn8Var.a.U0();
        dn8 dn8Var = gn8Var.a;
        int R1 = dn8Var.R1();
        if (U0 > 0 && R1 > 0) {
            float f = U0 / R1;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(U0, R1);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = gn8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(gn8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        dn8Var.m2(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            cn8 cn8Var = (cn8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) cn8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, cn8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, cn8Var.b);
            String str = cn8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(cn8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            uk ukVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(ukVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(ukVar, intentFilter);
            }
        }
        c.setActions(arrayList);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            RemoteAction remoteAction2 = (RemoteAction) arrayList.get(i3);
            sb.append('|');
            sb.append(remoteAction2.getTitle());
            sb.append(remoteAction2.isEnabled());
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31) {
            if (i4 >= 31 && gn8Var.c != 2) {
                z = true;
            }
            c.setAutoEnterEnabled(z);
            sb.append('|');
            sb.append(z);
        }
        this.r = sb.toString();
        return c.build();
    }

    public final void c() {
        LaunchActivity launchActivity;
        h();
        if (this.u && (launchActivity = this.b) != null) {
            this.u = false;
            try {
                launchActivity.unregisterReceiver(this.v);
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        crb crbVar = this.c;
        if (crbVar != null) {
            bm.E2(crbVar);
            this.c = null;
        }
        t86 t86Var = this.d;
        if (t86Var != null) {
            t86Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zqb.d():void");
    }

    public final boolean e(gn8 gn8Var, Rect rect) {
        if (this.b != null) {
            if (gn8Var.g()) {
                tp4 tp4Var = gn8Var.e;
                RectF rectF = this.l;
                tp4Var.g(rectF);
                rectF.round(rect);
            } else {
                gn8Var.a.p0(rect);
            }
            if (!rect.isEmpty()) {
                View decorView = this.b.getWindow().getDecorView();
                int[] iArr = this.m;
                decorView.getLocationOnScreen(iArr);
                rect.offset(-iArr[0], -iArr[1]);
                float width = rect.width() / rect.height();
                if (rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight()) && Math.abs(((rect.width() / rect.height()) / width) - 1.0f) < 0.02f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(Object obj) {
        gn8 gn8Var;
        if (Build.VERSION.SDK_INT >= 35 && ct8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (gn8Var = this.e) != null) {
            i(gn8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            gn8 gn8Var = this.e;
            if (gn8Var != null) {
                PictureInPictureParams b = b(gn8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        c37 c37Var = this.k;
        if (c37Var != null) {
            try {
                synchronized (c37.c) {
                    c37.d.remove(c37Var.a.i);
                }
                c37Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(gn8 gn8Var) {
        View view;
        boolean z;
        tp4 tp4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = gn8Var.c;
            dn8 dn8Var = gn8Var.a;
            sb.append((int) b);
            bf3.h(sb.toString());
            Rect rect = new Rect();
            if (!e(gn8Var, rect)) {
                rect.setEmpty();
            }
            this.f = gn8Var;
            hn8 hn8Var = null;
            this.e = null;
            this.o = true;
            gn8Var.d = gn8Var.c;
            if (gn8Var.e == null) {
                view = dn8Var.r0(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            t86 t86Var = this.d;
            if (t86Var != null && !z) {
                t86Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                dn8Var.K1(view);
            } else if (gn8Var.c == 1 && (tp4Var = gn8Var.e) != null) {
                hn8 hn8Var2 = tp4Var.l;
                tp4Var.l = null;
                tp4Var.d();
                tp4Var.m();
                if (hn8Var2 != null) {
                    bm.E2(hn8Var2);
                }
                this.c.a(hn8Var2, rect);
                hn8Var = hn8Var2;
            } else {
                hn8Var = new hn8(this.b);
                this.c.a(hn8Var, rect);
                dn8Var.K0(hn8Var);
            }
            this.c.bringToFront();
            this.g = hn8Var;
            this.h = view;
            gn8Var.c = (byte) 2;
            k(gn8Var);
        }
    }

    public final void j() {
        gn8 gn8Var;
        boolean z;
        boolean z2;
        tp4 tp4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            gn8 gn8Var2 = this.f;
            if (gn8Var2 != null) {
                if (!this.o) {
                    a(gn8Var2);
                }
                k(this.f);
                return;
            }
            if (d7f.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        gn8Var = (gn8) arrayList.get(size);
                        if (gn8Var.a.L0() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        dn8 dn8Var = gn8Var.a;
                        if (z3 && gn8Var.c == 0 && dn8Var.E0() == null && dn8Var.J0() && dn8Var.d1()) {
                            break;
                        }
                        size--;
                    } else {
                        gn8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            gn8 gn8Var3 = (gn8) arrayList.get(size2);
                            if (gn8Var3.a.L0() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            dn8 dn8Var2 = gn8Var3.a;
                            if (z2 && gn8Var3.c == 1 && dn8Var2.d1() && ((tp4Var = gn8Var3.e) == null ? !(!gn8Var3.g || gn8Var3.h) : !(tp4Var.g || tp4Var.m != null)) && (gn8Var == null || dn8Var2.v() > gn8Var.a.v())) {
                                gn8Var = gn8Var3;
                            }
                        }
                        if (gn8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                gn8 gn8Var4 = (gn8) arrayList.get(size3);
                                if (gn8Var4.a.L0() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                dn8 dn8Var3 = gn8Var4.a;
                                if (z && gn8Var4.c == 0 && dn8Var3.r1() && dn8Var3.d1() && (gn8Var == null || dn8Var3.v() > gn8Var.a.v())) {
                                    gn8Var = gn8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                gn8Var = null;
            }
            this.e = gn8Var;
            if (gn8Var != null) {
                this.j = true;
                a(gn8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                bm.a3(this.b);
            }
            h();
        }
    }

    public final void k(gn8 gn8Var) {
        xo8 xo8Var;
        if (gn8Var != null) {
            xo8Var = gn8Var.a.m1();
        } else {
            xo8Var = null;
        }
        if (xo8Var == null) {
            h();
            return;
        }
        c37 c37Var = this.k;
        if (c37Var != null) {
            d47 d47Var = c37Var.a;
            d47Var.t();
            if (d47Var.t.a == xo8Var) {
                return;
            }
        }
        h();
        try {
            w27 w27Var = new w27(this.b, xo8Var);
            w27Var.c = "utils-pip-media-session";
            this.k = w27Var.a();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
