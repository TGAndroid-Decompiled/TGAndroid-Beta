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
public final class yjb {
    public final nd3 a;
    public LaunchActivity b;
    public bkb c;
    public b46 d;
    public xg8 e;
    public xg8 f;
    public yg8 g;
    public View h;
    public boolean i;
    public boolean j;
    public wy6 k;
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
    public final al v = new al(this, (byte) 13);

    public yjb(nd3 nd3Var) {
        this.a = nd3Var;
    }

    public final void a(xg8 xg8Var) {
        PictureInPictureParams b = b(xg8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        hm.q3(this.b, b);
    }

    public final PictureInPictureParams b(xg8 xg8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = gl.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int T = xg8Var.a.T();
        ug8 ug8Var = xg8Var.a;
        int o0 = ug8Var.o0();
        if (T > 0 && o0 > 0) {
            float f = T / o0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(T, o0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = xg8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(xg8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        ug8Var.r0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            tg8 tg8Var = (tg8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) tg8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, tg8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, tg8Var.b);
            String str = tg8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(tg8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            al alVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(alVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(alVar, intentFilter);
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
            if (i4 >= 31 && xg8Var.c != 2) {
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
                fd4.g(e, true);
            }
        }
        bkb bkbVar = this.c;
        if (bkbVar != null) {
            hm.B2(bkbVar);
            this.c = null;
        }
        b46 b46Var = this.d;
        if (b46Var != null) {
            b46Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yjb.d():void");
    }

    public final boolean e(xg8 xg8Var, Rect rect) {
        if (this.b != null) {
            if (xg8Var.g()) {
                an4 an4Var = xg8Var.e;
                RectF rectF = this.l;
                an4Var.g(rectF);
                rectF.round(rect);
            } else {
                xg8Var.a.I(rect);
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
        xg8 xg8Var;
        if (Build.VERSION.SDK_INT >= 35 && um8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (xg8Var = this.e) != null) {
            i(xg8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            xg8 xg8Var = this.e;
            if (xg8Var != null) {
                PictureInPictureParams b = b(xg8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        wy6 wy6Var = this.k;
        if (wy6Var != null) {
            try {
                synchronized (wy6.c) {
                    wy6.d.remove(wy6Var.a.i);
                }
                wy6Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(xg8 xg8Var) {
        View view;
        boolean z;
        an4 an4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = xg8Var.c;
            ug8 ug8Var = xg8Var.a;
            sb.append((int) b);
            nd3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(xg8Var, rect)) {
                rect.setEmpty();
            }
            this.f = xg8Var;
            yg8 yg8Var = null;
            this.e = null;
            this.o = true;
            xg8Var.d = xg8Var.c;
            if (xg8Var.e == null) {
                view = ug8Var.J(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            b46 b46Var = this.d;
            if (b46Var != null && !z) {
                b46Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                ug8Var.m0(view);
            } else if (xg8Var.c == 1 && (an4Var = xg8Var.e) != null) {
                yg8 yg8Var2 = an4Var.l;
                an4Var.l = null;
                an4Var.d();
                an4Var.m();
                if (yg8Var2 != null) {
                    hm.B2(yg8Var2);
                }
                this.c.a(yg8Var2, rect);
                yg8Var = yg8Var2;
            } else {
                yg8Var = new yg8(this.b);
                this.c.a(yg8Var, rect);
                ug8Var.Q(yg8Var);
            }
            this.c.bringToFront();
            this.g = yg8Var;
            this.h = view;
            xg8Var.c = (byte) 2;
            k(xg8Var);
        }
    }

    public final void j() {
        xg8 xg8Var;
        boolean z;
        boolean z2;
        an4 an4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            xg8 xg8Var2 = this.f;
            if (xg8Var2 != null) {
                if (!this.o) {
                    a(xg8Var2);
                }
                k(this.f);
                return;
            }
            if (aze.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        xg8Var = (xg8) arrayList.get(size);
                        if (xg8Var.a.R() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ug8 ug8Var = xg8Var.a;
                        if (z3 && xg8Var.c == 0 && ug8Var.O() == null && ug8Var.P() && ug8Var.W()) {
                            break;
                        }
                        size--;
                    } else {
                        xg8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            xg8 xg8Var3 = (xg8) arrayList.get(size2);
                            if (xg8Var3.a.R() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ug8 ug8Var2 = xg8Var3.a;
                            if (z2 && xg8Var3.c == 1 && ug8Var2.W() && ((an4Var = xg8Var3.e) == null ? !(!xg8Var3.g || xg8Var3.h) : !(an4Var.g || an4Var.m != null)) && (xg8Var == null || ug8Var2.q() > xg8Var.a.q())) {
                                xg8Var = xg8Var3;
                            }
                        }
                        if (xg8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                xg8 xg8Var4 = (xg8) arrayList.get(size3);
                                if (xg8Var4.a.R() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ug8 ug8Var3 = xg8Var4.a;
                                if (z && xg8Var4.c == 0 && ug8Var3.b0() && ug8Var3.W() && (xg8Var == null || ug8Var3.q() > xg8Var.a.q())) {
                                    xg8Var = xg8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                xg8Var = null;
            }
            this.e = xg8Var;
            if (xg8Var != null) {
                this.j = true;
                a(xg8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                hm.X2(this.b);
            }
            h();
        }
    }

    public final void k(xg8 xg8Var) {
        oi8 oi8Var;
        if (xg8Var != null) {
            oi8Var = xg8Var.a.Z();
        } else {
            oi8Var = null;
        }
        if (oi8Var == null) {
            h();
            return;
        }
        wy6 wy6Var = this.k;
        if (wy6Var != null) {
            vz6 vz6Var = wy6Var.a;
            vz6Var.t();
            if (vz6Var.t.a == oi8Var) {
                return;
            }
        }
        h();
        try {
            qy6 qy6Var = new qy6(this.b, oi8Var);
            qy6Var.c = "utils-pip-media-session";
            this.k = qy6Var.a();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
