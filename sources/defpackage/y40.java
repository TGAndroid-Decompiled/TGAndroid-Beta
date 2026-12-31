package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class y40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public y40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = l10.f;
                return;
            default:
                this.d = a50.a;
                this.a = true;
                this.g = e50.H;
                this.b = context;
                return;
        }
    }

    public static void n(sv3 sv3Var) {
        ?? obj = new Object();
        obj.b = new wv2(obj, (byte) 0);
        obj.d = sv3Var;
        int i = zhf.w0;
        obj.g = new p92(obj, (byte) 19);
        obj.f = uv2.r(i);
        obj.e = ws7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((ws7) obj.e).a((wv2) obj.b, ws7.N);
            ((Handler) obj.c).postDelayed((p92) obj.g, 1000L);
        }
    }

    public final y40 a(hca hcaVar) {
        y40 y40Var;
        y40[] y40VarArr = (y40[]) this.e;
        hcaVar.getClass();
        c06 c06Var = (c06) this.c;
        ncg b = dfi.b(c06Var, hcaVar);
        char c = b.a;
        t41 t41Var = (t41) this.b;
        t41Var.o(c);
        t41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = hcaVar.a();
            }
            t41Var.n();
            t41Var.p(str);
            t41Var.o(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((ncg) this.d) == b) {
            return this;
        }
        if (y40VarArr != null && (y40Var = y40VarArr[b.ordinal()]) != null) {
            return y40Var;
        }
        return new y40(t41Var, c06Var, b, y40VarArr);
    }

    public final db3 b() {
        boolean z;
        Context context;
        Context context2 = (Context) this.b;
        boolean z2 = true;
        a7i.q(!this.a);
        this.a = true;
        if (((oh2) this.d) == null) {
            this.d = new oh2(new l40[0]);
        }
        k60 k60Var = (k60) this.f;
        za3 za3Var = (za3) this.g;
        if (k60Var == null) {
            if (za3Var == null) {
                this.g = new za3(context2);
            }
            if (((ojh) this.e) == null) {
                this.e = ojh.b;
            }
            ?? obj = new Object();
            l10 l10Var = null;
            if (context2 != null) {
                context = context2.getApplicationContext();
            } else {
                context = null;
            }
            obj.a = context;
            obj.c = ojh.b;
            if (context2 == null) {
                obj.d = l10.f;
            }
            if (context2 == null) {
                l10Var = (l10) this.c;
            }
            Context context3 = (Context) obj.a;
            if (context3 == null) {
                obj.d = l10Var;
            }
            za3 za3Var2 = (za3) this.g;
            obj.b = za3Var2;
            obj.c = (ojh) this.e;
            if (za3Var2 == null) {
                obj.b = new za3(context3);
            }
            this.f = new k60(obj);
        } else {
            if (za3Var == null) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
            if (((ojh) this.e) != null) {
                z2 = false;
            }
            a7i.q(z2);
        }
        return new db3(this);
    }

    public final void c(hca hcaVar, int i) {
        t41 t41Var = (t41) this.b;
        hcaVar.getClass();
        int ordinal = ((ncg) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!t41Var.b) {
                        t41Var.o(',');
                    }
                    t41Var.n();
                    iog.a((c06) this.c, hcaVar);
                    k(hcaVar.g(i));
                    t41Var.o(':');
                    t41Var.q();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    t41Var.o(',');
                    t41Var.q();
                    this.a = false;
                    return;
                }
                return;
            } else if (!t41Var.b) {
                if (i % 2 == 0) {
                    t41Var.o(',');
                    t41Var.n();
                } else {
                    t41Var.o(':');
                    t41Var.q();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                t41Var.n();
                return;
            }
        }
        if (!t41Var.b) {
            t41Var.o(',');
        }
        t41Var.n();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((tk1) ((t41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((tk1) ((t41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(hca hcaVar, int i, long j) {
        hcaVar.getClass();
        c(hcaVar, i);
        e(j);
    }

    public final void g() {
        ((tk1) ((t41) this.b).c).c("null");
    }

    public final void h(hca hcaVar, int i, t06 t06Var, Object obj) {
        hcaVar.getClass();
        t06Var.getClass();
        hcaVar.getClass();
        t06Var.getClass();
        c(hcaVar, i);
        if (t06Var.d().c()) {
            j(t06Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(t06Var, obj);
        }
    }

    public final void i(hca hcaVar, int i, t06 t06Var, Object obj) {
        hcaVar.getClass();
        t06Var.getClass();
        c(hcaVar, i);
        j(t06Var, obj);
    }

    public final void j(defpackage.t06 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y40.j(t06, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((t41) this.b).p(str);
    }

    public final void l(hca hcaVar) {
        hcaVar.getClass();
        t41 t41Var = (t41) this.b;
        t41Var.b = false;
        t41Var.o(((ncg) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((uv2) this.f).h || z) {
                ws7 ws7Var = (ws7) this.e;
                if (ws7Var != null) {
                    ws7Var.n((wv2) this.b, ws7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((p92) this.g);
                }
                this.a = true;
                sv3 sv3Var = (sv3) this.d;
                Intent intent = (Intent) sv3Var.c;
                String str = LaunchActivity.I1;
                ((LaunchActivity) sv3Var.b).W(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(hca hcaVar) {
        return false;
    }

    public y40(t41 t41Var, c06 c06Var, ncg ncgVar, y40[] y40VarArr) {
        this.b = t41Var;
        this.c = c06Var;
        this.d = ncgVar;
        this.e = y40VarArr;
        int ordinal = ncgVar.ordinal();
        if (y40VarArr != null) {
            y40 y40Var = y40VarArr[ordinal];
            if (y40Var == null && y40Var == this) {
                return;
            }
            y40VarArr[ordinal] = this;
        }
    }
}
